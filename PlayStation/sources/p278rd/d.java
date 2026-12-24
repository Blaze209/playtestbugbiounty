package p278rd;

import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.l;
import p248pd.o;
import p248pd.p;
import p262qc.s;
import p277rc.C3181o;

/* JADX INFO: compiled from: NameResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f45855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f45856b;

    /* JADX INFO: compiled from: NameResolverImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45857a;

        static {
            int[] iArr = new int[o.c.EnumC0492c.values().length];
            try {
                iArr[o.c.EnumC0492c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.c.EnumC0492c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.c.EnumC0492c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45857a = iArr;
        }
    }

    public d(p strings, o qualifiedNames) {
        l.g(strings, "strings");
        l.g(qualifiedNames, "qualifiedNames");
        this.f45855a = strings;
        this.f45856b = qualifiedNames;
    }

    private final s<List<String>, List<String>, Boolean> c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            o.c cVarX = this.f45856b.x(i10);
            String strX = this.f45855a.x(cVarX.B());
            o.c.EnumC0492c enumC0492cZ = cVarX.z();
            l.d(enumC0492cZ);
            int i11 = a.f45857a[enumC0492cZ.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(strX);
            } else if (i11 == 2) {
                linkedList.addFirst(strX);
            } else {
                if (i11 != 3) {
                    throw new p262qc.l();
                }
                linkedList2.addFirst(strX);
                z10 = true;
            }
            i10 = cVarX.A();
        }
        return new s<>(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    @Override // p278rd.c
    public String a(int i10) {
        s<List<String>, List<String>, Boolean> sVarC = c(i10);
        List<String> listA = sVarC.a();
        String strP0 = C3181o.p0(sVarC.b(), ".", null, null, 0, null, null, 62, null);
        if (listA.isEmpty()) {
            return strP0;
        }
        return C3181o.p0(listA, "/", null, null, 0, null, null, 62, null) + '/' + strP0;
    }

    @Override // p278rd.c
    public boolean b(int i10) {
        return c(i10).f().booleanValue();
    }

    @Override // p278rd.c
    public String getString(int i10) {
        String strX = this.f45855a.x(i10);
        l.f(strX, "getString(...)");
        return strX;
    }
}
