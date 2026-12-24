package Md;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z0 extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6221c = new a(null);

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a {

        /* JADX INFO: renamed from: Md.z0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeSubstitution.kt */
        public static final class C0088a extends z0 {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map<y0, E0> f6222d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f6223e;

            /* JADX WARN: Multi-variable type inference failed */
            C0088a(Map<y0, ? extends E0> map, boolean z10) {
                this.f6222d = map;
                this.f6223e = z10;
            }

            @Override // Md.H0
            public boolean a() {
                return this.f6223e;
            }

            @Override // Md.H0
            public boolean f() {
                return this.f6222d.isEmpty();
            }

            @Override // Md.z0
            public E0 k(y0 key) {
                kotlin.jvm.internal.l.g(key, "key");
                return this.f6222d.get(key);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ z0 e(a aVar, Map map, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.d(map, z10);
        }

        public final H0 a(U kotlinType) {
            kotlin.jvm.internal.l.g(kotlinType, "kotlinType");
            return b(kotlinType.N0(), kotlinType.L0());
        }

        public final H0 b(y0 typeConstructor, List<? extends E0> arguments) {
            kotlin.jvm.internal.l.g(typeConstructor, "typeConstructor");
            kotlin.jvm.internal.l.g(arguments, "arguments");
            List<Vc.n0> parameters = typeConstructor.getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            Vc.n0 n0Var = (Vc.n0) C3181o.t0(parameters);
            if (n0Var == null || !n0Var.l0()) {
                return new O(parameters, arguments);
            }
            List<Vc.n0> parameters2 = typeConstructor.getParameters();
            kotlin.jvm.internal.l.f(parameters2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(parameters2, 10));
            Iterator<T> it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Vc.n0) it.next()).l());
            }
            return e(this, p277rc.I.s(C3181o.W0(arrayList, arguments)), false, 2, null);
        }

        public final z0 c(Map<y0, ? extends E0> map) {
            kotlin.jvm.internal.l.g(map, "map");
            return e(this, map, false, 2, null);
        }

        public final z0 d(Map<y0, ? extends E0> map, boolean z10) {
            kotlin.jvm.internal.l.g(map, "map");
            return new C0088a(map, z10);
        }

        private a() {
        }
    }

    public static final H0 i(y0 y0Var, List<? extends E0> list) {
        return f6221c.b(y0Var, list);
    }

    public static final z0 j(Map<y0, ? extends E0> map) {
        return f6221c.c(map);
    }

    @Override // Md.H0
    public E0 e(U key) {
        kotlin.jvm.internal.l.g(key, "key");
        return k(key.N0());
    }

    public abstract E0 k(y0 y0Var);
}
