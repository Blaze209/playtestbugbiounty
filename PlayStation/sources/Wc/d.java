package Wc;

import Md.U;
import Vc.i0;
import java.util.Map;

/* JADX INFO: compiled from: AnnotationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f10332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p323ud.f, Ad.g<?>> f10333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i0 f10334c;

    public d(U u10, Map<p323ud.f, Ad.g<?>> map, i0 i0Var) {
        if (u10 == null) {
            b(0);
        }
        if (map == null) {
            b(1);
        }
        if (i0Var == null) {
            b(2);
        }
        this.f10332a = u10;
        this.f10333b = map;
        this.f10334c = i0Var;
    }

    private static /* synthetic */ void b(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Wc.c
    public Map<p323ud.f, Ad.g<?>> a() {
        Map<p323ud.f, Ad.g<?>> map = this.f10333b;
        if (map == null) {
            b(4);
        }
        return map;
    }

    @Override // Wc.c
    public p323ud.c d() {
        return c.a.a(this);
    }

    @Override // Wc.c
    public U getType() {
        U u10 = this.f10332a;
        if (u10 == null) {
            b(3);
        }
        return u10;
    }

    @Override // Wc.c
    public i0 j() {
        i0 i0Var = this.f10334c;
        if (i0Var == null) {
            b(5);
        }
        return i0Var;
    }

    public String toString() {
        return p368xd.n.f49717h.P(this, null);
    }
}
