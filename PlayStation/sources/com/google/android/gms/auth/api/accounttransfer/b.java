package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.internal.auth.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends m {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final HashMap f26366y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Set f26367q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f26368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList f26369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f26370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private d f26371x;

    static {
        HashMap map = new HashMap();
        f26366y = map;
        map.put("authenticatorData", R7.a.C0109a.r("authenticatorData", 2, f.class));
        map.put(ReactProgressBarViewManager.PROP_PROGRESS, R7.a.C0109a.p(ReactProgressBarViewManager.PROP_PROGRESS, 4, d.class));
    }

    public b() {
        this.f26367q = new HashSet(1);
        this.f26368u = 1;
    }

    @Override // R7.a
    public final /* synthetic */ Map a() {
        return f26366y;
    }

    @Override // R7.a
    protected final Object b(R7.a.C0109a c0109a) {
        int iX = c0109a.x();
        if (iX == 1) {
            return Integer.valueOf(this.f26368u);
        }
        if (iX == 2) {
            return this.f26369v;
        }
        if (iX == 4) {
            return this.f26371x;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + c0109a.x());
    }

    @Override // R7.a
    protected final boolean g(R7.a.C0109a c0109a) {
        return this.f26367q.contains(Integer.valueOf(c0109a.x()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        Set set = this.f26367q;
        if (set.contains(1)) {
            N7.c.k(parcel, 1, this.f26368u);
        }
        if (set.contains(2)) {
            N7.c.w(parcel, 2, this.f26369v, true);
        }
        if (set.contains(3)) {
            N7.c.k(parcel, 3, this.f26370w);
        }
        if (set.contains(4)) {
            N7.c.q(parcel, 4, this.f26371x, i10, true);
        }
        N7.c.b(parcel, iA);
    }

    b(Set set, int i10, ArrayList arrayList, int i11, d dVar) {
        this.f26367q = set;
        this.f26368u = i10;
        this.f26369v = arrayList;
        this.f26370w = i11;
        this.f26371x = dVar;
    }
}
