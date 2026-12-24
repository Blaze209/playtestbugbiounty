package p251q1;

import Z0.C1271o;
import Z0.C1276u;
import Z0.T;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsMultivariantPlaylist.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f44681n = new g("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Uri> f44682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<b> f44683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<a> f44684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<a> f44685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<a> f44686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<a> f44687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1276u f44688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<C1276u> f44689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map<String, String> f44690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<C1271o> f44691m;

    /* JADX INFO: compiled from: HlsMultivariantPlaylist.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f44692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1276u f44693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f44694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f44695d;

        public a(Uri uri, C1276u c1276u, String str, String str2) {
            this.f44692a = uri;
            this.f44693b = c1276u;
            this.f44694c = str;
            this.f44695d = str2;
        }
    }

    /* JADX INFO: compiled from: HlsMultivariantPlaylist.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f44696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1276u f44697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f44698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f44699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f44700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f44701f;

        public b(Uri uri, C1276u c1276u, String str, String str2, String str3, String str4) {
            this.f44696a = uri;
            this.f44697b = c1276u;
            this.f44698c = str;
            this.f44699d = str2;
            this.f44700e = str3;
            this.f44701f = str4;
        }

        public static b b(Uri uri) {
            return new b(uri, new C1276u.b().a0("0").Q("application/x-mpegURL").K(), null, null, null, null);
        }

        public b a(C1276u c1276u) {
            return new b(this.f44696a, c1276u, this.f44698c, this.f44699d, this.f44700e, this.f44701f);
        }
    }

    public g(String str, List<String> list, List<b> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, C1276u c1276u, List<C1276u> list7, boolean z10, Map<String, String> map, List<C1271o> list8) {
        super(str, list, z10);
        this.f44682d = Collections.unmodifiableList(f(list2, list3, list4, list5, list6));
        this.f44683e = Collections.unmodifiableList(list2);
        this.f44684f = Collections.unmodifiableList(list3);
        this.f44685g = Collections.unmodifiableList(list4);
        this.f44686h = Collections.unmodifiableList(list5);
        this.f44687i = Collections.unmodifiableList(list6);
        this.f44688j = c1276u;
        this.f44689k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f44690l = Collections.unmodifiableMap(map);
        this.f44691m = Collections.unmodifiableList(list8);
    }

    private static void b(List<a> list, List<Uri> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = list.get(i10).f44692a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static <T> List<T> d(List<T> list, int i10, List<T> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            T t10 = list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                T t11 = list2.get(i12);
                if (t11.f11981u == i10 && t11.f11982v == i11) {
                    arrayList.add(t10);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static g e(String str) {
        return new g("", Collections.emptyList(), Collections.singletonList(b.b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    private static List<Uri> f(List<b> list, List<a> list2, List<a> list3, List<a> list4, List<a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = list.get(i10).f44696a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list2, arrayList);
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        return arrayList;
    }

    @Override // p311u1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g a(List<T> list) {
        return new g(this.f44702a, this.f44703b, d(this.f44683e, 0, list), Collections.emptyList(), d(this.f44685g, 1, list), d(this.f44686h, 2, list), Collections.emptyList(), this.f44688j, this.f44689k, this.f44704c, this.f44690l, this.f44691m);
    }
}
