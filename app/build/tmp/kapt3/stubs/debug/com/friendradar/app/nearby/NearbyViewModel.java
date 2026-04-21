package com.friendradar.app.nearby;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0006\u0010\u0017\u001a\u00020\u0016J\u0016\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eJ\u0006\u0010\u001b\u001a\u00020\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/friendradar/app/nearby/NearbyViewModel;", "Landroidx/lifecycle/ViewModel;", "engine", "Lcom/friendradar/app/nearby/NearbyDiscoveryEngine;", "bleAdvertiser", "Lcom/friendradar/app/ble/BleAdvertiser;", "bleScanner", "Lcom/friendradar/app/ble/BleScanner;", "(Lcom/friendradar/app/nearby/NearbyDiscoveryEngine;Lcom/friendradar/app/ble/BleAdvertiser;Lcom/friendradar/app/ble/BleScanner;)V", "_isScanning", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "demoNames", "", "", "isScanning", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "nearbyUsers", "Lcom/friendradar/app/nearby/NearbyUser;", "getNearbyUsers", "onCleared", "", "simulateDemoUser", "startDiscovery", "userId", "displayName", "stopDiscovery", "app_debug"})
public final class NearbyViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.friendradar.app.nearby.NearbyDiscoveryEngine engine = null;
    @org.jetbrains.annotations.NotNull()
    private final com.friendradar.app.ble.BleAdvertiser bleAdvertiser = null;
    @org.jetbrains.annotations.NotNull()
    private final com.friendradar.app.ble.BleScanner bleScanner = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.friendradar.app.nearby.NearbyUser>> nearbyUsers = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isScanning = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isScanning = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> demoNames = null;
    
    public NearbyViewModel(@org.jetbrains.annotations.NotNull()
    com.friendradar.app.nearby.NearbyDiscoveryEngine engine, @org.jetbrains.annotations.NotNull()
    com.friendradar.app.ble.BleAdvertiser bleAdvertiser, @org.jetbrains.annotations.NotNull()
    com.friendradar.app.ble.BleScanner bleScanner) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.friendradar.app.nearby.NearbyUser>> getNearbyUsers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isScanning() {
        return null;
    }
    
    public final void startDiscovery(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String displayName) {
    }
    
    public final void stopDiscovery() {
    }
    
    public final void simulateDemoUser() {
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
}