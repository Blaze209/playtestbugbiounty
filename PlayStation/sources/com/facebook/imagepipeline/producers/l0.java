package com.facebook.imagepipeline.producers;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ResizeAndRotateProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class l0 implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f24005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O4.i f24006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<O5.j> f24007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f24008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final W5.d f24009e;

    /* JADX INFO: compiled from: ResizeAndRotateProducer.java */
    private class a extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f24010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final W5.d f24011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final f0 f24012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f24013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final H f24014g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResizeAndRotateProducer.java */
        class C0304a implements H.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l0 f24016a;

            C0304a(l0 l0Var) {
                this.f24016a = l0Var;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: X */
            @Override // com.facebook.imagepipeline.producers.H.d
            public void a(O5.j jVar, int i10) throws X {
                if (jVar == null) {
                    a.this.p().d(null, i10);
                } else {
                    a aVar = a.this;
                    aVar.w(jVar, i10, (W5.c) L4.k.g(aVar.f24011d.createImageTranscoder(jVar.T(), a.this.f24010c)));
                }
            }
        }

        /* JADX INFO: compiled from: ResizeAndRotateProducer.java */
        class b extends C1874f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l0 f24018a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC1882n f24019b;

            b(l0 l0Var, InterfaceC1882n interfaceC1882n) {
                this.f24018a = l0Var;
                this.f24019b = interfaceC1882n;
            }

            @Override // com.facebook.imagepipeline.producers.g0
            public void a() {
                a.this.f24014g.c();
                a.this.f24013f = true;
                this.f24019b.b();
            }

            @Override // com.facebook.imagepipeline.producers.C1874f, com.facebook.imagepipeline.producers.g0
            public void b() {
                if (a.this.f24012e.m0()) {
                    a.this.f24014g.h();
                }
            }
        }

        a(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var, boolean z10, W5.d dVar) {
            super(interfaceC1882n);
            this.f24013f = false;
            this.f24012e = f0Var;
            Boolean boolS = f0Var.p().s();
            this.f24010c = boolS != null ? boolS.booleanValue() : z10;
            this.f24011d = dVar;
            this.f24014g = new H(l0.this.f24005a, new C0304a(l0.this), 100);
            f0Var.t(new b(l0.this, interfaceC1882n));
        }

        private O5.j A(O5.j jVar) {
            J5.g gVarT = this.f24012e.p().t();
            return (gVarT.j() || !gVarT.i()) ? jVar : y(jVar, gVarT.h());
        }

        private O5.j B(O5.j jVar) {
            return (this.f24012e.p().t().getDeferUntilRendered() || jVar.Z() == 0 || jVar.Z() == -1) ? jVar : y(jVar, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: X */
        public void w(O5.j jVar, int i10, W5.c cVar) throws X {
            this.f24012e.j0().e(this.f24012e, "ResizeAndRotateProducer");
            U5.b bVarP = this.f24012e.p();
            O4.k kVarA = l0.this.f24006b.a();
            try {
                try {
                    W5.b bVarD = cVar.d(jVar, kVarA, bVarP.t(), bVarP.r(), null, 85, jVar.I());
                    if (bVarD.getTranscodeStatus() == 2) {
                        throw new RuntimeException("Error while transcoding the image");
                    }
                    Map<String, String> mapZ = z(jVar, bVarP.r(), bVarD, cVar.getIdentifier());
                    P4.a aVarT0 = P4.a.T0(kVarA.b());
                    try {
                        O5.j jVar2 = new O5.j((P4.a<O4.h>) aVarT0);
                        jVar2.K1(B5.b.JPEG);
                        try {
                            jVar2.b1();
                            this.f24012e.j0().j(this.f24012e, "ResizeAndRotateProducer", mapZ);
                            if (bVarD.getTranscodeStatus() != 1) {
                                i10 |= 16;
                            }
                            p().d(jVar2, i10);
                            O5.j.p(jVar2);
                            P4.a.i0(aVarT0);
                            kVarA.close();
                        } catch (Throwable th) {
                            O5.j.p(jVar2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        P4.a.i0(aVarT0);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    kVarA.close();
                    throw th3;
                }
            } catch (Exception e10) {
                this.f24012e.j0().k(this.f24012e, "ResizeAndRotateProducer", e10, null);
                if (AbstractC1871c.e(i10)) {
                    p().a(e10);
                }
                kVarA.close();
            }
        }

        private void x(O5.j jVar, int i10, B5.c cVar) {
            p().d((cVar == B5.b.JPEG || cVar == B5.b.HEIF) ? B(jVar) : A(jVar), i10);
        }

        private O5.j y(O5.j jVar, int i10) {
            O5.j jVarC = O5.j.c(jVar);
            if (jVarC != null) {
                jVarC.L1(i10);
            }
            return jVarC;
        }

        private Map<String, String> z(O5.j jVar, J5.f fVar, W5.b bVar, String str) {
            String str2;
            if (!this.f24012e.j0().g(this.f24012e, "ResizeAndRotateProducer")) {
                return null;
            }
            String str3 = jVar.getWidth() + "x" + jVar.getHeight();
            if (fVar != null) {
                str2 = fVar.com.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String + "x" + fVar.com.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String;
            } else {
                str2 = "Unspecified";
            }
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(jVar.T()));
            map.put("Original size", str3);
            map.put("Requested size", str2);
            map.put("queueTime", String.valueOf(this.f24014g.f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(bVar));
            return L4.g.a(map);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            if (this.f24013f) {
                return;
            }
            boolean zE = AbstractC1871c.e(i10);
            if (jVar == null) {
                if (zE) {
                    p().d(null, 1);
                    return;
                }
                return;
            }
            B5.c cVarT = jVar.T();
            T4.e eVarH = l0.h(this.f24012e.p(), jVar, (W5.c) L4.k.g(this.f24011d.createImageTranscoder(cVarT, this.f24010c)));
            if (zE || eVarH != T4.e.UNSET) {
                if (eVarH != T4.e.YES) {
                    x(jVar, i10, cVarT);
                } else if (this.f24014g.k(jVar, i10)) {
                    if (zE || this.f24012e.m0()) {
                        this.f24014g.h();
                    }
                }
            }
        }
    }

    public l0(Executor executor, O4.i iVar, e0<O5.j> e0Var, boolean z10, W5.d dVar) {
        this.f24005a = (Executor) L4.k.g(executor);
        this.f24006b = (O4.i) L4.k.g(iVar);
        this.f24007c = (e0) L4.k.g(e0Var);
        this.f24009e = (W5.d) L4.k.g(dVar);
        this.f24008d = z10;
    }

    private static boolean f(J5.g gVar, O5.j jVar) {
        return !gVar.getDeferUntilRendered() && (W5.e.e(gVar, jVar) != 0 || g(gVar, jVar));
    }

    private static boolean g(J5.g gVar, O5.j jVar) {
        if (gVar.i() && !gVar.getDeferUntilRendered()) {
            return W5.e.INVERTED_EXIF_ORIENTATIONS.contains(Integer.valueOf(jVar.I1()));
        }
        jVar.w1(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static T4.e h(U5.b bVar, O5.j jVar, W5.c cVar) {
        if (jVar == null || jVar.T() == B5.c.f970d) {
            return T4.e.UNSET;
        }
        if (cVar.b(jVar.T())) {
            return T4.e.e(f(bVar.t(), jVar) || cVar.c(jVar, bVar.t(), bVar.r()));
        }
        return T4.e.NO;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        this.f24007c.b(new a(interfaceC1882n, f0Var, this.f24008d, this.f24009e), f0Var);
    }
}
