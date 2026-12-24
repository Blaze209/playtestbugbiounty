package Nd;

import Md.AbstractC0880f0;
import Md.C0888j0;
import Md.C0898o0;
import Md.C0911z;
import Md.N;
import Md.P0;
import Md.T;
import Md.U;
import Md.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f6335a = new B();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: IntersectionType.kt */
    private static final class a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f6336q = new c("START", 0);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f6337u = new C0092a("ACCEPT_NULL", 1);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f6338v = new d("UNKNOWN", 2);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f6339w = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ a[] f6340x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f6341y;

        /* JADX INFO: renamed from: Nd.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class C0092a extends a {
            C0092a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // Nd.B.a
            public a d(P0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                return e(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class b extends a {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // Nd.B.a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public b d(P0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class c extends a {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // Nd.B.a
            public a d(P0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                return e(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class d extends a {
            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // Nd.B.a
            public a d(P0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                a aVarE = e(nextType);
                return aVarE == a.f6337u ? this : aVarE;
            }
        }

        static {
            a[] aVarArrB = b();
            f6340x = aVarArrB;
            f6341y = p382yc.a.a(aVarArrB);
        }

        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ a[] b() {
            return new a[]{f6336q, f6337u, f6338v, f6339w};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f6340x.clone();
        }

        public abstract a d(P0 p10);

        protected final a e(P0 p10) {
            kotlin.jvm.internal.l.g(p10, "<this>");
            if (p10.O0()) {
                return f6337u;
            }
            if ((p10 instanceof C0911z) && (((C0911z) p10).Z0() instanceof C0898o0)) {
                return f6339w;
            }
            if (p10 instanceof C0898o0) {
                return f6338v;
            }
            return s.f6372a.a(p10) ? f6339w : f6338v;
        }

        private a(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX INFO: compiled from: IntersectionType.kt */
    /* synthetic */ class b extends C2925i implements Fc.o<U, U, Boolean> {
        b(Object obj) {
            super(2, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "isStrictSupertype";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(B.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(U p10, U p11) {
            kotlin.jvm.internal.l.g(p10, "p0");
            kotlin.jvm.internal.l.g(p11, "p1");
            return Boolean.valueOf(((B) this.receiver).g(p10, p11));
        }
    }

    /* JADX INFO: compiled from: IntersectionType.kt */
    /* synthetic */ class c extends C2925i implements Fc.o<U, U, Boolean> {
        c(Object obj) {
            super(2, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "equalTypes";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(q.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(U p10, U p11) {
            kotlin.jvm.internal.l.g(p10, "p0");
            kotlin.jvm.internal.l.g(p11, "p1");
            return Boolean.valueOf(((q) this.receiver).d(p10, p11));
        }
    }

    private B() {
    }

    private final Collection<AbstractC0880f0> c(Collection<? extends AbstractC0880f0> collection, Fc.o<? super AbstractC0880f0, ? super AbstractC0880f0, Boolean> oVar) {
        ArrayList<AbstractC0880f0> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC0880f0 abstractC0880f0 = (AbstractC0880f0) it.next();
            if (!arrayList.isEmpty()) {
                for (AbstractC0880f0 abstractC0880f1 : arrayList) {
                    if (abstractC0880f1 != abstractC0880f0) {
                        kotlin.jvm.internal.l.d(abstractC0880f1);
                        kotlin.jvm.internal.l.d(abstractC0880f0);
                        if (oVar.invoke(abstractC0880f1, abstractC0880f0).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final AbstractC0880f0 e(Set<? extends AbstractC0880f0> set) {
        if (set.size() == 1) {
            return (AbstractC0880f0) C3181o.C0(set);
        }
        new A(set);
        Collection<AbstractC0880f0> collectionC = c(set, new b(this));
        collectionC.isEmpty();
        AbstractC0880f0 abstractC0880f0B = Ad.q.f564f.b(collectionC);
        if (abstractC0880f0B != null) {
            return abstractC0880f0B;
        }
        Collection<AbstractC0880f0> collectionC2 = c(collectionC, new c(p.f6366b.a()));
        collectionC2.isEmpty();
        return collectionC2.size() < 2 ? (AbstractC0880f0) C3181o.C0(collectionC2) : new T(set).g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(Set set) {
        return "This collections cannot be empty! input types: " + C3181o.p0(set, null, null, null, 0, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(U u10, U u11) {
        q qVarA = p.f6366b.a();
        return qVarA.b(u10, u11) && !qVarA.b(u11, u10);
    }

    public final AbstractC0880f0 d(List<? extends AbstractC0880f0> types) {
        kotlin.jvm.internal.l.g(types, "types");
        types.size();
        ArrayList<AbstractC0880f0> arrayList = new ArrayList();
        for (AbstractC0880f0 abstractC0880f0 : types) {
            if (abstractC0880f0.N0() instanceof T) {
                Collection<U> collectionR = abstractC0880f0.N0().r();
                kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(C3181o.w(collectionR, 10));
                for (U u10 : collectionR) {
                    kotlin.jvm.internal.l.d(u10);
                    AbstractC0880f0 abstractC0880f0D = N.d(u10);
                    if (abstractC0880f0.O0()) {
                        abstractC0880f0D = abstractC0880f0D.R0(true);
                    }
                    arrayList2.add(abstractC0880f0D);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(abstractC0880f0);
            }
        }
        a aVarD = a.f6336q;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            aVarD = aVarD.d((P0) it.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AbstractC0880f0 abstractC0880f0I : arrayList) {
            if (aVarD == a.f6339w) {
                if (abstractC0880f0I instanceof i) {
                    abstractC0880f0I = C0888j0.k((i) abstractC0880f0I);
                }
                abstractC0880f0I = C0888j0.i(abstractC0880f0I, false, 1, null);
            }
            linkedHashSet.add(abstractC0880f0I);
        }
        ArrayList arrayList3 = new ArrayList(C3181o.w(types, 10));
        Iterator<T> it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((AbstractC0880f0) it2.next()).M0());
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it3.next();
        while (it3.hasNext()) {
            next = ((u0) next).r((u0) it3.next());
        }
        return e(linkedHashSet).T0((u0) next);
    }
}
