package Yc;

import Md.Q0;
import Vc.InterfaceC1174m;
import Vc.i0;
import Vc.l0;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: renamed from: Yc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractLazyTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1234b extends AbstractC1240h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1234b(Ld.n nVar, InterfaceC1174m interfaceC1174m, Wc.h hVar, p323ud.f fVar, Q0 q10, boolean z10, int i10, i0 i0Var, l0 l0Var) {
        super(nVar, interfaceC1174m, hVar, fVar, q10, z10, i10, i0Var, l0Var);
        if (nVar == null) {
            G(0);
        }
        if (interfaceC1174m == null) {
            G(1);
        }
        if (hVar == null) {
            G(2);
        }
        if (fVar == null) {
            G(3);
        }
        if (q10 == null) {
            G(4);
        }
        if (i0Var == null) {
            G(5);
        }
        if (l0Var == null) {
            G(6);
        }
    }

    private static /* synthetic */ void G(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Yc.AbstractC1245m
    public String toString() {
        String str = "";
        String str2 = E() ? "reified " : "";
        if (p() != Q0.INVARIANT) {
            str = p() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
