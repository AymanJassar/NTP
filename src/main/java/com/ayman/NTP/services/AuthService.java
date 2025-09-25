package com.ayman.NTP.services;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService
{
    private static final int MAX_FAILED_ATTEMPTS = 10;
    private static final Duration LOCK_DURATION = Duration.ofMinutes(15);
    private static final Duration RATE_WINDOW = Duration.ofMinutes(1);
    private static final int MAX_ATTEMPTS_PER_WINDOW = 20;

    private static class LoginMeta
    {
        int failedAttempts;
        Instant lockUntil;
        int windowAttempts;
        Instant windowStart;
    }

    private final Map<String, LoginMeta> phoneToMeta = new ConcurrentHashMap<>();

    public boolean isLocked(String phone)
    {
        var meta = phoneToMeta.get(phone);
        if (meta == null || meta.lockUntil == null) return false;
        if (Instant.now().isBefore(meta.lockUntil)) return true;
        meta.lockUntil = null;
        meta.failedAttempts = 0;
        return false;
    }

    public void onFailedAttempt(String phone)
    {
        var meta = phoneToMeta.computeIfAbsent(phone, k -> new LoginMeta());
        meta.failedAttempts++;
        tickWindow(meta);
        if (meta.failedAttempts >= MAX_FAILED_ATTEMPTS)
        {
            meta.lockUntil = Instant.now().plus(LOCK_DURATION);
            meta.failedAttempts = 0;
        }
    }

    public void onSuccessfulLogin(String phone)
    {
        var meta = phoneToMeta.computeIfAbsent(phone, k -> new LoginMeta());
        meta.failedAttempts = 0;
        meta.lockUntil = null;
        tickWindow(meta);
    }

    public boolean isRateLimited(String phone)
    {
        var meta = phoneToMeta.computeIfAbsent(phone, k -> new LoginMeta());
        tickWindow(meta);
        return meta.windowAttempts >= MAX_ATTEMPTS_PER_WINDOW;
    }

    public void recordAttempt(String phone)
    {
        var meta = phoneToMeta.computeIfAbsent(phone, k -> new LoginMeta());
        tickWindow(meta);
        meta.windowAttempts++;
    }

    private void tickWindow(LoginMeta meta)
    {
        if (meta.windowStart == null || Instant.now().isAfter(meta.windowStart.plus(RATE_WINDOW)))
        {
            meta.windowStart = Instant.now();
            meta.windowAttempts = 0;
        }
    }
}


