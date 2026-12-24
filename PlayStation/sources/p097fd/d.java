package p097fd;

import Sc.p;
import java.util.Map;
import kotlin.jvm.internal.l;
import p128hd.k;
import p143id.C2826j;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2972d;
import p262qc.t;
import p277rc.I;
import p323ud.b;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f33643a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f33644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f33645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f f33646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<c, c> f33647e;

    static {
        f fVarJ = f.j("message");
        l.f(fVarJ, "identifier(...)");
        f33644b = fVarJ;
        f fVarJ2 = f.j("allowedTargets");
        l.f(fVarJ2, "identifier(...)");
        f33645c = fVarJ2;
        f fVarJ3 = f.j("value");
        l.f(fVarJ3, "identifier(...)");
        f33646d = fVarJ3;
        f33647e = I.l(t.a(p.a.f8331H, p081ed.I.f32130d), t.a(p.a.f8339L, p081ed.I.f32132f), t.a(p.a.f8347P, p081ed.I.f32135i));
    }

    private d() {
    }

    public static /* synthetic */ Wc.c f(d dVar, InterfaceC2969a interfaceC2969a, k kVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return dVar.e(interfaceC2969a, kVar, z10);
    }

    public final Wc.c a(c kotlinName, InterfaceC2972d annotationOwner, k c10) {
        InterfaceC2969a interfaceC2969aE;
        l.g(kotlinName, "kotlinName");
        l.g(annotationOwner, "annotationOwner");
        l.g(c10, "c");
        if (l.c(kotlinName, p.a.f8406y)) {
            c DEPRECATED_ANNOTATION = p081ed.I.f32134h;
            l.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC2969a interfaceC2969aE2 = annotationOwner.e(DEPRECATED_ANNOTATION);
            if (interfaceC2969aE2 != null || annotationOwner.l()) {
                return new h(interfaceC2969aE2, c10);
            }
        }
        c cVar = f33647e.get(kotlinName);
        if (cVar == null || (interfaceC2969aE = annotationOwner.e(cVar)) == null) {
            return null;
        }
        return f(f33643a, interfaceC2969aE, c10, false, 4, null);
    }

    public final f b() {
        return f33644b;
    }

    public final f c() {
        return f33646d;
    }

    public final f d() {
        return f33645c;
    }

    public final Wc.c e(InterfaceC2969a annotation, k c10, boolean z10) {
        l.g(annotation, "annotation");
        l.g(c10, "c");
        b bVarF = annotation.f();
        b.a aVar = b.f47541d;
        c TARGET_ANNOTATION = p081ed.I.f32130d;
        l.f(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (l.c(bVarF, aVar.c(TARGET_ANNOTATION))) {
            return new n(annotation, c10);
        }
        c RETENTION_ANNOTATION = p081ed.I.f32132f;
        l.f(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (l.c(bVarF, aVar.c(RETENTION_ANNOTATION))) {
            return new l(annotation, c10);
        }
        c DOCUMENTED_ANNOTATION = p081ed.I.f32135i;
        l.f(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (l.c(bVarF, aVar.c(DOCUMENTED_ANNOTATION))) {
            return new c(c10, annotation, p.a.f8347P);
        }
        c DEPRECATED_ANNOTATION = p081ed.I.f32134h;
        l.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (l.c(bVarF, aVar.c(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C2826j(c10, annotation, z10);
    }
}
