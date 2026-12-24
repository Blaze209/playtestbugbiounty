package p081ed;

import Sc.d;
import Sc.e;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1183w;
import Vc.a0;
import p383yd.i;

/* JADX INFO: renamed from: ed.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescriptorsJvmAbiUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2151o {
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(InterfaceC1163b interfaceC1163b) {
        InterfaceC1183w interfaceC1183wN0;
        if (interfaceC1163b == null) {
            a(3);
        }
        if ((interfaceC1163b instanceof a0) && (interfaceC1183wN0 = ((a0) interfaceC1163b).n0()) != null && interfaceC1183wN0.getAnnotations().j(H.f32123b)) {
            return true;
        }
        return interfaceC1163b.getAnnotations().j(H.f32123b);
    }

    public static boolean c(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(1);
        }
        return i.x(interfaceC1174m) && i.w(interfaceC1174m.b()) && !d((InterfaceC1166e) interfaceC1174m);
    }

    public static boolean d(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(2);
        }
        return e.a(d.f8231a, interfaceC1166e);
    }

    public static boolean e(a0 a0Var) {
        if (a0Var == null) {
            a(0);
        }
        if (a0Var.i() == InterfaceC1163b.a.FAKE_OVERRIDE) {
            return false;
        }
        if (c(a0Var.b())) {
            return true;
        }
        return i.x(a0Var.b()) && b(a0Var);
    }
}
