package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;

/* JADX INFO: renamed from: com.facebook.react.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2002y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f26096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Z f26097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f26099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.react.devsupport.C f26100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private M f26101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC2003z f26102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p181l6.a f26103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26104i;

    public C2002y(Activity activity, InterfaceC2003z interfaceC2003z, String str, Bundle bundle) {
        this.f26104i = p211n6.b.i();
        this.f26096a = activity;
        this.f26098c = str;
        this.f26099d = bundle;
        this.f26100e = new com.facebook.react.devsupport.C();
        this.f26102g = interfaceC2003z;
    }

    private p151j6.d b() {
        InterfaceC2003z interfaceC2003z;
        if (p211n6.b.e() && (interfaceC2003z = this.f26102g) != null && interfaceC2003z.q() != null) {
            return this.f26102g.q();
        }
        if (!d().w() || d().p() == null) {
            return null;
        }
        return d().p().E();
    }

    private M d() {
        return this.f26101f;
    }

    protected Z a() {
        Z z10 = new Z(this.f26096a);
        z10.setIsFabric(f());
        return z10;
    }

    public I c() {
        return d().p();
    }

    public Z e() {
        if (!p211n6.b.e()) {
            return this.f26097b;
        }
        p181l6.a aVar = this.f26103h;
        if (aVar != null) {
            return (Z) aVar.b();
        }
        return null;
    }

    protected boolean f() {
        return this.f26104i;
    }

    public void g(String str) {
        if (p211n6.b.e()) {
            if (this.f26103h == null) {
                this.f26103h = this.f26102g.k(this.f26096a, str, this.f26099d);
            }
            this.f26103h.start();
        } else {
            if (this.f26097b != null) {
                throw new IllegalStateException("Cannot loadApp while app is already running.");
            }
            Z zA = a();
            this.f26097b = zA;
            zA.u(d().p(), str, this.f26099d);
        }
    }

    public void h(int i10, int i11, Intent intent, boolean z10) {
        if (p211n6.b.e()) {
            this.f26102g.onActivityResult(this.f26096a, i10, i11, intent);
        } else if (d().w() && z10) {
            d().p().a0(this.f26096a, i10, i11, intent);
        }
    }

    public boolean i() {
        if (p211n6.b.e()) {
            this.f26102g.a();
            return true;
        }
        if (!d().w()) {
            return false;
        }
        d().p().b0();
        return true;
    }

    public void j(Configuration configuration) {
        if (p211n6.b.e()) {
            this.f26102g.l((Context) p009a6.a.c(this.f26096a));
        } else if (d().w()) {
            c().c0((Context) p009a6.a.c(this.f26096a), configuration);
        }
    }

    public void k() {
        t();
        if (p211n6.b.e()) {
            this.f26102g.p(this.f26096a);
        } else if (d().w()) {
            d().p().e0(this.f26096a);
        }
    }

    public void l() {
        if (p211n6.b.e()) {
            this.f26102g.n(this.f26096a);
        } else if (d().w()) {
            d().p().g0(this.f26096a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void m() {
        if (!(this.f26096a instanceof p331v6.a)) {
            throw new ClassCastException("Host Activity does not implement DefaultHardwareBackBtnHandler");
        }
        if (p211n6.b.e()) {
            InterfaceC2003z interfaceC2003z = this.f26102g;
            Activity activity = this.f26096a;
            interfaceC2003z.m(activity, (p331v6.a) activity);
        } else if (d().w()) {
            I iP = d().p();
            Activity activity2 = this.f26096a;
            iP.i0(activity2, (p331v6.a) activity2);
        }
    }

    public boolean n(int i10, KeyEvent keyEvent) {
        InterfaceC2003z interfaceC2003z;
        if (i10 != 90) {
            return false;
        }
        if ((!p211n6.b.e() || (interfaceC2003z = this.f26102g) == null || interfaceC2003z.q() == null) && !(d().w() && d().v())) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    public boolean o(int i10) {
        InterfaceC2003z interfaceC2003z;
        if (i10 != 90) {
            return false;
        }
        if (!p211n6.b.e() || (interfaceC2003z = this.f26102g) == null) {
            if (!d().w() || !d().v()) {
                return false;
            }
            d().p().w0();
            return true;
        }
        p151j6.d dVarQ = interfaceC2003z.q();
        if (dVarQ == null || (dVarQ instanceof com.facebook.react.devsupport.W)) {
            return false;
        }
        dVarQ.D();
        return true;
    }

    public boolean p(Intent intent) {
        if (p211n6.b.e()) {
            this.f26102g.onNewIntent(intent);
            return true;
        }
        if (!d().w()) {
            return false;
        }
        d().p().k0(intent);
        return true;
    }

    public void q() {
        if (p211n6.b.e()) {
            this.f26102g.r(this.f26096a);
        } else if (d().w()) {
            d().p().l0(this.f26096a);
        }
    }

    public void r(boolean z10) {
        if (p211n6.b.e()) {
            this.f26102g.onWindowFocusChange(z10);
        } else if (d().w()) {
            d().p().m0(z10);
        }
    }

    public boolean s(int i10, KeyEvent keyEvent) {
        p151j6.d dVarB = b();
        if (dVarB != null && !(dVarB instanceof com.facebook.react.devsupport.W)) {
            if (i10 == 82) {
                dVarB.D();
                return true;
            }
            if (((com.facebook.react.devsupport.C) p009a6.a.c(this.f26100e)).b(i10, this.f26096a.getCurrentFocus())) {
                dVarB.s();
                return true;
            }
        }
        return false;
    }

    public void t() {
        if (p211n6.b.e()) {
            p181l6.a aVar = this.f26103h;
            if (aVar != null) {
                aVar.stop();
                this.f26103h = null;
                return;
            }
            return;
        }
        Z z10 = this.f26097b;
        if (z10 != null) {
            z10.v();
            this.f26097b = null;
        }
    }

    public C2002y(Activity activity, M m10, String str, Bundle bundle, boolean z10) {
        p211n6.b.i();
        this.f26104i = z10;
        this.f26096a = activity;
        this.f26098c = str;
        this.f26099d = bundle;
        this.f26100e = new com.facebook.react.devsupport.C();
        this.f26101f = m10;
    }
}
