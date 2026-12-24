package G7;

import M7.C0860j;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class c extends N7.a {
    public static final Parcelable.Creator<c> CREATOR = new o();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final PendingIntent f3275q;

    public c(PendingIntent pendingIntent) {
        this.f3275q = (PendingIntent) C0860j.l(pendingIntent);
    }

    public PendingIntent i() {
        return this.f3275q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, i(), i10, false);
        N7.c.b(parcel, iA);
    }
}
