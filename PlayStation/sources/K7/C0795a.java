package K7;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: K7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0795a extends N7.a {
    public static final Parcelable.Creator<C0795a> CREATOR = new C0798d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Intent f5012q;

    public C0795a(Intent intent) {
        this.f5012q = intent;
    }

    public Intent i() {
        return this.f5012q;
    }

    public String p() {
        String stringExtra = this.f5012q.getStringExtra("google.message_id");
        return stringExtra == null ? this.f5012q.getStringExtra("message_id") : stringExtra;
    }

    final Integer r() {
        if (this.f5012q.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f5012q.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, this.f5012q, i10, false);
        N7.c.b(parcel, iA);
    }
}
