package Ae;

import java.io.EOFException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import ze.C;
import ze.C3373e;
import ze.C3376h;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u001b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001e\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001d\"\u001a\u0010!\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u0012\u0004\b \u0010\u001d\"\u001a\u0010$\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\"\u0010\u001b\u0012\u0004\b#\u0010\u001d\"\u001a\u0010'\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b%\u0010\u001b\u0012\u0004\b&\u0010\u001d\"\u001a\u0010*\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b(\u0010\u001b\u0012\u0004\b)\u0010\u001d\"\u0018\u0010,\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0003\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lze/C;", "", "o", "(Lze/C;)I", "", "n", "(Lze/C;)Z", "child", "normalize", "j", "(Lze/C;Lze/C;Z)Lze/C;", "", "k", "(Ljava/lang/String;Z)Lze/C;", "Lze/e;", "q", "(Lze/e;Z)Lze/C;", "Lze/h;", "s", "(Ljava/lang/String;)Lze/h;", "", "r", "(B)Lze/h;", "slash", "p", "(Lze/e;Lze/h;)Z", "a", "Lze/h;", "getSLASH$annotations", "()V", "SLASH", "b", "getBACKSLASH$annotations", "BACKSLASH", "c", "getANY_SLASH$annotations", "ANY_SLASH", "d", "getDOT$annotations", "DOT", "e", "getDOT_DOT$annotations", "DOT_DOT", "l", "indexOfLastSlash", "m", "(Lze/C;)Lze/h;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C3376h f584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C3376h f585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C3376h f586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C3376h f587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C3376h f588e;

    static {
        C3376h.Companion companion = C3376h.INSTANCE;
        f584a = companion.d("/");
        f585b = companion.d("\\");
        f586c = companion.d("/\\");
        f587d = companion.d(".");
        f588e = companion.d("..");
    }

    public static final C j(C c10, C child, boolean z10) {
        l.g(c10, "<this>");
        l.g(child, "child");
        if (child.h() || child.u() != null) {
            return child;
        }
        C3376h c3376hM = m(c10);
        if (c3376hM == null && (c3376hM = m(child)) == null) {
            c3376hM = s(C.f50790v);
        }
        C3373e c3373e = new C3373e();
        c3373e.x(c10.getBytes());
        if (c3373e.getSize() > 0) {
            c3373e.x(c3376hM);
        }
        c3373e.x(child.getBytes());
        return q(c3373e, z10);
    }

    public static final C k(String str, boolean z10) {
        l.g(str, "<this>");
        return q(new C3373e().A0(str), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(C c10) {
        int iZ = C3376h.z(c10.getBytes(), f584a, 0, 2, null);
        return iZ != -1 ? iZ : C3376h.z(c10.getBytes(), f585b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3376h m(C c10) {
        C3376h bytes = c10.getBytes();
        C3376h c3376h = f584a;
        if (C3376h.u(bytes, c3376h, 0, 2, null) != -1) {
            return c3376h;
        }
        C3376h bytes2 = c10.getBytes();
        C3376h c3376h2 = f585b;
        if (C3376h.u(bytes2, c3376h2, 0, 2, null) != -1) {
            return c3376h2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(C c10) {
        return c10.getBytes().j(f588e) && (c10.getBytes().I() == 2 || c10.getBytes().C(c10.getBytes().I() + (-3), f584a, 0, 1) || c10.getBytes().C(c10.getBytes().I() + (-3), f585b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(C c10) {
        if (c10.getBytes().I() == 0) {
            return -1;
        }
        if (c10.getBytes().k(0) == 47) {
            return 1;
        }
        if (c10.getBytes().k(0) == 92) {
            if (c10.getBytes().I() <= 2 || c10.getBytes().k(1) != 92) {
                return 1;
            }
            int iQ = c10.getBytes().q(f585b, 2);
            return iQ == -1 ? c10.getBytes().I() : iQ;
        }
        if (c10.getBytes().I() > 2 && c10.getBytes().k(1) == 58 && c10.getBytes().k(2) == 92) {
            char cK = (char) c10.getBytes().k(0);
            if ('a' <= cK && cK < '{') {
                return 3;
            }
            if ('A' <= cK && cK < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean p(C3373e c3373e, C3376h c3376h) {
        if (!l.c(c3376h, f585b) || c3373e.getSize() < 2 || c3373e.m0(1L) != 58) {
            return false;
        }
        char cM0 = (char) c3373e.m0(0L);
        return ('a' <= cM0 && cM0 < '{') || ('A' <= cM0 && cM0 < '[');
    }

    public static final C q(C3373e c3373e, boolean z10) throws EOFException {
        C3376h c3376h;
        C3376h c3376hC;
        l.g(c3373e, "<this>");
        C3373e c3373e2 = new C3373e();
        C3376h c3376hR = null;
        int i10 = 0;
        while (true) {
            if (!c3373e.W0(0L, f584a)) {
                c3376h = f585b;
                if (!c3373e.W0(0L, c3376h)) {
                    break;
                }
            }
            byte b10 = c3373e.readByte();
            if (c3376hR == null) {
                c3376hR = r(b10);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && l.c(c3376hR, c3376h);
        if (z11) {
            l.d(c3376hR);
            c3373e2.x(c3376hR);
            c3373e2.x(c3376hR);
        } else if (i10 > 0) {
            l.d(c3376hR);
            c3373e2.x(c3376hR);
        } else {
            long jC0 = c3373e.c0(f586c);
            if (c3376hR == null) {
                c3376hR = jC0 == -1 ? s(C.f50790v) : r(c3373e.m0(jC0));
            }
            if (p(c3373e, c3376hR)) {
                if (jC0 == 2) {
                    c3373e2.F0(c3373e, 3L);
                } else {
                    c3373e2.F0(c3373e, 2L);
                }
            }
        }
        boolean z12 = c3373e2.getSize() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c3373e.X()) {
            long jC1 = c3373e.c0(f586c);
            if (jC1 == -1) {
                c3376hC = c3373e.b1();
            } else {
                c3376hC = c3373e.C(jC1);
                c3373e.readByte();
            }
            C3376h c3376h2 = f588e;
            if (l.c(c3376hC, c3376h2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || l.c(C3181o.r0(arrayList), c3376h2)))) {
                        arrayList.add(c3376hC);
                    } else if (!z11 || arrayList.size() != 1) {
                        C3181o.J(arrayList);
                    }
                }
            } else if (!l.c(c3376hC, f587d) && !l.c(c3376hC, C3376h.f50862x)) {
                arrayList.add(c3376hC);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c3373e2.x(c3376hR);
            }
            c3373e2.x((C3376h) arrayList.get(i11));
        }
        if (c3373e2.getSize() == 0) {
            c3373e2.x(f587d);
        }
        return new C(c3373e2.b1());
    }

    private static final C3376h r(byte b10) {
        if (b10 == 47) {
            return f584a;
        }
        if (b10 == 92) {
            return f585b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3376h s(String str) {
        if (l.c(str, "/")) {
            return f584a;
        }
        if (l.c(str, "\\")) {
            return f585b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
