package Md;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Md.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractClassTypeConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0871b extends AbstractC0901q {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0871b(Ld.n nVar) {
        super(nVar);
        if (nVar == null) {
            I(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    private static /* synthetic */ void I(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: J */
    public abstract InterfaceC1166e t();

    @Override // Md.AbstractC0908w
    protected boolean e(InterfaceC1169h interfaceC1169h) {
        if (interfaceC1169h == null) {
            I(2);
        }
        return (interfaceC1169h instanceof InterfaceC1166e) && c(t(), interfaceC1169h);
    }

    @Override // Md.AbstractC0901q
    protected U o() {
        if (Sc.j.u0(t())) {
            return null;
        }
        return q().i();
    }

    @Override // Md.AbstractC0901q
    protected Collection<U> p(boolean z10) {
        InterfaceC1174m interfaceC1174mB = t().b();
        if (!(interfaceC1174mB instanceof InterfaceC1166e)) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                I(3);
            }
            return listEmptyList;
        }
        Wd.k kVar = new Wd.k();
        InterfaceC1166e interfaceC1166e = (InterfaceC1166e) interfaceC1174mB;
        kVar.add(interfaceC1166e.t());
        InterfaceC1166e interfaceC1166eQ = interfaceC1166e.Q();
        if (z10 && interfaceC1166eQ != null) {
            kVar.add(interfaceC1166eQ.t());
        }
        return kVar;
    }

    @Override // Md.y0
    public Sc.j q() {
        Sc.j jVarM = Cd.e.m(t());
        if (jVarM == null) {
            I(1);
        }
        return jVarM;
    }
}
