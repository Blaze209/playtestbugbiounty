package C1;

import B1.z;
import T8.A;
import T8.AbstractC1093y;
import T8.C1076g;
import T8.C1094z;
import T8.e0;
import Z0.I;
import Z0.a0;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: CmcdData.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final S8.g f1117f = S8.g.g(",");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f1119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f1120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f1121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1122e;

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f1126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AbstractC1093y<String> f1127e;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private String f1131d;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f1128a = -2147483647;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f1129b = -2147483647;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f1130c = -9223372036854775807L;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private AbstractC1093y<String> f1132e = AbstractC1093y.z();

            public b f() {
                return new b(this);
            }

            public a g(int i10) {
                C1774a.a(i10 >= 0 || i10 == -2147483647);
                this.f1128a = i10;
                return this;
            }

            public a h(List<String> list) {
                this.f1132e = AbstractC1093y.v(list);
                return this;
            }

            public a i(long j10) {
                C1774a.a(j10 >= 0 || j10 == -9223372036854775807L);
                this.f1130c = j10;
                return this;
            }

            public a j(String str) {
                this.f1131d = str;
                return this;
            }

            public a k(int i10) {
                C1774a.a(i10 >= 0 || i10 == -2147483647);
                this.f1129b = i10;
                return this;
            }
        }

        public void a(C1076g<String, String> c1076g) {
            ArrayList arrayList = new ArrayList();
            if (this.f1123a != -2147483647) {
                arrayList.add("br=" + this.f1123a);
            }
            if (this.f1124b != -2147483647) {
                arrayList.add("tb=" + this.f1124b);
            }
            if (this.f1125c != -9223372036854775807L) {
                arrayList.add("d=" + this.f1125c);
            }
            if (!TextUtils.isEmpty(this.f1126d)) {
                arrayList.add("ot=" + this.f1126d);
            }
            arrayList.addAll(this.f1127e);
            if (arrayList.isEmpty()) {
                return;
            }
            c1076g.j("CMCD-Object", arrayList);
        }

        private b(a aVar) {
            this.f1123a = aVar.f1128a;
            this.f1124b = aVar.f1129b;
            this.f1125c = aVar.f1130c;
            this.f1126d = aVar.f1131d;
            this.f1127e = aVar.f1132e;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f1137e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f1138f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AbstractC1093y<String> f1139g;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f1143d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f1144e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f1145f;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f1140a = -9223372036854775807L;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f1141b = -2147483647L;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f1142c = -9223372036854775807L;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private AbstractC1093y<String> f1146g = AbstractC1093y.z();

            public c h() {
                return new c(this);
            }

            public a i(long j10) {
                C1774a.a(j10 >= 0 || j10 == -9223372036854775807L);
                this.f1140a = ((j10 + 50) / 100) * 100;
                return this;
            }

            public a j(List<String> list) {
                this.f1146g = AbstractC1093y.v(list);
                return this;
            }

            public a k(long j10) {
                C1774a.a(j10 >= 0 || j10 == -9223372036854775807L);
                this.f1142c = ((j10 + 50) / 100) * 100;
                return this;
            }

            public a l(long j10) {
                C1774a.a(j10 >= 0 || j10 == -2147483647L);
                this.f1141b = ((j10 + 50) / 100) * 100;
                return this;
            }

            public a m(String str) {
                this.f1144e = str == null ? null : Uri.encode(str);
                return this;
            }

            public a n(String str) {
                this.f1145f = str;
                return this;
            }

            public a o(boolean z10) {
                this.f1143d = z10;
                return this;
            }
        }

        public void a(C1076g<String, String> c1076g) {
            ArrayList arrayList = new ArrayList();
            if (this.f1133a != -9223372036854775807L) {
                arrayList.add("bl=" + this.f1133a);
            }
            if (this.f1134b != -2147483647L) {
                arrayList.add("mtp=" + this.f1134b);
            }
            if (this.f1135c != -9223372036854775807L) {
                arrayList.add("dl=" + this.f1135c);
            }
            if (this.f1136d) {
                arrayList.add("su");
            }
            if (!TextUtils.isEmpty(this.f1137e)) {
                arrayList.add(S.K("%s=\"%s\"", "nor", this.f1137e));
            }
            if (!TextUtils.isEmpty(this.f1138f)) {
                arrayList.add(S.K("%s=\"%s\"", "nrr", this.f1138f));
            }
            arrayList.addAll(this.f1139g);
            if (arrayList.isEmpty()) {
                return;
            }
            c1076g.j("CMCD-Request", arrayList);
        }

        private c(a aVar) {
            this.f1133a = aVar.f1140a;
            this.f1134b = aVar.f1141b;
            this.f1135c = aVar.f1142c;
            this.f1136d = aVar.f1143d;
            this.f1137e = aVar.f1144e;
            this.f1138f = aVar.f1145f;
            this.f1139g = aVar.f1146g;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f1150d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f1151e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AbstractC1093y<String> f1152f;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f1153a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f1154b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f1155c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private String f1156d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f1157e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private AbstractC1093y<String> f1158f = AbstractC1093y.z();

            public d g() {
                return new d(this);
            }

            public a h(String str) {
                C1774a.a(str == null || str.length() <= 64);
                this.f1153a = str;
                return this;
            }

            public a i(List<String> list) {
                this.f1158f = AbstractC1093y.v(list);
                return this;
            }

            public a j(float f10) {
                C1774a.a(f10 > 0.0f || f10 == -3.4028235E38f);
                this.f1157e = f10;
                return this;
            }

            public a k(String str) {
                C1774a.a(str == null || str.length() <= 64);
                this.f1154b = str;
                return this;
            }

            public a l(String str) {
                this.f1156d = str;
                return this;
            }

            public a m(String str) {
                this.f1155c = str;
                return this;
            }
        }

        public void a(C1076g<String, String> c1076g) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f1147a)) {
                arrayList.add(S.K("%s=\"%s\"", "cid", this.f1147a));
            }
            if (!TextUtils.isEmpty(this.f1148b)) {
                arrayList.add(S.K("%s=\"%s\"", "sid", this.f1148b));
            }
            if (!TextUtils.isEmpty(this.f1149c)) {
                arrayList.add("sf=" + this.f1149c);
            }
            if (!TextUtils.isEmpty(this.f1150d)) {
                arrayList.add("st=" + this.f1150d);
            }
            float f10 = this.f1151e;
            if (f10 != -3.4028235E38f && f10 != 1.0f) {
                arrayList.add(S.K("%s=%.2f", "pr", Float.valueOf(f10)));
            }
            arrayList.addAll(this.f1152f);
            if (arrayList.isEmpty()) {
                return;
            }
            c1076g.j("CMCD-Session", arrayList);
        }

        private d(a aVar) {
            this.f1147a = aVar.f1153a;
            this.f1148b = aVar.f1154b;
            this.f1149c = aVar.f1155c;
            this.f1150d = aVar.f1156d;
            this.f1151e = aVar.f1157e;
            this.f1152f = aVar.f1158f;
        }
    }

    /* JADX INFO: compiled from: CmcdData.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC1093y<String> f1161c;

        /* JADX INFO: compiled from: CmcdData.java */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f1163b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f1162a = -2147483647;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC1093y<String> f1164c = AbstractC1093y.z();

            public e d() {
                return new e(this);
            }

            public a e(boolean z10) {
                this.f1163b = z10;
                return this;
            }

            public a f(List<String> list) {
                this.f1164c = AbstractC1093y.v(list);
                return this;
            }

            public a g(int i10) {
                C1774a.a(i10 >= 0 || i10 == -2147483647);
                if (i10 != -2147483647) {
                    i10 = ((i10 + 50) / 100) * 100;
                }
                this.f1162a = i10;
                return this;
            }
        }

        public void a(C1076g<String, String> c1076g) {
            ArrayList arrayList = new ArrayList();
            if (this.f1159a != -2147483647) {
                arrayList.add("rtp=" + this.f1159a);
            }
            if (this.f1160b) {
                arrayList.add("bs");
            }
            arrayList.addAll(this.f1161c);
            if (arrayList.isEmpty()) {
                return;
            }
            c1076g.j("CMCD-Status", arrayList);
        }

        private e(a aVar) {
            this.f1159a = aVar.f1162a;
            this.f1160b = aVar.f1163b;
            this.f1161c = aVar.f1164c;
        }
    }

    /* JADX INFO: renamed from: C1.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CmcdData.java */
    public static final class C0018f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Pattern f1165m = Pattern.compile(".*-.*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1.e f1166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z f1167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f1168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f1169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f1170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f1171f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f1172g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f1173h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f1174i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f1175j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f1176k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f1177l;

        public C0018f(C1.e eVar, z zVar, long j10, float f10, String str, boolean z10, boolean z11, boolean z12) {
            C1774a.a(j10 >= 0);
            C1774a.a(f10 == -3.4028235E38f || f10 > 0.0f);
            this.f1166a = eVar;
            this.f1167b = zVar;
            this.f1168c = j10;
            this.f1169d = f10;
            this.f1170e = str;
            this.f1171f = z10;
            this.f1172g = z11;
            this.f1173h = z12;
            this.f1174i = -9223372036854775807L;
        }

        private boolean b() {
            String str = this.f1175j;
            return str != null && str.equals("i");
        }

        public static String c(z zVar) {
            C1774a.a(zVar != null);
            int iK = I.k(zVar.m().f12337n);
            if (iK == -1) {
                iK = I.k(zVar.m().f12336m);
            }
            if (iK == 1) {
                return "a";
            }
            if (iK == 2) {
                return "v";
            }
            return null;
        }

        private void h(List<String> list) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                C1774a.h(f1165m.matcher(S.C1(it.next(), "=")[0]).matches());
            }
        }

        public f a() {
            C1094z<String, String> c1094zC = this.f1166a.f1115c.c();
            e0<String> it = c1094zC.r().iterator();
            while (it.hasNext()) {
                h(c1094zC.get(it.next()));
            }
            int iN = S.n(this.f1167b.m().f12332i, 1000);
            b.a aVar = new b.a();
            if (!b()) {
                if (this.f1166a.a()) {
                    aVar.g(iN);
                }
                if (this.f1166a.q()) {
                    a0 a0VarE = this.f1167b.e();
                    int iMax = this.f1167b.m().f12332i;
                    for (int i10 = 0; i10 < a0VarE.f12075a; i10++) {
                        iMax = Math.max(iMax, a0VarE.c(i10).f12332i);
                    }
                    aVar.k(S.n(iMax, 1000));
                }
                if (this.f1166a.j()) {
                    aVar.i(S.M1(this.f1174i));
                }
            }
            if (this.f1166a.k()) {
                aVar.j(this.f1175j);
            }
            if (c1094zC.m("CMCD-Object")) {
                aVar.h(c1094zC.get("CMCD-Object"));
            }
            c.a aVar2 = new c.a();
            if (!b() && this.f1166a.b()) {
                aVar2.i(S.M1(this.f1168c));
            }
            if (this.f1166a.g() && this.f1167b.a() != -2147483647L) {
                aVar2.l(S.o(this.f1167b.a(), 1000L));
            }
            if (this.f1166a.e()) {
                aVar2.k(S.M1((long) (this.f1168c / this.f1169d)));
            }
            if (this.f1166a.n()) {
                aVar2.o(this.f1172g || this.f1173h);
            }
            if (this.f1166a.h()) {
                aVar2.m(this.f1176k);
            }
            if (this.f1166a.i()) {
                aVar2.n(this.f1177l);
            }
            if (c1094zC.m("CMCD-Request")) {
                aVar2.j(c1094zC.get("CMCD-Request"));
            }
            d.a aVar3 = new d.a();
            if (this.f1166a.d()) {
                aVar3.h(this.f1166a.f1114b);
            }
            if (this.f1166a.m()) {
                aVar3.k(this.f1166a.f1113a);
            }
            if (this.f1166a.p()) {
                aVar3.m(this.f1170e);
            }
            if (this.f1166a.o()) {
                aVar3.l(this.f1171f ? "l" : "v");
            }
            if (this.f1166a.l()) {
                aVar3.j(this.f1169d);
            }
            if (c1094zC.m("CMCD-Session")) {
                aVar3.i(c1094zC.get("CMCD-Session"));
            }
            e.a aVar4 = new e.a();
            if (this.f1166a.f()) {
                aVar4.g(this.f1166a.f1115c.b(iN));
            }
            if (this.f1166a.c()) {
                aVar4.e(this.f1172g);
            }
            if (c1094zC.m("CMCD-Status")) {
                aVar4.f(c1094zC.get("CMCD-Status"));
            }
            return new f(aVar.f(), aVar2.h(), aVar3.g(), aVar4.d(), this.f1166a.f1116d);
        }

        public C0018f d(long j10) {
            C1774a.a(j10 >= 0);
            this.f1174i = j10;
            return this;
        }

        public C0018f e(String str) {
            this.f1176k = str;
            return this;
        }

        public C0018f f(String str) {
            this.f1177l = str;
            return this;
        }

        public C0018f g(String str) {
            this.f1175j = str;
            return this;
        }
    }

    public p085f1.o a(p085f1.o oVar) {
        C1076g<String, String> c1076gC = C1076g.C();
        this.f1118a.a(c1076gC);
        this.f1119b.a(c1076gC);
        this.f1120c.a(c1076gC);
        this.f1121d.a(c1076gC);
        if (this.f1122e != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = c1076gC.asMap().values().iterator();
            while (it.hasNext()) {
                arrayList.addAll((Collection) it.next());
            }
            Collections.sort(arrayList);
            return oVar.a().i(oVar.f32408a.buildUpon().appendQueryParameter("CMCD", f1117f.d(arrayList)).build()).a();
        }
        A.a aVarA = A.a();
        for (String str : c1076gC.i()) {
            List list = c1076gC.get(str);
            Collections.sort(list);
            aVarA.f(str, f1117f.d(list));
        }
        return oVar.g(aVarA.c());
    }

    private f(b bVar, c cVar, d dVar, e eVar, int i10) {
        this.f1118a = bVar;
        this.f1119b = cVar;
        this.f1120c = dVar;
        this.f1121d = eVar;
        this.f1122e = i10;
    }
}
