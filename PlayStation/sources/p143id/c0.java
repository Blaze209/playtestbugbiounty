package p143id;

import Md.AbstractC0880f0;
import Md.L0;
import Md.Q0;
import Md.U;
import Md.X;
import Vc.InterfaceC1174m;
import Vc.i0;
import Yc.AbstractC1234b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p128hd.g;
import p128hd.k;
import p158jd.b;
import p188ld.j;
import p188ld.y;
import p277rc.C3181o;

/* JADX INFO: compiled from: LazyJavaTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends AbstractC1234b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final k f37191D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final y f37192E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(k c10, y javaTypeParameter, int i10, InterfaceC1174m containingDeclaration) {
        super(c10.e(), containingDeclaration, new g(c10, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Q0.INVARIANT, false, i10, i0.f10124a, c10.a().v());
        l.g(c10, "c");
        l.g(javaTypeParameter, "javaTypeParameter");
        l.g(containingDeclaration, "containingDeclaration");
        this.f37191D = c10;
        this.f37192E = javaTypeParameter;
    }

    private final List<U> M0() {
        Collection<j> upperBounds = this.f37192E.getUpperBounds();
        if (upperBounds.isEmpty()) {
            AbstractC0880f0 abstractC0880f0I = this.f37191D.d().q().i();
            l.f(abstractC0880f0I, "getAnyType(...)");
            AbstractC0880f0 abstractC0880f0I2 = this.f37191D.d().q().I();
            l.f(abstractC0880f0I2, "getNullableAnyType(...)");
            return C3181o.e(X.e(abstractC0880f0I, abstractC0880f0I2));
        }
        ArrayList arrayList = new ArrayList(C3181o.w(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f37191D.g().p((j) it.next(), b.b(L0.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // Yc.AbstractC1240h
    protected List<U> F0(List<? extends U> bounds) {
        l.g(bounds, "bounds");
        return this.f37191D.a().r().r(this, bounds, this.f37191D);
    }

    @Override // Yc.AbstractC1240h
    protected void K0(U type) {
        l.g(type, "type");
    }

    @Override // Yc.AbstractC1240h
    protected List<U> L0() {
        return M0();
    }
}
