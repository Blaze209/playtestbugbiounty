package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2027i {
    void a(String str, LifecycleCallback lifecycleCallback);

    <T extends LifecycleCallback> T g(String str, Class<T> cls);

    Activity h();

    void startActivityForResult(Intent intent, int i10);
}
