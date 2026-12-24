package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.m;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final HashMap f26386A;
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Set f26387q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f26388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f26389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f26390w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f26391x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PendingIntent f26392y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f26393z;

    static {
        HashMap map = new HashMap();
        f26386A = map;
        map.put("accountType", R7.a.C0109a.t("accountType", 2));
        map.put("status", R7.a.C0109a.s("status", 3));
        map.put("transferBytes", R7.a.C0109a.i("transferBytes", 4));
    }

    public h() {
        this.f26387q = new p145j0.b(3);
        this.f26388u = 1;
    }

    @Override // R7.a
    public final /* synthetic */ Map a() {
        return f26386A;
    }

    @Override // R7.a
    protected final Object b(R7.a.C0109a c0109a) {
        int iX = c0109a.x();
        if (iX == 1) {
            return Integer.valueOf(this.f26388u);
        }
        if (iX == 2) {
            return this.f26389v;
        }
        if (iX == 3) {
            return Integer.valueOf(this.f26390w);
        }
        if (iX == 4) {
            return this.f26391x;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + c0109a.x());
    }

    @Override // R7.a
    protected final boolean g(R7.a.C0109a c0109a) {
        return this.f26387q.contains(Integer.valueOf(c0109a.x()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        Set set = this.f26387q;
        if (set.contains(1)) {
            N7.c.k(parcel, 1, this.f26388u);
        }
        if (set.contains(2)) {
            N7.c.s(parcel, 2, this.f26389v, true);
        }
        if (set.contains(3)) {
            N7.c.k(parcel, 3, this.f26390w);
        }
        if (set.contains(4)) {
            N7.c.f(parcel, 4, this.f26391x, true);
        }
        if (set.contains(5)) {
            N7.c.q(parcel, 5, this.f26392y, i10, true);
        }
        if (set.contains(6)) {
            N7.c.q(parcel, 6, this.f26393z, i10, true);
        }
        N7.c.b(parcel, iA);
    }

    h(Set set, int i10, String str, int i11, byte[] bArr, PendingIntent pendingIntent, a aVar) {
        this.f26387q = set;
        this.f26388u = i10;
        this.f26389v = str;
        this.f26390w = i11;
        this.f26391x = bArr;
        this.f26392y = pendingIntent;
        this.f26393z = aVar;
    }
}
