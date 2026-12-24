package Cd;

import Vc.InterfaceC1163b;

/* JADX INFO: loaded from: classes3.dex */
class c implements Wd.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1435a;

    public c(boolean z10) {
        this.f1435a = z10;
    }

    @Override // Wd.b.c
    public Iterable a(Object obj) {
        return e.j(this.f1435a, (InterfaceC1163b) obj);
    }
}
