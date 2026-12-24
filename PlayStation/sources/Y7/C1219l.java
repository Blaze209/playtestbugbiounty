package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1219l implements Parcelable {
    public static final Parcelable.Creator<C1219l> CREATOR = new s0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1206a f11215q;

    /* JADX INFO: renamed from: Y7.l$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class a extends Exception {
        public a(int i10) {
            super("Algorithm with COSE value " + i10 + " not supported");
        }
    }

    C1219l(InterfaceC1206a interfaceC1206a) {
        this.f11215q = (InterfaceC1206a) C0860j.l(interfaceC1206a);
    }

    public static C1219l a(int i10) throws a {
        InterfaceC1206a interfaceC1206a;
        if (i10 != EnumC1230x.LEGACY_RS1.b()) {
            for (EnumC1230x enumC1230x : EnumC1230x.values()) {
                if (enumC1230x.b() == i10) {
                    interfaceC1206a = enumC1230x;
                }
            }
            for (EnumC1220m enumC1220m : EnumC1220m.values()) {
                if (enumC1220m.b() == i10) {
                    interfaceC1206a = enumC1220m;
                }
            }
            throw new a(i10);
        }
        interfaceC1206a = EnumC1230x.RS1;
        return new C1219l(interfaceC1206a);
    }

    public int b() {
        return this.f11215q.b();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1219l) && this.f11215q.b() == ((C1219l) obj).f11215q.b();
    }

    public int hashCode() {
        return C0858h.c(this.f11215q);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f11215q.b());
    }
}
