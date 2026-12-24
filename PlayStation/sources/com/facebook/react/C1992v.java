package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.facebook.react.bridge.Callback;

/* JADX INFO: renamed from: com.facebook.react.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactActivityDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1992v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f25579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p331v6.g f25581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Callback f25582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C2002y f25583e;

    /* JADX INFO: renamed from: com.facebook.react.v$a */
    /* JADX INFO: compiled from: ReactActivityDelegate.java */
    class a extends C2002y {
        a(Activity activity, M m10, String str, Bundle bundle, boolean z10) {
            super(activity, m10, str, bundle, z10);
        }

        @Override // com.facebook.react.C2002y
        protected Z a() {
            Z zD = C1992v.this.d();
            return zD == null ? super.a() : zD;
        }
    }

    public C1992v(ReactActivity reactActivity, String str) {
        this.f25579a = reactActivity;
        this.f25580b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        String strG = g();
        Bundle bundleC = c();
        if (l()) {
            this.f25579a.getWindow().setColorMode(1);
        }
        if (p211n6.b.e()) {
            this.f25583e = new C2002y(h(), i(), strG, bundleC);
        } else {
            this.f25583e = new a(h(), j(), strG, bundleC, k());
        }
        if (strG != null) {
            o(strG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(int i10, String[] strArr, int[] iArr, Object[] objArr) {
        p331v6.g gVar = this.f25581c;
        if (gVar == null || !gVar.onRequestPermissionsResult(i10, strArr, iArr)) {
            return;
        }
        this.f25581c = null;
    }

    public void A() {
        this.f25583e.m();
        Callback callback = this.f25582d;
        if (callback != null) {
            callback.invoke(new Object[0]);
            this.f25582d = null;
        }
    }

    public void B() {
        C2002y c2002y = this.f25583e;
        if (c2002y != null) {
            c2002y.q();
        }
    }

    public void C(boolean z10) {
        this.f25583e.r(z10);
    }

    public void D(String[] strArr, int i10, p331v6.g gVar) {
        this.f25581c = gVar;
        h().requestPermissions(strArr, i10);
    }

    protected Bundle c() {
        return f();
    }

    protected Z d() {
        return null;
    }

    protected Context e() {
        return (Context) p009a6.a.c(this.f25579a);
    }

    protected Bundle f() {
        return null;
    }

    public String g() {
        return this.f25580b;
    }

    protected Activity h() {
        return (Activity) e();
    }

    public InterfaceC2003z i() {
        return ((InterfaceC2001x) h().getApplication()).b();
    }

    protected M j() {
        return ((InterfaceC2001x) h().getApplication()).a();
    }

    protected boolean k() {
        return p211n6.b.i();
    }

    protected boolean l() {
        return false;
    }

    protected void o(String str) {
        this.f25583e.g(str);
        h().setContentView(this.f25583e.e());
    }

    public void p(int i10, int i11, Intent intent) {
        this.f25583e.h(i10, i11, intent, true);
    }

    public boolean q() {
        return this.f25583e.i();
    }

    public void r(Configuration configuration) {
        this.f25583e.j(configuration);
    }

    public void s(Bundle bundle) {
        X6.a.o(0L, "ReactActivityDelegate.onCreate::init", new Runnable() { // from class: com.facebook.react.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f25090q.m();
            }
        });
    }

    public void t() {
        this.f25583e.k();
    }

    public boolean u(int i10, KeyEvent keyEvent) {
        return this.f25583e.n(i10, keyEvent);
    }

    public boolean v(int i10, KeyEvent keyEvent) {
        return this.f25583e.o(i10);
    }

    public boolean w(int i10, KeyEvent keyEvent) {
        return this.f25583e.s(i10, keyEvent);
    }

    public boolean x(Intent intent) {
        return this.f25583e.p(intent);
    }

    public void y() {
        this.f25583e.l();
    }

    public void z(final int i10, final String[] strArr, final int[] iArr) {
        this.f25582d = new Callback() { // from class: com.facebook.react.u
            @Override // com.facebook.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                this.f25091a.n(i10, strArr, iArr, objArr);
            }
        };
    }
}
