package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends N7.a {
    public static final Parcelable.Creator<b> CREATOR = new s();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    static final Scope[] f26756H = new Scope[0];

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    static final com.google.android.gms.common.c[] f26757I = new com.google.android.gms.common.c[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    Account f26758A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    com.google.android.gms.common.c[] f26759B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    com.google.android.gms.common.c[] f26760C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final boolean f26761D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final int f26762E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f26763F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final String f26764G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26765q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f26766u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f26767v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f26768w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    IBinder f26769x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Scope[] f26770y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Bundle f26771z;

    b(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, com.google.android.gms.common.c[] cVarArr, com.google.android.gms.common.c[] cVarArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f26756H : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        cVarArr = cVarArr == null ? f26757I : cVarArr;
        cVarArr2 = cVarArr2 == null ? f26757I : cVarArr2;
        this.f26765q = i10;
        this.f26766u = i11;
        this.f26767v = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f26768w = "com.google.android.gms";
        } else {
            this.f26768w = str;
        }
        if (i10 < 2) {
            this.f26758A = iBinder != null ? AccountAccessor.o0(IAccountAccessor.Stub.h0(iBinder)) : null;
        } else {
            this.f26769x = iBinder;
            this.f26758A = account;
        }
        this.f26770y = scopeArr;
        this.f26771z = bundle;
        this.f26759B = cVarArr;
        this.f26760C = cVarArr2;
        this.f26761D = z10;
        this.f26762E = i13;
        this.f26763F = z11;
        this.f26764G = str2;
    }

    public final String i() {
        return this.f26764G;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        s.a(this, parcel, i10);
    }
}
