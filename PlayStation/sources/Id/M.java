package Id;

import Vc.i0;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: ProtoBasedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class M implements InterfaceC0758j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p278rd.c f3965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p278rd.a f3966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1<p323ud.b, i0> f3967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<p323ud.b, p248pd.c> f3968d;

    /* JADX WARN: Multi-variable type inference failed */
    public M(p248pd.m proto, p278rd.c nameResolver, p278rd.a metadataVersion, Function1<? super p323ud.b, ? extends i0> classSource) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(classSource, "classSource");
        this.f3965a = nameResolver;
        this.f3966b = metadataVersion;
        this.f3967c = classSource;
        List<p248pd.c> listL = proto.L();
        kotlin.jvm.internal.l.f(listL, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(C3181o.w(listL, 10)), 16));
        for (Object obj : listL) {
            linkedHashMap.put(L.a(this.f3965a, ((p248pd.c) obj).G0()), obj);
        }
        this.f3968d = linkedHashMap;
    }

    @Override // Id.InterfaceC0758j
    public C0757i a(p323ud.b classId) {
        kotlin.jvm.internal.l.g(classId, "classId");
        p248pd.c cVar = this.f3968d.get(classId);
        if (cVar == null) {
            return null;
        }
        return new C0757i(this.f3965a, cVar, this.f3966b, this.f3967c.invoke(classId));
    }

    public final Collection<p323ud.b> b() {
        return this.f3968d.keySet();
    }
}
