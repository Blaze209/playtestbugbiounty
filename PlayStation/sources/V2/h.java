package V2;

import X2.InterfaceC1200i;
import Z2.SourceFetchResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p133i3.Options;
import p238p3.C3057c;
import p277rc.C3181o;

/* JADX INFO: compiled from: ComponentRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001*BÃ\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u00124\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u0002\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J?\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-RD\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010+R(\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010+R=\u00106\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u0010-R!\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u00105\u001a\u0004\b3\u0010-¨\u00068"}, d2 = {"LV2/h;", "", "", "La3/c;", "interceptors", "Lqc/n;", "Lc3/c;", "LMc/d;", "mappers", "Lb3/c;", "keyers", "Lkotlin/Function0;", "LZ2/j$a;", "lazyFetcherFactories", "LX2/i$a;", "lazyDecoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Li3/n;", "options", "k", "(Ljava/lang/Object;Li3/n;)Ljava/lang/Object;", "", "j", "(Ljava/lang/Object;Li3/n;)Ljava/lang/String;", "LV2/r;", "imageLoader", "", "startIndex", "LZ2/j;", "n", "(Ljava/lang/Object;Li3/n;LV2/r;I)Lqc/n;", "LZ2/o;", "result", "LX2/i;", "m", "(LZ2/o;Li3/n;LV2/r;I)Lqc/n;", "LV2/h$a;", "l", "()LV2/h$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "i", "c", "h", "d", "e", "f", "Lkotlin/Lazy;", "fetcherFactories", "decoderFactories", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<p006a3.c> interceptors;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<p262qc.n<p039c3.c<? extends Object, ? extends Object>, Mc.d<? extends Object>>> mappers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<p262qc.n<p023b3.c<? extends Object>, Mc.d<? extends Object>>> keyers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends Fc.a<? extends List<? extends p262qc.n<? extends Z2.j.a<? extends Object>, ? extends Mc.d<? extends Object>>>>> lazyFetcherFactories;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<? extends Fc.a<? extends List<? extends InterfaceC1200i.a>>> lazyDecoderFactories;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Lazy fetcherFactories;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Lazy decoderFactories;

    public /* synthetic */ h(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(h hVar) {
        List<? extends Fc.a<? extends List<? extends InterfaceC1200i.a>>> list = hVar.lazyDecoderFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3181o.C(arrayList, list.get(i10).invoke());
        }
        hVar.lazyDecoderFactories = C3181o.l();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(h hVar) {
        List<? extends Fc.a<? extends List<? extends p262qc.n<? extends Z2.j.a<? extends Object>, ? extends Mc.d<? extends Object>>>>> list = hVar.lazyFetcherFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3181o.C(arrayList, list.get(i10).invoke());
        }
        hVar.lazyFetcherFactories = C3181o.l();
        return arrayList;
    }

    public final List<InterfaceC1200i.a> e() {
        return (List) this.decoderFactories.getValue();
    }

    public final List<p262qc.n<Z2.j.a<? extends Object>, Mc.d<? extends Object>>> f() {
        return (List) this.fetcherFactories.getValue();
    }

    public final List<p006a3.c> g() {
        return this.interceptors;
    }

    public final List<p262qc.n<p023b3.c<? extends Object>, Mc.d<? extends Object>>> h() {
        return this.keyers;
    }

    public final List<p262qc.n<p039c3.c<? extends Object, ? extends Object>, Mc.d<? extends Object>>> i() {
        return this.mappers;
    }

    public final String j(Object data, Options options) {
        List<p262qc.n<p023b3.c<? extends Object>, Mc.d<? extends Object>>> list = this.keyers;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            p262qc.n<p023b3.c<? extends Object>, Mc.d<? extends Object>> nVar = list.get(i10);
            p023b3.c<? extends Object> cVarA = nVar.a();
            if (nVar.b().s(data)) {
                kotlin.jvm.internal.l.e(cVarA, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strA = cVarA.a(data, options);
                if (strA != null) {
                    return strA;
                }
            }
        }
        return null;
    }

    public final Object k(Object data, Options options) {
        List<p262qc.n<p039c3.c<? extends Object, ? extends Object>, Mc.d<? extends Object>>> list = this.mappers;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            p262qc.n<p039c3.c<? extends Object, ? extends Object>, Mc.d<? extends Object>> nVar = list.get(i10);
            p039c3.c<? extends Object, ? extends Object> cVarA = nVar.a();
            if (nVar.b().s(data)) {
                kotlin.jvm.internal.l.e(cVarA, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objA = cVarA.a(data, options);
                if (objA != null) {
                    data = objA;
                }
            }
        }
        return data;
    }

    public final a l() {
        return new a(this);
    }

    public final p262qc.n<InterfaceC1200i, Integer> m(SourceFetchResult result, Options options, r imageLoader, int startIndex) {
        int size = e().size();
        while (startIndex < size) {
            InterfaceC1200i interfaceC1200iA = e().get(startIndex).a(result, options, imageLoader);
            if (interfaceC1200iA != null) {
                return p262qc.t.a(interfaceC1200iA, Integer.valueOf(startIndex));
            }
            startIndex++;
        }
        return null;
    }

    public final p262qc.n<Z2.j, Integer> n(Object data, Options options, r imageLoader, int startIndex) {
        int size = f().size();
        while (startIndex < size) {
            p262qc.n<Z2.j.a<? extends Object>, Mc.d<? extends Object>> nVar = f().get(startIndex);
            Z2.j.a<? extends Object> aVarA = nVar.a();
            if (nVar.b().s(data)) {
                kotlin.jvm.internal.l.e(aVarA, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                Z2.j jVarA = aVarA.a(data, options, imageLoader);
                if (jVarA != null) {
                    return p262qc.t.a(jVarA, Integer.valueOf(startIndex));
                }
            }
            startIndex++;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(List<? extends p006a3.c> list, List<? extends p262qc.n<? extends p039c3.c<? extends Object, ? extends Object>, ? extends Mc.d<? extends Object>>> list2, List<? extends p262qc.n<? extends p023b3.c<? extends Object>, ? extends Mc.d<? extends Object>>> list3, List<? extends Fc.a<? extends List<? extends p262qc.n<? extends Z2.j.a<? extends Object>, ? extends Mc.d<? extends Object>>>>> list4, List<? extends Fc.a<? extends List<? extends InterfaceC1200i.a>>> list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.lazyFetcherFactories = list4;
        this.lazyDecoderFactories = list5;
        this.fetcherFactories = p262qc.h.a(new Fc.a() { // from class: V2.b
            @Override // Fc.a
            public final Object invoke() {
                return h.d(this.f9693q);
            }
        });
        this.decoderFactories = p262qc.h.a(new Fc.a() { // from class: V2.c
            @Override // Fc.a
            public final Object invoke() {
                return h.c(this.f9694q);
            }
        });
    }

    /* JADX INFO: compiled from: ComponentRegistry.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001d\u001a\u00020\u00002.\u0010\u0017\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a¢\u0006\u0004\b\"\u0010\u001eJ\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R@\u0010-\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R<\u00100\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010)RH\u00103\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)R,\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)¨\u00067"}, d2 = {"LV2/h$a;", "", "<init>", "()V", "LV2/h;", "registry", "(LV2/h;)V", "La3/c;", "interceptor", "i", "(La3/c;)LV2/h$a;", "T", "Lc3/c;", "mapper", "LMc/d;", "type", "k", "(Lc3/c;LMc/d;)LV2/h$a;", "Lb3/c;", "keyer", "j", "(Lb3/c;LMc/d;)LV2/h$a;", "LZ2/j$a;", "factory", "h", "(LZ2/j$a;LMc/d;)LV2/h$a;", "Lkotlin/Function0;", "", "Lqc/n;", "o", "(LFc/a;)LV2/h$a;", "LX2/i$a;", "g", "(LX2/i$a;)LV2/h$a;", "n", "p", "()LV2/h;", "", "a", "Ljava/util/List;", "getInterceptors$coil_core_release", "()Ljava/util/List;", "interceptors", "b", "getMappers$coil_core_release", "mappers", "c", "getKeyers$coil_core_release", "keyers", "d", "r", "lazyFetcherFactories", "e", "q", "lazyDecoderFactories", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<p006a3.c> interceptors;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<p262qc.n<p039c3.c<? extends Object, ?>, Mc.d<? extends Object>>> mappers;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<p262qc.n<p023b3.c<? extends Object>, Mc.d<? extends Object>>> keyers;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<Fc.a<List<p262qc.n<Z2.j.a<? extends Object>, Mc.d<? extends Object>>>>> lazyFetcherFactories;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final List<Fc.a<List<InterfaceC1200i.a>>> lazyDecoderFactories;

        public a() {
            this.interceptors = new ArrayList();
            this.mappers = new ArrayList();
            this.keyers = new ArrayList();
            this.lazyFetcherFactories = new ArrayList();
            this.lazyDecoderFactories = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e(p262qc.n nVar) {
            return C3181o.e(nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(InterfaceC1200i.a aVar) {
            return C3181o.e(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List l(InterfaceC1200i.a aVar) {
            return C3181o.e(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List m(Z2.j.a aVar, Mc.d dVar) {
            return C3181o.e(p262qc.t.a(aVar, dVar));
        }

        public final a g(final InterfaceC1200i.a factory) {
            this.lazyDecoderFactories.add(new Fc.a() { // from class: V2.d
                @Override // Fc.a
                public final Object invoke() {
                    return h.a.l(factory);
                }
            });
            return this;
        }

        public final <T> a h(final Z2.j.a<T> factory, final Mc.d<T> type) {
            this.lazyFetcherFactories.add(new Fc.a() { // from class: V2.g
                @Override // Fc.a
                public final Object invoke() {
                    return h.a.m(factory, type);
                }
            });
            return this;
        }

        public final a i(p006a3.c interceptor) {
            this.interceptors.add(interceptor);
            return this;
        }

        public final <T> a j(p023b3.c<T> keyer, Mc.d<T> type) {
            this.keyers.add(p262qc.t.a(keyer, type));
            return this;
        }

        public final <T> a k(p039c3.c<T, ?> mapper, Mc.d<T> type) {
            this.mappers.add(p262qc.t.a(mapper, type));
            return this;
        }

        public final a n(Fc.a<? extends List<? extends InterfaceC1200i.a>> factory) {
            this.lazyDecoderFactories.add(factory);
            return this;
        }

        public final a o(Fc.a<? extends List<? extends p262qc.n<? extends Z2.j.a<? extends Object>, ? extends Mc.d<? extends Object>>>> factory) {
            this.lazyFetcherFactories.add(factory);
            return this;
        }

        public final h p() {
            return new h(C3057c.c(this.interceptors), C3057c.c(this.mappers), C3057c.c(this.keyers), C3057c.c(this.lazyFetcherFactories), C3057c.c(this.lazyDecoderFactories), null);
        }

        public final List<Fc.a<List<InterfaceC1200i.a>>> q() {
            return this.lazyDecoderFactories;
        }

        public final List<Fc.a<List<p262qc.n<Z2.j.a<? extends Object>, Mc.d<? extends Object>>>>> r() {
            return this.lazyFetcherFactories;
        }

        public a(h hVar) {
            this.interceptors = C3181o.R0(hVar.g());
            this.mappers = C3181o.R0(hVar.i());
            this.keyers = C3181o.R0(hVar.h());
            List<p262qc.n<Z2.j.a<? extends Object>, Mc.d<? extends Object>>> listF = hVar.f();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                final p262qc.n nVar = (p262qc.n) it.next();
                arrayList.add(new Fc.a() { // from class: V2.e
                    @Override // Fc.a
                    public final Object invoke() {
                        return h.a.e(nVar);
                    }
                });
            }
            this.lazyFetcherFactories = arrayList;
            List<InterfaceC1200i.a> listE = hVar.e();
            ArrayList arrayList2 = new ArrayList();
            for (final InterfaceC1200i.a aVar : listE) {
                arrayList2.add(new Fc.a() { // from class: V2.f
                    @Override // Fc.a
                    public final Object invoke() {
                        return h.a.f(aVar);
                    }
                });
            }
            this.lazyDecoderFactories = arrayList2;
        }
    }

    public h() {
        this(C3181o.l(), C3181o.l(), C3181o.l(), C3181o.l(), C3181o.l());
    }
}
