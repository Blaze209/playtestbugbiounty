package com.google.firebase.installations;

import p213n8.C3023m;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: classes2.dex */
class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C3023m<String> f28645a;

    public f(C3023m<String> c3023m) {
        this.f28645a = c3023m;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(p244p9.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f28645a.e(dVar.d());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        return false;
    }
}
