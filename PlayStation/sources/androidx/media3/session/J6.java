package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: MediaStyleNotificationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class J6 extends androidx.core.app.m.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final C1575m3 f18439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f18441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PendingIntent f18442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f18443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f18444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    PendingIntent f18445k;

    public J6(C1575m3 c1575m3) {
        this.f18439e = c1575m3;
    }

    private RemoteViews o(androidx.core.app.m.a aVar) {
        boolean z10 = aVar.a() == null;
        RemoteViews remoteViews = new RemoteViews(this.f16040a.f15992a.getPackageName(), S6.f18867a);
        IconCompat iconCompatD = aVar.d();
        if (iconCompatD != null) {
            remoteViews.setImageViewResource(Q6.f18835a, iconCompatD.m());
        }
        if (!z10) {
            remoteViews.setOnClickPendingIntent(Q6.f18835a, aVar.a());
        }
        remoteViews.setContentDescription(Q6.f18835a, aVar.h());
        return remoteViews;
    }

    @Override // androidx.core.app.m.i
    public void b(androidx.core.app.l lVar) {
        int i10 = p037c1.S.f22447a;
        if (i10 >= 34 && this.f18443i != null) {
            H6.c(lVar.a(), H6.b(I6.a(H6.a(), this.f18443i, this.f18444j, this.f18445k), this.f18441g, this.f18439e));
            return;
        }
        if (i10 < 21) {
            if (this.f18440f) {
                lVar.a().setOngoing(true);
            }
        } else {
            H6.c(lVar.a(), H6.b(H6.a(), this.f18441g, this.f18439e));
            Bundle bundle = new Bundle();
            bundle.putBundle("androidx.media3.session", this.f18439e.n().j());
            lVar.a().addExtras(bundle);
        }
    }

    @Override // androidx.core.app.m.i
    public RemoteViews i(androidx.core.app.l lVar) {
        if (p037c1.S.f22447a >= 21) {
            return null;
        }
        return m();
    }

    @Override // androidx.core.app.m.i
    public RemoteViews j(androidx.core.app.l lVar) {
        if (p037c1.S.f22447a >= 21) {
            return null;
        }
        return n();
    }

    RemoteViews m() {
        int iMin = Math.min(this.f16040a.f15993b.size(), 5);
        RemoteViews remoteViewsC = c(false, p(iMin), false);
        remoteViewsC.removeAllViews(Q6.f18838d);
        if (iMin > 0) {
            for (int i10 = 0; i10 < iMin; i10++) {
                remoteViewsC.addView(Q6.f18838d, o(this.f16040a.f15993b.get(i10)));
            }
        }
        if (this.f18440f) {
            remoteViewsC.setViewVisibility(Q6.f18836b, 0);
            remoteViewsC.setInt(Q6.f18836b, "setAlpha", this.f16040a.f15992a.getResources().getInteger(R6.f18853a));
            remoteViewsC.setOnClickPendingIntent(Q6.f18836b, this.f18442h);
        } else {
            remoteViewsC.setViewVisibility(Q6.f18836b, 8);
        }
        return remoteViewsC;
    }

    RemoteViews n() {
        RemoteViews remoteViewsC = c(false, q(), true);
        int size = this.f16040a.f15993b.size();
        int[] iArr = this.f18441g;
        if (iArr != null) {
            int iMin = Math.min(iArr.length, 3);
            remoteViewsC.removeAllViews(Q6.f18838d);
            if (iMin > 0) {
                for (int i10 = 0; i10 < iMin; i10++) {
                    if (i10 >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i10), Integer.valueOf(size - 1)));
                    }
                    remoteViewsC.addView(Q6.f18838d, o(this.f16040a.f15993b.get(iArr[i10])));
                }
            }
        }
        if (this.f18440f) {
            remoteViewsC.setViewVisibility(Q6.f18837c, 8);
            remoteViewsC.setViewVisibility(Q6.f18836b, 0);
            remoteViewsC.setOnClickPendingIntent(Q6.f18836b, this.f18442h);
            remoteViewsC.setInt(Q6.f18836b, "setAlpha", this.f16040a.f15992a.getResources().getInteger(R6.f18853a));
        } else {
            remoteViewsC.setViewVisibility(Q6.f18837c, 0);
            remoteViewsC.setViewVisibility(Q6.f18836b, 8);
        }
        return remoteViewsC;
    }

    int p(int i10) {
        return i10 <= 3 ? S6.f18869c : S6.f18868b;
    }

    int q() {
        return S6.f18870d;
    }

    public J6 r(PendingIntent pendingIntent) {
        this.f18442h = pendingIntent;
        return this;
    }

    public J6 s(int... iArr) {
        this.f18441g = iArr;
        return this;
    }
}
