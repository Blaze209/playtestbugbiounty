package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.fido.common.Transport;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p044c8.AbstractC1811i0;
import p044c8.C1819m0;
import p044c8.C1820n;
import p044c8.C1822o;
import p044c8.L0;
import p044c8.O0;
import p044c8.Q0;
import p044c8.R0;

/* JADX INFO: renamed from: Y7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1215h extends AbstractC1217j {
    public static final Parcelable.Creator<C1215h> CREATOR = new p0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f11199q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f11200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f11201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String[] f11202w;

    C1215h(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        this.f11199q = (byte[]) C0860j.l(bArr);
        this.f11200u = (byte[]) C0860j.l(bArr2);
        this.f11201v = (byte[]) C0860j.l(bArr3);
        this.f11202w = (String[]) C0860j.l(strArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1215h)) {
            return false;
        }
        C1215h c1215h = (C1215h) obj;
        return Arrays.equals(this.f11199q, c1215h.f11199q) && Arrays.equals(this.f11200u, c1215h.f11200u) && Arrays.equals(this.f11201v, c1215h.f11201v);
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(Arrays.hashCode(this.f11199q)), Integer.valueOf(Arrays.hashCode(this.f11200u)), Integer.valueOf(Arrays.hashCode(this.f11201v)));
    }

    public byte[] i() {
        return this.f11201v;
    }

    public byte[] p() {
        return this.f11200u;
    }

    @Deprecated
    public byte[] r() {
        return this.f11199q;
    }

    public String[] s() {
        return this.f11202w;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x011b A[Catch: JSONException -> 0x0015, Q0 -> 0x0184, TRY_LEAVE, TryCatch #2 {Q0 -> 0x0184, blocks: (B:33:0x00ea, B:39:0x0109, B:41:0x011b, B:46:0x012f, B:49:0x0151, B:51:0x0167, B:53:0x016d, B:56:0x0187, B:57:0x018c, B:58:0x018d, B:59:0x0192, B:64:0x019d, B:66:0x01ad, B:68:0x01bb, B:69:0x01ce, B:70:0x01d3, B:71:0x01d4, B:72:0x01d9, B:77:0x01f8, B:78:0x01fd), top: B:108:0x00ea, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0193  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f8 A[Catch: JSONException -> 0x0015, Q0 -> 0x0184, TRY_ENTER, TryCatch #2 {Q0 -> 0x0184, blocks: (B:33:0x00ea, B:39:0x0109, B:41:0x011b, B:46:0x012f, B:49:0x0151, B:51:0x0167, B:53:0x016d, B:56:0x0187, B:57:0x018c, B:58:0x018d, B:59:0x0192, B:64:0x019d, B:66:0x01ad, B:68:0x01bb, B:69:0x01ce, B:70:0x01d3, B:71:0x01d4, B:72:0x01d9, B:77:0x01f8, B:78:0x01fd), top: B:108:0x00ea, outer: #1 }] */
    public final JSONObject t() {
        R0 r10;
        byte[] bArrA;
        try {
            JSONObject jSONObject = new JSONObject();
            byte[] bArr = this.f11200u;
            if (bArr != null) {
                jSONObject.put("clientDataJSON", T7.c.c(bArr));
            }
            byte[] bArr2 = this.f11201v;
            if (bArr2 != null) {
                jSONObject.put("attestationObject", T7.c.c(bArr2));
            }
            JSONArray jSONArray = new JSONArray();
            int i10 = 0;
            while (true) {
                String[] strArr = this.f11202w;
                if (i10 >= strArr.length) {
                    break;
                }
                if (strArr[i10].equals(Transport.HYBRID.toString())) {
                    jSONArray.put(i10, "hybrid");
                } else {
                    jSONArray.put(i10, this.f11202w[i10]);
                }
                i10++;
            }
            jSONObject.put("transports", jSONArray);
            try {
                try {
                    R0 r11 = (R0) R0.n(this.f11201v).l().p().get(R0.m("authData"));
                    if (r11 == null) {
                        throw new IllegalArgumentException("attestation object missing authData");
                    }
                    p044c8.A0 a0P = r11.h().p();
                    ByteBuffer byteBufferQ = a0P.q();
                    try {
                        byteBufferQ.position(byteBufferQ.position() + 32);
                        if ((byteBufferQ.get() & 64) == 0) {
                            throw new IllegalArgumentException("authData does not include credential data");
                        }
                        byteBufferQ.position(byteBufferQ.position() + 4);
                        byteBufferQ.position(byteBufferQ.position() + 16);
                        byteBufferQ.position(byteBufferQ.position() + byteBufferQ.getShort());
                        try {
                            O0 o0L = R0.o(a0P.o(byteBufferQ.position(), a0P.f()).p()).l();
                            R0 r12 = (R0) o0L.p().get(R0.k(3L));
                            R0 r13 = (R0) o0L.p().get(R0.k(1L));
                            if (r12 == null || r13 == null) {
                                throw new IllegalArgumentException("COSE key missing required fields");
                            }
                            try {
                                long jP = r12.j().p();
                                long jP2 = r13.j().p();
                                if (jP2 == 1) {
                                    r10 = (R0) o0L.p().get(R0.k(-1L));
                                    if (r10 != null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    long jP3 = r10.j().p();
                                    if (jP2 != 2 && jP3 == 1) {
                                        R0 r14 = (R0) o0L.p().get(R0.k(-2L));
                                        R0 r15 = (R0) o0L.p().get(R0.k(-3L));
                                        if (r14 == null || r15 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        p044c8.A0 a0P2 = r14.h().p();
                                        p044c8.A0 a0P3 = r15.h().p();
                                        if (a0P2.f() != 32 || a0P3.f() != 32) {
                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                        }
                                        bArrA = C1819m0.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), a0P2.u(), a0P3.u());
                                    } else if (jP2 == 1 || jP3 != 6) {
                                        bArrA = null;
                                    } else {
                                        R0 r16 = (R0) o0L.p().get(R0.k(-2L));
                                        if (r16 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        p044c8.A0 a0P4 = r16.h().p();
                                        if (a0P4.f() != 32) {
                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                        }
                                        bArrA = C1819m0.a(Base64.decode("MCowBQYDK2VwAyEA", 0), a0P4.u());
                                    }
                                } else if (jP2 == 2) {
                                    jP2 = 2;
                                    r10 = (R0) o0L.p().get(R0.k(-1L));
                                    if (r10 != null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    long jP4 = r10.j().p();
                                    if (jP2 != 2) {
                                        if (jP2 == 1) {
                                            bArrA = null;
                                        } else {
                                            bArrA = null;
                                        }
                                    } else if (jP2 == 1) {
                                        bArrA = null;
                                    } else {
                                        bArrA = null;
                                    }
                                } else {
                                    bArrA = null;
                                }
                                jSONObject.put("authenticatorData", T7.c.c(a0P.u()));
                                jSONObject.put("publicKeyAlgorithm", jP);
                                if (bArrA != null) {
                                    jSONObject.put("publicKey", T7.c.c(bArrA));
                                }
                                return jSONObject;
                            } catch (Q0 e10) {
                                throw new IllegalArgumentException("COSE key ill-formed", e10);
                            }
                        } catch (L0 e11) {
                            e = e11;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        } catch (Q0 e12) {
                            e = e12;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        }
                    } catch (IllegalArgumentException e13) {
                        throw new IllegalArgumentException("ill-formed authenticator data", e13);
                    }
                } catch (Q0 e14) {
                    throw new IllegalArgumentException("authData value has wrong type", e14);
                }
            } catch (L0 e15) {
                e = e15;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            } catch (Q0 e16) {
                e = e16;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            }
        } catch (JSONException e17) {
            throw new RuntimeException("Error encoding AuthenticatorAttestationResponse to JSON object", e17);
        }
    }

    public String toString() {
        C1820n c1820nA = C1822o.a(this);
        AbstractC1811i0 abstractC1811i0D = AbstractC1811i0.d();
        byte[] bArr = this.f11199q;
        c1820nA.b("keyHandle", abstractC1811i0D.e(bArr, 0, bArr.length));
        AbstractC1811i0 abstractC1811i0D2 = AbstractC1811i0.d();
        byte[] bArr2 = this.f11200u;
        c1820nA.b("clientDataJSON", abstractC1811i0D2.e(bArr2, 0, bArr2.length));
        AbstractC1811i0 abstractC1811i0D3 = AbstractC1811i0.d();
        byte[] bArr3 = this.f11201v;
        c1820nA.b("attestationObject", abstractC1811i0D3.e(bArr3, 0, bArr3.length));
        c1820nA.b("transports", Arrays.toString(this.f11202w));
        return c1820nA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.f(parcel, 2, r(), false);
        N7.c.f(parcel, 3, p(), false);
        N7.c.f(parcel, 4, i(), false);
        N7.c.t(parcel, 5, s(), false);
        N7.c.b(parcel, iA);
    }
}
