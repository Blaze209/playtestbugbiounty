package p194m4;

import android.util.Log;
import com.bumptech.glide.request.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p284s4.k;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<d> f40218a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f40219b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40220c;

    public boolean a(d dVar) {
        boolean z10 = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.f40218a.remove(dVar);
        if (!this.f40219b.remove(dVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            dVar.clear();
        }
        return z10;
    }

    public void b() {
        Iterator it = k.j(this.f40218a).iterator();
        while (it.hasNext()) {
            a((d) it.next());
        }
        this.f40219b.clear();
    }

    public boolean c() {
        return this.f40220c;
    }

    public void d() {
        this.f40220c = true;
        for (d dVar : k.j(this.f40218a)) {
            if (dVar.isRunning() || dVar.k()) {
                dVar.clear();
                this.f40219b.add(dVar);
            }
        }
    }

    public void e() {
        this.f40220c = true;
        for (d dVar : k.j(this.f40218a)) {
            if (dVar.isRunning()) {
                dVar.a();
                this.f40219b.add(dVar);
            }
        }
    }

    public void f() {
        for (d dVar : k.j(this.f40218a)) {
            if (!dVar.k() && !dVar.g()) {
                dVar.clear();
                if (this.f40220c) {
                    this.f40219b.add(dVar);
                } else {
                    dVar.i();
                }
            }
        }
    }

    public void g() {
        this.f40220c = false;
        for (d dVar : k.j(this.f40218a)) {
            if (!dVar.k() && !dVar.isRunning()) {
                dVar.i();
            }
        }
        this.f40219b.clear();
    }

    public void h(d dVar) {
        this.f40218a.add(dVar);
        if (!this.f40220c) {
            dVar.i();
            return;
        }
        dVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f40219b.add(dVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f40218a.size() + ", isPaused=" + this.f40220c + "}";
    }
}
