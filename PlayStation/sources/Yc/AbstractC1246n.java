package Yc;

import Vc.InterfaceC1174m;
import Vc.InterfaceC1175n;
import Vc.InterfaceC1177p;
import Vc.i0;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: renamed from: Yc.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclarationDescriptorNonRootImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1246n extends AbstractC1245m implements InterfaceC1175n {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC1174m f11519v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final i0 f11520w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1246n(InterfaceC1174m interfaceC1174m, Wc.h hVar, p323ud.f fVar, i0 i0Var) {
        super(hVar, fVar);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (fVar == null) {
            G(2);
        }
        if (i0Var == null) {
            G(3);
        }
        this.f11519v = interfaceC1174m;
        this.f11520w = i0Var;
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1177p a() {
        InterfaceC1177p interfaceC1177p = (InterfaceC1177p) super.a();
        if (interfaceC1177p == null) {
            G(4);
        }
        return interfaceC1177p;
    }

    public InterfaceC1174m b() {
        InterfaceC1174m interfaceC1174m = this.f11519v;
        if (interfaceC1174m == null) {
            G(5);
        }
        return interfaceC1174m;
    }

    public i0 j() {
        i0 i0Var = this.f11520w;
        if (i0Var == null) {
            G(6);
        }
        return i0Var;
    }
}
