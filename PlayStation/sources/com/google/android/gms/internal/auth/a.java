package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IBinder f26978q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f26979u;

    protected a(IBinder iBinder, String str) {
        this.f26978q = iBinder;
        this.f26979u = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f26978q;
    }
}
