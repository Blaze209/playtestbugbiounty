package Md;

import Vc.InterfaceC1166e;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Md.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassTypeConstructorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0907v extends AbstractC0871b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC1166e f6194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Vc.n0> f6195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Collection<U> f6196f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0907v(InterfaceC1166e interfaceC1166e, List<? extends Vc.n0> list, Collection<U> collection, Ld.n nVar) {
        super(nVar);
        if (interfaceC1166e == null) {
            I(0);
        }
        if (list == null) {
            I(1);
        }
        if (collection == null) {
            I(2);
        }
        if (nVar == null) {
            I(3);
        }
        this.f6194d = interfaceC1166e;
        this.f6195e = Collections.unmodifiableList(new ArrayList(list));
        this.f6196f = Collections.unmodifiableCollection(collection);
    }

    private static /* synthetic */ void I(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Md.AbstractC0908w, Md.y0
    /* JADX INFO: renamed from: J */
    public InterfaceC1166e t() {
        InterfaceC1166e interfaceC1166e = this.f6194d;
        if (interfaceC1166e == null) {
            I(5);
        }
        return interfaceC1166e;
    }

    @Override // Md.y0
    public List<Vc.n0> getParameters() {
        List<Vc.n0> list = this.f6195e;
        if (list == null) {
            I(4);
        }
        return list;
    }

    @Override // Md.AbstractC0901q
    protected Collection<U> n() {
        Collection<U> collection = this.f6196f;
        if (collection == null) {
            I(6);
        }
        return collection;
    }

    public String toString() {
        return p383yd.i.m(this.f6194d).b();
    }

    @Override // Md.y0
    public boolean u() {
        return true;
    }

    @Override // Md.AbstractC0901q
    protected Vc.l0 w() {
        Vc.l0.a aVar = Vc.l0.a.f10127a;
        if (aVar == null) {
            I(7);
        }
        return aVar;
    }
}
