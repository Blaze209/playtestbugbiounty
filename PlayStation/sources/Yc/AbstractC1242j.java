package Yc;

import Vc.InterfaceC1174m;
import Vc.i0;

/* JADX INFO: renamed from: Yc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDescriptorBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1242j extends AbstractC1233a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f11507A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final InterfaceC1174m f11508y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final i0 f11509z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1242j(Ld.n nVar, InterfaceC1174m interfaceC1174m, p323ud.f fVar, i0 i0Var, boolean z10) {
        super(nVar, fVar);
        if (nVar == null) {
            A0(0);
        }
        if (interfaceC1174m == null) {
            A0(1);
        }
        if (fVar == null) {
            A0(2);
        }
        if (i0Var == null) {
            A0(3);
        }
        this.f11508y = interfaceC1174m;
        this.f11509z = i0Var;
        this.f11507A = z10;
    }

    private static /* synthetic */ void A0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1175n, Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        InterfaceC1174m interfaceC1174m = this.f11508y;
        if (interfaceC1174m == null) {
            A0(4);
        }
        return interfaceC1174m;
    }

    public boolean isExternal() {
        return this.f11507A;
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        i0 i0Var = this.f11509z;
        if (i0Var == null) {
            A0(5);
        }
        return i0Var;
    }
}
