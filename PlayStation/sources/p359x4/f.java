package p359x4;

import android.content.Context;
import java.security.cert.Certificate;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: TrustKitConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f49520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Certificate> f49522c;

    protected f(Set<b> set) {
        this(set, false, null);
    }

    public static f a(Context context, XmlPullParser xmlPullParser) {
        return g.b(context, xmlPullParser);
    }

    private static boolean d(String str, String str2) {
        return str2.endsWith(str) && str2.charAt((str2.length() - str.length()) - 1) == '.';
    }

    public Set<Certificate> b() {
        return this.f49522c;
    }

    public b c(String str) {
        if (!c.d(true).f(str)) {
            throw new IllegalArgumentException("Invalid domain supplied: " + str);
        }
        b bVar = null;
        for (b bVar2 : this.f49520a) {
            if (bVar2.a().equals(str)) {
                return bVar2;
            }
            if (bVar2.e() && d(bVar2.a(), str) && (bVar == null || bVar2.a().length() > bVar.a().length())) {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    public boolean e() {
        return this.f49521b;
    }

    protected f(Set<b> set, boolean z10, Set<Certificate> set2) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (hashSet.contains(bVar.a())) {
                throw new a("Policy contains the same domain defined twice: " + bVar.a());
            }
            hashSet.add(bVar.a());
        }
        this.f49520a = set;
        this.f49521b = z10;
        this.f49522c = set2;
    }
}
