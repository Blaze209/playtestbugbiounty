package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final InterfaceC2027i f26541q;

    protected LifecycleCallback(InterfaceC2027i interfaceC2027i) {
        this.f26541q = interfaceC2027i;
    }

    public static InterfaceC2027i c(Activity activity) {
        return d(new C2025h(activity));
    }

    protected static InterfaceC2027i d(C2025h c2025h) {
        if (c2025h.d()) {
            return H0.m2(c2025h.b());
        }
        if (c2025h.c()) {
            return F0.d(c2025h.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @Keep
    private static InterfaceC2027i getChimeraLifecycleFragmentImpl(C2025h c2025h) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public Activity b() {
        Activity activityH = this.f26541q.h();
        C0860j.l(activityH);
        return activityH;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void e(int i10, int i11, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
