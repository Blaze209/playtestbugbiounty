package p097fd;

import Ad.g;
import Ld.i;
import Ld.m;
import Sc.p;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.x;
import p128hd.k;
import p188ld.InterfaceC2969a;
import p262qc.t;
import p277rc.I;
import p323ud.f;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f33658h = {D.h(new x(D.b(l.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f33659g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(InterfaceC2969a annotation, k c10) {
        super(c10, annotation, p.a.f8339L);
        kotlin.jvm.internal.l.g(annotation, "annotation");
        kotlin.jvm.internal.l.g(c10, "c");
        this.f33659g = c10.e().f(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i(l lVar) {
        g<?> gVarB = f.f33649a.b(lVar.c());
        Map mapE = gVarB != null ? I.e(t.a(d.f33643a.c(), gVarB)) : null;
        return mapE == null ? I.h() : mapE;
    }

    @Override // p097fd.c, Wc.c
    public Map<f, g<?>> a() {
        return (Map) m.a(this.f33659g, this, f33658h[0]);
    }
}
