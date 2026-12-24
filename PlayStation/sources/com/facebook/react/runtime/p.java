package com.facebook.react.runtime;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.InterfaceC2003z;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ReactSurfaceImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements p181l6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<q> f25077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<ReactHostImpl> f25078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p181l6.b f25079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f25080d;

    public p(Context context, String str, Bundle bundle) {
        this(new SurfaceHandlerBinding(str), context);
        this.f25079c.setProps(bundle == null ? new WritableNativeMap() : (NativeMap) Arguments.fromBundle(bundle));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f25079c.setLayoutConstraints(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE), 0, 0, d(context), m(context), h(context));
    }

    private static boolean d(Context context) {
        return com.facebook.react.modules.i18nmanager.a.f().d(context);
    }

    private static float h(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    private static boolean m(Context context) {
        return com.facebook.react.modules.i18nmanager.a.f().i(context);
    }

    public void a(InterfaceC2003z interfaceC2003z) {
        boolean z10 = interfaceC2003z instanceof ReactHostImpl;
        if (z10 && !p068e0.i.a(this.f25078b, null, (ReactHostImpl) interfaceC2003z)) {
            throw new IllegalStateException("This surface is already attached to a host!");
        }
        if (!z10) {
            throw new IllegalArgumentException("ReactSurfaceImpl.attach can only attach to ReactHostImpl.");
        }
    }

    @Override // p181l6.a
    public ViewGroup b() {
        return this.f25077a.get();
    }

    public void c(q qVar) {
        if (!p068e0.i.a(this.f25077a, null, qVar)) {
            throw new IllegalStateException("Trying to call ReactSurface.attachView(), but the view is already attached.");
        }
        this.f25080d = qVar.getContext();
    }

    public Context e() {
        return this.f25080d;
    }

    EventDispatcher f() {
        ReactHostImpl reactHostImpl = this.f25078b.get();
        if (reactHostImpl == null) {
            return null;
        }
        return reactHostImpl.E();
    }

    public String g() {
        return this.f25079c.getModuleName();
    }

    ReactHostImpl i() {
        return this.f25078b.get();
    }

    p181l6.b j() {
        return this.f25079c;
    }

    public int k() {
        return this.f25079c.getSurfaceId();
    }

    boolean l() {
        return this.f25078b.get() != null;
    }

    public boolean n() {
        return this.f25079c.isRunning();
    }

    synchronized void o(int i10, int i11, int i12, int i13) {
        this.f25079c.setLayoutConstraints(i10, i11, i12, i13, d(this.f25080d), m(this.f25080d), h(this.f25080d));
    }

    @Override // p181l6.a
    public p166k6.a<Void> start() {
        if (this.f25077a.get() == null) {
            return C6.d.k(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
        }
        ReactHostImpl reactHostImpl = this.f25078b.get();
        return reactHostImpl == null ? C6.d.k(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached.")) : reactHostImpl.k0(this);
    }

    @Override // p181l6.a
    public p166k6.a<Void> stop() {
        ReactHostImpl reactHostImpl = this.f25078b.get();
        return reactHostImpl == null ? C6.d.k(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached.")) : reactHostImpl.l0(this);
    }

    p(p181l6.b bVar, Context context) {
        this.f25077a = new AtomicReference<>(null);
        this.f25078b = new AtomicReference<>(null);
        this.f25079c = bVar;
        this.f25080d = context;
    }
}
