package P7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class e extends N7.a {
    public static final Parcelable.Creator<e> CREATOR = new j();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final PendingIntent f7138q;

    public e(PendingIntent pendingIntent) {
        this.f7138q = pendingIntent;
    }

    public PendingIntent i() {
        return this.f7138q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, i(), i10, false);
        N7.c.b(parcel, iA);
    }
}
