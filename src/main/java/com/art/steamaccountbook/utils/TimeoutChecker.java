package com.art.steamaccountbook.utils;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 超时检查器
 *
 * @author ez4operation
 * @since 1.0.0
 */
@Slf4j
public class TimeoutChecker {

    private final long timeoutMs;
    
    private final long startTime;
    
    private final AtomicBoolean timeout = new AtomicBoolean(false);

    public TimeoutChecker(Integer timeoutSeconds) {
        this.timeoutMs = timeoutSeconds != null ? timeoutSeconds * 1000L : 300000L; // 默认5分钟
        this.startTime = System.currentTimeMillis();
    }

    /**
     * 检查是否超时
     *
     * @return 是否超时
     */
    public boolean isTimeout() {
        if (timeout.get()) {
            return true;
        }
        
        boolean isTimeout = System.currentTimeMillis() - startTime > timeoutMs;
        if (isTimeout) {
            timeout.set(true);
        }
        
        return isTimeout;
    }

    /**
     * 获取已运行时间（毫秒）
     *
     * @return 已运行时间
     */
    public long getRunningTime() {
        return System.currentTimeMillis() - startTime;
    }

    /**
     * 获取剩余时间（毫秒）
     *
     * @return 剩余时间
     */
    public long getRemainingTime() {
        long remaining = timeoutMs - getRunningTime();
        return Math.max(0, remaining);
    }

    /**
     * 手动设置超时
     */
    public void setTimeout() {
        timeout.set(true);
    }
}