package com.friendradar.app.nearby;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\u0006\u0010\u0019\u001a\u00020\u0012R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/friendradar/app/nearby/NearbyDiscoveryEngine;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "expiryMillis", "", "(Lkotlinx/coroutines/CoroutineScope;J)V", "_nearbyUsers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/friendradar/app/nearby/NearbyUser;", "expiryJob", "Lkotlinx/coroutines/Job;", "nearbyUsers", "Lkotlinx/coroutines/flow/StateFlow;", "getNearbyUsers", "()Lkotlinx/coroutines/flow/StateFlow;", "onDeviceSeen", "", "userId", "", "displayName", "rssi", "", "pruneExpired", "stop", "app_debug"})
public final class NearbyDiscoveryEngine {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    private final long expiryMillis = 0L;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.friendradar.app.nearby.NearbyUser>> _nearbyUsers = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.friendradar.app.nearby.NearbyUser>> nearbyUsers = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.Job expiryJob = null;
    
    public NearbyDiscoveryEngine(@org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope scope, long expiryMillis) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.friendradar.app.nearby.NearbyUser>> getNearbyUsers() {
        return null;
    }
    
    public final void onDeviceSeen(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String displayName, int rssi) {
    }
    
    private final void pruneExpired() {
    }
    
    public final void stop() {
    }
}