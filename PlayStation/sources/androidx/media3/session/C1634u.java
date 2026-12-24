package androidx.media3.session;

import p037c1.InterfaceC1782i;

/* JADX INFO: renamed from: androidx.media3.session.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaBrowserImplBase.java */
/* JADX INFO: loaded from: classes.dex */
class C1634u extends G1 implements C1658x.d {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k6(String str, int i10, J2 j10, r.a aVar) {
        j6();
        aVar.Q(null, str, i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l6(String str, int i10, J2 j10, r.a aVar) {
        j6();
        aVar.R(null, str, i10, j10);
    }

    r j6() {
        return null;
    }

    @Override // androidx.media3.session.G1
    /* bridge */ /* synthetic */ C1658x m3() {
        j6();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m6(final String str, final int i10, final J2 j10) {
        if (g()) {
            j6();
            new InterfaceC1782i() { // from class: androidx.media3.session.t
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19799a.k6(str, i10, j10, (r.a) obj);
                }
            };
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n6(final String str, final int i10, final J2 j10) {
        if (g()) {
            j6();
            new InterfaceC1782i() { // from class: androidx.media3.session.s
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19787a.l6(str, i10, j10, (r.a) obj);
                }
            };
            throw null;
        }
    }
}
