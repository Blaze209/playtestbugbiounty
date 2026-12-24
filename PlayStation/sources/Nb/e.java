package Nb;

import Ob.o;
import android.os.Bundle;

/* JADX INFO: compiled from: AaEvent.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f6324c = e.class.getCanonicalName() + "@LKE";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f6325d = e.class.getCanonicalName() + "@Oeu";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6327b;

    public e() {
        this.f6326a = System.currentTimeMillis();
        this.f6327b = false;
    }

    public long a() {
        return this.f6326a;
    }

    protected abstract void b(c cVar);

    void c(Bundle bundle) {
        bundle.putLong(f6324c, this.f6326a);
        bundle.putBoolean(f6325d, this.f6327b);
    }

    void d(c cVar) {
        if (this.f6327b) {
            o.o("AA(core)", "Already sent. %s", this);
        } else {
            b(cVar);
            this.f6327b = true;
        }
    }

    public e(Bundle bundle) {
        this.f6326a = bundle.getLong(f6324c);
        this.f6327b = bundle.getBoolean(f6325d);
    }
}
