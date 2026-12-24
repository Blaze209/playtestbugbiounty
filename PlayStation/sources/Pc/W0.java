package Pc;

import Kd.InterfaceC0818s;
import Kd.InterfaceC0819t;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: KTypeParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR!\u0010&\u001a\b\u0012\u0004\u0012\u00020!0 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001bR\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"LPc/W0;", "LMc/p;", "LPc/Y;", "LPc/X0;", "container", "LVc/n0;", "descriptor", "<init>", "(LPc/X0;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "LVc/e;", "LPc/X;", "d", "(LVc/e;)LPc/X;", "LKd/t;", "Ljava/lang/Class;", "b", "(LKd/t;)Ljava/lang/Class;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "q", "LVc/n0;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "", "LMc/o;", "u", "LPc/a1$a;", "getUpperBounds", "()Ljava/util/List;", "upperBounds", "v", "LPc/X0;", "getName", "name", "LMc/r;", "p", "()LMc/r;", "variance", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class W0 implements Mc.p, Y {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f7287w = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(W0.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Vc.n0 descriptor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final a1.a upperBounds;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final X0 container;

    /* JADX INFO: compiled from: KTypeParameterImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7291a;

        static {
            int[] iArr = new int[Md.Q0.values().length];
            try {
                iArr[Md.Q0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Md.Q0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Md.Q0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7291a = iArr;
        }
    }

    public W0(X0 x10, Vc.n0 descriptor) {
        X<?> xD;
        Object objB0;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.descriptor = descriptor;
        this.upperBounds = a1.b(new V0(this));
        if (x10 == null) {
            InterfaceC1174m interfaceC1174mB = h().b();
            kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
            if (interfaceC1174mB instanceof InterfaceC1166e) {
                objB0 = d((InterfaceC1166e) interfaceC1174mB);
            } else {
                if (!(interfaceC1174mB instanceof InterfaceC1163b)) {
                    throw new Y0("Unknown type parameter container: " + interfaceC1174mB);
                }
                InterfaceC1174m interfaceC1174mB2 = ((InterfaceC1163b) interfaceC1174mB).b();
                kotlin.jvm.internal.l.f(interfaceC1174mB2, "getContainingDeclaration(...)");
                if (interfaceC1174mB2 instanceof InterfaceC1166e) {
                    xD = d((InterfaceC1166e) interfaceC1174mB2);
                } else {
                    InterfaceC0819t interfaceC0819t = interfaceC1174mB instanceof InterfaceC0819t ? (InterfaceC0819t) interfaceC1174mB : null;
                    if (interfaceC0819t == null) {
                        throw new Y0("Non-class callable descriptor must be deserialized: " + interfaceC1174mB);
                    }
                    Mc.d dVarE = Ec.a.e(b(interfaceC0819t));
                    kotlin.jvm.internal.l.e(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    xD = (X) dVarE;
                }
                objB0 = interfaceC1174mB.b0(new C1027j(xD), p262qc.E.f45250a);
            }
            x10 = (X0) objB0;
        }
        this.container = x10;
    }

    private final Class<?> b(InterfaceC0819t interfaceC0819t) {
        Class<?> clsE;
        InterfaceC0818s interfaceC0818sZ = interfaceC0819t.Z();
        p218nd.r rVar = interfaceC0818sZ instanceof p218nd.r ? (p218nd.r) interfaceC0818sZ : null;
        p218nd.x xVarG = rVar != null ? rVar.g() : null;
        p016ad.f fVar = xVarG instanceof p016ad.f ? (p016ad.f) xVarG : null;
        if (fVar != null && (clsE = fVar.e()) != null) {
            return clsE;
        }
        throw new Y0("Container of deserialized member is not resolved: " + interfaceC0819t);
    }

    private final X<?> d(InterfaceC1166e interfaceC1166e) {
        Class<?> clsQ = j1.q(interfaceC1166e);
        X<?> x10 = (X) (clsQ != null ? Ec.a.e(clsQ) : null);
        if (x10 != null) {
            return x10;
        }
        throw new Y0("Type parameter container is not resolved: " + interfaceC1166e.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(W0 w10) {
        List<Md.U> upperBounds = w10.h().getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new U0((Md.U) it.next(), null, 2, null));
        }
        return arrayList;
    }

    @Override // Pc.Y
    /* JADX INFO: renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
    public Vc.n0 h() {
        return this.descriptor;
    }

    public boolean equals(Object other) {
        if (other instanceof W0) {
            W0 w10 = (W0) other;
            if (kotlin.jvm.internal.l.c(this.container, w10.container) && kotlin.jvm.internal.l.c(getName(), w10.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // Mc.p
    public String getName() {
        String strD = h().getName().d();
        kotlin.jvm.internal.l.f(strD, "asString(...)");
        return strD;
    }

    @Override // Mc.p
    public List<Mc.o> getUpperBounds() {
        T tB = this.upperBounds.b(this, f7287w[0]);
        kotlin.jvm.internal.l.f(tB, "getValue(...)");
        return (List) tB;
    }

    public int hashCode() {
        return (this.container.hashCode() * 31) + getName().hashCode();
    }

    @Override // Mc.p
    public Mc.r p() {
        int i10 = a.f7291a[h().p().ordinal()];
        if (i10 == 1) {
            return Mc.r.INVARIANT;
        }
        if (i10 == 2) {
            return Mc.r.IN;
        }
        if (i10 == 3) {
            return Mc.r.OUT;
        }
        throw new p262qc.l();
    }

    public String toString() {
        return kotlin.jvm.internal.J.INSTANCE.a(this);
    }
}
