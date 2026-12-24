package Wc;

import Ad.C0654a;
import Ad.C0655b;
import Ad.y;
import Md.AbstractC0880f0;
import Md.Q0;
import Md.U;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: annotationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p323ud.f f10348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p323ud.f f10349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p323ud.f f10350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p323ud.f f10351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p323ud.f f10352e;

    static {
        p323ud.f fVarJ = p323ud.f.j("message");
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        f10348a = fVarJ;
        p323ud.f fVarJ2 = p323ud.f.j("replaceWith");
        kotlin.jvm.internal.l.f(fVarJ2, "identifier(...)");
        f10349b = fVarJ2;
        p323ud.f fVarJ3 = p323ud.f.j("level");
        kotlin.jvm.internal.l.f(fVarJ3, "identifier(...)");
        f10350c = fVarJ3;
        p323ud.f fVarJ4 = p323ud.f.j("expression");
        kotlin.jvm.internal.l.f(fVarJ4, "identifier(...)");
        f10351d = fVarJ4;
        p323ud.f fVarJ5 = p323ud.f.j("imports");
        kotlin.jvm.internal.l.f(fVarJ5, "identifier(...)");
        f10352e = fVarJ5;
    }

    public static final c b(Sc.j jVar, String message, String replaceWith, String level, boolean z10) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(replaceWith, "replaceWith");
        kotlin.jvm.internal.l.g(level, "level");
        l lVar = new l(jVar, Sc.p.a.f8319B, I.l(t.a(f10351d, new y(replaceWith)), t.a(f10352e, new C0655b(C3181o.l(), new f(jVar)))), false, 8, null);
        p323ud.c cVar = Sc.p.a.f8406y;
        p262qc.n nVarA = t.a(f10348a, new y(message));
        p262qc.n nVarA2 = t.a(f10349b, new C0654a(lVar));
        p323ud.f fVar = f10350c;
        p323ud.b bVarC = p323ud.b.f47541d.c(Sc.p.a.f8317A);
        p323ud.f fVarJ = p323ud.f.j(level);
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        return new l(jVar, cVar, I.l(nVarA, nVarA2, t.a(fVar, new Ad.k(bVarC, fVarJ))), z10);
    }

    public static /* synthetic */ c c(Sc.j jVar, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return b(jVar, str, str2, str3, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U d(Sc.j jVar, Vc.I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0L = module.q().l(Q0.INVARIANT, jVar.W());
        kotlin.jvm.internal.l.f(abstractC0880f0L, "getArrayType(...)");
        return abstractC0880f0L;
    }
}
