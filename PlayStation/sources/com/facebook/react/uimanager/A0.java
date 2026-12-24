package com.facebook.react.uimanager;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: ShadowNodeRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<InterfaceC1975r0> f25095a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseBooleanArray f25096b = new SparseBooleanArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p058d6.f f25097c = new p058d6.f();

    public void a(InterfaceC1975r0 interfaceC1975r0) {
        this.f25097c.a();
        this.f25095a.put(interfaceC1975r0.getReactTag(), interfaceC1975r0);
    }

    public void b(InterfaceC1975r0 interfaceC1975r0) {
        this.f25097c.a();
        int reactTag = interfaceC1975r0.getReactTag();
        this.f25095a.put(reactTag, interfaceC1975r0);
        this.f25096b.put(reactTag, true);
    }

    public InterfaceC1975r0 c(int i10) {
        this.f25097c.a();
        return this.f25095a.get(i10);
    }

    public int d() {
        this.f25097c.a();
        return this.f25096b.size();
    }

    public int e(int i10) {
        this.f25097c.a();
        return this.f25096b.keyAt(i10);
    }

    public boolean f(int i10) {
        this.f25097c.a();
        return this.f25096b.get(i10);
    }

    public void g(int i10) {
        this.f25097c.a();
        if (!this.f25096b.get(i10)) {
            this.f25095a.remove(i10);
            return;
        }
        throw new O("Trying to remove root node " + i10 + " without using removeRootNode!");
    }

    public void h(int i10) {
        this.f25097c.a();
        if (i10 == -1) {
            return;
        }
        if (this.f25096b.get(i10)) {
            this.f25095a.remove(i10);
            this.f25096b.delete(i10);
        } else {
            throw new O("View with tag " + i10 + " is not registered as a root view");
        }
    }
}
