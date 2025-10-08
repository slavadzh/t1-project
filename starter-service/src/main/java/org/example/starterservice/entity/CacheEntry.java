package org.example.starterservice.entity;

public class CacheEntry {

    private final Object value;
    private final long createdAt;

    public CacheEntry(Object value) {
        this.value = value;
        this.createdAt = System.currentTimeMillis();
    }

    public boolean isExpired(long ttlSeconds) {
        return (System.currentTimeMillis() - createdAt) / 1000 > ttlSeconds;
    }

    public Object getValue() {
        return value;
    }
}
