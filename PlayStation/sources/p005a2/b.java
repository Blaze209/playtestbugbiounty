package p005a2;

import G1.B;
import G1.C0700a;
import G1.C0701b;
import G1.C0702c;
import G1.C0703d;
import G1.C0713n;
import G1.C0717s;
import T8.AbstractC1093y;
import Z0.C1266j;
import Z0.C1271o;
import Z0.C1276u;
import Z0.H;
import Z0.I;
import Z0.J;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1779f;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: AtomParsers.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f13068a = S.C0("OpusHead");

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f13072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f13073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C f13074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C f13075g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13076h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13077i;

        public a(C c10, C c11, boolean z10) throws J {
            this.f13075g = c10;
            this.f13074f = c11;
            this.f13073e = z10;
            c11.U(12);
            this.f13069a = c11.L();
            c10.U(12);
            this.f13077i = c10.L();
            C0717s.a(c10.q() == 1, "first_chunk must be 1");
            this.f13070b = -1;
        }

        public boolean a() {
            int i10 = this.f13070b + 1;
            this.f13070b = i10;
            if (i10 == this.f13069a) {
                return false;
            }
            this.f13072d = this.f13073e ? this.f13074f.M() : this.f13074f.J();
            if (this.f13070b == this.f13076h) {
                this.f13071c = this.f13075g.L();
                this.f13075g.V(4);
                int i11 = this.f13077i - 1;
                this.f13077i = i11;
                this.f13076h = i11 > 0 ? this.f13075g.L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: a2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class C0181b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f13078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f13079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f13080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f13081d;

        public C0181b(String str, byte[] bArr, long j10, long j11) {
            this.f13078a = str;
            this.f13079b = bArr;
            this.f13080c = j10;
            this.f13081d = j11;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private interface c {
        int a();

        int b();

        int c();
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t[] f13082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C1276u f13083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13085d = 0;

        public d(int i10) {
            this.f13082a = new t[i10];
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C f13088c;

        public e(a2.a.b bVar, C1276u c1276u) {
            C c10 = bVar.f13067b;
            this.f13088c = c10;
            c10.U(12);
            int iL = c10.L();
            if ("audio/raw".equals(c1276u.f12337n)) {
                int iQ0 = S.q0(c1276u.f12315D, c1276u.f12313B);
                if (iL == 0 || iL % iQ0 != 0) {
                    r.i("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iQ0 + ", stsz sample size: " + iL);
                    iL = iQ0;
                }
            }
            this.f13086a = iL == 0 ? -1 : iL;
            this.f13087b = c10.L();
        }

        @Override // a2.b.c
        public int a() {
            return this.f13086a;
        }

        @Override // a2.b.c
        public int b() {
            return this.f13087b;
        }

        @Override // a2.b.c
        public int c() {
            int i10 = this.f13086a;
            return i10 == -1 ? this.f13088c.L() : i10;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C f13089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f13092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13093e;

        public f(a2.a.b bVar) {
            C c10 = bVar.f13067b;
            this.f13089a = c10;
            c10.U(12);
            this.f13091c = c10.L() & 255;
            this.f13090b = c10.L();
        }

        @Override // a2.b.c
        public int a() {
            return -1;
        }

        @Override // a2.b.c
        public int b() {
            return this.f13090b;
        }

        @Override // a2.b.c
        public int c() {
            int i10 = this.f13091c;
            if (i10 == 8) {
                return this.f13089a.H();
            }
            if (i10 == 16) {
                return this.f13089a.N();
            }
            int i11 = this.f13092d;
            this.f13092d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f13093e & 15;
            }
            int iH = this.f13089a.H();
            this.f13093e = iH;
            return (iH & 240) >> 4;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f13095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13096c;

        public g(int i10, long j10, int i11) {
            this.f13094a = i10;
            this.f13095b = j10;
            this.f13096c = i11;
        }
    }

    private static s A(p005a2.a.C0180a c0180a, a2.a.b bVar, long j10, C1271o c1271o, boolean z10, boolean z11) throws J {
        long[] jArr;
        long[] jArr2;
        p005a2.a.C0180a c0180aF;
        Pair<long[], long[]> pairJ;
        p005a2.a.C0180a c0180a2 = (p005a2.a.C0180a) C1774a.f(c0180a.f(1835297121));
        int iE = e(m(((a2.a.b) C1774a.f(c0180a2.g(1751411826))).f13067b));
        if (iE == -1) {
            return null;
        }
        g gVarZ = z(((a2.a.b) C1774a.f(c0180a.g(1953196132))).f13067b);
        long j11 = j10 == -9223372036854775807L ? gVarZ.f13095b : j10;
        long j12 = r(bVar.f13067b).f30727v;
        long jR1 = j11 != -9223372036854775807L ? S.r1(j11, 1000000L, j12) : -9223372036854775807L;
        p005a2.a.C0180a c0180a3 = (p005a2.a.C0180a) C1774a.f(((p005a2.a.C0180a) C1774a.f(c0180a2.f(1835626086))).f(1937007212));
        Pair<Long, String> pairO = o(((a2.a.b) C1774a.f(c0180a2.g(1835296868))).f13067b);
        a2.a.b bVarG = c0180a3.g(1937011556);
        if (bVarG == null) {
            throw J.a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d dVarX = x(bVarG.f13067b, gVarZ.f13094a, gVarZ.f13096c, (String) pairO.second, c1271o, z11);
        if (z10 || (c0180aF = c0180a.f(1701082227)) == null || (pairJ = j(c0180aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairJ.first;
            jArr2 = (long[]) pairJ.second;
            jArr = jArr3;
        }
        if (dVarX.f13083b == null) {
            return null;
        }
        return new s(gVarZ.f13094a, iE, ((Long) pairO.first).longValue(), j12, jR1, dVarX.f13083b, dVarX.f13085d, dVarX.f13082a, dVarX.f13084c, jArr, jArr2);
    }

    public static List<v> B(p005a2.a.C0180a c0180a, B b10, long j10, C1271o c1271o, boolean z10, boolean z11, S8.f<s, s> fVar) {
        s sVarApply;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c0180a.f13066d.size(); i10++) {
            p005a2.a.C0180a c0180a2 = c0180a.f13066d.get(i10);
            if (c0180a2.f13063a == 1953653099 && (sVarApply = fVar.apply(A(c0180a2, (a2.a.b) C1774a.f(c0180a.g(1836476516)), j10, c1271o, z10, z11))) != null) {
                arrayList.add(w(sVarApply, (p005a2.a.C0180a) C1774a.f(((p005a2.a.C0180a) C1774a.f(((p005a2.a.C0180a) C1774a.f(c0180a2.f(1835297121))).f(1835626086))).f(1937007212)), b10));
            }
        }
        return arrayList;
    }

    public static H C(a2.a.b bVar) {
        C c10 = bVar.f13067b;
        c10.U(8);
        H h10 = new H(new H.b[0]);
        while (c10.a() >= 8) {
            int iF = c10.f();
            int iQ = c10.q();
            int iQ2 = c10.q();
            if (iQ2 == 1835365473) {
                c10.U(iF);
                h10 = h10.b(D(c10, iF + iQ));
            } else if (iQ2 == 1936553057) {
                c10.U(iF);
                h10 = h10.b(q.b(c10, iF + iQ));
            } else if (iQ2 == -1451722374) {
                h10 = h10.b(F(c10));
            }
            c10.U(iF + iQ);
        }
        return h10;
    }

    private static H D(C c10, int i10) {
        c10.V(8);
        f(c10);
        while (c10.f() < i10) {
            int iF = c10.f();
            int iQ = c10.q();
            if (c10.q() == 1768715124) {
                c10.U(iF);
                return n(c10, iF + iQ);
            }
            c10.U(iF + iQ);
        }
        return null;
    }

    private static void E(C c10, int i10, int i11, int i12, int i13, int i14, C1271o c1271o, d dVar, int i15) throws J {
        String str;
        float f10;
        int i16;
        int i17;
        int i18;
        int i19 = i11;
        int i20 = i12;
        C1271o c1271oC = c1271o;
        d dVar2 = dVar;
        c10.U(i19 + 16);
        c10.V(16);
        int iN = c10.N();
        int iN2 = c10.N();
        c10.V(50);
        int iF = c10.f();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, t> pairU = u(c10, i19, i20);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                c1271oC = c1271oC == null ? null : c1271oC.c(((t) pairU.second).f13227b);
                dVar2.f13082a[i15] = (t) pairU.second;
            }
            c10.U(iF);
        }
        String str2 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fS = 1.0f;
        int i21 = 8;
        int i22 = 8;
        List<byte[]> listA = null;
        String str3 = null;
        byte[] bArrT = null;
        int i23 = -1;
        int i24 = -1;
        int iK = -1;
        int i25 = -1;
        int iL = -1;
        ByteBuffer byteBufferA = null;
        C0181b c0181bK = null;
        boolean z10 = false;
        while (iF - i19 < i20) {
            c10.U(iF);
            int iF2 = c10.f();
            int iQ = c10.q();
            if (iQ == 0 && c10.f() - i19 == i20) {
                break;
            }
            C0717s.a(iQ > 0, "childAtomSize must be positive");
            int iQ2 = c10.q();
            if (iQ2 == 1635148611) {
                C0717s.a(str == null, null);
                c10.U(iF2 + 8);
                C0703d c0703dB = C0703d.b(c10);
                List<byte[]> list = c0703dB.f2795a;
                dVar2.f13084c = c0703dB.f2796b;
                if (!z10) {
                    fS = c0703dB.f2805k;
                }
                String str4 = c0703dB.f2806l;
                int i26 = c0703dB.f2804j;
                int i27 = c0703dB.f2801g;
                int i28 = c0703dB.f2802h;
                int i29 = c0703dB.f2803i;
                int i30 = c0703dB.f2799e;
                c1271oC = c1271oC;
                iIntValue = iIntValue;
                str2 = str2;
                i24 = i26;
                iK = i27;
                i25 = i28;
                iL = i29;
                i22 = c0703dB.f2800f;
                i21 = i30;
                listA = list;
                str = "video/avc";
                str3 = str4;
            } else if (iQ2 == 1752589123) {
                C0717s.a(str == null, null);
                c10.U(iF2 + 8);
                G1.C cA = G1.C.a(c10);
                List<byte[]> list2 = cA.f2691a;
                dVar2.f13084c = cA.f2692b;
                if (!z10) {
                    fS = cA.f2700j;
                }
                int i31 = cA.f2701k;
                String str5 = cA.f2702l;
                int i32 = cA.f2697g;
                c1271oC = c1271oC;
                i24 = i31;
                iIntValue = iIntValue;
                str2 = str2;
                iK = i32;
                i25 = cA.f2698h;
                iL = cA.f2699i;
                str = "video/hevc";
                i21 = cA.f2695e;
                str3 = str5;
                listA = list2;
                i22 = cA.f2696f;
            } else {
                if (iQ2 == 1685480259 || iQ2 == 1685485123) {
                    c1271oC = c1271oC;
                    iIntValue = iIntValue;
                    str2 = str2;
                    f10 = fS;
                    i16 = i21;
                    i17 = iK;
                    i18 = iL;
                    C0713n c0713nA = C0713n.a(c10);
                    if (c0713nA != null) {
                        str3 = c0713nA.f2875c;
                        str = "video/dolby-vision";
                    }
                } else if (iQ2 == 1987076931) {
                    C0717s.a(str == null, null);
                    String str6 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    c10.U(iF2 + 12);
                    c10.V(2);
                    int iH = c10.H();
                    int i33 = iH >> 4;
                    boolean z11 = (iH & 1) != 0;
                    int iH2 = c10.H();
                    int iH3 = c10.H();
                    iK = C1266j.k(iH2);
                    i25 = z11 ? 1 : 2;
                    iL = C1266j.l(iH3);
                    c1271oC = c1271oC;
                    i21 = i33;
                    i22 = i21;
                    iIntValue = iIntValue;
                    str2 = str2;
                    str = str6;
                } else if (iQ2 == 1635135811) {
                    int i34 = iQ - 8;
                    byte[] bArr = new byte[i34];
                    c10.l(bArr, 0, i34);
                    listA = AbstractC1093y.A(bArr);
                    c10.U(iF2 + 8);
                    C1266j c1266jH = h(c10);
                    int i35 = c1266jH.f12234e;
                    int i36 = c1266jH.f12235f;
                    int i37 = c1266jH.f12230a;
                    int i38 = c1266jH.f12231b;
                    iL = c1266jH.f12232c;
                    c1271oC = c1271oC;
                    iIntValue = iIntValue;
                    str2 = str2;
                    iK = i37;
                    i25 = i38;
                    str = "video/av01";
                    i21 = i35;
                    i22 = i36;
                } else if (iQ2 == 1668050025) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer = byteBufferA;
                    byteBuffer.position(21);
                    byteBuffer.putShort(c10.D());
                    byteBuffer.putShort(c10.D());
                    byteBufferA = byteBuffer;
                } else if (iQ2 == 1835295606) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer2 = byteBufferA;
                    short sD = c10.D();
                    short sD2 = c10.D();
                    short sD3 = c10.D();
                    short sD4 = c10.D();
                    short sD5 = c10.D();
                    short sD6 = c10.D();
                    int i39 = i21;
                    short sD7 = c10.D();
                    short sD8 = c10.D();
                    long J10 = c10.J();
                    long J11 = c10.J();
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(sD5);
                    byteBuffer2.putShort(sD6);
                    byteBuffer2.putShort(sD);
                    byteBuffer2.putShort(sD2);
                    byteBuffer2.putShort(sD3);
                    byteBuffer2.putShort(sD4);
                    byteBuffer2.putShort(sD7);
                    byteBuffer2.putShort(sD8);
                    byteBuffer2.putShort((short) (J10 / 10000));
                    byteBuffer2.putShort((short) (J11 / 10000));
                    byteBufferA = byteBuffer2;
                    i21 = i39;
                    fS = fS;
                } else {
                    c1271oC = c1271oC;
                    iIntValue = iIntValue;
                    str2 = str2;
                    f10 = fS;
                    i16 = i21;
                    if (iQ2 == 1681012275) {
                        C0717s.a(str == null, null);
                        str = str2;
                    } else if (iQ2 == 1702061171) {
                        C0717s.a(str == null, null);
                        c0181bK = k(c10, iF2);
                        String str7 = c0181bK.f13078a;
                        byte[] bArr2 = c0181bK.f13079b;
                        if (bArr2 != null) {
                            listA = AbstractC1093y.A(bArr2);
                        }
                        str = str7;
                    } else if (iQ2 == 1885434736) {
                        fS = s(c10, iF2);
                        i21 = i16;
                        z10 = true;
                    } else if (iQ2 == 1937126244) {
                        bArrT = t(c10, iF2, iQ);
                    } else if (iQ2 == 1936995172) {
                        int iH4 = c10.H();
                        c10.V(3);
                        if (iH4 == 0) {
                            int iH5 = c10.H();
                            if (iH5 == 0) {
                                i23 = 0;
                            } else if (iH5 == 1) {
                                i23 = 1;
                            } else if (iH5 == 2) {
                                i23 = 2;
                            } else if (iH5 == 3) {
                                i23 = 3;
                            }
                        }
                    } else if (iQ2 == 1668246642) {
                        i17 = iK;
                        i18 = iL;
                        if (i17 == -1 && i18 == -1) {
                            int iQ3 = c10.q();
                            if (iQ3 == 1852009592 || iQ3 == 1852009571) {
                                int iN3 = c10.N();
                                int iN4 = c10.N();
                                c10.V(2);
                                boolean z12 = iQ == 19 && (c10.H() & 128) != 0;
                                iK = C1266j.k(iN3);
                                i25 = z12 ? 1 : 2;
                                iL = C1266j.l(iN4);
                            } else {
                                r.i("AtomParsers", "Unsupported color type: " + p005a2.a.a(iQ3));
                            }
                        }
                        i21 = i16;
                        fS = f10;
                    } else {
                        i17 = iK;
                        i18 = iL;
                    }
                    i21 = i16;
                    fS = f10;
                }
                iK = i17;
                iL = i18;
                i21 = i16;
                fS = f10;
            }
            iF += iQ;
            i19 = i11;
            i20 = i12;
            dVar2 = dVar;
            iIntValue = iIntValue;
            str2 = str2;
            c1271oC = c1271oC;
        }
        C1271o c1271o2 = c1271oC;
        float f11 = fS;
        int i40 = i21;
        int i41 = iK;
        int i42 = iL;
        if (str == null) {
            return;
        }
        C1276u.b bVarP = new C1276u.b().Z(i13).o0(str).O(str3).v0(iN).Y(iN2).k0(f11).n0(i14).l0(bArrT).r0(i23).b0(listA).g0(i24).U(c1271o2).P(new C1266j.b().d(i41).c(i25).e(i42).f(byteBufferA != null ? byteBufferA.array() : null).g(i40).b(i22).a());
        if (c0181bK != null) {
            bVarP.M(W8.f.l(c0181bK.f13080c)).j0(W8.f.l(c0181bK.f13081d));
        }
        dVar.f13083b = bVarP.K();
    }

    private static H F(C c10) {
        short sD = c10.D();
        c10.V(2);
        String strE = c10.E(sD);
        int iMax = Math.max(strE.lastIndexOf(43), strE.lastIndexOf(45));
        try {
            return new H(new p053d1.b(Float.parseFloat(strE.substring(0, iMax)), Float.parseFloat(strE.substring(iMax, strE.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[S.s(4, 0, length)] && jArr[S.s(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static boolean c(int i10) {
        return i10 != 1;
    }

    private static int d(C c10, int i10, int i11, int i12) throws J {
        int iF = c10.f();
        C0717s.a(iF >= i11, null);
        while (iF - i11 < i12) {
            c10.U(iF);
            int iQ = c10.q();
            C0717s.a(iQ > 0, "childAtomSize must be positive");
            if (c10.q() == i10) {
                return iF;
            }
            iF += iQ;
        }
        return -1;
    }

    private static int e(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    public static void f(C c10) {
        int iF = c10.f();
        c10.V(4);
        if (c10.q() != 1751411826) {
            iF += 4;
        }
        c10.U(iF);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:144:0x0214  */
    /* JADX WARN: Code duplicated, block: B:146:0x021a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0238  */
    /* JADX WARN: Code duplicated, block: B:153:0x023d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0248  */
    /* JADX WARN: Code duplicated, block: B:157:0x0252  */
    /* JADX WARN: Code duplicated, block: B:158:0x0257  */
    /* JADX WARN: Code duplicated, block: B:159:0x0262  */
    /* JADX WARN: Code duplicated, block: B:164:0x0270  */
    /* JADX WARN: Code duplicated, block: B:199:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:201:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:203:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:205:0x03df  */
    /* JADX WARN: Code duplicated, block: B:207:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:208:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:210:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:228:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0139  */
    private static void g(C c10, int i10, int i11, int i12, int i13, String str, boolean z10, C1271o c1271o, d dVar, int i14) throws J {
        int iN;
        int iN2;
        int I10;
        int iQ;
        int i15;
        String str2;
        String str3;
        int i16;
        String str4;
        List<byte[]> listA;
        String str5;
        C0181b c0181bK;
        int iQ2;
        boolean z11;
        int iQ3;
        String str6;
        int iD;
        byte[] bArr;
        char c11;
        int iH;
        byte[] bArr2;
        int iH2;
        String str7;
        byte[] bArr3;
        AbstractC1093y abstractC1093yB;
        int i17 = i11;
        int i18 = i12;
        C1271o c1271oC = c1271o;
        c10.U(i17 + 16);
        if (z10) {
            iN = c10.N();
            c10.V(6);
        } else {
            c10.V(8);
            iN = 0;
        }
        if (iN == 0 || iN == 1) {
            iN2 = c10.N();
            c10.V(6);
            I10 = c10.I();
            c10.U(c10.f() - 4);
            iQ = c10.q();
            if (iN == 1) {
                c10.V(16);
            }
            i15 = -1;
        } else {
            if (iN != 2) {
                return;
            }
            c10.V(16);
            I10 = (int) Math.round(c10.o());
            iN2 = c10.L();
            c10.V(4);
            int iL = c10.L();
            int iL2 = c10.L();
            boolean z12 = (iL2 & 1) != 0;
            boolean z13 = (iL2 & 2) != 0;
            if (z12) {
                if (iL == 32) {
                    i15 = 4;
                } else {
                    i15 = -1;
                }
            } else if (iL == 8) {
                i15 = 3;
            } else if (iL == 16) {
                i15 = z13 ? 268435456 : 2;
            } else if (iL == 24) {
                i15 = z13 ? 1342177280 : 21;
            } else if (iL == 32) {
                i15 = z13 ? 1610612736 : 22;
            } else {
                i15 = -1;
            }
            c10.V(8);
            iQ = 0;
        }
        int iF = c10.f();
        int iIntValue = i10;
        if (iIntValue == 1701733217) {
            Pair<Integer, t> pairU = u(c10, i17, i18);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                c1271oC = c1271oC == null ? null : c1271oC.c(((t) pairU.second).f13227b);
                dVar.f13082a[i14] = (t) pairU.second;
            }
            c10.U(iF);
        }
        String str8 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue == 1936684916) {
                    i16 = 2;
                } else if (iIntValue == 1953984371) {
                    i16 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i15 == -1) {
                        i16 = 2;
                    } else {
                        i16 = i15;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    i16 = i15;
                    str3 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i16 = i15;
                    str3 = null;
                }
                int i19 = i16;
                str4 = str3;
                listA = null;
                str5 = null;
                c0181bK = null;
                while (iF - i17 < i18) {
                    c10.U(iF);
                    iQ2 = c10.q();
                    if (iQ2 > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    C0717s.a(z11, "childAtomSize must be positive");
                    iQ3 = c10.q();
                    if (iQ3 == 1835557187) {
                        c10.U(iF + 8);
                        c10.V(1);
                        iH2 = c10.H();
                        c10.V(1);
                        if (Objects.equals(str4, str8)) {
                            str7 = String.format("mhm1.%02X", Integer.valueOf(iH2));
                        } else {
                            str7 = String.format("mha1.%02X", Integer.valueOf(iH2));
                        }
                        String str9 = str7;
                        int iN3 = c10.N();
                        bArr3 = new byte[iN3];
                        c10.l(bArr3, 0, iN3);
                        if (listA == null) {
                            abstractC1093yB = AbstractC1093y.A(bArr3);
                        } else {
                            abstractC1093yB = AbstractC1093y.B(bArr3, listA.get(0));
                        }
                        listA = abstractC1093yB;
                        str5 = str9;
                    } else {
                        if (iQ3 == 1835557200) {
                            c10.U(iF + 8);
                            iH = c10.H();
                            if (iH > 0) {
                                bArr2 = new byte[iH];
                                str6 = str8;
                                c10.l(bArr2, 0, iH);
                                if (listA == null) {
                                    listA = AbstractC1093y.A(bArr2);
                                } else {
                                    listA = AbstractC1093y.B(listA.get(0), bArr2);
                                }
                            }
                        } else {
                            str6 = str8;
                            if (iQ3 != 1702061171 || (z10 && iQ3 == 2002876005)) {
                                if (iQ3 == 1702061171) {
                                    iD = iF;
                                } else {
                                    iD = d(c10, 1702061171, iF, iQ2);
                                }
                                if (iD != -1) {
                                    c0181bK = k(c10, iD);
                                    str4 = c0181bK.f13078a;
                                    bArr = c0181bK.f13079b;
                                    if (bArr != null) {
                                        if ("audio/vorbis".equals(str4)) {
                                            listA = G1.S.e(bArr);
                                        } else {
                                            if ("audio/mp4a-latm".equals(str4)) {
                                                C0700a.b bVarF = C0700a.f(bArr);
                                                int i20 = bVarF.f2773a;
                                                int i21 = bVarF.f2774b;
                                                str5 = bVarF.f2775c;
                                                I10 = i20;
                                                iN2 = i21;
                                            }
                                            listA = AbstractC1093y.A(bArr);
                                        }
                                    }
                                }
                            } else {
                                if (iQ3 == 1684103987) {
                                    c10.U(iF + 8);
                                    dVar.f13083b = C0701b.d(c10, Integer.toString(i13), str, c1271oC);
                                } else if (iQ3 == 1684366131) {
                                    c10.U(iF + 8);
                                    dVar.f13083b = C0701b.h(c10, Integer.toString(i13), str, c1271oC);
                                } else if (iQ3 == 1684103988) {
                                    c10.U(iF + 8);
                                    dVar.f13083b = C0702c.b(c10, Integer.toString(i13), str, c1271oC);
                                } else if (iQ3 == 1684892784) {
                                    if (iQ <= 0) {
                                        throw J.a("Invalid sample rate for Dolby TrueHD MLP stream: " + iQ, null);
                                    }
                                    I10 = iQ;
                                    iN2 = 2;
                                } else if (iQ3 == 1684305011 || iQ3 == 1969517683) {
                                    c11 = 24931;
                                    dVar.f13083b = new C1276u.b().Z(i13).o0(str4).N(iN2).p0(I10).U(c1271oC).e0(str).K();
                                } else if (iQ3 == 1682927731) {
                                    int i22 = iQ2 - 8;
                                    byte[] bArr4 = f13068a;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i22);
                                    c10.U(iF + 8);
                                    c10.l(bArrCopyOf, bArr4.length, i22);
                                    listA = G1.H.a(bArrCopyOf);
                                } else if (iQ3 == 1684425825) {
                                    byte[] bArr5 = new byte[iQ2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[2] = 97;
                                    bArr5[3] = 67;
                                    c10.U(iF + 12);
                                    c10.l(bArr5, 4, iQ2 - 12);
                                    listA = AbstractC1093y.A(bArr5);
                                } else {
                                    c11 = 24931;
                                    if (iQ3 == 1634492771) {
                                        int i23 = iQ2 - 12;
                                        byte[] bArr6 = new byte[i23];
                                        c10.U(iF + 12);
                                        c10.l(bArr6, 0, i23);
                                        Pair<Integer, Integer> pairG = C1779f.g(bArr6);
                                        int iIntValue2 = ((Integer) pairG.first).intValue();
                                        iN2 = ((Integer) pairG.second).intValue();
                                        listA = AbstractC1093y.A(bArr6);
                                        I10 = iIntValue2;
                                    }
                                }
                                c11 = 24931;
                            }
                            iF += iQ2;
                            i17 = i11;
                            i18 = i12;
                            str8 = str6;
                        }
                        iF += iQ2;
                        i17 = i11;
                        i18 = i12;
                        str8 = str6;
                    }
                    str6 = str8;
                    iF += iQ2;
                    i17 = i11;
                    i18 = i12;
                    str8 = str6;
                }
                if (dVar.f13083b == null || str4 == null) {
                }
                C1276u.b bVarE0 = new C1276u.b().Z(i13).o0(str4).O(str5).N(iN2).p0(I10).i0(i19).b0(listA).U(c1271oC).e0(str);
                if (c0181bK != null) {
                    bVarE0.M(W8.f.l(c0181bK.f13080c)).j0(W8.f.l(c0181bK.f13081d));
                }
                dVar.f13083b = bVarE0.K();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i16 = i15;
        int i110 = i16;
        str4 = str3;
        listA = null;
        str5 = null;
        c0181bK = null;
        while (iF - i17 < i18) {
            c10.U(iF);
            iQ2 = c10.q();
            if (iQ2 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            C0717s.a(z11, "childAtomSize must be positive");
            iQ3 = c10.q();
            if (iQ3 == 1835557187) {
                c10.U(iF + 8);
                c10.V(1);
                iH2 = c10.H();
                c10.V(1);
                if (Objects.equals(str4, str8)) {
                    str7 = String.format("mhm1.%02X", Integer.valueOf(iH2));
                } else {
                    str7 = String.format("mha1.%02X", Integer.valueOf(iH2));
                }
                String str10 = str7;
                int iN4 = c10.N();
                bArr3 = new byte[iN4];
                c10.l(bArr3, 0, iN4);
                if (listA == null) {
                    abstractC1093yB = AbstractC1093y.A(bArr3);
                } else {
                    abstractC1093yB = AbstractC1093y.B(bArr3, listA.get(0));
                }
                listA = abstractC1093yB;
                str5 = str10;
            } else {
                if (iQ3 == 1835557200) {
                    c10.U(iF + 8);
                    iH = c10.H();
                    if (iH > 0) {
                        bArr2 = new byte[iH];
                        str6 = str8;
                        c10.l(bArr2, 0, iH);
                        if (listA == null) {
                            listA = AbstractC1093y.A(bArr2);
                        } else {
                            listA = AbstractC1093y.B(listA.get(0), bArr2);
                        }
                    }
                } else {
                    str6 = str8;
                    if (iQ3 != 1702061171) {
                        if (iQ3 == 1702061171) {
                            iD = iF;
                        } else {
                            iD = d(c10, 1702061171, iF, iQ2);
                        }
                        if (iD != -1) {
                            c0181bK = k(c10, iD);
                            str4 = c0181bK.f13078a;
                            bArr = c0181bK.f13079b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listA = G1.S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C0700a.b bVarF2 = C0700a.f(bArr);
                                        int i24 = bVarF2.f2773a;
                                        int i25 = bVarF2.f2774b;
                                        str5 = bVarF2.f2775c;
                                        I10 = i24;
                                        iN2 = i25;
                                    }
                                    listA = AbstractC1093y.A(bArr);
                                }
                            }
                        }
                    } else {
                        if (iQ3 == 1702061171) {
                            iD = iF;
                        } else {
                            iD = d(c10, 1702061171, iF, iQ2);
                        }
                        if (iD != -1) {
                            c0181bK = k(c10, iD);
                            str4 = c0181bK.f13078a;
                            bArr = c0181bK.f13079b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listA = G1.S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C0700a.b bVarF3 = C0700a.f(bArr);
                                        int i26 = bVarF3.f2773a;
                                        int i27 = bVarF3.f2774b;
                                        str5 = bVarF3.f2775c;
                                        I10 = i26;
                                        iN2 = i27;
                                    }
                                    listA = AbstractC1093y.A(bArr);
                                }
                            }
                        }
                    }
                    iF += iQ2;
                    i17 = i11;
                    i18 = i12;
                    str8 = str6;
                }
                iF += iQ2;
                i17 = i11;
                i18 = i12;
                str8 = str6;
            }
            str6 = str8;
            iF += iQ2;
            i17 = i11;
            i18 = i12;
            str8 = str6;
        }
        if (dVar.f13083b == null) {
        }
    }

    private static C1266j h(C c10) {
        C1266j.b bVar = new C1266j.b();
        p037c1.B b10 = new p037c1.B(c10.e());
        b10.p(c10.f() * 8);
        b10.s(1);
        int iH = b10.h(3);
        b10.r(6);
        boolean zG = b10.g();
        boolean zG2 = b10.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        b10.r(13);
        b10.q();
        int iH2 = b10.h(4);
        if (iH2 != 1) {
            r.g("AtomParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (b10.g()) {
            r.g("AtomParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = b10.g();
        b10.q();
        if (zG3 && b10.h(8) > 127) {
            r.g("AtomParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = b10.h(3);
        b10.q();
        if (b10.g()) {
            r.g("AtomParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (b10.g()) {
            r.g("AtomParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (b10.g()) {
            r.g("AtomParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = b10.h(5);
        boolean z10 = false;
        for (int i10 = 0; i10 <= iH4; i10++) {
            b10.r(12);
            if (b10.h(5) > 7) {
                b10.q();
            }
        }
        int iH5 = b10.h(4);
        int iH6 = b10.h(4);
        b10.r(iH5 + 1);
        b10.r(iH6 + 1);
        if (b10.g()) {
            b10.r(7);
        }
        b10.r(7);
        boolean zG4 = b10.g();
        if (zG4) {
            b10.r(2);
        }
        if ((b10.g() ? 2 : b10.h(1)) > 0 && !b10.g()) {
            b10.r(1);
        }
        if (zG4) {
            b10.r(3);
        }
        b10.r(3);
        boolean zG5 = b10.g();
        if (iH3 == 2 && zG5) {
            b10.q();
        }
        if (iH3 != 1 && b10.g()) {
            z10 = true;
        }
        if (b10.g()) {
            int iH7 = b10.h(8);
            int iH8 = b10.h(8);
            bVar.d(C1266j.k(iH7)).c(((z10 || iH7 != 1 || iH8 != 13 || b10.h(8) != 0) ? b10.h(1) : 1) != 1 ? 2 : 1).e(C1266j.l(iH8));
        }
        return bVar.a();
    }

    static Pair<Integer, t> i(C c10, int i10, int i11) throws J {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strE = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            c10.U(i12);
            int iQ = c10.q();
            int iQ2 = c10.q();
            if (iQ2 == 1718775137) {
                numValueOf = Integer.valueOf(c10.q());
            } else if (iQ2 == 1935894637) {
                c10.V(4);
                strE = c10.E(4);
            } else if (iQ2 == 1935894633) {
                i13 = i12;
                i14 = iQ;
            }
            i12 += iQ;
        }
        if (!"cenc".equals(strE) && !"cbc1".equals(strE) && !"cens".equals(strE) && !"cbcs".equals(strE)) {
            return null;
        }
        C0717s.a(numValueOf != null, "frma atom is mandatory");
        C0717s.a(i13 != -1, "schi atom is mandatory");
        t tVarV = v(c10, i13, i14, strE);
        C0717s.a(tVarV != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (t) S.l(tVarV));
    }

    private static Pair<long[], long[]> j(p005a2.a.C0180a c0180a) {
        a2.a.b bVarG = c0180a.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        C c10 = bVarG.f13067b;
        c10.U(8);
        int iC = p005a2.a.c(c10.q());
        int iL = c10.L();
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        for (int i10 = 0; i10 < iL; i10++) {
            jArr[i10] = iC == 1 ? c10.M() : c10.J();
            jArr2[i10] = iC == 1 ? c10.A() : c10.q();
            if (c10.D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c10.V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static C0181b k(C c10, int i10) {
        c10.U(i10 + 12);
        c10.V(1);
        l(c10);
        c10.V(2);
        int iH = c10.H();
        if ((iH & 128) != 0) {
            c10.V(2);
        }
        if ((iH & 64) != 0) {
            c10.V(c10.H());
        }
        if ((iH & 32) != 0) {
            c10.V(2);
        }
        c10.V(1);
        l(c10);
        String strH = I.h(c10.H());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new C0181b(strH, null, -1L, -1L);
        }
        c10.V(4);
        long J10 = c10.J();
        long J11 = c10.J();
        c10.V(1);
        int iL = l(c10);
        byte[] bArr = new byte[iL];
        c10.l(bArr, 0, iL);
        return new C0181b(strH, bArr, J11 > 0 ? J11 : -1L, J10 > 0 ? J10 : -1L);
    }

    private static int l(C c10) {
        int iH = c10.H();
        int i10 = iH & 127;
        while ((iH & 128) == 128) {
            iH = c10.H();
            i10 = (i10 << 7) | (iH & 127);
        }
        return i10;
    }

    private static int m(C c10) {
        c10.U(16);
        return c10.q();
    }

    private static H n(C c10, int i10) {
        c10.V(8);
        ArrayList arrayList = new ArrayList();
        while (c10.f() < i10) {
            H.b bVarC = j.c(c10);
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new H(arrayList);
    }

    private static Pair<Long, String> o(C c10) {
        c10.U(8);
        int iC = p005a2.a.c(c10.q());
        c10.V(iC == 0 ? 8 : 16);
        long J10 = c10.J();
        c10.V(iC == 0 ? 4 : 8);
        int iN = c10.N();
        return Pair.create(Long.valueOf(J10), "" + ((char) (((iN >> 10) & 31) + 96)) + ((char) (((iN >> 5) & 31) + 96)) + ((char) ((iN & 31) + 96)));
    }

    public static H p(p005a2.a.C0180a c0180a) {
        a2.a.b bVarG = c0180a.g(1751411826);
        a2.a.b bVarG2 = c0180a.g(1801812339);
        a2.a.b bVarG3 = c0180a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || m(bVarG.f13067b) != 1835299937) {
            return null;
        }
        C c10 = bVarG2.f13067b;
        c10.U(12);
        int iQ = c10.q();
        String[] strArr = new String[iQ];
        for (int i10 = 0; i10 < iQ; i10++) {
            int iQ2 = c10.q();
            c10.V(4);
            strArr[i10] = c10.E(iQ2 - 8);
        }
        C c11 = bVarG3.f13067b;
        c11.U(8);
        ArrayList arrayList = new ArrayList();
        while (c11.a() > 8) {
            int iF = c11.f();
            int iQ3 = c11.q();
            int iQ4 = c11.q() - 1;
            if (iQ4 < 0 || iQ4 >= iQ) {
                r.i("AtomParsers", "Skipped metadata with unknown key index: " + iQ4);
            } else {
                p053d1.a aVarH = j.h(c11, iF + iQ3, strArr[iQ4]);
                if (aVarH != null) {
                    arrayList.add(aVarH);
                }
            }
            c11.U(iF + iQ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new H(arrayList);
    }

    private static void q(C c10, int i10, int i11, int i12, d dVar) {
        c10.U(i11 + 16);
        if (i10 == 1835365492) {
            c10.B();
            String strB = c10.B();
            if (strB != null) {
                dVar.f13083b = new C1276u.b().Z(i12).o0(strB).K();
            }
        }
    }

    public static p053d1.c r(C c10) {
        long jA;
        long jA2;
        c10.U(8);
        if (p005a2.a.c(c10.q()) == 0) {
            jA = c10.J();
            jA2 = c10.J();
        } else {
            jA = c10.A();
            jA2 = c10.A();
        }
        return new p053d1.c(jA, jA2, c10.J());
    }

    private static float s(C c10, int i10) {
        c10.U(i10 + 8);
        return c10.L() / c10.L();
    }

    private static byte[] t(C c10, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            c10.U(i12);
            int iQ = c10.q();
            if (c10.q() == 1886547818) {
                return Arrays.copyOfRange(c10.e(), i12, iQ + i12);
            }
            i12 += iQ;
        }
        return null;
    }

    private static Pair<Integer, t> u(C c10, int i10, int i11) throws J {
        Pair<Integer, t> pairI;
        int iF = c10.f();
        while (iF - i10 < i11) {
            c10.U(iF);
            int iQ = c10.q();
            C0717s.a(iQ > 0, "childAtomSize must be positive");
            if (c10.q() == 1936289382 && (pairI = i(c10, iF, iQ)) != null) {
                return pairI;
            }
            iF += iQ;
        }
        return null;
    }

    private static t v(C c10, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            c10.U(i14);
            int iQ = c10.q();
            if (c10.q() == 1952804451) {
                int iC = p005a2.a.c(c10.q());
                c10.V(1);
                if (iC == 0) {
                    c10.V(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iH = c10.H();
                    i12 = iH & 15;
                    i13 = (iH & 240) >> 4;
                }
                boolean z10 = c10.H() == 1;
                int iH2 = c10.H();
                byte[] bArr2 = new byte[16];
                c10.l(bArr2, 0, 16);
                if (z10 && iH2 == 0) {
                    int iH3 = c10.H();
                    bArr = new byte[iH3];
                    c10.l(bArr, 0, iH3);
                }
                return new t(z10, str, iH2, bArr2, i13, i12, bArr);
            }
            i14 += iQ;
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:155:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:157:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:165:0x0412  */
    /* JADX WARN: Code duplicated, block: B:166:0x0414  */
    /* JADX WARN: Code duplicated, block: B:168:0x0418  */
    /* JADX WARN: Code duplicated, block: B:173:0x0434  */
    /* JADX WARN: Code duplicated, block: B:176:0x0439  */
    /* JADX WARN: Code duplicated, block: B:177:0x043c  */
    /* JADX WARN: Code duplicated, block: B:179:0x043f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0442  */
    /* JADX WARN: Code duplicated, block: B:182:0x0445  */
    /* JADX WARN: Code duplicated, block: B:183:0x0447  */
    /* JADX WARN: Code duplicated, block: B:185:0x044b  */
    /* JADX WARN: Code duplicated, block: B:186:0x044e  */
    /* JADX WARN: Code duplicated, block: B:190:0x045d  */
    /* JADX WARN: Code duplicated, block: B:192:0x046b  */
    /* JADX WARN: Code duplicated, block: B:193:0x047b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0483  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:205:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:215:0x0429 A[EDGE_INSN: B:215:0x0429->B:170:0x0429 BREAK  A[LOOP:2: B:153:0x03c8->B:169:0x0422], SYNTHETIC] */
    private static v w(s sVar, p005a2.a.C0180a c0180a, B b10) throws J {
        c fVar;
        boolean z10;
        int iL;
        int iL2;
        int iL3;
        int i10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        s sVar2;
        int i14;
        long[] jArr;
        int[] iArr;
        int i15;
        long j10;
        long[] jArr2;
        int[] iArr2;
        int iQ;
        int i16;
        int i17;
        int i18;
        long[] jArr3;
        boolean z12;
        int[] iArr3;
        int[] iArr4;
        long[] jArr4;
        int i19;
        boolean z13;
        int i20;
        int i21;
        long[] jArr5;
        long[] jArr6;
        int[] iArr5;
        int i22;
        boolean z14;
        long[] jArr7;
        int[] iArr6;
        int i23;
        int[] iArr7;
        long[] jArr8;
        int i24;
        int[] iArr8;
        long j11;
        int i25;
        long j12;
        int i26;
        int i27;
        int[] iArr9;
        int i28;
        int i29;
        long jR1;
        int i30;
        long j13;
        boolean z15;
        int i31;
        int i32;
        int i33;
        boolean z16;
        a2.a.b bVarG = c0180a.g(1937011578);
        if (bVarG != null) {
            fVar = new e(bVarG, sVar.f13220f);
        } else {
            a2.a.b bVarG2 = c0180a.g(1937013298);
            if (bVarG2 == null) {
                throw J.a("Track has no sample table size information", null);
            }
            fVar = new f(bVarG2);
        }
        int iB = fVar.b();
        if (iB == 0) {
            return new v(sVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        a2.a.b bVarG3 = c0180a.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = (a2.a.b) C1774a.f(c0180a.g(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        C c10 = bVarG3.f13067b;
        C c11 = ((a2.a.b) C1774a.f(c0180a.g(1937011555))).f13067b;
        C c12 = ((a2.a.b) C1774a.f(c0180a.g(1937011827))).f13067b;
        a2.a.b bVarG4 = c0180a.g(1937011571);
        C c13 = bVarG4 != null ? bVarG4.f13067b : null;
        a2.a.b bVarG5 = c0180a.g(1668576371);
        C c14 = bVarG5 != null ? bVarG5.f13067b : null;
        a aVar = new a(c11, c10, z10);
        c12.U(12);
        int iL4 = c12.L() - 1;
        int iL5 = c12.L();
        int iL6 = c12.L();
        if (c14 != null) {
            c14.U(12);
            iL = c14.L();
        } else {
            iL = 0;
        }
        if (c13 != null) {
            c13.U(12);
            iL3 = c13.L();
            if (iL3 > 0) {
                iL2 = c13.L() - 1;
            } else {
                iL2 = -1;
                c13 = null;
            }
        } else {
            iL2 = -1;
            iL3 = 0;
        }
        int iA = fVar.a();
        String str = sVar.f13220f.f12337n;
        if (iA != -1 && ("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iL4 == 0 && iL == 0 && iL3 == 0) {
            int i34 = aVar.f13069a;
            long[] jArr9 = new long[i34];
            int[] iArr10 = new int[i34];
            while (aVar.a()) {
                int i35 = aVar.f13070b;
                jArr9[i35] = aVar.f13072d;
                iArr10[i35] = aVar.f13071c;
            }
            a2.e.b bVarA = p005a2.e.a(iA, jArr9, iArr10, iL6);
            long[] jArr10 = bVarA.f13104a;
            int[] iArr11 = bVarA.f13105b;
            int i36 = bVarA.f13106c;
            long[] jArr11 = bVarA.f13107d;
            int[] iArr12 = bVarA.f13108e;
            long j14 = bVarA.f13109f;
            sVar2 = sVar;
            i14 = iB;
            jArr = jArr10;
            iArr = iArr11;
            i15 = i36;
            iArr2 = iArr12;
            j10 = j14;
            jArr2 = jArr11;
        } else {
            long[] jArrCopyOf = new long[iB];
            int[] iArrCopyOf = new int[iB];
            long[] jArrCopyOf2 = new long[iB];
            int[] iArrCopyOf2 = new int[iB];
            int iL7 = iL2;
            int i37 = 0;
            int i38 = 0;
            int iQ2 = 0;
            int i39 = 0;
            int iL8 = 0;
            long j15 = 0;
            long j16 = 0;
            int i40 = iL;
            int i41 = iL6;
            int i42 = iL5;
            int i43 = iL4;
            int i44 = iL3;
            while (true) {
                i10 = i43;
                if (i37 >= iB) {
                    i11 = i42;
                    i12 = i39;
                    break;
                }
                long j17 = j16;
                int i45 = i39;
                boolean zA = true;
                while (i45 == 0) {
                    zA = aVar.a();
                    if (!zA) {
                        break;
                    }
                    int i46 = i42;
                    long j18 = aVar.f13072d;
                    i45 = aVar.f13071c;
                    j17 = j18;
                    i42 = i46;
                    i41 = i41;
                    iB = iB;
                }
                int i47 = iB;
                i11 = i42;
                int i48 = i41;
                if (!zA) {
                    r.i("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i37);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i37);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i37);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i37);
                    iB = i37;
                    i12 = i45;
                    break;
                }
                if (c14 != null) {
                    while (iL8 == 0 && i40 > 0) {
                        iL8 = c14.L();
                        iQ2 = c14.q();
                        i40--;
                    }
                    iL8--;
                }
                int i49 = iQ2;
                jArrCopyOf[i37] = j17;
                int iC = fVar.c();
                iArrCopyOf[i37] = iC;
                if (iC > i38) {
                    i38 = iC;
                }
                jArrCopyOf2[i37] = j15 + ((long) i49);
                iArrCopyOf2[i37] = c13 == null ? 1 : 0;
                if (i37 == iL7) {
                    iArrCopyOf2[i37] = 1;
                    i44--;
                    if (i44 > 0) {
                        iL7 = ((C) C1774a.f(c13)).L() - 1;
                    }
                }
                int i50 = iL7;
                j15 += (long) i48;
                int iL9 = i11 - 1;
                if (iL9 != 0 || i10 <= 0) {
                    iQ = i48;
                    i16 = i10;
                } else {
                    iL9 = c12.L();
                    iQ = c12.q();
                    i16 = i10 - 1;
                }
                int i51 = iL9;
                long j19 = j17 + ((long) iArrCopyOf[i37]);
                i39 = i45 - 1;
                i37++;
                j16 = j19;
                iL7 = i50;
                i41 = iQ;
                iB = i47;
                iQ2 = i49;
                i43 = i16;
                i42 = i51;
            }
            long j20 = j15 + ((long) iQ2);
            if (c14 == null) {
                z11 = true;
                break;
            }
            while (true) {
                if (i40 <= 0) {
                    z11 = true;
                    break;
                }
                if (c14.L() != 0) {
                    z11 = false;
                    break;
                }
                c14.q();
                i40--;
            }
            if (i44 == 0 && i11 == 0 && i12 == 0 && i10 == 0) {
                i13 = iL8;
                if (i13 == 0 && z11) {
                    sVar2 = sVar;
                }
                i14 = iB;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                i15 = i38;
                j10 = j20;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            } else {
                i13 = iL8;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Inconsistent stbl box for track ");
            sVar2 = sVar;
            sb2.append(sVar2.f13215a);
            sb2.append(": remainingSynchronizationSamples ");
            sb2.append(i44);
            sb2.append(", remainingSamplesAtTimestampDelta ");
            sb2.append(i11);
            sb2.append(", remainingSamplesInChunk ");
            sb2.append(i12);
            sb2.append(", remainingTimestampDeltaChanges ");
            sb2.append(i10);
            sb2.append(", remainingSamplesAtTimestampOffset ");
            sb2.append(i13);
            sb2.append(!z11 ? ", ctts invalid" : "");
            r.i("AtomParsers", sb2.toString());
            i14 = iB;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            i15 = i38;
            j10 = j20;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
        }
        long jR2 = S.r1(j10, 1000000L, sVar2.f13217c);
        long[] jArr12 = sVar2.f13222h;
        if (jArr12 == null) {
            S.t1(jArr2, 1000000L, sVar2.f13217c);
            return new v(sVar, jArr, iArr, i15, jArr2, iArr2, jR2);
        }
        if (jArr12.length == 1 && sVar2.f13216b == 1 && jArr2.length >= 2) {
            long j21 = ((long[]) C1774a.f(sVar2.f13223i))[0];
            long jR3 = j21 + S.r1(sVar2.f13222h[0], sVar2.f13217c, sVar2.f13218d);
            i17 = i14;
            if (b(jArr2, j10, j21, jR3)) {
                long jR4 = S.r1(j21 - jArr2[0], sVar2.f13220f.f12314C, sVar2.f13217c);
                i18 = i15;
                long jR5 = S.r1(j10 - jR3, sVar2.f13220f.f12314C, sVar2.f13217c);
                if ((jR4 != 0 || jR5 != 0) && jR4 <= 2147483647L && jR5 <= 2147483647L) {
                    b10.f2689a = (int) jR4;
                    b10.f2690b = (int) jR5;
                    S.t1(jArr2, 1000000L, sVar2.f13217c);
                    return new v(sVar, jArr, iArr, i18, jArr2, iArr2, S.r1(sVar2.f13222h[0], 1000000L, sVar2.f13218d));
                }
            }
            jArr3 = sVar2.f13222h;
            if (jArr3.length != 1 && jArr3[0] == 0) {
                long j22 = ((long[]) C1774a.f(sVar2.f13223i))[0];
                for (int i52 = 0; i52 < jArr2.length; i52++) {
                    jArr2[i52] = S.r1(jArr2[i52] - j22, 1000000L, sVar2.f13217c);
                }
                return new v(sVar, jArr, iArr, i18, jArr2, iArr2, S.r1(j10 - j22, 1000000L, sVar2.f13217c));
            }
            if (sVar2.f13216b == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            iArr3 = new int[jArr3.length];
            iArr4 = new int[jArr3.length];
            jArr4 = (long[]) C1774a.f(sVar2.f13223i);
            i19 = 0;
            z13 = false;
            i20 = 0;
            i21 = 0;
            while (true) {
                jArr5 = sVar2.f13222h;
                if (i19 < jArr5.length) {
                    break;
                }
                long[] jArr13 = jArr;
                int[] iArr13 = iArr;
                j13 = jArr4[i19];
                if (j13 != -1) {
                    i32 = i21;
                    boolean z17 = z13;
                    int i53 = i20;
                    long jR6 = S.r1(jArr5[i19], sVar2.f13217c, sVar2.f13218d);
                    iArr3[i19] = S.k(jArr2, j13, true, true);
                    iArr4[i19] = S.g(jArr2, j13 + jR6, z12, false);
                    while (true) {
                        i33 = iArr3[i19];
                        i31 = iArr4[i19];
                        if (i33 >= i31 || (iArr2[i33] & 1) != 0) {
                            break;
                        }
                        iArr3[i19] = i33 + 1;
                    }
                    i20 = i53 + (i31 - i33);
                    if (i32 != i33) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z15 = z17 | z16;
                } else {
                    z15 = z13;
                    i31 = i21;
                }
                i19++;
                z13 = z15;
                i21 = i31;
                jArr = jArr13;
                iArr = iArr13;
            }
            jArr6 = jArr;
            iArr5 = iArr;
            boolean z18 = z13;
            i22 = 0;
            z14 = z18 | (i20 != i17);
            if (z14) {
                jArr7 = new long[i20];
            } else {
                jArr7 = jArr6;
            }
            if (z14) {
                iArr6 = new int[i20];
            } else {
                iArr6 = iArr5;
            }
            if (z14) {
                i23 = 0;
            } else {
                i23 = i18;
            }
            if (z14) {
                iArr7 = new int[i20];
            } else {
                iArr7 = iArr2;
            }
            jArr8 = new long[i20];
            i24 = i23;
            iArr8 = iArr5;
            j11 = 0;
            i25 = 0;
            while (i22 < sVar2.f13222h.length) {
                j12 = sVar2.f13223i[i22];
                i26 = iArr3[i22];
                int[] iArr14 = iArr3;
                i27 = iArr4[i22];
                int[] iArr15 = iArr4;
                if (z14) {
                    int i54 = i27 - i26;
                    System.arraycopy(jArr6, i26, jArr7, i25, i54);
                    iArr9 = iArr8;
                    System.arraycopy(iArr9, i26, iArr6, i25, i54);
                    System.arraycopy(iArr2, i26, iArr7, i25, i54);
                } else {
                    iArr9 = iArr8;
                }
                i28 = i24;
                while (i26 < i27) {
                    i29 = i28;
                    int i55 = i27;
                    long jR7 = S.r1(j11, 1000000L, sVar2.f13218d);
                    long[] jArr14 = jArr2;
                    int[] iArr16 = iArr2;
                    jR1 = S.r1(jArr2[i26] - j12, 1000000L, sVar2.f13217c);
                    int[] iArr17 = iArr7;
                    long j23 = j11;
                    if (c(sVar2.f13216b)) {
                        jR1 = Math.max(0L, jR1);
                    }
                    jArr8[i25] = jR7 + jR1;
                    if (z14) {
                        i30 = i29;
                        if (iArr6[i25] > i30) {
                            i28 = iArr9[i26];
                        }
                        i25++;
                        i26++;
                        i27 = i55;
                        jArr2 = jArr14;
                        iArr2 = iArr16;
                        j11 = j23;
                        iArr7 = iArr17;
                    } else {
                        i30 = i29;
                    }
                    i28 = i30;
                    i25++;
                    i26++;
                    i27 = i55;
                    jArr2 = jArr14;
                    iArr2 = iArr16;
                    j11 = j23;
                    iArr7 = iArr17;
                }
                long[] jArr15 = jArr2;
                long j24 = j11 + sVar2.f13222h[i22];
                i22++;
                i24 = i28;
                iArr8 = iArr9;
                j11 = j24;
                iArr3 = iArr14;
                jArr2 = jArr15;
                iArr2 = iArr2;
                iArr4 = iArr15;
                jArr6 = jArr6;
                iArr7 = iArr7;
            }
            return new v(sVar, jArr7, iArr6, i24, jArr8, iArr7, S.r1(j11, 1000000L, sVar2.f13218d));
        }
        i17 = i14;
        i18 = i15;
        jArr3 = sVar2.f13222h;
        if (jArr3.length != 1) {
        }
        if (sVar2.f13216b == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        iArr3 = new int[jArr3.length];
        iArr4 = new int[jArr3.length];
        jArr4 = (long[]) C1774a.f(sVar2.f13223i);
        i19 = 0;
        z13 = false;
        i20 = 0;
        i21 = 0;
        while (true) {
            jArr5 = sVar2.f13222h;
            if (i19 < jArr5.length) {
                break;
                break;
            }
            long[] jArr16 = jArr;
            int[] iArr18 = iArr;
            j13 = jArr4[i19];
            if (j13 != -1) {
                i32 = i21;
                boolean z19 = z13;
                int i56 = i20;
                long jR8 = S.r1(jArr5[i19], sVar2.f13217c, sVar2.f13218d);
                iArr3[i19] = S.k(jArr2, j13, true, true);
                iArr4[i19] = S.g(jArr2, j13 + jR8, z12, false);
                while (true) {
                    i33 = iArr3[i19];
                    i31 = iArr4[i19];
                    if (i33 >= i31) {
                        break;
                    }
                    break;
                    break;
                    iArr3[i19] = i33 + 1;
                }
                i20 = i56 + (i31 - i33);
                if (i32 != i33) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z15 = z19 | z16;
            } else {
                z15 = z13;
                i31 = i21;
            }
            i19++;
            z13 = z15;
            i21 = i31;
            jArr = jArr16;
            iArr = iArr18;
        }
        jArr6 = jArr;
        iArr5 = iArr;
        boolean z110 = z13;
        i22 = 0;
        z14 = z110 | (i20 != i17);
        if (z14) {
            jArr7 = new long[i20];
        } else {
            jArr7 = jArr6;
        }
        if (z14) {
            iArr6 = new int[i20];
        } else {
            iArr6 = iArr5;
        }
        if (z14) {
            i23 = 0;
        } else {
            i23 = i18;
        }
        if (z14) {
            iArr7 = new int[i20];
        } else {
            iArr7 = iArr2;
        }
        jArr8 = new long[i20];
        i24 = i23;
        iArr8 = iArr5;
        j11 = 0;
        i25 = 0;
        while (i22 < sVar2.f13222h.length) {
            j12 = sVar2.f13223i[i22];
            i26 = iArr3[i22];
            int[] iArr19 = iArr3;
            i27 = iArr4[i22];
            int[] iArr110 = iArr4;
            if (z14) {
                int i57 = i27 - i26;
                System.arraycopy(jArr6, i26, jArr7, i25, i57);
                iArr9 = iArr8;
                System.arraycopy(iArr9, i26, iArr6, i25, i57);
                System.arraycopy(iArr2, i26, iArr7, i25, i57);
            } else {
                iArr9 = iArr8;
            }
            i28 = i24;
            while (i26 < i27) {
                i29 = i28;
                int i58 = i27;
                long jR9 = S.r1(j11, 1000000L, sVar2.f13218d);
                long[] jArr17 = jArr2;
                int[] iArr111 = iArr2;
                jR1 = S.r1(jArr2[i26] - j12, 1000000L, sVar2.f13217c);
                int[] iArr112 = iArr7;
                long j25 = j11;
                if (c(sVar2.f13216b)) {
                    jR1 = Math.max(0L, jR1);
                }
                jArr8[i25] = jR9 + jR1;
                if (z14) {
                    i30 = i29;
                    if (iArr6[i25] > i30) {
                        i28 = iArr9[i26];
                    }
                    i25++;
                    i26++;
                    i27 = i58;
                    jArr2 = jArr17;
                    iArr2 = iArr111;
                    j11 = j25;
                    iArr7 = iArr112;
                } else {
                    i30 = i29;
                }
                i28 = i30;
                i25++;
                i26++;
                i27 = i58;
                jArr2 = jArr17;
                iArr2 = iArr111;
                j11 = j25;
                iArr7 = iArr112;
            }
            long[] jArr18 = jArr2;
            long j26 = j11 + sVar2.f13222h[i22];
            i22++;
            i24 = i28;
            iArr8 = iArr9;
            j11 = j26;
            iArr3 = iArr19;
            jArr2 = jArr18;
            iArr2 = iArr2;
            iArr4 = iArr110;
            jArr6 = jArr6;
            iArr7 = iArr7;
        }
        return new v(sVar, jArr7, iArr6, i24, jArr8, iArr7, S.r1(j11, 1000000L, sVar2.f13218d));
    }

    private static d x(C c10, int i10, int i11, String str, C1271o c1271o, boolean z10) throws J {
        int i12;
        c10.U(12);
        int iQ = c10.q();
        d dVar = new d(iQ);
        for (int i13 = 0; i13 < iQ; i13++) {
            int iF = c10.f();
            int iQ2 = c10.q();
            C0717s.a(iQ2 > 0, "childAtomSize must be positive");
            int iQ3 = c10.q();
            if (iQ3 == 1635148593 || iQ3 == 1635148595 || iQ3 == 1701733238 || iQ3 == 1831958048 || iQ3 == 1836070006 || iQ3 == 1752589105 || iQ3 == 1751479857 || iQ3 == 1932670515 || iQ3 == 1211250227 || iQ3 == 1987063864 || iQ3 == 1987063865 || iQ3 == 1635135537 || iQ3 == 1685479798 || iQ3 == 1685479729 || iQ3 == 1685481573 || iQ3 == 1685481521) {
                i12 = iF;
                E(c10, iQ3, i12, iQ2, i10, i11, c1271o, dVar, i13);
            } else if (iQ3 == 1836069985 || iQ3 == 1701733217 || iQ3 == 1633889587 || iQ3 == 1700998451 || iQ3 == 1633889588 || iQ3 == 1835823201 || iQ3 == 1685353315 || iQ3 == 1685353317 || iQ3 == 1685353320 || iQ3 == 1685353324 || iQ3 == 1685353336 || iQ3 == 1935764850 || iQ3 == 1935767394 || iQ3 == 1819304813 || iQ3 == 1936684916 || iQ3 == 1953984371 || iQ3 == 778924082 || iQ3 == 778924083 || iQ3 == 1835557169 || iQ3 == 1835560241 || iQ3 == 1634492771 || iQ3 == 1634492791 || iQ3 == 1970037111 || iQ3 == 1332770163 || iQ3 == 1716281667) {
                i12 = iF;
                g(c10, iQ3, iF, iQ2, i10, str, z10, c1271o, dVar, i13);
            } else {
                if (iQ3 == 1414810956 || iQ3 == 1954034535 || iQ3 == 2004251764 || iQ3 == 1937010800 || iQ3 == 1664495672) {
                    y(c10, iQ3, iF, iQ2, i10, str, dVar);
                } else if (iQ3 == 1835365492) {
                    q(c10, iQ3, iF, i10, dVar);
                } else if (iQ3 == 1667329389) {
                    dVar.f13083b = new C1276u.b().Z(i10).o0("application/x-camera-motion").K();
                }
                i12 = iF;
            }
            c10.U(i12 + iQ2);
        }
        return dVar;
    }

    private static void y(C c10, int i10, int i11, int i12, int i13, String str, d dVar) {
        c10.U(i11 + 16);
        String str2 = "application/ttml+xml";
        AbstractC1093y abstractC1093yA = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                c10.l(bArr, 0, i14);
                abstractC1093yA = AbstractC1093y.A(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f13085d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f13083b = new C1276u.b().Z(i13).o0(str2).e0(str).s0(j10).b0(abstractC1093yA).K();
    }

    private static g z(C c10) {
        long j10;
        c10.U(8);
        int iC = p005a2.a.c(c10.q());
        c10.V(iC == 0 ? 8 : 16);
        int iQ = c10.q();
        c10.V(4);
        int iF = c10.f();
        int i10 = iC == 0 ? 4 : 8;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i12 >= i10) {
                c10.V(i10);
                break;
            }
            if (c10.e()[iF + i12] != -1) {
                long J10 = iC == 0 ? c10.J() : c10.M();
                if (J10 == 0) {
                    break;
                }
                j10 = J10;
                break;
            }
            i12++;
        }
        c10.V(16);
        int iQ2 = c10.q();
        int iQ3 = c10.q();
        c10.V(4);
        int iQ4 = c10.q();
        int iQ5 = c10.q();
        if (iQ2 == 0 && iQ3 == 65536 && iQ4 == -65536 && iQ5 == 0) {
            i11 = 90;
        } else if (iQ2 == 0 && iQ3 == -65536 && iQ4 == 65536 && iQ5 == 0) {
            i11 = 270;
        } else if (iQ2 == -65536 && iQ3 == 0 && iQ4 == 0 && iQ5 == -65536) {
            i11 = 180;
        }
        return new g(iQ, j10, i11);
    }
}
