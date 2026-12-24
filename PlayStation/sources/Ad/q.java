package Ad;

import Md.AbstractC0880f0;
import Md.G0;
import Md.I0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.u0;
import Md.y0;
import Vc.I;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f564f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<U> f567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC0880f0 f568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f569e;

    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class a {

        /* JADX INFO: renamed from: Ad.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        private enum EnumC0006a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;


            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f573w = p382yc.a.a(b());
        }

        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f574a;

            static {
                int[] iArr = new int[EnumC0006a.values().length];
                try {
                    iArr[EnumC0006a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0006a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f574a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final AbstractC0880f0 a(Collection<? extends AbstractC0880f0> collection, EnumC0006a enumC0006a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator<T> it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                AbstractC0880f0 abstractC0880f0 = (AbstractC0880f0) it.next();
                next = q.f564f.e((AbstractC0880f0) next, abstractC0880f0, enumC0006a);
            }
            return (AbstractC0880f0) next;
        }

        private final AbstractC0880f0 c(q qVar, q qVar2, EnumC0006a enumC0006a) {
            Set setL0;
            int i10 = b.f574a[enumC0006a.ordinal()];
            if (i10 == 1) {
                setL0 = C3181o.l0(qVar.g(), qVar2.g());
            } else {
                if (i10 != 2) {
                    throw new p262qc.l();
                }
                setL0 = C3181o.U0(qVar.g(), qVar2.g());
            }
            return X.f(u0.f6192u.j(), new q(qVar.f565a, qVar.f566b, setL0, null), false);
        }

        private final AbstractC0880f0 d(q qVar, AbstractC0880f0 abstractC0880f0) {
            if (qVar.g().contains(abstractC0880f0)) {
                return abstractC0880f0;
            }
            return null;
        }

        private final AbstractC0880f0 e(AbstractC0880f0 abstractC0880f0, AbstractC0880f0 abstractC0880f1, EnumC0006a enumC0006a) {
            if (abstractC0880f0 == null || abstractC0880f1 == null) {
                return null;
            }
            y0 y0VarN0 = abstractC0880f0.N0();
            y0 y0VarN1 = abstractC0880f1.N0();
            boolean z10 = y0VarN0 instanceof q;
            if (z10 && (y0VarN1 instanceof q)) {
                return c((q) y0VarN0, (q) y0VarN1, enumC0006a);
            }
            if (z10) {
                return d((q) y0VarN0, abstractC0880f1);
            }
            if (y0VarN1 instanceof q) {
                return d((q) y0VarN1, abstractC0880f0);
            }
            return null;
        }

        public final AbstractC0880f0 b(Collection<? extends AbstractC0880f0> types) {
            kotlin.jvm.internal.l.g(types, "types");
            return a(types, EnumC0006a.INTERSECTION_TYPE);
        }

        private a() {
        }
    }

    public /* synthetic */ q(long j10, I i10, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, set);
    }

    private final List<U> h() {
        return (List) this.f569e.getValue();
    }

    private final boolean i() {
        Collection<U> collectionA = w.a(this.f566b);
        if (collectionA != null && collectionA.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionA.iterator();
        while (it.hasNext()) {
            if (this.f567c.contains((U) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(q qVar) {
        AbstractC0880f0 abstractC0880f0T = qVar.q().x().t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        List listR = C3181o.r(I0.f(abstractC0880f0T, C3181o.e(new G0(Q0.IN_VARIANCE, qVar.f568d)), null, 2, null));
        if (!qVar.i()) {
            listR.add(qVar.q().L());
        }
        return listR;
    }

    private final String k() {
        return '[' + C3181o.p0(this.f567c, ",", null, null, 0, null, p.f563q, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(U it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.toString();
    }

    public final Set<U> g() {
        return this.f567c;
    }

    @Override // Md.y0
    public List<n0> getParameters() {
        return C3181o.l();
    }

    @Override // Md.y0
    public Sc.j q() {
        return this.f566b.q();
    }

    @Override // Md.y0
    public Collection<U> r() {
        return h();
    }

    @Override // Md.y0
    public y0 s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Md.y0
    public InterfaceC1169h t() {
        return null;
    }

    public String toString() {
        return "IntegerLiteralType" + k();
    }

    @Override // Md.y0
    public boolean u() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private q(long j10, I i10, Set<? extends U> set) {
        this.f568d = X.f(u0.f6192u.j(), this, false);
        this.f569e = p262qc.h.a(new o(this));
        this.f565a = j10;
        this.f566b = i10;
        this.f567c = set;
    }
}
