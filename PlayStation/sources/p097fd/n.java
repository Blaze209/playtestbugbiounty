package p097fd;

import Ad.g;
import Ld.i;
import Mc.l;
import Sc.p;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.x;
import p128hd.k;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2970b;
import p188ld.e;
import p188ld.m;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p323ud.f;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f33661h = {D.h(new x(D.b(n.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f33662g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(InterfaceC2969a annotation, k c10) {
        super(c10, annotation, p.a.f8331H);
        kotlin.jvm.internal.l.g(annotation, "annotation");
        kotlin.jvm.internal.l.g(c10, "c");
        this.f33662g = c10.e().f(new m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i(n nVar) {
        g<?> gVarD;
        InterfaceC2970b interfaceC2970bC = nVar.c();
        if (interfaceC2970bC instanceof e) {
            gVarD = f.f33649a.d(((e) nVar.c()).e());
        } else {
            gVarD = interfaceC2970bC instanceof m ? f.f33649a.d(C3181o.e(nVar.c())) : null;
        }
        Map mapE = gVarD != null ? I.e(t.a(d.f33643a.d(), gVarD)) : null;
        return mapE == null ? I.h() : mapE;
    }

    @Override // p097fd.c, Wc.c
    public Map<f, g<Object>> a() {
        return (Map) Ld.m.a(this.f33662g, this, f33661h[0]);
    }
}
