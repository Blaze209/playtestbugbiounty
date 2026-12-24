package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC2030l implements L7.a.f, ServiceConnection {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private IBinder f26631A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f26632B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f26633C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f26634D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f26635q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f26636u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ComponentName f26637v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Context f26638w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final InterfaceC2021f f26639x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Handler f26640y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final InterfaceC2031m f26641z;

    private final void f() {
        if (Thread.currentThread() != this.f26640y.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    @Override // L7.a.f
    public final void a() {
        f();
        String.valueOf(this.f26631A);
        try {
            this.f26638w.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.f26632B = false;
        this.f26631A = null;
    }

    final /* synthetic */ void c() {
        this.f26632B = false;
        this.f26631A = null;
        this.f26639x.Z(1);
    }

    final /* synthetic */ void d(IBinder iBinder) {
        this.f26632B = false;
        this.f26631A = iBinder;
        String.valueOf(iBinder);
        this.f26639x.o0(new Bundle());
    }

    public final void e(String str) {
        this.f26634D = str;
    }

    @Override // L7.a.f
    public final boolean g() {
        f();
        return this.f26631A != null;
    }

    @Override // L7.a.f
    public final Set<Scope> h() {
        return Collections.emptySet();
    }

    @Override // L7.a.f
    public final void j(String str) {
        f();
        this.f26633C = str;
        a();
    }

    @Override // L7.a.f
    public final boolean k() {
        f();
        return this.f26632B;
    }

    @Override // L7.a.f
    public final String l() {
        String str = this.f26635q;
        if (str != null) {
            return str;
        }
        C0860j.l(this.f26637v);
        return this.f26637v.getPackageName();
    }

    @Override // L7.a.f
    public final void m(com.google.android.gms.common.internal.a.c cVar) {
        f();
        String.valueOf(this.f26631A);
        if (g()) {
            try {
                j("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f26637v;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f26635q).setAction(this.f26636u);
            }
            boolean zBindService = this.f26638w.bindService(intent, this, com.google.android.gms.common.internal.d.a());
            this.f26632B = zBindService;
            if (!zBindService) {
                this.f26631A = null;
                this.f26641z.h0(new com.google.android.gms.common.a(16));
            }
            String.valueOf(this.f26631A);
        } catch (SecurityException e10) {
            this.f26632B = false;
            this.f26631A = null;
            throw e10;
        }
    }

    @Override // L7.a.f
    public final boolean o() {
        return false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.f26640y.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f26592q.d(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f26640y.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f26586q.c();
            }
        });
    }

    @Override // L7.a.f
    public final int p() {
        return 0;
    }

    @Override // L7.a.f
    public final com.google.android.gms.common.c[] q() {
        return new com.google.android.gms.common.c[0];
    }

    @Override // L7.a.f
    public final String r() {
        return this.f26633C;
    }

    @Override // L7.a.f
    public final boolean s() {
        return false;
    }

    @Override // L7.a.f
    public final void n(com.google.android.gms.common.internal.a.e eVar) {
    }

    @Override // L7.a.f
    public final void i(IAccountAccessor iAccountAccessor, Set<Scope> set) {
    }
}
