package androidx.core.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1377d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f16376a;

    /* JADX INFO: renamed from: androidx.core.view.d$c */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface c {
        void a(int i10);

        C1377d b();

        void c(Uri uri);

        void d(ClipData clipData);

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$e */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f16384a;

        e(ContentInfo contentInfo) {
            this.f16384a = C1375c.a(p340w0.f.g(contentInfo));
        }

        @Override // androidx.core.view.C1377d.f
        public Uri a() {
            return this.f16384a.getLinkUri();
        }

        @Override // androidx.core.view.C1377d.f
        public ClipData b() {
            return this.f16384a.getClip();
        }

        @Override // androidx.core.view.C1377d.f
        public ContentInfo c() {
            return this.f16384a;
        }

        @Override // androidx.core.view.C1377d.f
        public int g() {
            return this.f16384a.getFlags();
        }

        @Override // androidx.core.view.C1377d.f
        public Bundle getExtras() {
            return this.f16384a.getExtras();
        }

        @Override // androidx.core.view.C1377d.f
        public int j() {
            return this.f16384a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f16384a + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$f */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface f {
        Uri a();

        ClipData b();

        ContentInfo c();

        int g();

        Bundle getExtras();

        int j();
    }

    /* JADX INFO: renamed from: androidx.core.view.d$g */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f16385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f16388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f16389e;

        g(C0211d c0211d) {
            this.f16385a = (ClipData) p340w0.f.g(c0211d.f16379a);
            this.f16386b = p340w0.f.c(c0211d.f16380b, 0, 5, "source");
            this.f16387c = p340w0.f.f(c0211d.f16381c, 1);
            this.f16388d = c0211d.f16382d;
            this.f16389e = c0211d.f16383e;
        }

        @Override // androidx.core.view.C1377d.f
        public Uri a() {
            return this.f16388d;
        }

        @Override // androidx.core.view.C1377d.f
        public ClipData b() {
            return this.f16385a;
        }

        @Override // androidx.core.view.C1377d.f
        public ContentInfo c() {
            return null;
        }

        @Override // androidx.core.view.C1377d.f
        public int g() {
            return this.f16387c;
        }

        @Override // androidx.core.view.C1377d.f
        public Bundle getExtras() {
            return this.f16389e;
        }

        @Override // androidx.core.view.C1377d.f
        public int j() {
            return this.f16386b;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f16385a.getDescription());
            sb2.append(", source=");
            sb2.append(C1377d.j(this.f16386b));
            sb2.append(", flags=");
            sb2.append(C1377d.b(this.f16387c));
            if (this.f16388d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f16388d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f16389e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    C1377d(f fVar) {
        this.f16376a = fVar;
    }

    static ClipData a(ClipDescription clipDescription, List<ClipData.Item> list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            clipData.addItem(list.get(i10));
        }
        return clipData;
    }

    static String b(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static Pair<ClipData, ClipData> h(ClipData clipData, p340w0.g<ClipData.Item> gVar) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            ClipData.Item itemAt = clipData.getItemAt(i10);
            if (gVar.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        if (arrayList == null) {
            return Pair.create(null, clipData);
        }
        return arrayList2 == null ? Pair.create(clipData, null) : Pair.create(a(clipData.getDescription(), arrayList), a(clipData.getDescription(), arrayList2));
    }

    static String j(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static C1377d l(ContentInfo contentInfo) {
        return new C1377d(new e(contentInfo));
    }

    public ClipData c() {
        return this.f16376a.b();
    }

    public Bundle d() {
        return this.f16376a.getExtras();
    }

    public int e() {
        return this.f16376a.g();
    }

    public Uri f() {
        return this.f16376a.a();
    }

    public int g() {
        return this.f16376a.j();
    }

    public Pair<C1377d, C1377d> i(p340w0.g<ClipData.Item> gVar) {
        ClipData clipDataB = this.f16376a.b();
        if (clipDataB.getItemCount() == 1) {
            boolean zTest = gVar.test(clipDataB.getItemAt(0));
            return Pair.create(zTest ? this : null, zTest ? null : this);
        }
        Pair<ClipData, ClipData> pairH = h(clipDataB, gVar);
        if (pairH.first == null) {
            return Pair.create(null, this);
        }
        return pairH.second == null ? Pair.create(this, null) : Pair.create(new a(this).b((ClipData) pairH.first).a(), new a(this).b((ClipData) pairH.second).a());
    }

    public ContentInfo k() {
        ContentInfo contentInfoC = this.f16376a.c();
        Objects.requireNonNull(contentInfoC);
        return C1375c.a(contentInfoC);
    }

    public String toString() {
        return this.f16376a.toString();
    }

    /* JADX INFO: renamed from: androidx.core.view.d$b */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f16378a;

        b(ClipData clipData, int i10) {
            this.f16378a = C1383g.a(clipData, i10);
        }

        @Override // androidx.core.view.C1377d.c
        public void a(int i10) {
            this.f16378a.setFlags(i10);
        }

        @Override // androidx.core.view.C1377d.c
        public C1377d b() {
            return new C1377d(new e(this.f16378a.build()));
        }

        @Override // androidx.core.view.C1377d.c
        public void c(Uri uri) {
            this.f16378a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C1377d.c
        public void d(ClipData clipData) {
            this.f16378a.setClip(clipData);
        }

        @Override // androidx.core.view.C1377d.c
        public void setExtras(Bundle bundle) {
            this.f16378a.setExtras(bundle);
        }

        b(C1377d c1377d) {
            C1387i.a();
            this.f16378a = C1385h.a(c1377d.k());
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class C0211d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f16379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f16382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f16383e;

        C0211d(ClipData clipData, int i10) {
            this.f16379a = clipData;
            this.f16380b = i10;
        }

        @Override // androidx.core.view.C1377d.c
        public void a(int i10) {
            this.f16381c = i10;
        }

        @Override // androidx.core.view.C1377d.c
        public C1377d b() {
            return new C1377d(new g(this));
        }

        @Override // androidx.core.view.C1377d.c
        public void c(Uri uri) {
            this.f16382d = uri;
        }

        @Override // androidx.core.view.C1377d.c
        public void d(ClipData clipData) {
            this.f16379a = clipData;
        }

        @Override // androidx.core.view.C1377d.c
        public void setExtras(Bundle bundle) {
            this.f16383e = bundle;
        }

        C0211d(C1377d c1377d) {
            this.f16379a = c1377d.c();
            this.f16380b = c1377d.g();
            this.f16381c = c1377d.e();
            this.f16382d = c1377d.f();
            this.f16383e = c1377d.d();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$a */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f16377a;

        public a(C1377d c1377d) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f16377a = new b(c1377d);
            } else {
                this.f16377a = new C0211d(c1377d);
            }
        }

        public C1377d a() {
            return this.f16377a.b();
        }

        public a b(ClipData clipData) {
            this.f16377a.d(clipData);
            return this;
        }

        public a c(Bundle bundle) {
            this.f16377a.setExtras(bundle);
            return this;
        }

        public a d(int i10) {
            this.f16377a.a(i10);
            return this;
        }

        public a e(Uri uri) {
            this.f16377a.c(uri);
            return this;
        }

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f16377a = new b(clipData, i10);
            } else {
                this.f16377a = new C0211d(clipData, i10);
            }
        }
    }
}
