package Yc;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;

/* JADX INFO: renamed from: Yc.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyClassReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class C1251t extends AbstractC1235c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC1166e f11591v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Gd.e f11592w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1251t(InterfaceC1166e interfaceC1166e) {
        super(Wc.h.f10353d.b());
        if (interfaceC1166e == null) {
            G(0);
        }
        this.f11591v = interfaceC1166e;
        this.f11592w = new Gd.e(interfaceC1166e, null);
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        InterfaceC1166e interfaceC1166e = this.f11591v;
        if (interfaceC1166e == null) {
            G(2);
        }
        return interfaceC1166e;
    }

    @Override // Vc.d0
    public Gd.g getValue() {
        Gd.e eVar = this.f11592w;
        if (eVar == null) {
            G(1);
        }
        return eVar;
    }

    @Override // Yc.AbstractC1245m
    public String toString() {
        return "class " + this.f11591v.getName() + "::this";
    }
}
