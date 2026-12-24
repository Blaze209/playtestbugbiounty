package p231ob;

import android.os.Bundle;

/* JADX INFO: compiled from: LibraryGlobal.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f41755b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p291sb.a f41756a = null;

    public static synchronized a a() {
        try {
            if (f41755b == null) {
                f41755b = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f41755b;
    }

    public synchronized void b(Bundle bundle) {
        p291sb.a aVar = this.f41756a;
        if (aVar != null) {
            aVar.send(0, bundle);
            this.f41756a = null;
        }
    }

    public synchronized void c(p291sb.a aVar) {
        if (aVar != null) {
            b(new Bundle());
            this.f41756a = aVar;
        }
    }

    public synchronized void d(Bundle bundle) {
        p291sb.a aVar = this.f41756a;
        if (aVar != null) {
            aVar.send(-1, bundle);
            this.f41756a = null;
        }
    }

    public synchronized boolean e() {
        return this.f41756a != null;
    }

    public synchronized void f() {
        if (this.f41756a != null) {
            this.f41756a = null;
        }
    }
}
