package com.facebook.imagepipeline.memory;

import L4.k;
import java.util.LinkedList;

/* JADX INFO: compiled from: OOMSoftReferenceBucket.java */
/* JADX INFO: loaded from: classes2.dex */
class h<V> extends b<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinkedList<P4.f<V>> f23764f;

    public h(int i10, int i11, int i12) {
        super(i10, i11, i12, false);
        this.f23764f = new LinkedList<>();
    }

    @Override // com.facebook.imagepipeline.memory.b
    void a(V v10) {
        P4.f<V> fVarPoll = this.f23764f.poll();
        if (fVarPoll == null) {
            fVarPoll = new P4.f<>();
        }
        fVarPoll.c(v10);
        this.f23753c.add(fVarPoll);
    }

    @Override // com.facebook.imagepipeline.memory.b
    public V g() {
        P4.f<V> fVar = (P4.f) this.f23753c.poll();
        k.g(fVar);
        V vB = fVar.b();
        fVar.a();
        this.f23764f.add(fVar);
        return vB;
    }
}
