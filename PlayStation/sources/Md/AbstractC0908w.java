package Md;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;

/* JADX INFO: renamed from: Md.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassifierBasedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0908w implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6197a;

    private final boolean d(InterfaceC1169h interfaceC1169h) {
        return (Od.l.m(interfaceC1169h) || p383yd.i.E(interfaceC1169h)) ? false : true;
    }

    protected final boolean c(InterfaceC1169h first, InterfaceC1169h second) {
        kotlin.jvm.internal.l.g(first, "first");
        kotlin.jvm.internal.l.g(second, "second");
        if (!kotlin.jvm.internal.l.c(first.getName(), second.getName())) {
            return false;
        }
        InterfaceC1174m interfaceC1174mB = first.b();
        for (InterfaceC1174m interfaceC1174mB2 = second.b(); interfaceC1174mB != null && interfaceC1174mB2 != null; interfaceC1174mB2 = interfaceC1174mB2.b()) {
            if (interfaceC1174mB instanceof Vc.I) {
                return interfaceC1174mB2 instanceof Vc.I;
            }
            if (interfaceC1174mB2 instanceof Vc.I) {
                return false;
            }
            if (interfaceC1174mB instanceof Vc.O) {
                return (interfaceC1174mB2 instanceof Vc.O) && kotlin.jvm.internal.l.c(((Vc.O) interfaceC1174mB).d(), ((Vc.O) interfaceC1174mB2).d());
            }
            if ((interfaceC1174mB2 instanceof Vc.O) || !kotlin.jvm.internal.l.c(interfaceC1174mB.getName(), interfaceC1174mB2.getName())) {
                return false;
            }
            interfaceC1174mB = interfaceC1174mB.b();
        }
        return true;
    }

    protected abstract boolean e(InterfaceC1169h interfaceC1169h);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0) || obj.hashCode() != hashCode()) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (y0Var.getParameters().size() != getParameters().size()) {
            return false;
        }
        InterfaceC1169h interfaceC1169hT = t();
        InterfaceC1169h interfaceC1169hT2 = y0Var.t();
        if (interfaceC1169hT2 != null && d(interfaceC1169hT) && d(interfaceC1169hT2)) {
            return e(interfaceC1169hT2);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f6197a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC1169h interfaceC1169hT = t();
        int iHashCode = d(interfaceC1169hT) ? p383yd.i.m(interfaceC1169hT).hashCode() : System.identityHashCode(this);
        this.f6197a = iHashCode;
        return iHashCode;
    }

    @Override // Md.y0
    public abstract InterfaceC1169h t();
}
