package com.google.common.util.concurrent;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class w {
    static void a(Throwable th) {
        S8.n.j(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
