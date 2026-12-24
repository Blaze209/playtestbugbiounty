package Y1;

import G1.C0700a;
import G1.C0703d;
import G1.C0706g;
import G1.C0713n;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.O;
import G1.P;
import G1.r;
import G1.u;
import T8.AbstractC1093y;
import Z0.C1265i;
import Z0.C1266j;
import Z0.C1271o;
import Z0.C1276u;
import Z0.I;
import Z0.J;
import android.util.Pair;
import android.util.SparseArray;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1791s;
import p037c1.S;
import p054d2.t;

/* JADX INFO: compiled from: MatroskaExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC0715p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @Deprecated
    public static final u f10940e0 = new u() { // from class: Y1.d
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return e.C();
        }
    };

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final byte[] f10941f0 = {49, 10, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.COMMA, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.COMMA, 48, 48, 48, 10};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f10942g0 = S.C0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte[] f10943h0 = {68, 105, 97, 108, 111, 103, 117, 101, JsonWriter.SEMI, 32, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.COMMA, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.COMMA};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final byte[] f10944i0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, JsonWriter.SEMI, 48, 48, JsonWriter.SEMI, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final UUID f10945j0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Map<String, Integer> f10946k0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f10947A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f10948B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f10949C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f10950D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private C1791s f10951E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private C1791s f10952F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f10953G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f10954H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f10955I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f10956J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f10957K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f10958L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f10959M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int[] f10960N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f10961O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f10962P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f10963Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f10964R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f10965S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f10966T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f10967U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f10968V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f10969W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f10970X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f10971Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f10972Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y1.c f10973a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f10974a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f10975b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private byte f10976b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<c> f10977c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f10978c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10979d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private r f10980d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f10981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d2.r.a f10982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C f10983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f10984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C f10985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C f10986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C f10987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C f10988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C f10989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C f10990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C f10991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C f10992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f10993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f10994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f10995s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f10996t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f10997u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f10998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f10999w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11000x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11001y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f11002z;

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private final class b implements Y1.b {
        private b() {
        }

        @Override // Y1.b
        public void a(int i10) throws J {
            e.this.q(i10);
        }

        @Override // Y1.b
        public int b(int i10) {
            return e.this.w(i10);
        }

        @Override // Y1.b
        public boolean c(int i10) {
            return e.this.B(i10);
        }

        @Override // Y1.b
        public void d(int i10, String str) throws J {
            e.this.J(i10, str);
        }

        @Override // Y1.b
        public void e(int i10, double d10) {
            e.this.t(i10, d10);
        }

        @Override // Y1.b
        public void f(int i10, int i11, InterfaceC0716q interfaceC0716q) throws J {
            e.this.n(i10, i11, interfaceC0716q);
        }

        @Override // Y1.b
        public void g(int i10, long j10, long j11) throws J {
            e.this.I(i10, j10, j11);
        }

        @Override // Y1.b
        public void h(int i10, long j10) throws J {
            e.this.z(i10, j10);
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    protected static final class c {

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public byte[] f11018O;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public P f11024U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public boolean f11025V;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public O f11028Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f11029Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f11031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11033d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11034e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11035f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11036g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f11037h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f11038i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public O.a f11039j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f11040k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public C1271o f11041l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f11042m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f11043n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f11044o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f11045p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f11046q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f11047r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f11048s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f11049t = 0.0f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f11050u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f11051v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public byte[] f11052w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f11053x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f11054y = false;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f11055z = -1;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f11004A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f11005B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f11006C = 1000;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f11007D = 200;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f11008E = -1.0f;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f11009F = -1.0f;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f11010G = -1.0f;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f11011H = -1.0f;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f11012I = -1.0f;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f11013J = -1.0f;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public float f11014K = -1.0f;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f11015L = -1.0f;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f11016M = -1.0f;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f11017N = -1.0f;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f11019P = 1;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f11020Q = -1;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f11021R = 8000;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public long f11022S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f11023T = 0;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f11026W = true;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        private String f11027X = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            C1774a.f(this.f11028Y);
        }

        private byte[] g(String str) throws J {
            byte[] bArr = this.f11040k;
            if (bArr != null) {
                return bArr;
            }
            throw J.a("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.f11008E == -1.0f || this.f11009F == -1.0f || this.f11010G == -1.0f || this.f11011H == -1.0f || this.f11012I == -1.0f || this.f11013J == -1.0f || this.f11014K == -1.0f || this.f11015L == -1.0f || this.f11016M == -1.0f || this.f11017N == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f11008E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11009F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11010G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11011H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11012I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11013J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11014K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f11015L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f11016M + 0.5f));
            byteBufferOrder.putShort((short) (this.f11017N + 0.5f));
            byteBufferOrder.putShort((short) this.f11006C);
            byteBufferOrder.putShort((short) this.f11007D);
            return bArr;
        }

        private static Pair<String, List<byte[]>> k(C c10) throws J {
            try {
                c10.V(16);
                long jX = c10.x();
                if (jX == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jX == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jX != 826496599) {
                    p037c1.r.i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrE = c10.e();
                for (int iF = c10.f() + 20; iF < bArrE.length - 4; iF++) {
                    if (bArrE[iF] == 0 && bArrE[iF + 1] == 0 && bArrE[iF + 2] == 1 && bArrE[iF + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrE, iF, bArrE.length)));
                    }
                }
                throw J.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw J.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean l(C c10) throws J {
            try {
                int iZ = c10.z();
                if (iZ == 1) {
                    return true;
                }
                if (iZ != 65534) {
                    return false;
                }
                c10.U(24);
                return c10.A() == e.f10945j0.getMostSignificantBits() && c10.A() == e.f10945j0.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw J.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> m(byte[] bArr) throws J {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & 255) != 255) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & 255);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & 255);
                if (bArr[i17] != 1) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw J.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z10) {
            if ("A_OPUS".equals(this.f11031b)) {
                return z10;
            }
            return this.f11035f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:211:0x043f  */
        /* JADX WARN: Code duplicated, block: B:216:0x0458  */
        /* JADX WARN: Code duplicated, block: B:217:0x045a  */
        /* JADX WARN: Code duplicated, block: B:220:0x0467  */
        /* JADX WARN: Code duplicated, block: B:221:0x0479  */
        /* JADX WARN: Code duplicated, block: B:223:0x047f  */
        /* JADX WARN: Code duplicated, block: B:225:0x0483  */
        /* JADX WARN: Code duplicated, block: B:227:0x0488  */
        /* JADX WARN: Code duplicated, block: B:230:0x0490  */
        /* JADX WARN: Code duplicated, block: B:232:0x0495  */
        /* JADX WARN: Code duplicated, block: B:235:0x049a  */
        /* JADX WARN: Code duplicated, block: B:238:0x04a8  */
        /* JADX WARN: Code duplicated, block: B:241:0x04ae  */
        /* JADX WARN: Code duplicated, block: B:244:0x04e1  */
        /* JADX WARN: Code duplicated, block: B:249:0x0501  */
        /* JADX WARN: Code duplicated, block: B:268:0x054d  */
        /* JADX WARN: Code duplicated, block: B:270:0x0573  */
        /* JADX WARN: Code duplicated, block: B:272:0x0579  */
        /* JADX WARN: Code duplicated, block: B:288:0x05a4  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        public void i(r rVar, int i10) throws J {
            int i11;
            List<byte[]> listSingletonList;
            String str;
            int i12;
            int i13;
            List<byte[]> list;
            String str2;
            String str3;
            int i14;
            C1276u.b bVar;
            int i15;
            int iIntValue;
            int i16;
            float f10;
            int i17;
            int i18;
            int i19;
            C0713n c0713nA;
            String str4 = this.f11031b;
            str4.hashCode();
            String str5 = "audio/raw";
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                    i11 = 0;
                    byte[] bArr = this.f11040k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = "video/mp4v-es";
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null && (c0713nA = C0713n.a(new C(this.f11018O))) != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i20 = i14 | (z10 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    } else if (I.s(str3)) {
                        if (this.f11047r == 0) {
                            i18 = this.f11045p;
                            iIntValue = -1;
                            if (i18 == -1) {
                                i18 = this.f11042m;
                            }
                            this.f11045p = i18;
                            i19 = this.f11046q;
                            if (i19 == -1) {
                                i19 = this.f11043n;
                            }
                            this.f11046q = i19;
                        } else {
                            iIntValue = -1;
                        }
                        i16 = this.f11045p;
                        if (i16 != iIntValue || (i17 = this.f11046q) == iIntValue) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.f11043n * i16) / (this.f11042m * i17);
                        }
                        C1266j c1266jA = this.f11054y ? new C1266j.b().d(this.f11055z).c(this.f11005B).e(this.f11004A).f(h()).g(this.f11044o).b(this.f11044o).a() : null;
                        if (this.f11030a != null && e.f10946k0.containsKey(this.f11030a)) {
                            iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                        }
                        if (this.f11048s == 0 || Float.compare(this.f11049t, 0.0f) != 0 || Float.compare(this.f11050u, 0.0f) != 0) {
                            i11 = iIntValue;
                        } else if (Float.compare(this.f11051v, 0.0f) != 0) {
                            if (Float.compare(this.f11051v, 90.0f) == 0) {
                                i11 = 90;
                            } else if (Float.compare(this.f11051v, -180.0f) == 0 || Float.compare(this.f11051v, 180.0f) == 0) {
                                i11 = 180;
                            } else if (Float.compare(this.f11051v, -90.0f) == 0) {
                                i11 = 270;
                            } else {
                                i11 = iIntValue;
                            }
                        }
                        bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                        i15 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw J.a("Unexpected MIME type.", null);
                        }
                        i15 = 3;
                    }
                    if (this.f11030a != null && !e.f10946k0.containsKey(this.f11030a)) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i20 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE;
                    oE.f(c1276uK);
                    return;
                case "A_MS/ACM":
                    i11 = 0;
                    if (l(new C(g(this.f11031b)))) {
                        int iO0 = S.o0(this.f11020Q);
                        if (iO0 != 0) {
                            i12 = iO0;
                            listSingletonList = null;
                            str = null;
                            i13 = -1;
                            if (this.f11018O != null) {
                                str = c0713nA.f2875c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z11 = this.f11026W;
                            if (this.f11025V) {
                                i14 = 2;
                            } else {
                                i14 = i11;
                            }
                            int i21 = i14 | (z11 ? 1 : 0);
                            bVar = new C1276u.b();
                            if (I.o(str3)) {
                                if (I.s(str3)) {
                                    if (this.f11047r == 0) {
                                        i18 = this.f11045p;
                                        iIntValue = -1;
                                        if (i18 == -1) {
                                            i18 = this.f11042m;
                                        }
                                        this.f11045p = i18;
                                        i19 = this.f11046q;
                                        if (i19 == -1) {
                                            i19 = this.f11043n;
                                        }
                                        this.f11046q = i19;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i16 = this.f11045p;
                                    if (i16 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f11054y) {
                                    }
                                    if (this.f11030a != null) {
                                        iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                                    }
                                    if (this.f11048s == 0) {
                                        i11 = iIntValue;
                                    } else {
                                        i11 = iIntValue;
                                    }
                                    bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                                    i15 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i15 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                                i15 = 1;
                            }
                            if (this.f11030a != null) {
                                bVar.c0(this.f11030a);
                            }
                            C1276u c1276uK2 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i21 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                            O oE2 = rVar.e(this.f11032c, i15);
                            this.f11028Y = oE2;
                            oE2.f(c1276uK2);
                            return;
                        }
                        p037c1.r.i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f11020Q + ". Setting mimeType to audio/x-unknown");
                    } else {
                        p037c1.r.i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    }
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i22 = i14 | (z12 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK3 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i22 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE3 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE3;
                    oE3.f(c1276uK3);
                    return;
                case "A_TRUEHD":
                    i11 = 0;
                    this.f11024U = new P();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i23 = i14 | (z13 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK4 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i23 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE4 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE4;
                    oE4.f(c1276uK4);
                    return;
                case "A_VORBIS":
                    i11 = 0;
                    listSingletonList = m(g(this.f11031b));
                    str5 = "audio/vorbis";
                    i13 = 8192;
                    str = null;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i24 = i14 | (z14 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK5 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i24 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE5 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE5;
                    oE5.f(c1276uK5);
                    return;
                case "A_MPEG/L2":
                    i11 = 0;
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i13 = 4096;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i25 = i14 | (z15 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK6 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i25 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE6 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE6;
                    oE6.f(c1276uK6);
                    return;
                case "A_MPEG/L3":
                    i11 = 0;
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i13 = 4096;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i26 = i14 | (z16 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK7 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i26 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE7 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE7;
                    oE7.f(c1276uK7);
                    return;
                case "V_MS/VFW/FOURCC":
                    i11 = 0;
                    Pair<String, List<byte[]>> pairK = k(new C(g(this.f11031b)));
                    str5 = (String) pairK.first;
                    listSingletonList = (List) pairK.second;
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i27 = i14 | (z17 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK8 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i27 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE8 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE8;
                    oE8.f(c1276uK8);
                    return;
                case "S_DVBSUB":
                    byte[] bArr2 = new byte[4];
                    i11 = 0;
                    System.arraycopy(g(this.f11031b), 0, bArr2, 0, 4);
                    listSingletonList = AbstractC1093y.A(bArr2);
                    str5 = "application/dvbsubs";
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i28 = i14 | (z18 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK9 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i28 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE9 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE9;
                    oE9.f(c1276uK9);
                    return;
                case "V_MPEG4/ISO/AVC":
                    C0703d c0703dB = C0703d.b(new C(g(this.f11031b)));
                    list = c0703dB.f2795a;
                    this.f11029Z = c0703dB.f2796b;
                    str2 = c0703dB.f2806l;
                    str5 = "video/avc";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i29 = i14 | (z19 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK10 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i29 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE10 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE10;
                    oE10.f(c1276uK10);
                    return;
                case "S_VOBSUB":
                    listSingletonList = AbstractC1093y.A(g(this.f11031b));
                    str5 = "application/vobsub";
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i210 = i14 | (z110 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK11 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i210 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE11 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE11;
                    oE11.f(c1276uK11);
                    return;
                case "A_DTS/LOSSLESS":
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i211 = i14 | (z111 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK12 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i211 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE12 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE12;
                    oE12.f(c1276uK12);
                    return;
                case "A_AAC":
                    listSingletonList = Collections.singletonList(g(this.f11031b));
                    C0700a.b bVarF = C0700a.f(this.f11040k);
                    this.f11021R = bVarF.f2773a;
                    this.f11019P = bVarF.f2774b;
                    str = bVarF.f2775c;
                    str5 = "audio/mp4a-latm";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i212 = i14 | (z112 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK13 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i212 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE13 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE13;
                    oE13.f(c1276uK13);
                    return;
                case "A_AC3":
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i213 = i14 | (z113 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK14 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i213 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE14 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE14;
                    oE14.f(c1276uK14);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z114 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i214 = i14 | (z114 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK15 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i214 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE15 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE15;
                    oE15.f(c1276uK15);
                    return;
                case "V_AV1":
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i215 = i14 | (z115 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK16 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i215 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE16 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE16;
                    oE16.f(c1276uK16);
                    return;
                case "V_VP8":
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i216 = i14 | (z116 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK17 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i216 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE17 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE17;
                    oE17.f(c1276uK17);
                    return;
                case "V_VP9":
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i217 = i14 | (z117 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK18 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i217 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE18 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE18;
                    oE18.f(c1276uK18);
                    return;
                case "S_HDMV/PGS":
                    str5 = "application/pgs";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i218 = i14 | (z118 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK19 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i218 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE19 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE19;
                    oE19.f(c1276uK19);
                    return;
                case "V_THEORA":
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i219 = i14 | (z119 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK110 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i219 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE110 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE110;
                    oE110.f(c1276uK110);
                    return;
                case "A_PCM/FLOAT/IEEE":
                    if (this.f11020Q == 32) {
                        listSingletonList = null;
                        str = null;
                        i11 = 0;
                        i13 = -1;
                        i12 = 4;
                    } else {
                        p037c1.r.i("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f11020Q + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i11 = 0;
                        i13 = -1;
                        i12 = -1;
                    }
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2110 = i14 | (z1110 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK111 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE111 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE111;
                    oE111.f(c1276uK111);
                    return;
                case "A_PCM/INT/BIG":
                    int i30 = this.f11020Q;
                    if (i30 == 8) {
                        i12 = 3;
                    } else if (i30 == 16) {
                        i12 = 268435456;
                    } else if (i30 == 24) {
                        i12 = 1342177280;
                    } else {
                        if (i30 != 32) {
                            p037c1.r.i("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f11020Q + ". Setting mimeType to audio/x-unknown");
                            listSingletonList = null;
                            str = null;
                            str5 = "audio/x-unknown";
                            i11 = 0;
                            i13 = -1;
                            i12 = -1;
                            if (this.f11018O != null) {
                                str = c0713nA.f2875c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z1111 = this.f11026W;
                            if (this.f11025V) {
                                i14 = 2;
                            } else {
                                i14 = i11;
                            }
                            int i2111 = i14 | (z1111 ? 1 : 0);
                            bVar = new C1276u.b();
                            if (I.o(str3)) {
                                if (I.s(str3)) {
                                    if (this.f11047r == 0) {
                                        i18 = this.f11045p;
                                        iIntValue = -1;
                                        if (i18 == -1) {
                                            i18 = this.f11042m;
                                        }
                                        this.f11045p = i18;
                                        i19 = this.f11046q;
                                        if (i19 == -1) {
                                            i19 = this.f11043n;
                                        }
                                        this.f11046q = i19;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i16 = this.f11045p;
                                    if (i16 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f11054y) {
                                    }
                                    if (this.f11030a != null) {
                                        iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                                    }
                                    if (this.f11048s == 0) {
                                        i11 = iIntValue;
                                    } else {
                                        i11 = iIntValue;
                                    }
                                    bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                                    i15 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i15 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                                i15 = 1;
                            }
                            if (this.f11030a != null) {
                                bVar.c0(this.f11030a);
                            }
                            C1276u c1276uK112 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                            O oE112 = rVar.e(this.f11032c, i15);
                            this.f11028Y = oE112;
                            oE112.f(c1276uK112);
                            return;
                        }
                        i12 = 1610612736;
                    }
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2112 = i14 | (z1112 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK113 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE113 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE113;
                    oE113.f(c1276uK113);
                    return;
                case "A_PCM/INT/LIT":
                    int iO1 = S.o0(this.f11020Q);
                    if (iO1 != 0) {
                        i12 = iO1;
                        listSingletonList = null;
                        str = null;
                        i11 = 0;
                        i13 = -1;
                        if (this.f11018O != null) {
                            str = c0713nA.f2875c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z1113 = this.f11026W;
                        if (this.f11025V) {
                            i14 = 2;
                        } else {
                            i14 = i11;
                        }
                        int i2113 = i14 | (z1113 ? 1 : 0);
                        bVar = new C1276u.b();
                        if (I.o(str3)) {
                            if (I.s(str3)) {
                                if (this.f11047r == 0) {
                                    i18 = this.f11045p;
                                    iIntValue = -1;
                                    if (i18 == -1) {
                                        i18 = this.f11042m;
                                    }
                                    this.f11045p = i18;
                                    i19 = this.f11046q;
                                    if (i19 == -1) {
                                        i19 = this.f11043n;
                                    }
                                    this.f11046q = i19;
                                } else {
                                    iIntValue = -1;
                                }
                                i16 = this.f11045p;
                                if (i16 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f11054y) {
                                }
                                if (this.f11030a != null) {
                                    iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                                }
                                if (this.f11048s == 0) {
                                    i11 = iIntValue;
                                } else {
                                    i11 = iIntValue;
                                }
                                bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                                i15 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i15 = 3;
                            }
                            break;
                        } else {
                            bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                            i15 = 1;
                        }
                        if (this.f11030a != null) {
                            bVar.c0(this.f11030a);
                        }
                        C1276u c1276uK114 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2113 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                        O oE114 = rVar.e(this.f11032c, i15);
                        this.f11028Y = oE114;
                        oE114.f(c1276uK114);
                        return;
                    }
                    p037c1.r.i("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f11020Q + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1114 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2114 = i14 | (z1114 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK115 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2114 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE115 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE115;
                    oE115.f(c1276uK115);
                    return;
                case "S_TEXT/ASS":
                    listSingletonList = AbstractC1093y.B(e.f10942g0, g(this.f11031b));
                    str = null;
                    str5 = "text/x-ssa";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1115 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2115 = i14 | (z1115 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK116 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2115 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE116 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE116;
                    oE116.f(c1276uK116);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    G1.C cA = G1.C.a(new C(g(this.f11031b)));
                    list = cA.f2691a;
                    this.f11029Z = cA.f2692b;
                    str2 = cA.f2702l;
                    str5 = "video/hevc";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    List<byte[]> list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1116 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2116 = i14 | (z1116 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK117 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2116 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE117 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE117;
                    oE117.f(c1276uK117);
                    return;
                case "S_TEXT/WEBVTT":
                    listSingletonList = null;
                    str = null;
                    str5 = "text/vtt";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1117 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2117 = i14 | (z1117 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK118 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2117 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE118 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE118;
                    oE118.f(c1276uK118);
                    return;
                case "S_TEXT/UTF8":
                    listSingletonList = null;
                    str = null;
                    str5 = "application/x-subrip";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1118 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2118 = i14 | (z1118 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK119 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2118 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE119 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE119;
                    oE119.f(c1276uK119);
                    return;
                case "V_MPEG2":
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1119 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2119 = i14 | (z1119 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK1110 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i2119 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE1110 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE1110;
                    oE1110.f(c1276uK1110);
                    return;
                case "A_EAC3":
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11110 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21110 = i14 | (z11110 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK1111 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i21110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE1111 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE1111;
                    oE1111.f(c1276uK1111);
                    return;
                case "A_FLAC":
                    listSingletonList = Collections.singletonList(g(this.f11031b));
                    str5 = "audio/flac";
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11111 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21111 = i14 | (z11111 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK1112 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i21111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE1112 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE1112;
                    oE1112.f(c1276uK1112);
                    return;
                case "A_OPUS":
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(g(this.f11031b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f11022S).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f11023T).array());
                    str5 = "audio/opus";
                    i13 = 5760;
                    str = null;
                    i11 = 0;
                    i12 = -1;
                    if (this.f11018O != null) {
                        str = c0713nA.f2875c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11112 = this.f11026W;
                    if (this.f11025V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21112 = i14 | (z11112 ? 1 : 0);
                    bVar = new C1276u.b();
                    if (I.o(str3)) {
                        if (I.s(str3)) {
                            if (this.f11047r == 0) {
                                i18 = this.f11045p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f11042m;
                                }
                                this.f11045p = i18;
                                i19 = this.f11046q;
                                if (i19 == -1) {
                                    i19 = this.f11043n;
                                }
                                this.f11046q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f11045p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f11054y) {
                            }
                            if (this.f11030a != null) {
                                iIntValue = ((Integer) e.f10946k0.get(this.f11030a)).intValue();
                            }
                            if (this.f11048s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f11042m).Y(this.f11043n).k0(f10).n0(i11).l0(this.f11052w).r0(this.f11053x).P(c1266jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f11019P).p0(this.f11021R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f11030a != null) {
                        bVar.c0(this.f11030a);
                    }
                    C1276u c1276uK1113 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f11027X).q0(i21112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f11041l).K();
                    O oE1113 = rVar.e(this.f11032c, i15);
                    this.f11028Y = oE1113;
                    oE1113.f(c1276uK1113);
                    return;
                default:
                    throw J.a("Unrecognized codec identifier.", null);
            }
        }

        public void j() {
            P p10 = this.f11024U;
            if (p10 != null) {
                p10.a(this.f11028Y, this.f11039j);
            }
        }

        public void n() {
            P p10 = this.f11024U;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f10946k0 = Collections.unmodifiableMap(map);
    }

    public e(d2.r.a aVar, int i10) {
        this(new Y1.a(), i10, aVar);
    }

    private static boolean A(String str) {
        str.hashCode();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] C() {
        return new InterfaceC0715p[]{new e(d2.r.a.f30803a, 2)};
    }

    private boolean D(G1.I i10, long j10) {
        if (this.f10947A) {
            this.f10949C = j10;
            i10.f2722a = this.f10948B;
            this.f10947A = false;
            return true;
        }
        if (this.f11000x) {
            long j11 = this.f10949C;
            if (j11 != -1) {
                i10.f2722a = j11;
                this.f10949C = -1L;
                return true;
            }
        }
        return false;
    }

    private void E(InterfaceC0716q interfaceC0716q, int i10) {
        if (this.f10985i.g() >= i10) {
            return;
        }
        if (this.f10985i.b() < i10) {
            C c10 = this.f10985i;
            c10.c(Math.max(c10.b() * 2, i10));
        }
        interfaceC0716q.readFully(this.f10985i.e(), this.f10985i.g(), i10 - this.f10985i.g());
        this.f10985i.T(i10);
    }

    private void F() {
        this.f10967U = 0;
        this.f10968V = 0;
        this.f10969W = 0;
        this.f10970X = false;
        this.f10971Y = false;
        this.f10972Z = false;
        this.f10974a0 = 0;
        this.f10976b0 = (byte) 0;
        this.f10978c0 = false;
        this.f10988l.Q(0);
    }

    private long G(long j10) throws J {
        long j11 = this.f10996t;
        if (j11 != -9223372036854775807L) {
            return S.r1(j10, j11, 1000L);
        }
        throw J.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void H(String str, long j10, byte[] bArr) {
        byte[] bArrU;
        int i10;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrU = u(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrU = u(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrU = u(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrU, 0, bArr, i10, bArrU.length);
    }

    private int K(InterfaceC0716q interfaceC0716q, c cVar, int i10, boolean z10) throws J {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f11031b)) {
            L(interfaceC0716q, f10941f0, i10);
            return s();
        }
        if ("S_TEXT/ASS".equals(cVar.f11031b)) {
            L(interfaceC0716q, f10943h0, i10);
            return s();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f11031b)) {
            L(interfaceC0716q, f10944i0, i10);
            return s();
        }
        O o10 = cVar.f11028Y;
        if (!this.f10970X) {
            if (cVar.f11037h) {
                this.f10963Q &= -1073741825;
                if (!this.f10971Y) {
                    interfaceC0716q.readFully(this.f10985i.e(), 0, 1);
                    this.f10967U++;
                    if ((this.f10985i.e()[0] & 128) == 128) {
                        throw J.a("Extension bit is set in signal byte", null);
                    }
                    this.f10976b0 = this.f10985i.e()[0];
                    this.f10971Y = true;
                }
                byte b10 = this.f10976b0;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.f10963Q |= 1073741824;
                    if (!this.f10978c0) {
                        interfaceC0716q.readFully(this.f10990n.e(), 0, 8);
                        this.f10967U += 8;
                        this.f10978c0 = true;
                        this.f10985i.e()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f10985i.U(0);
                        o10.c(this.f10985i, 1, 1);
                        this.f10968V++;
                        this.f10990n.U(0);
                        o10.c(this.f10990n, 8, 1);
                        this.f10968V += 8;
                    }
                    if (z11) {
                        if (!this.f10972Z) {
                            interfaceC0716q.readFully(this.f10985i.e(), 0, 1);
                            this.f10967U++;
                            this.f10985i.U(0);
                            this.f10974a0 = this.f10985i.H();
                            this.f10972Z = true;
                        }
                        int i12 = this.f10974a0 * 4;
                        this.f10985i.Q(i12);
                        interfaceC0716q.readFully(this.f10985i.e(), 0, i12);
                        this.f10967U += i12;
                        short s10 = (short) ((this.f10974a0 / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f10993q;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f10993q = ByteBuffer.allocate(i13);
                        }
                        this.f10993q.position(0);
                        this.f10993q.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.f10974a0;
                            if (i14 >= i11) {
                                break;
                            }
                            int iL = this.f10985i.L();
                            if (i14 % 2 == 0) {
                                this.f10993q.putShort((short) (iL - i15));
                            } else {
                                this.f10993q.putInt(iL - i15);
                            }
                            i14++;
                            i15 = iL;
                        }
                        int i16 = (i10 - this.f10967U) - i15;
                        if (i11 % 2 == 1) {
                            this.f10993q.putInt(i16);
                        } else {
                            this.f10993q.putShort((short) i16);
                            this.f10993q.putInt(0);
                        }
                        this.f10991o.S(this.f10993q.array(), i13);
                        o10.c(this.f10991o, i13, 1);
                        this.f10968V += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f11038i;
                if (bArr != null) {
                    this.f10988l.S(bArr, bArr.length);
                }
            }
            if (cVar.o(z10)) {
                this.f10963Q |= 268435456;
                this.f10992p.Q(0);
                int iG = (this.f10988l.g() + i10) - this.f10967U;
                this.f10985i.Q(4);
                this.f10985i.e()[0] = (byte) ((iG >> 24) & 255);
                this.f10985i.e()[1] = (byte) ((iG >> 16) & 255);
                this.f10985i.e()[2] = (byte) ((iG >> 8) & 255);
                this.f10985i.e()[3] = (byte) (iG & 255);
                o10.c(this.f10985i, 4, 2);
                this.f10968V += 4;
            }
            this.f10970X = true;
        }
        int iG2 = i10 + this.f10988l.g();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f11031b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f11031b)) {
            if (cVar.f11024U != null) {
                C1774a.h(this.f10988l.g() == 0);
                cVar.f11024U.d(interfaceC0716q);
            }
            while (true) {
                int i17 = this.f10967U;
                if (i17 >= iG2) {
                    break;
                }
                int iM = M(interfaceC0716q, o10, iG2 - i17);
                this.f10967U += iM;
                this.f10968V += iM;
            }
        } else {
            byte[] bArrE = this.f10984h.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i18 = cVar.f11029Z;
            int i19 = 4 - i18;
            while (this.f10967U < iG2) {
                int i20 = this.f10969W;
                if (i20 == 0) {
                    N(interfaceC0716q, bArrE, i19, i18);
                    this.f10967U += i18;
                    this.f10984h.U(0);
                    this.f10969W = this.f10984h.L();
                    this.f10983g.U(0);
                    o10.b(this.f10983g, 4);
                    this.f10968V += 4;
                } else {
                    int iM2 = M(interfaceC0716q, o10, i20);
                    this.f10967U += iM2;
                    this.f10968V += iM2;
                    this.f10969W -= iM2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f11031b)) {
            this.f10986j.U(0);
            o10.b(this.f10986j, 4);
            this.f10968V += 4;
        }
        return s();
    }

    private void L(InterfaceC0716q interfaceC0716q, byte[] bArr, int i10) {
        int length = bArr.length + i10;
        if (this.f10989m.b() < length) {
            this.f10989m.R(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f10989m.e(), 0, bArr.length);
        }
        interfaceC0716q.readFully(this.f10989m.e(), bArr.length, i10);
        this.f10989m.U(0);
        this.f10989m.T(length);
    }

    private int M(InterfaceC0716q interfaceC0716q, O o10, int i10) {
        int iA = this.f10988l.a();
        if (iA <= 0) {
            return o10.d(interfaceC0716q, i10, false);
        }
        int iMin = Math.min(i10, iA);
        o10.b(this.f10988l, iMin);
        return iMin;
    }

    private void N(InterfaceC0716q interfaceC0716q, byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, this.f10988l.a());
        interfaceC0716q.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f10988l.l(bArr, i10, iMin);
        }
    }

    private void k(int i10) throws J {
        if (this.f10951E == null || this.f10952F == null) {
            throw J.a("Element " + i10 + " must be in a Cues", null);
        }
    }

    private void l(int i10) throws J {
        if (this.f10999w != null) {
            return;
        }
        throw J.a("Element " + i10 + " must be in a TrackEntry", null);
    }

    private void m() {
        C1774a.j(this.f10980d0);
    }

    private G1.J o(C1791s c1791s, C1791s c1791s2) {
        int i10;
        if (this.f10995s == -1 || this.f10998v == -9223372036854775807L || c1791s == null || c1791s.c() == 0 || c1791s2 == null || c1791s2.c() != c1791s.c()) {
            return new G1.J.b(this.f10998v);
        }
        int iC = c1791s.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i11 = 0;
        for (int i12 = 0; i12 < iC; i12++) {
            jArrCopyOf3[i12] = c1791s.b(i12);
            jArrCopyOf[i12] = this.f10995s + c1791s2.b(i12);
        }
        while (true) {
            i10 = iC - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        iArrCopyOf[i10] = (int) ((this.f10995s + this.f10994r) - jArrCopyOf[i10]);
        long j10 = this.f10998v - jArrCopyOf3[i10];
        jArrCopyOf2[i10] = j10;
        if (j10 <= 0) {
            p037c1.r.i("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j10);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
        }
        return new C0706g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void p(c cVar, long j10, int i10, int i11, int i12) {
        P p10 = cVar.f11024U;
        if (p10 != null) {
            p10.c(cVar.f11028Y, j10, i10, i11, i12, cVar.f11039j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f11031b) || "S_TEXT/ASS".equals(cVar.f11031b) || "S_TEXT/WEBVTT".equals(cVar.f11031b)) {
                if (this.f10959M > 1) {
                    p037c1.r.i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f10957K;
                    if (j11 == -9223372036854775807L) {
                        p037c1.r.i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        H(cVar.f11031b, j11, this.f10989m.e());
                        for (int iF = this.f10989m.f(); iF < this.f10989m.g(); iF++) {
                            if (this.f10989m.e()[iF] == 0) {
                                this.f10989m.T(iF);
                                break;
                            }
                        }
                        O o10 = cVar.f11028Y;
                        C c10 = this.f10989m;
                        o10.b(c10, c10.g());
                        i11 += this.f10989m.g();
                    }
                }
            }
            if ((268435456 & i10) != 0) {
                if (this.f10959M > 1) {
                    this.f10992p.Q(0);
                } else {
                    int iG = this.f10992p.g();
                    cVar.f11028Y.c(this.f10992p, iG, 2);
                    i11 += iG;
                }
            }
            cVar.f11028Y.a(j10, i10, i11, i12, cVar.f11039j);
        }
        this.f10954H = true;
    }

    private static int[] r(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int s() {
        int i10 = this.f10968V;
        F();
        return i10;
    }

    private static byte[] u(long j10, String str, long j11) {
        C1774a.a(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return S.C0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    protected boolean B(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    protected void I(int i10, long j10, long j11) throws J {
        m();
        if (i10 == 160) {
            this.f10965S = false;
            this.f10966T = 0L;
            return;
        }
        if (i10 == 174) {
            this.f10999w = new c();
            return;
        }
        if (i10 == 187) {
            this.f10953G = false;
            return;
        }
        if (i10 == 19899) {
            this.f11001y = -1;
            this.f11002z = -1L;
            return;
        }
        if (i10 == 20533) {
            v(i10).f11037h = true;
            return;
        }
        if (i10 == 21968) {
            v(i10).f11054y = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f10995s;
            if (j12 != -1 && j12 != j10) {
                throw J.a("Multiple Segment elements not supported", null);
            }
            this.f10995s = j10;
            this.f10994r = j11;
            return;
        }
        if (i10 == 475249515) {
            this.f10951E = new C1791s();
            this.f10952F = new C1791s();
        } else if (i10 == 524531317 && !this.f11000x) {
            if (this.f10979d && this.f10948B != -1) {
                this.f10947A = true;
            } else {
                this.f10980d0.o(new G1.J.b(this.f10998v));
                this.f11000x = true;
            }
        }
    }

    protected void J(int i10, String str) throws J {
        if (i10 == 134) {
            v(i10).f11031b = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                v(i10).f11030a = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                v(i10).f11027X = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw J.a("DocType " + str + " not supported", null);
    }

    @Override // G1.InterfaceC0715p
    public final void b(r rVar) {
        this.f10980d0 = rVar;
        if (this.f10981e) {
            rVar = new t(rVar, this.f10982f);
        }
        this.f10980d0 = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f10950D = -9223372036854775807L;
        this.f10955I = 0;
        this.f10973a.reset();
        this.f10975b.e();
        F();
        for (int i10 = 0; i10 < this.f10977c.size(); i10++) {
            this.f10977c.valueAt(i10).n();
        }
    }

    @Override // G1.InterfaceC0715p
    public final int g(InterfaceC0716q interfaceC0716q, G1.I i10) {
        this.f10954H = false;
        boolean zA = true;
        while (zA && !this.f10954H) {
            zA = this.f10973a.a(interfaceC0716q);
            if (zA && D(i10, interfaceC0716q.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i11 = 0; i11 < this.f10977c.size(); i11++) {
            c cVarValueAt = this.f10977c.valueAt(i11);
            cVarValueAt.f();
            cVarValueAt.j();
        }
        return -1;
    }

    @Override // G1.InterfaceC0715p
    public final boolean h(InterfaceC0716q interfaceC0716q) {
        return new f().b(interfaceC0716q);
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0282  */
    protected void n(int i10, int i11, InterfaceC0716q interfaceC0716q) throws J {
        c cVar;
        int i12;
        c cVar2;
        c cVar3;
        long j10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        int i18 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.f10955I != 2) {
                    return;
                }
                y(this.f10977c.get(this.f10961O), this.f10964R, interfaceC0716q, i11);
                return;
            }
            if (i10 == 16877) {
                x(v(i10), interfaceC0716q, i11);
                return;
            }
            if (i10 == 16981) {
                l(i10);
                byte[] bArr = new byte[i11];
                this.f10999w.f11038i = bArr;
                interfaceC0716q.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr2 = new byte[i11];
                interfaceC0716q.readFully(bArr2, 0, i11);
                v(i10).f11039j = new O.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.f10987k.e(), (byte) 0);
                interfaceC0716q.readFully(this.f10987k.e(), 4 - i11, i11);
                this.f10987k.U(0);
                this.f11001y = (int) this.f10987k.J();
                return;
            }
            if (i10 == 25506) {
                l(i10);
                byte[] bArr3 = new byte[i11];
                this.f10999w.f11040k = bArr3;
                interfaceC0716q.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != 30322) {
                throw J.a("Unexpected id: " + i10, null);
            }
            l(i10);
            byte[] bArr4 = new byte[i11];
            this.f10999w.f11052w = bArr4;
            interfaceC0716q.readFully(bArr4, 0, i11);
            return;
        }
        if (this.f10955I == 0) {
            this.f10961O = (int) this.f10975b.d(interfaceC0716q, false, true, 8);
            this.f10962P = this.f10975b.b();
            this.f10957K = -9223372036854775807L;
            this.f10955I = 1;
            this.f10985i.Q(0);
        }
        c cVar4 = this.f10977c.get(this.f10961O);
        if (cVar4 == null) {
            interfaceC0716q.j(i11 - this.f10962P);
            this.f10955I = 0;
            return;
        }
        cVar4.f();
        if (this.f10955I == 1) {
            E(interfaceC0716q, 3);
            int i19 = (this.f10985i.e()[2] & 6) >> 1;
            byte b10 = 255;
            if (i19 == 0) {
                this.f10959M = 1;
                int[] iArrR = r(this.f10960N, 1);
                this.f10960N = iArrR;
                iArrR[0] = (i11 - this.f10962P) - 3;
            } else {
                int i20 = 4;
                E(interfaceC0716q, 4);
                int i21 = (this.f10985i.e()[3] & 255) + 1;
                this.f10959M = i21;
                int[] iArrR2 = r(this.f10960N, i21);
                this.f10960N = iArrR2;
                if (i19 == 2) {
                    int i22 = (i11 - this.f10962P) - 4;
                    int i23 = this.f10959M;
                    Arrays.fill(iArrR2, 0, i23, i22 / i23);
                } else {
                    if (i19 == 1) {
                        int i24 = 0;
                        int i25 = 0;
                        while (true) {
                            i13 = this.f10959M;
                            if (i24 >= i13 - 1) {
                                break;
                            }
                            this.f10960N[i24] = 0;
                            while (true) {
                                i14 = i20 + 1;
                                E(interfaceC0716q, i14);
                                int i26 = this.f10985i.e()[i20] & 255;
                                int[] iArr = this.f10960N;
                                i15 = iArr[i24] + i26;
                                iArr[i24] = i15;
                                if (i26 != 255) {
                                    break;
                                } else {
                                    i20 = i14;
                                }
                            }
                            i25 += i15;
                            i24++;
                            i20 = i14;
                        }
                        this.f10960N[i13 - 1] = ((i11 - this.f10962P) - i20) - i25;
                    } else {
                        if (i19 != 3) {
                            throw J.a("Unexpected lacing value: " + i19, null);
                        }
                        int i27 = 0;
                        int i28 = 0;
                        while (true) {
                            int i29 = this.f10959M;
                            if (i27 >= i29 - 1) {
                                cVar2 = cVar4;
                                this.f10960N[i29 - 1] = ((i11 - this.f10962P) - i20) - i28;
                                break;
                            }
                            this.f10960N[i27] = i17;
                            int i30 = i20 + 1;
                            E(interfaceC0716q, i30);
                            if (this.f10985i.e()[i20] == 0) {
                                throw J.a("No valid varint length mask found", null);
                            }
                            int i31 = i17;
                            while (true) {
                                if (i31 >= 8) {
                                    cVar3 = cVar4;
                                    j10 = 0;
                                    break;
                                }
                                int i32 = i18 << (7 - i31);
                                if ((this.f10985i.e()[i20] & i32) != 0) {
                                    i30 += i31;
                                    E(interfaceC0716q, i30);
                                    cVar3 = cVar4;
                                    j10 = (~i32) & this.f10985i.e()[i20] & b10;
                                    int i33 = i20 + 1;
                                    while (i33 < i30) {
                                        j10 = (j10 << 8) | ((long) (this.f10985i.e()[i33] & b10));
                                        i33++;
                                        b10 = 255;
                                    }
                                    if (i27 <= 0) {
                                        break;
                                    }
                                    j10 -= (1 << ((i31 * 7) + 6)) - 1;
                                    break;
                                }
                                i31++;
                                i18 = 1;
                                b10 = 255;
                            }
                            i20 = i30;
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                throw J.a("EBML lacing sample size out of range.", null);
                            }
                            int i34 = (int) j10;
                            int[] iArr2 = this.f10960N;
                            if (i27 != 0) {
                                i34 += iArr2[i27 - 1];
                            }
                            iArr2[i27] = i34;
                            i28 += i34;
                            i27++;
                            cVar4 = cVar3;
                            i17 = 0;
                            i18 = 1;
                            b10 = 255;
                        }
                    }
                    this.f10956J = this.f10950D + G((this.f10985i.e()[0] << 8) | (this.f10985i.e()[1] & 255));
                    cVar = cVar2;
                    if (cVar.f11033d != 2 || (i10 == 163 && (this.f10985i.e()[2] & 128) == 128)) {
                        i16 = 1;
                    } else {
                        i16 = 0;
                    }
                    this.f10963Q = i16;
                    this.f10955I = 2;
                    this.f10958L = 0;
                    i12 = 163;
                }
            }
            cVar2 = cVar4;
            this.f10956J = this.f10950D + G((this.f10985i.e()[0] << 8) | (this.f10985i.e()[1] & 255));
            cVar = cVar2;
            if (cVar.f11033d != 2) {
                i16 = 1;
            } else {
                i16 = 1;
            }
            this.f10963Q = i16;
            this.f10955I = 2;
            this.f10958L = 0;
            i12 = 163;
        } else {
            cVar = cVar4;
            i12 = 163;
        }
        if (i10 == i12) {
            while (true) {
                int i35 = this.f10958L;
                if (i35 >= this.f10959M) {
                    this.f10955I = 0;
                    return;
                }
                p(cVar, ((long) ((this.f10958L * cVar.f11034e) / 1000)) + this.f10956J, this.f10963Q, K(interfaceC0716q, cVar, this.f10960N[i35], false), 0);
                this.f10958L++;
            }
        } else {
            while (true) {
                int i36 = this.f10958L;
                if (i36 >= this.f10959M) {
                    return;
                }
                int[] iArr3 = this.f10960N;
                iArr3[i36] = K(interfaceC0716q, cVar, iArr3[i36], true);
                this.f10958L++;
            }
        }
    }

    protected void q(int i10) throws J {
        m();
        if (i10 == 160) {
            if (this.f10955I != 2) {
                return;
            }
            c cVar = this.f10977c.get(this.f10961O);
            cVar.f();
            if (this.f10966T > 0 && "A_OPUS".equals(cVar.f11031b)) {
                this.f10992p.R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f10966T).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f10959M; i12++) {
                i11 += this.f10960N[i12];
            }
            int i13 = 0;
            while (i13 < this.f10959M) {
                long j10 = this.f10956J + ((long) ((cVar.f11034e * i13) / 1000));
                int i14 = this.f10963Q;
                if (i13 == 0 && !this.f10965S) {
                    i14 |= 1;
                }
                int i15 = this.f10960N[i13];
                int i16 = i11 - i15;
                p(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.f10955I = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) C1774a.j(this.f10999w);
            String str = cVar2.f11031b;
            if (str == null) {
                throw J.a("CodecId is missing in TrackEntry element", null);
            }
            if (A(str)) {
                cVar2.i(this.f10980d0, cVar2.f11032c);
                this.f10977c.put(cVar2.f11032c, cVar2);
            }
            this.f10999w = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f11001y;
            if (i17 != -1) {
                long j11 = this.f11002z;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f10948B = j11;
                        return;
                    }
                    return;
                }
            }
            throw J.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            l(i10);
            c cVar3 = this.f10999w;
            if (cVar3.f11037h) {
                if (cVar3.f11039j == null) {
                    throw J.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f11041l = new C1271o(new C1271o.b(C1265i.f12216a, "video/webm", this.f10999w.f11039j.f2740b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            l(i10);
            c cVar4 = this.f10999w;
            if (cVar4.f11037h && cVar4.f11038i != null) {
                throw J.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f10996t == -9223372036854775807L) {
                this.f10996t = 1000000L;
            }
            long j12 = this.f10997u;
            if (j12 != -9223372036854775807L) {
                this.f10998v = G(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f10977c.size() == 0) {
                throw J.a("No valid tracks were found", null);
            }
            this.f10980d0.g();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f11000x) {
                this.f10980d0.o(o(this.f10951E, this.f10952F));
                this.f11000x = true;
            }
            this.f10951E = null;
            this.f10952F = null;
        }
    }

    protected void t(int i10, double d10) {
        if (i10 == 181) {
            v(i10).f11021R = (int) d10;
        }
        if (i10 == 17545) {
            this.f10997u = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                v(i10).f11008E = (float) d10;
                break;
            case 21970:
                v(i10).f11009F = (float) d10;
                break;
            case 21971:
                v(i10).f11010G = (float) d10;
                break;
            case 21972:
                v(i10).f11011H = (float) d10;
                break;
            case 21973:
                v(i10).f11012I = (float) d10;
                break;
            case 21974:
                v(i10).f11013J = (float) d10;
                break;
            case 21975:
                v(i10).f11014K = (float) d10;
                break;
            case 21976:
                v(i10).f11015L = (float) d10;
                break;
            case 21977:
                v(i10).f11016M = (float) d10;
                break;
            case 21978:
                v(i10).f11017N = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        v(i10).f11049t = (float) d10;
                        break;
                    case 30324:
                        v(i10).f11050u = (float) d10;
                        break;
                    case 30325:
                        v(i10).f11051v = (float) d10;
                        break;
                }
                break;
        }
    }

    protected c v(int i10) throws J {
        l(i10);
        return this.f10999w;
    }

    protected int w(int i10) {
        switch (i10) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void x(c cVar, InterfaceC0716q interfaceC0716q, int i10) {
        if (cVar.f11036g != 1685485123 && cVar.f11036g != 1685480259) {
            interfaceC0716q.j(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.f11018O = bArr;
        interfaceC0716q.readFully(bArr, 0, i10);
    }

    protected void y(c cVar, int i10, InterfaceC0716q interfaceC0716q, int i11) {
        if (i10 != 4 || !"V_VP9".equals(cVar.f11031b)) {
            interfaceC0716q.j(i11);
        } else {
            this.f10992p.Q(i11);
            interfaceC0716q.readFully(this.f10992p.e(), 0, i11);
        }
    }

    protected void z(int i10, long j10) throws J {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw J.a("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw J.a("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case 131:
                v(i10).f11033d = (int) j10;
                return;
            case 136:
                v(i10).f11026W = j10 == 1;
                return;
            case 155:
                this.f10957K = G(j10);
                return;
            case 159:
                v(i10).f11019P = (int) j10;
                return;
            case 176:
                v(i10).f11042m = (int) j10;
                return;
            case 179:
                k(i10);
                this.f10951E.a(G(j10));
                return;
            case 186:
                v(i10).f11043n = (int) j10;
                return;
            case 215:
                v(i10).f11032c = (int) j10;
                return;
            case 231:
                this.f10950D = G(j10);
                return;
            case 238:
                this.f10964R = (int) j10;
                return;
            case 241:
                if (this.f10953G) {
                    return;
                }
                k(i10);
                this.f10952F.a(j10);
                this.f10953G = true;
                return;
            case 251:
                this.f10965S = true;
                return;
            case 16871:
                v(i10).f11036g = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw J.a("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw J.a("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw J.a("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw J.a("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw J.a("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f11002z = j10 + this.f10995s;
                return;
            case 21432:
                int i11 = (int) j10;
                l(i10);
                if (i11 == 0) {
                    this.f10999w.f11053x = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f10999w.f11053x = 2;
                    return;
                } else if (i11 == 3) {
                    this.f10999w.f11053x = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f10999w.f11053x = 3;
                    return;
                }
            case 21680:
                v(i10).f11045p = (int) j10;
                return;
            case 21682:
                v(i10).f11047r = (int) j10;
                return;
            case 21690:
                v(i10).f11046q = (int) j10;
                return;
            case 21930:
                v(i10).f11025V = j10 == 1;
                return;
            case 21938:
                l(i10);
                c cVar = this.f10999w;
                cVar.f11054y = true;
                cVar.f11044o = (int) j10;
                return;
            case 21998:
                v(i10).f11035f = (int) j10;
                return;
            case 22186:
                v(i10).f11022S = j10;
                return;
            case 22203:
                v(i10).f11023T = j10;
                return;
            case 25188:
                v(i10).f11020Q = (int) j10;
                return;
            case 30114:
                this.f10966T = j10;
                return;
            case 30321:
                l(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f10999w.f11048s = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f10999w.f11048s = 1;
                    return;
                } else if (i12 == 2) {
                    this.f10999w.f11048s = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f10999w.f11048s = 3;
                    return;
                }
            case 2352003:
                v(i10).f11034e = (int) j10;
                return;
            case 2807729:
                this.f10996t = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        l(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f10999w.f11005B = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f10999w.f11005B = 1;
                            return;
                        }
                    case 21946:
                        l(i10);
                        int iL = C1266j.l((int) j10);
                        if (iL != -1) {
                            this.f10999w.f11004A = iL;
                            return;
                        }
                        return;
                    case 21947:
                        l(i10);
                        this.f10999w.f11054y = true;
                        int iK = C1266j.k((int) j10);
                        if (iK != -1) {
                            this.f10999w.f11055z = iK;
                            return;
                        }
                        return;
                    case 21948:
                        v(i10).f11006C = (int) j10;
                        return;
                    case 21949:
                        v(i10).f11007D = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    e(Y1.c cVar, int i10, d2.r.a aVar) {
        this.f10995s = -1L;
        this.f10996t = -9223372036854775807L;
        this.f10997u = -9223372036854775807L;
        this.f10998v = -9223372036854775807L;
        this.f10948B = -1L;
        this.f10949C = -1L;
        this.f10950D = -9223372036854775807L;
        this.f10973a = cVar;
        cVar.b(new b());
        this.f10982f = aVar;
        this.f10979d = (i10 & 1) == 0;
        this.f10981e = (i10 & 2) == 0;
        this.f10975b = new g();
        this.f10977c = new SparseArray<>();
        this.f10985i = new C(4);
        this.f10986j = new C(ByteBuffer.allocate(4).putInt(-1).array());
        this.f10987k = new C(4);
        this.f10983g = new C(p053d1.d.f30728a);
        this.f10984h = new C(4);
        this.f10988l = new C();
        this.f10989m = new C();
        this.f10990n = new C(8);
        this.f10991o = new C();
        this.f10992p = new C();
        this.f10960N = new int[1];
    }

    @Override // G1.InterfaceC0715p
    public final void release() {
    }
}
