package Yc;

import Vc.InterfaceC1174m;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: renamed from: Yc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclarationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1245m extends Wc.b implements InterfaceC1174m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p323ud.f f11518u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1245m(Wc.h hVar, p323ud.f fVar) {
        super(hVar);
        if (hVar == null) {
            G(0);
        }
        if (fVar == null) {
            G(1);
        }
        this.f11518u = fVar;
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static String Y(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            G(4);
        }
        try {
            String str = p368xd.n.f49720k.O(interfaceC1174m) + "[" + interfaceC1174m.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC1174m)) + "]";
            if (str == null) {
                G(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = interfaceC1174m.getClass().getSimpleName() + " " + interfaceC1174m.getName();
            if (str2 == null) {
                G(6);
            }
            return str2;
        }
    }

    @Override // Vc.K
    public p323ud.f getName() {
        p323ud.f fVar = this.f11518u;
        if (fVar == null) {
            G(2);
        }
        return fVar;
    }

    public String toString() {
        return Y(this);
    }

    public InterfaceC1174m a() {
        return this;
    }
}
