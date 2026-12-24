package Md;

import Vc.InterfaceC1169h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeAliasExpansion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0902q0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6183e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0902q0 f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Vc.m0 f6185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<E0> f6186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Vc.n0, E0> f6187d;

    /* JADX INFO: renamed from: Md.q0$a */
    /* JADX INFO: compiled from: TypeAliasExpansion.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0902q0 a(C0902q0 c0902q0, Vc.m0 typeAliasDescriptor, List<? extends E0> arguments) {
            kotlin.jvm.internal.l.g(typeAliasDescriptor, "typeAliasDescriptor");
            kotlin.jvm.internal.l.g(arguments, "arguments");
            List<Vc.n0> parameters = typeAliasDescriptor.l().getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                arrayList.add(((Vc.n0) it.next()).a());
            }
            return new C0902q0(c0902q0, typeAliasDescriptor, arguments, p277rc.I.s(C3181o.W0(arrayList, arguments)), null);
        }

        private a() {
        }
    }

    public /* synthetic */ C0902q0(C0902q0 c0902q0, Vc.m0 m0Var, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0902q0, m0Var, list, map);
    }

    public final List<E0> a() {
        return this.f6186c;
    }

    public final Vc.m0 b() {
        return this.f6185b;
    }

    public final E0 c(y0 constructor) {
        kotlin.jvm.internal.l.g(constructor, "constructor");
        InterfaceC1169h interfaceC1169hT = constructor.t();
        if (interfaceC1169hT instanceof Vc.n0) {
            return this.f6187d.get(interfaceC1169hT);
        }
        return null;
    }

    public final boolean d(Vc.m0 descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        if (!kotlin.jvm.internal.l.c(this.f6185b, descriptor)) {
            C0902q0 c0902q0 = this.f6184a;
            if (!(c0902q0 != null ? c0902q0.d(descriptor) : false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C0902q0(C0902q0 c0902q0, Vc.m0 m0Var, List<? extends E0> list, Map<Vc.n0, ? extends E0> map) {
        this.f6184a = c0902q0;
        this.f6185b = m0Var;
        this.f6186c = list;
        this.f6187d = map;
    }
}
