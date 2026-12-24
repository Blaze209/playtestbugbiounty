package D3;

import F3.q;
import java.util.List;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<q> f1581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f1582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f1583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f1584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f1586f;

    public d(List<q> list, char c10, double d10, double d11, String str, String str2) {
        this.f1581a = list;
        this.f1582b = c10;
        this.f1583c = d10;
        this.f1584d = d11;
        this.f1585e = str;
        this.f1586f = str2;
    }

    public static int c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<q> a() {
        return this.f1581a;
    }

    public double b() {
        return this.f1584d;
    }

    public int hashCode() {
        return c(this.f1582b, this.f1586f, this.f1585e);
    }
}
