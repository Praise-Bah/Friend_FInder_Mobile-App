package com.friendradar.app;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0012@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0016@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001c"}, d2 = {"Lcom/friendradar/app/FriendRadarApp;", "Landroid/app/Application;", "()V", "appScope", "Lkotlinx/coroutines/CoroutineScope;", "<set-?>", "Lcom/friendradar/app/ble/BleAdvertiser;", "bleAdvertiser", "getBleAdvertiser", "()Lcom/friendradar/app/ble/BleAdvertiser;", "Lcom/friendradar/app/ble/BleScanner;", "bleScanner", "getBleScanner", "()Lcom/friendradar/app/ble/BleScanner;", "Lcom/friendradar/app/data/local/AppDatabase;", "database", "getDatabase", "()Lcom/friendradar/app/data/local/AppDatabase;", "Lcom/friendradar/app/nearby/NearbyDiscoveryEngine;", "nearbyDiscoveryEngine", "getNearbyDiscoveryEngine", "()Lcom/friendradar/app/nearby/NearbyDiscoveryEngine;", "Lcom/friendradar/app/data/UserRepository;", "userRepository", "getUserRepository", "()Lcom/friendradar/app/data/UserRepository;", "onCreate", "", "app_debug"})
public final class FriendRadarApp extends android.app.Application {
    private com.friendradar.app.data.local.AppDatabase database;
    private com.friendradar.app.data.UserRepository userRepository;
    private com.friendradar.app.nearby.NearbyDiscoveryEngine nearbyDiscoveryEngine;
    private com.friendradar.app.ble.BleAdvertiser bleAdvertiser;
    private com.friendradar.app.ble.BleScanner bleScanner;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope appScope = null;
    
    public FriendRadarApp() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.friendradar.app.data.local.AppDatabase getDatabase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.friendradar.app.data.UserRepository getUserRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.friendradar.app.nearby.NearbyDiscoveryEngine getNearbyDiscoveryEngine() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.friendradar.app.ble.BleAdvertiser getBleAdvertiser() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.friendradar.app.ble.BleScanner getBleScanner() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
}