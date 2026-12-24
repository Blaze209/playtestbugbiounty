package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends androidx.fragment.app.i implements InterfaceC2027i {

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final WeakHashMap f26532z0 = new WeakHashMap();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Map f26533w0 = Collections.synchronizedMap(new p145j0.a());

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f26534x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private Bundle f26535y0;

    public static H0 m2(androidx.fragment.app.j jVar) {
        H0 h10;
        WeakHashMap weakHashMap = f26532z0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(jVar);
        if (weakReference != null && (h10 = (H0) weakReference.get()) != null) {
            return h10;
        }
        try {
            H0 h11 = (H0) jVar.i0().i0("SupportLifecycleFragmentImpl");
            if (h11 == null || h11.z0()) {
                h11 = new H0();
                jVar.i0().n().e(h11, "SupportLifecycleFragmentImpl").h();
            }
            weakHashMap.put(jVar, new WeakReference(h11));
            return h11;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // androidx.fragment.app.i
    public final void G0(int i10, int i11, Intent intent) {
        super.G0(i10, i11, intent);
        Iterator it = this.f26533w0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.i
    public final void L0(Bundle bundle) {
        super.L0(bundle);
        this.f26534x0 = 1;
        this.f26535y0 = bundle;
        for (Map.Entry entry : this.f26533w0.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.i
    public final void Q0() {
        super.Q0();
        this.f26534x0 = 5;
        Iterator it = this.f26533w0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2027i
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.f26533w0.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f26533w0.put(str, lifecycleCallback);
        if (this.f26534x0 > 0) {
            new p028b8.d(Looper.getMainLooper()).post(new G0(this, lifecycleCallback, str));
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2027i
    public final <T extends LifecycleCallback> T g(String str, Class<T> cls) {
        return cls.cast(this.f26533w0.get(str));
    }

    @Override // androidx.fragment.app.i
    public final void g1() {
        super.g1();
        this.f26534x0 = 3;
        Iterator it = this.f26533w0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2027i
    public final /* synthetic */ Activity h() {
        return y();
    }

    @Override // androidx.fragment.app.i
    public final void h1(Bundle bundle) {
        super.h1(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f26533w0.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.i
    public final void i1() {
        super.i1();
        this.f26534x0 = 2;
        Iterator it = this.f26533w0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    @Override // androidx.fragment.app.i
    public final void j1() {
        super.j1();
        this.f26534x0 = 4;
        Iterator it = this.f26533w0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }

    @Override // androidx.fragment.app.i
    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.v(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f26533w0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }
}
