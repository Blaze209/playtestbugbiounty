package androidx.media3.session;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import p037c1.C1774a;

/* JADX INFO: compiled from: SessionTokenImplBase.java */
/* JADX INFO: loaded from: classes.dex */
final class c7 implements b7.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f19111j = p037c1.S.L0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19112k = p037c1.S.L0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f19113l = p037c1.S.L0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f19114m = p037c1.S.L0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f19115n = p037c1.S.L0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19116o = p037c1.S.L0(5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19117p = p037c1.S.L0(6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19118q = p037c1.S.L0(7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19119r = p037c1.S.L0(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f19125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ComponentName f19126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final IBinder f19127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f19128i;

    public c7(int i10, int i11, int i12, int i13, String str, IMediaSession iMediaSession, Bundle bundle) {
        this(i10, i11, i12, i13, (String) C1774a.f(str), "", null, iMediaSession.asBinder(), (Bundle) C1774a.f(bundle));
    }

    @Override // androidx.media3.session.b7.a
    public int a() {
        return this.f19120a;
    }

    @Override // androidx.media3.session.b7.a
    public ComponentName b() {
        return this.f19126g;
    }

    @Override // androidx.media3.session.b7.a
    public Object c() {
        return this.f19127h;
    }

    @Override // androidx.media3.session.b7.a
    public String d() {
        return this.f19125f;
    }

    @Override // androidx.media3.session.b7.a
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c7)) {
            return false;
        }
        c7 c7Var = (c7) obj;
        return this.f19120a == c7Var.f19120a && this.f19121b == c7Var.f19121b && this.f19122c == c7Var.f19122c && this.f19123d == c7Var.f19123d && TextUtils.equals(this.f19124e, c7Var.f19124e) && TextUtils.equals(this.f19125f, c7Var.f19125f) && p037c1.S.f(this.f19126g, c7Var.f19126g) && p037c1.S.f(this.f19127h, c7Var.f19127h);
    }

    @Override // androidx.media3.session.b7.a
    public int f() {
        return this.f19123d;
    }

    @Override // androidx.media3.session.b7.a
    public Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt(f19111j, this.f19120a);
        bundle.putInt(f19112k, this.f19121b);
        bundle.putInt(f19113l, this.f19122c);
        bundle.putString(f19114m, this.f19124e);
        bundle.putString(f19115n, this.f19125f);
        androidx.core.app.h.b(bundle, f19117p, this.f19127h);
        bundle.putParcelable(f19116o, this.f19126g);
        bundle.putBundle(f19118q, this.f19128i);
        bundle.putInt(f19119r, this.f19123d);
        return bundle;
    }

    @Override // androidx.media3.session.b7.a
    public Bundle getExtras() {
        return new Bundle(this.f19128i);
    }

    @Override // androidx.media3.session.b7.a
    public int getType() {
        return this.f19121b;
    }

    public int hashCode() {
        return S8.j.b(Integer.valueOf(this.f19120a), Integer.valueOf(this.f19121b), Integer.valueOf(this.f19122c), Integer.valueOf(this.f19123d), this.f19124e, this.f19125f, this.f19126g, this.f19127h);
    }

    @Override // androidx.media3.session.b7.a
    public String i() {
        return this.f19124e;
    }

    public String toString() {
        return "SessionToken {pkg=" + this.f19124e + " type=" + this.f19121b + " libraryVersion=" + this.f19122c + " interfaceVersion=" + this.f19123d + " service=" + this.f19125f + " IMediaSession=" + this.f19127h + " extras=" + this.f19128i + "}";
    }

    private c7(int i10, int i11, int i12, int i13, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle) {
        this.f19120a = i10;
        this.f19121b = i11;
        this.f19122c = i12;
        this.f19123d = i13;
        this.f19124e = str;
        this.f19125f = str2;
        this.f19126g = componentName;
        this.f19127h = iBinder;
        this.f19128i = bundle;
    }
}
