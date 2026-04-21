package com.friendradar.app.ble;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/friendradar/app/ble/BlePayload;", "", "()V", "SEPARATOR", "", "decode", "Lkotlin/Pair;", "", "data", "", "encode", "userId", "displayName", "app_debug"})
public final class BlePayload {
    private static final char SEPARATOR = '|';
    @org.jetbrains.annotations.NotNull()
    public static final com.friendradar.app.ble.BlePayload INSTANCE = null;
    
    private BlePayload() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final byte[] encode(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String displayName) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.Pair<java.lang.String, java.lang.String> decode(@org.jetbrains.annotations.NotNull()
    byte[] data) {
        return null;
    }
}