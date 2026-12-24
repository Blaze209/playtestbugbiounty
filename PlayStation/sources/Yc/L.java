package Yc;

import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1176o;
import Vc.Z;
import Vc.a0;
import Vc.b0;
import Vc.i0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PropertyGetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class L extends J implements b0 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Md.U f11442F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final b0 f11443G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L(a0 a0Var, Wc.h hVar, Vc.F f10, AbstractC1181u abstractC1181u, boolean z10, boolean z11, boolean z12, InterfaceC1163b.a aVar, b0 b0Var, i0 i0Var) {
        b0 b0Var2;
        L l10;
        super(f10, abstractC1181u, a0Var, hVar, p323ud.f.m("<get-" + a0Var.getName() + ">"), z10, z11, z12, aVar, i0Var);
        if (a0Var == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (f10 == null) {
            G(2);
        }
        if (abstractC1181u == null) {
            G(3);
        }
        if (aVar == null) {
            G(4);
        }
        if (i0Var == null) {
            G(5);
        }
        if (b0Var != null) {
            l10 = this;
            b0Var2 = b0Var;
        } else {
            b0Var2 = this;
            l10 = b0Var2;
        }
        l10.f11443G = b0Var2;
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Yc.J, Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b0 K0() {
        b0 b0Var = this.f11443G;
        if (b0Var == null) {
            G(8);
        }
        return b0Var;
    }

    public void Q0(Md.U u10) {
        if (u10 == null) {
            u10 = B0().getType();
        }
        this.f11442F = u10;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.c(this, d10);
    }

    @Override // Vc.InterfaceC1186z, Vc.InterfaceC1163b, Vc.InterfaceC1162a
    public Collection<? extends b0> e() {
        Collection<Z> collectionL0 = super.L0(true);
        if (collectionL0 == null) {
            G(6);
        }
        return collectionL0;
    }

    @Override // Vc.InterfaceC1162a
    public Md.U getReturnType() {
        return this.f11442F;
    }

    @Override // Vc.InterfaceC1162a
    public List<u0> h() {
        List<u0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            G(7);
        }
        return listEmptyList;
    }
}
