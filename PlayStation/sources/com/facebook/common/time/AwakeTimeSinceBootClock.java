package com.facebook.common.time;

import L4.d;
import S4.c;

/* JADX INFO: loaded from: classes.dex */
@d
public class AwakeTimeSinceBootClock implements c {

    @d
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @d
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // S4.c, S4.b
    @d
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // S4.c, S4.b
    @d
    public long nowNanos() {
        return System.nanoTime();
    }
}
