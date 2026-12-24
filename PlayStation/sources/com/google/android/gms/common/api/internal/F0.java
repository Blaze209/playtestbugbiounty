package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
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
public final class F0 extends Fragment implements InterfaceC2027i {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final WeakHashMap f26524w = new WeakHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f26525q = Collections.synchronizedMap(new p145j0.a());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f26526u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Bundle f26527v;

    public static F0 d(Activity activity) {
        F0 f10;
        WeakHashMap weakHashMap = f26524w;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (f10 = (F0) weakReference.get()) != null) {
            return f10;
        }
        try {
            F0 f11 = (F0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (f11 == null || f11.isRemoving()) {
                f11 = new F0();
                activity.getFragmentManager().beginTransaction().add(f11, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(f11));
            return f11;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2027i
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.f26525q.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f26525q.put(str, lifecycleCallback);
        if (this.f26526u > 0) {
            new p028b8.d(Looper.getMainLooper()).post(new E0(this, lifecycleCallback, str));
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f26525q.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2027i
    public final <T extends LifecycleCallback> T g(String str, Class<T> cls) {
        return cls.cast(this.f26525q.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2027i
    public final Activity h() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f26525q.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i10, i11, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26526u = 1;
        this.f26527v = bundle;
        for (Map.Entry entry : this.f26525q.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f26526u = 5;
        Iterator it = this.f26525q.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f26526u = 3;
        Iterator it = this.f26525q.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f26525q.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f26526u = 2;
        Iterator it = this.f26525q.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f26526u = 4;
        Iterator it = this.f26525q.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }
}
