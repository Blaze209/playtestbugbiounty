package p025b5;

import S4.b;
import p345w5.j;

/* JADX INFO: compiled from: ImagePerfRequestListener.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f21901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f21902b;

    public a(b bVar, j jVar) {
        this.f21901a = bVar;
        this.f21902b = jVar;
    }

    @Override // Q5.e
    public void a(U5.b bVar, String str, boolean z10) {
        this.f21902b.J(this.f21901a.now());
        this.f21902b.I(bVar);
        this.f21902b.P(str);
        this.f21902b.O(z10);
    }

    @Override // Q5.e
    public void b(U5.b bVar, String str, Throwable th, boolean z10) {
        this.f21902b.J(this.f21901a.now());
        this.f21902b.I(bVar);
        this.f21902b.P(str);
        this.f21902b.O(z10);
    }

    @Override // Q5.e
    public void i(U5.b bVar, Object obj, String str, boolean z10) {
        this.f21902b.K(this.f21901a.now());
        this.f21902b.I(bVar);
        this.f21902b.y(obj);
        this.f21902b.P(str);
        this.f21902b.O(z10);
    }

    @Override // Q5.e
    public void k(String str) {
        this.f21902b.J(this.f21901a.now());
        this.f21902b.P(str);
    }
}
