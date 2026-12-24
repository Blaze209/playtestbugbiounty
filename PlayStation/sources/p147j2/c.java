package p147j2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p021b1.a;
import p037c1.C1774a;

/* JADX INFO: compiled from: TtmlNode.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f37541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f37542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f37545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<String, Integer> f37546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap<String, Integer> f37547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<c> f37548m;

    private c(String str, String str2, long j10, long j11, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f37536a = str;
        this.f37537b = str2;
        this.f37544i = str4;
        this.f37541f = gVar;
        this.f37542g = strArr;
        this.f37538c = str2 != null;
        this.f37539d = j10;
        this.f37540e = j11;
        this.f37543h = (String) C1774a.f(str3);
        this.f37545j = cVar;
        this.f37546k = new HashMap<>();
        this.f37547l = new HashMap<>();
    }

    private void b(Map<String, g> map, a.b bVar, int i10, int i11, int i12) {
        g gVarF = f.f(this.f37541f, this.f37542g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, i10, i11, gVarF, this.f37545j, map, i12);
            if ("p".equals(this.f37536a)) {
                if (gVarF.k() != Float.MAX_VALUE) {
                    bVar.m((gVarF.k() * (-90.0f)) / 100.0f);
                }
                if (gVarF.m() != null) {
                    bVar.p(gVarF.m());
                }
                if (gVarF.h() != null) {
                    bVar.j(gVarF.h());
                }
            }
        }
    }

    public static c c(String str, long j10, long j11, g gVar, String[] strArr, String str2, String str3, c cVar) {
        return new c(str, null, j10, j11, gVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet<Long> treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f37536a);
        boolean zEquals2 = "div".equals(this.f37536a);
        if (z10 || zEquals || (zEquals2 && this.f37544i != null)) {
            long j10 = this.f37539d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f37540e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f37548m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f37548m.size(); i10++) {
            this.f37548m.get(i10).i(treeSet, z10 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map<String, a.b> map) {
        if (!map.containsKey(str)) {
            a.b bVar = new a.b();
            bVar.o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) C1774a.f(map.get(str).e());
    }

    private void n(long j10, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f37543h)) {
            str = this.f37543h;
        }
        if (m(j10) && "div".equals(this.f37536a) && this.f37544i != null) {
            list.add(new Pair<>(str, this.f37544i));
            return;
        }
        for (int i10 = 0; i10 < g(); i10++) {
            f(i10).n(j10, str, list);
        }
    }

    private void o(long j10, Map<String, g> map, Map<String, e> map2, String str, Map<String, a.b> map3) {
        int i10;
        if (m(j10)) {
            String str2 = "".equals(this.f37543h) ? str : this.f37543h;
            Iterator<Map.Entry<String, Integer>> it = this.f37547l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f37546k.containsKey(key) ? this.f37546k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (a.b) C1774a.f(map3.get(key)), iIntValue, iIntValue2, ((e) C1774a.f(map2.get(str2))).f37572j);
                }
            }
            for (i10 = 0; i10 < g(); i10++) {
                f(i10).o(j10, map, map2, str2, map3);
            }
        }
    }

    private void p(long j10, boolean z10, String str, Map<String, a.b> map) {
        this.f37546k.clear();
        this.f37547l.clear();
        if ("metadata".equals(this.f37536a)) {
            return;
        }
        if (!"".equals(this.f37543h)) {
            str = this.f37543h;
        }
        if (this.f37538c && z10) {
            k(str, map).append((CharSequence) C1774a.f(this.f37537b));
            return;
        }
        if ("br".equals(this.f37536a) && z10) {
            k(str, map).append('\n');
            return;
        }
        if (m(j10)) {
            for (Map.Entry<String, a.b> entry : map.entrySet()) {
                this.f37546k.put(entry.getKey(), Integer.valueOf(((CharSequence) C1774a.f(entry.getValue().e())).length()));
            }
            boolean zEquals = "p".equals(this.f37536a);
            for (int i10 = 0; i10 < g(); i10++) {
                f(i10).p(j10, z10 || zEquals, str, map);
            }
            if (zEquals) {
                f.c(k(str, map));
            }
            for (Map.Entry<String, a.b> entry2 : map.entrySet()) {
                this.f37547l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C1774a.f(entry2.getValue().e())).length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f37548m == null) {
            this.f37548m = new ArrayList();
        }
        this.f37548m.add(cVar);
    }

    public c f(int i10) {
        List<c> list = this.f37548m;
        if (list != null) {
            return list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<c> list = this.f37548m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<a> h(long j10, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        n(j10, this.f37543h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j10, false, this.f37543h, treeMap);
        o(j10, map, map2, this.f37543h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) C1774a.f(map2.get(pair.first));
                arrayList2.add(new a.b().f(bitmapDecodeByteArray).k(eVar.f37564b).l(0).h(eVar.f37565c, 0).i(eVar.f37567e).n(eVar.f37568f).g(eVar.f37569g).r(eVar.f37572j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) C1774a.f(map2.get(entry.getKey()));
            a.b bVar = (a.b) entry.getValue();
            e((SpannableStringBuilder) C1774a.f(bVar.e()));
            bVar.h(eVar2.f37565c, eVar2.f37566d);
            bVar.i(eVar2.f37567e);
            bVar.k(eVar2.f37564b);
            bVar.n(eVar2.f37568f);
            bVar.q(eVar2.f37571i, eVar2.f37570h);
            bVar.r(eVar2.f37572j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f37542g;
    }

    public boolean m(long j10) {
        long j11 = this.f37539d;
        return (j11 == -9223372036854775807L && this.f37540e == -9223372036854775807L) || (j11 <= j10 && this.f37540e == -9223372036854775807L) || ((j11 == -9223372036854775807L && j10 < this.f37540e) || (j11 <= j10 && j10 < this.f37540e));
    }
}
