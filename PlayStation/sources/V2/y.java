package V2;

import X2.InterfaceC1200i;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import p017ae.C1300c0;
import p017ae.K;
import p017ae.M;
import p017ae.N;
import p017ae.R0;
import p238p3.InterfaceC3060f;
import p277rc.C3181o;

/* JADX INFO: compiled from: RealImageLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lp3/s;", "logger", "Lae/M;", "c", "(Lp3/s;)Lae/M;", "LV2/h$a;", "LV2/v$a;", "options", "f", "(LV2/h$a;LV2/v$a;)LV2/h$a;", "e", "(LV2/h$a;)LV2/h$a;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p322uc.a.d(Integer.valueOf(((p238p3.h) t11).priority()), Integer.valueOf(((p238p3.h) t10).priority()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p322uc.a.d(Integer.valueOf(((InterfaceC3060f) t11).priority()), Integer.valueOf(((InterfaceC3060f) t10).priority()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final M c(p238p3.s sVar) {
        return N.a(R0.b(null, 1, null).j0(C1300c0.c().getImmediate()).j0(new a(K.INSTANCE, sVar)));
    }

    public static final h.a e(h.a aVar) {
        return aVar.k(new p039c3.f(), kotlin.jvm.internal.D.b(String.class)).k(new p039c3.d(), kotlin.jvm.internal.D.b(ze.C.class)).j(new p023b3.b(), kotlin.jvm.internal.D.b(C.class)).j(new p023b3.d(), kotlin.jvm.internal.D.b(C.class)).h(new Z2.k.a(), kotlin.jvm.internal.D.b(C.class)).h(new Z2.c.a(), kotlin.jvm.internal.D.b(byte[].class));
    }

    public static final h.a f(h.a aVar, v.Options options) {
        if (s.a(options)) {
            aVar.o(new Fc.a() { // from class: V2.w
                @Override // Fc.a
                public final Object invoke() {
                    return y.g();
                }
            });
            aVar.n(new Fc.a() { // from class: V2.x
                @Override // Fc.a
                public final Object invoke() {
                    return y.h();
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g() {
        Mc.d dVarB;
        List listJ0 = C3181o.J0(p238p3.z.f42419a.f(), new b());
        ArrayList arrayList = new ArrayList();
        int size = listJ0.size();
        for (int i10 = 0; i10 < size; i10++) {
            p238p3.h hVar = (p238p3.h) listJ0.get(i10);
            kotlin.jvm.internal.l.e(hVar, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            Z2.j.a aVarA = hVar.a();
            p262qc.n nVarA = null;
            if (aVarA != null && (dVarB = hVar.b()) != null) {
                nVarA = p262qc.t.a(aVarA, dVarB);
            }
            if (nVarA != null) {
                arrayList.add(nVarA);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h() {
        List listJ0 = C3181o.J0(p238p3.z.f42419a.e(), new c());
        ArrayList arrayList = new ArrayList();
        int size = listJ0.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC1200i.a aVarA = ((InterfaceC3060f) listJ0.get(i10)).a();
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"V2/y$a", "Lwc/a;", "Lae/K;", "Lwc/g;", "context", "", "exception", "Lqc/E;", "b0", "(Lwc/g;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends p352wc.a implements K {
        public a(K.Companion companion, p238p3.s sVar) {
            super(companion);
        }

        @Override // p017ae.K
        public void b0(p352wc.g context, Throwable exception) {
        }
    }
}
