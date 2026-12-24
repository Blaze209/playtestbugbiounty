package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.m;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends m {
    public static final Parcelable.Creator<f> CREATOR = new g();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final HashMap f26379z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Set f26380q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f26381u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private h f26382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f26383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f26384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f26385y;

    static {
        HashMap map = new HashMap();
        f26379z = map;
        map.put("authenticatorInfo", R7.a.C0109a.p("authenticatorInfo", 2, h.class));
        map.put("signature", R7.a.C0109a.t("signature", 3));
        map.put("package", R7.a.C0109a.t("package", 4));
    }

    public f() {
        this.f26380q = new HashSet(3);
        this.f26381u = 1;
    }

    @Override // R7.a
    public final /* synthetic */ Map a() {
        return f26379z;
    }

    @Override // R7.a
    protected final Object b(R7.a.C0109a c0109a) {
        int iX = c0109a.x();
        if (iX == 1) {
            return Integer.valueOf(this.f26381u);
        }
        if (iX == 2) {
            return this.f26382v;
        }
        if (iX == 3) {
            return this.f26383w;
        }
        if (iX == 4) {
            return this.f26384x;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + c0109a.x());
    }

    @Override // R7.a
    protected final boolean g(R7.a.C0109a c0109a) {
        return this.f26380q.contains(Integer.valueOf(c0109a.x()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        Set set = this.f26380q;
        if (set.contains(1)) {
            N7.c.k(parcel, 1, this.f26381u);
        }
        if (set.contains(2)) {
            N7.c.q(parcel, 2, this.f26382v, i10, true);
        }
        if (set.contains(3)) {
            N7.c.s(parcel, 3, this.f26383w, true);
        }
        if (set.contains(4)) {
            N7.c.s(parcel, 4, this.f26384x, true);
        }
        if (set.contains(5)) {
            N7.c.s(parcel, 5, this.f26385y, true);
        }
        N7.c.b(parcel, iA);
    }

    f(Set set, int i10, h hVar, String str, String str2, String str3) {
        this.f26380q = set;
        this.f26381u = i10;
        this.f26382v = hVar;
        this.f26383w = str;
        this.f26384x = str2;
        this.f26385y = str3;
    }
}
