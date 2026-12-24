package com.google.firebase.installations;

import p213n8.C3023m;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: classes2.dex */
class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f28643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3023m<g> f28644b;

    public e(i iVar, C3023m<g> c3023m) {
        this.f28643a = iVar;
        this.f28644b = c3023m;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(p244p9.d dVar) {
        if (!dVar.k() || this.f28643a.f(dVar)) {
            return false;
        }
        this.f28644b.c(g.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        this.f28644b.d(exc);
        return true;
    }
}
