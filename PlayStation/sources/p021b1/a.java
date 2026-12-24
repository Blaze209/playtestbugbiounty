package p021b1;

import S8.j;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: Cue.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f21746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f21747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f21748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f21749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f21753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f21755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f21756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f21758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f21759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f21760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f21761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f21762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Deprecated
    public static final a f21737r = new b().o("").a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f21738s = S.L0(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f21739t = S.L0(17);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f21740u = S.L0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f21741v = S.L0(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f21742w = S.L0(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f21743x = S.L0(18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f21744y = S.L0(4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f21745z = S.L0(5);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f21726A = S.L0(6);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f21727B = S.L0(7);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f21728C = S.L0(8);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f21729D = S.L0(9);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f21730E = S.L0(10);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f21731F = S.L0(11);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f21732G = S.L0(12);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f21733H = S.L0(13);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f21734I = S.L0(14);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f21735J = S.L0(15);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f21736K = S.L0(16);

    /* JADX INFO: compiled from: Cue.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f21763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f21764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f21765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f21766d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f21767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f21768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f21769g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f21770h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f21771i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f21772j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f21773k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f21774l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f21775m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f21776n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f21777o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f21778p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f21779q;

        public a a() {
            return new a(this.f21763a, this.f21765c, this.f21766d, this.f21764b, this.f21767e, this.f21768f, this.f21769g, this.f21770h, this.f21771i, this.f21772j, this.f21773k, this.f21774l, this.f21775m, this.f21776n, this.f21777o, this.f21778p, this.f21779q);
        }

        public b b() {
            this.f21776n = false;
            return this;
        }

        public int c() {
            return this.f21769g;
        }

        public int d() {
            return this.f21771i;
        }

        public CharSequence e() {
            return this.f21763a;
        }

        public b f(Bitmap bitmap) {
            this.f21764b = bitmap;
            return this;
        }

        public b g(float f10) {
            this.f21775m = f10;
            return this;
        }

        public b h(float f10, int i10) {
            this.f21767e = f10;
            this.f21768f = i10;
            return this;
        }

        public b i(int i10) {
            this.f21769g = i10;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f21766d = alignment;
            return this;
        }

        public b k(float f10) {
            this.f21770h = f10;
            return this;
        }

        public b l(int i10) {
            this.f21771i = i10;
            return this;
        }

        public b m(float f10) {
            this.f21779q = f10;
            return this;
        }

        public b n(float f10) {
            this.f21774l = f10;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f21763a = charSequence;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f21765c = alignment;
            return this;
        }

        public b q(float f10, int i10) {
            this.f21773k = f10;
            this.f21772j = i10;
            return this;
        }

        public b r(int i10) {
            this.f21778p = i10;
            return this;
        }

        public b s(int i10) {
            this.f21777o = i10;
            this.f21776n = true;
            return this;
        }

        public b() {
            this.f21763a = null;
            this.f21764b = null;
            this.f21765c = null;
            this.f21766d = null;
            this.f21767e = -3.4028235E38f;
            this.f21768f = Integer.MIN_VALUE;
            this.f21769g = Integer.MIN_VALUE;
            this.f21770h = -3.4028235E38f;
            this.f21771i = Integer.MIN_VALUE;
            this.f21772j = Integer.MIN_VALUE;
            this.f21773k = -3.4028235E38f;
            this.f21774l = -3.4028235E38f;
            this.f21775m = -3.4028235E38f;
            this.f21776n = false;
            this.f21777o = -16777216;
            this.f21778p = Integer.MIN_VALUE;
        }

        private b(a aVar) {
            this.f21763a = aVar.f21746a;
            this.f21764b = aVar.f21749d;
            this.f21765c = aVar.f21747b;
            this.f21766d = aVar.f21748c;
            this.f21767e = aVar.f21750e;
            this.f21768f = aVar.f21751f;
            this.f21769g = aVar.f21752g;
            this.f21770h = aVar.f21753h;
            this.f21771i = aVar.f21754i;
            this.f21772j = aVar.f21759n;
            this.f21773k = aVar.f21760o;
            this.f21774l = aVar.f21755j;
            this.f21775m = aVar.f21756k;
            this.f21776n = aVar.f21757l;
            this.f21777o = aVar.f21758m;
            this.f21778p = aVar.f21761p;
            this.f21779q = aVar.f21762q;
        }
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f21738s);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f21739t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    e.c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f21740u);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f21741v);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f21742w);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f21743x);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f21744y;
        if (bundle.containsKey(str)) {
            String str2 = f21745z;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f21726A;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = f21727B;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = f21728C;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = f21730E;
        if (bundle.containsKey(str6)) {
            String str7 = f21729D;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f21731F;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = f21732G;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = f21733H;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f21734I, false)) {
            bVar.b();
        }
        String str11 = f21735J;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = f21736K;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        return bVar.a();
    }

    private Bundle d() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f21746a;
        if (charSequence != null) {
            bundle.putCharSequence(f21738s, charSequence);
            CharSequence charSequence2 = this.f21746a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListA = e.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(f21739t, arrayListA);
                }
            }
        }
        bundle.putSerializable(f21740u, this.f21747b);
        bundle.putSerializable(f21741v, this.f21748c);
        bundle.putFloat(f21744y, this.f21750e);
        bundle.putInt(f21745z, this.f21751f);
        bundle.putInt(f21726A, this.f21752g);
        bundle.putFloat(f21727B, this.f21753h);
        bundle.putInt(f21728C, this.f21754i);
        bundle.putInt(f21729D, this.f21759n);
        bundle.putFloat(f21730E, this.f21760o);
        bundle.putFloat(f21731F, this.f21755j);
        bundle.putFloat(f21732G, this.f21756k);
        bundle.putBoolean(f21734I, this.f21757l);
        bundle.putInt(f21733H, this.f21758m);
        bundle.putInt(f21735J, this.f21761p);
        bundle.putFloat(f21736K, this.f21762q);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle c() {
        Bundle bundleD = d();
        Bitmap bitmap = this.f21749d;
        if (bitmap != null) {
            bundleD.putParcelable(f21742w, bitmap);
        }
        return bundleD;
    }

    public Bundle e() {
        Bundle bundleD = d();
        if (this.f21749d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1774a.h(this.f21749d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleD.putByteArray(f21743x, byteArrayOutputStream.toByteArray());
        }
        return bundleD;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.f21746a, aVar.f21746a) && this.f21747b == aVar.f21747b && this.f21748c == aVar.f21748c && ((bitmap = this.f21749d) != null ? !((bitmap2 = aVar.f21749d) == null || !bitmap.sameAs(bitmap2)) : aVar.f21749d == null) && this.f21750e == aVar.f21750e && this.f21751f == aVar.f21751f && this.f21752g == aVar.f21752g && this.f21753h == aVar.f21753h && this.f21754i == aVar.f21754i && this.f21755j == aVar.f21755j && this.f21756k == aVar.f21756k && this.f21757l == aVar.f21757l && this.f21758m == aVar.f21758m && this.f21759n == aVar.f21759n && this.f21760o == aVar.f21760o && this.f21761p == aVar.f21761p && this.f21762q == aVar.f21762q;
    }

    public int hashCode() {
        return j.b(this.f21746a, this.f21747b, this.f21748c, this.f21749d, Float.valueOf(this.f21750e), Integer.valueOf(this.f21751f), Integer.valueOf(this.f21752g), Float.valueOf(this.f21753h), Integer.valueOf(this.f21754i), Float.valueOf(this.f21755j), Float.valueOf(this.f21756k), Boolean.valueOf(this.f21757l), Integer.valueOf(this.f21758m), Integer.valueOf(this.f21759n), Float.valueOf(this.f21760o), Integer.valueOf(this.f21761p), Float.valueOf(this.f21762q));
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            C1774a.f(bitmap);
        } else {
            C1774a.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f21746a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f21746a = charSequence.toString();
        } else {
            this.f21746a = null;
        }
        this.f21747b = alignment;
        this.f21748c = alignment2;
        this.f21749d = bitmap;
        this.f21750e = f10;
        this.f21751f = i10;
        this.f21752g = i11;
        this.f21753h = f11;
        this.f21754i = i12;
        this.f21755j = f13;
        this.f21756k = f14;
        this.f21757l = z10;
        this.f21758m = i14;
        this.f21759n = i13;
        this.f21760o = f12;
        this.f21761p = i15;
        this.f21762q = f15;
    }
}
