package I3;

import p358x3.C3296k;

/* JADX INFO: renamed from: I3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DropShadowEffectParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0741k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final J3.c.a f3670f = J3.c.a.a("ef");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final J3.c.a f3671g = J3.c.a.a("nm", "v");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private E3.a f3672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E3.b f3673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E3.b f3674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private E3.b f3675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private E3.b f3676e;

    private void a(J3.c cVar, C3296k c3296k) {
        cVar.p();
        String strE0 = "";
        while (cVar.D()) {
            int iV0 = cVar.v0(f3671g);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                strE0.hashCode();
                switch (strE0) {
                    case "Distance":
                        this.f3675d = C0734d.e(cVar, c3296k);
                        break;
                    case "Opacity":
                        this.f3673b = C0734d.f(cVar, c3296k, false);
                        break;
                    case "Direction":
                        this.f3674c = C0734d.f(cVar, c3296k, false);
                        break;
                    case "Shadow Color":
                        this.f3672a = C0734d.c(cVar, c3296k);
                        break;
                    case "Softness":
                        this.f3676e = C0734d.e(cVar, c3296k);
                        break;
                    default:
                        cVar.L0();
                        break;
                }
            } else {
                cVar.B0();
                cVar.L0();
            }
        }
        cVar.A();
    }

    C0740j b(J3.c cVar, C3296k c3296k) {
        E3.b bVar;
        E3.b bVar2;
        E3.b bVar3;
        E3.b bVar4;
        while (cVar.D()) {
            if (cVar.v0(f3670f) != 0) {
                cVar.B0();
                cVar.L0();
            } else {
                cVar.c();
                while (cVar.D()) {
                    a(cVar, c3296k);
                }
                cVar.t();
            }
        }
        E3.a aVar = this.f3672a;
        if (aVar == null || (bVar = this.f3673b) == null || (bVar2 = this.f3674c) == null || (bVar3 = this.f3675d) == null || (bVar4 = this.f3676e) == null) {
            return null;
        }
        return new C0740j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
