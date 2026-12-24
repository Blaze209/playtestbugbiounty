package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p044c8.AbstractC1811i0;
import p044c8.C1820n;
import p044c8.C1822o;

/* JADX INFO: renamed from: Y7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1214g extends AbstractC1217j {
    public static final Parcelable.Creator<C1214g> CREATOR = new o0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f11194q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f11195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f11196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final byte[] f11197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final byte[] f11198x;

    C1214g(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f11194q = (byte[]) C0860j.l(bArr);
        this.f11195u = (byte[]) C0860j.l(bArr2);
        this.f11196v = (byte[]) C0860j.l(bArr3);
        this.f11197w = (byte[]) C0860j.l(bArr4);
        this.f11198x = bArr5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1214g)) {
            return false;
        }
        C1214g c1214g = (C1214g) obj;
        return Arrays.equals(this.f11194q, c1214g.f11194q) && Arrays.equals(this.f11195u, c1214g.f11195u) && Arrays.equals(this.f11196v, c1214g.f11196v) && Arrays.equals(this.f11197w, c1214g.f11197w) && Arrays.equals(this.f11198x, c1214g.f11198x);
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(Arrays.hashCode(this.f11194q)), Integer.valueOf(Arrays.hashCode(this.f11195u)), Integer.valueOf(Arrays.hashCode(this.f11196v)), Integer.valueOf(Arrays.hashCode(this.f11197w)), Integer.valueOf(Arrays.hashCode(this.f11198x)));
    }

    public byte[] i() {
        return this.f11196v;
    }

    public byte[] p() {
        return this.f11195u;
    }

    @Deprecated
    public byte[] r() {
        return this.f11194q;
    }

    public byte[] s() {
        return this.f11197w;
    }

    public byte[] t() {
        return this.f11198x;
    }

    public String toString() {
        C1820n c1820nA = C1822o.a(this);
        AbstractC1811i0 abstractC1811i0D = AbstractC1811i0.d();
        byte[] bArr = this.f11194q;
        c1820nA.b("keyHandle", abstractC1811i0D.e(bArr, 0, bArr.length));
        AbstractC1811i0 abstractC1811i0D2 = AbstractC1811i0.d();
        byte[] bArr2 = this.f11195u;
        c1820nA.b("clientDataJSON", abstractC1811i0D2.e(bArr2, 0, bArr2.length));
        AbstractC1811i0 abstractC1811i0D3 = AbstractC1811i0.d();
        byte[] bArr3 = this.f11196v;
        c1820nA.b("authenticatorData", abstractC1811i0D3.e(bArr3, 0, bArr3.length));
        AbstractC1811i0 abstractC1811i0D4 = AbstractC1811i0.d();
        byte[] bArr4 = this.f11197w;
        c1820nA.b("signature", abstractC1811i0D4.e(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f11198x;
        if (bArr5 != null) {
            c1820nA.b("userHandle", AbstractC1811i0.d().e(bArr5, 0, bArr5.length));
        }
        return c1820nA.toString();
    }

    public final JSONObject w() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", T7.c.c(this.f11195u));
            jSONObject.put("authenticatorData", T7.c.c(this.f11196v));
            jSONObject.put("signature", T7.c.c(this.f11197w));
            byte[] bArr = this.f11198x;
            if (bArr != null) {
                jSONObject.put("userHandle", T7.c.c(bArr));
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticatorAssertionResponse to JSON object", e10);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.f(parcel, 2, r(), false);
        N7.c.f(parcel, 3, p(), false);
        N7.c.f(parcel, 4, i(), false);
        N7.c.f(parcel, 5, s(), false);
        N7.c.f(parcel, 6, t(), false);
        N7.c.b(parcel, iA);
    }
}
