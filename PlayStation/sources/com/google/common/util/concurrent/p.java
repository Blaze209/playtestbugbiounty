package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: compiled from: LazyLogger.java */
/* JADX INFO: loaded from: classes2.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28544a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f28546c;

    p(Class<?> cls) {
        this.f28545b = cls.getName();
    }

    Logger a() {
        Logger logger = this.f28546c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f28544a) {
            try {
                Logger logger2 = this.f28546c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f28545b);
                this.f28546c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
