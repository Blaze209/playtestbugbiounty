package Q;

import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Version.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Comparable<e> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f7457q = e(1, 0, 0, "");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f7458u = e(1, 1, 0, "");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f7459v = e(1, 2, 0, "");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e f7460w = e(1, 3, 0, "");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e f7461x = e(1, 4, 0, "");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f7462y = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    e() {
    }

    public static e e(int i10, int i11, int i12, String str) {
        return new a(i10, i11, i12, str);
    }

    private static BigInteger f(e eVar) {
        return BigInteger.valueOf(eVar.j()).shiftLeft(32).or(BigInteger.valueOf(eVar.k())).shiftLeft(32).or(BigInteger.valueOf(eVar.l()));
    }

    public static e m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f7462y.matcher(str);
        if (matcher.matches()) {
            return e(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : "");
        }
        return null;
    }

    public int b(int i10, int i11) {
        return j() == i10 ? Integer.compare(k(), i11) : Integer.compare(j(), i10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        return f(this).compareTo(f(eVar));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Integer.valueOf(j()).equals(Integer.valueOf(eVar.j())) && Integer.valueOf(k()).equals(Integer.valueOf(eVar.k())) && Integer.valueOf(l()).equals(Integer.valueOf(eVar.l()));
    }

    abstract String h();

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(j()), Integer.valueOf(k()), Integer.valueOf(l()));
    }

    public abstract int j();

    abstract int k();

    abstract int l();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(j() + "." + k() + "." + l());
        if (!TextUtils.isEmpty(h())) {
            sb2.append("-" + h());
        }
        return sb2.toString();
    }
}
