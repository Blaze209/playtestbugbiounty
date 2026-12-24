package p278rd;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: BinaryVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0511a f45804f = new C0511a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f45805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Integer> f45809e;

    /* JADX INFO: renamed from: rd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinaryVersion.kt */
    public static final class C0511a {
        public /* synthetic */ C0511a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0511a() {
        }
    }

    public a(int... numbers) {
        List<Integer> listL;
        l.g(numbers, "numbers");
        this.f45805a = numbers;
        Integer numJ = C3175i.J(numbers, 0);
        this.f45806b = numJ != null ? numJ.intValue() : -1;
        Integer numJ2 = C3175i.J(numbers, 1);
        this.f45807c = numJ2 != null ? numJ2.intValue() : -1;
        Integer numJ3 = C3175i.J(numbers, 2);
        this.f45808d = numJ3 != null ? numJ3.intValue() : -1;
        if (numbers.length <= 3) {
            listL = C3181o.l();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listL = C3181o.P0(C3175i.d(numbers).subList(3, numbers.length));
        }
        this.f45809e = listL;
    }

    public final int a() {
        return this.f45806b;
    }

    public final int b() {
        return this.f45807c;
    }

    public final boolean c(int i10, int i11, int i12) {
        int i13 = this.f45806b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f45807c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f45808d >= i12;
    }

    public final boolean d(a version) {
        l.g(version, "version");
        return c(version.f45806b, version.f45807c, version.f45808d);
    }

    public final boolean e(int i10, int i11, int i12) {
        int i13 = this.f45806b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f45807c;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.f45808d <= i12;
    }

    public boolean equals(Object obj) {
        if (obj != null && l.c(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            if (this.f45806b == aVar.f45806b && this.f45807c == aVar.f45807c && this.f45808d == aVar.f45808d && l.c(this.f45809e, aVar.f45809e)) {
                return true;
            }
        }
        return false;
    }

    protected final boolean f(a ourVersion) {
        l.g(ourVersion, "ourVersion");
        int i10 = this.f45806b;
        if (i10 == 0) {
            if (ourVersion.f45806b != 0 || this.f45807c != ourVersion.f45807c) {
                return false;
            }
        } else if (i10 != ourVersion.f45806b || this.f45807c > ourVersion.f45807c) {
            return false;
        }
        return true;
    }

    public final int[] g() {
        return this.f45805a;
    }

    public int hashCode() {
        int i10 = this.f45806b;
        int i11 = i10 + (i10 * 31) + this.f45807c;
        int i12 = i11 + (i11 * 31) + this.f45808d;
        return i12 + (i12 * 31) + this.f45809e.hashCode();
    }

    public String toString() {
        int[] iArrG = g();
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArrG) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : C3181o.p0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
