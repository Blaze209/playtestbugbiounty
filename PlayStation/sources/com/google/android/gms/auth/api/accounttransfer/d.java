package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import com.google.android.gms.internal.auth.m;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends m {
    public static final Parcelable.Creator<d> CREATOR = new e();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final p145j0.a f26372z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26373q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f26374u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f26375v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f26376w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f26377x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f26378y;

    static {
        p145j0.a aVar = new p145j0.a();
        f26372z = aVar;
        aVar.put("registered", R7.a.C0109a.w("registered", 2));
        aVar.put("in_progress", R7.a.C0109a.w("in_progress", 3));
        aVar.put("success", R7.a.C0109a.w("success", 4));
        aVar.put("failed", R7.a.C0109a.w("failed", 5));
        aVar.put("escrowed", R7.a.C0109a.w("escrowed", 6));
    }

    public d() {
        this.f26373q = 1;
    }

    @Override // R7.a
    public final Map a() {
        return f26372z;
    }

    @Override // R7.a
    protected final Object b(R7.a.C0109a c0109a) {
        switch (c0109a.x()) {
            case 1:
                return Integer.valueOf(this.f26373q);
            case 2:
                return this.f26374u;
            case 3:
                return this.f26375v;
            case 4:
                return this.f26376w;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return this.f26377x;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return this.f26378y;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + c0109a.x());
        }
    }

    @Override // R7.a
    protected final boolean g(R7.a.C0109a c0109a) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f26373q);
        N7.c.u(parcel, 2, this.f26374u, false);
        N7.c.u(parcel, 3, this.f26375v, false);
        N7.c.u(parcel, 4, this.f26376w, false);
        N7.c.u(parcel, 5, this.f26377x, false);
        N7.c.u(parcel, 6, this.f26378y, false);
        N7.c.b(parcel, iA);
    }

    d(int i10, List list, List list2, List list3, List list4, List list5) {
        this.f26373q = i10;
        this.f26374u = list;
        this.f26375v = list2;
        this.f26376w = list3;
        this.f26377x = list4;
        this.f26378y = list5;
    }
}
