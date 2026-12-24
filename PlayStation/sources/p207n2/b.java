package p207n2;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.O;
import G1.T;
import G1.r;
import G1.u;
import Z0.C1276u;
import Z0.J;
import android.util.Pair;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: WavExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0715p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f40605h = new u() { // from class: n2.a
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return b.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f40606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f40607b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0455b f40610e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40608c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f40609d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40611f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f40612g = -1;

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class a implements InterfaceC0455b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f40613m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f40614n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f40615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f40616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p207n2.c f40617c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f40618d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f40619e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C f40620f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f40621g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final C1276u f40622h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f40623i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f40624j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f40625k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f40626l;

        public a(r rVar, O o10, p207n2.c cVar) throws J {
            this.f40615a = rVar;
            this.f40616b = o10;
            this.f40617c = cVar;
            int iMax = Math.max(1, cVar.f40637c / 10);
            this.f40621g = iMax;
            C c10 = new C(cVar.f40641g);
            c10.z();
            int iZ = c10.z();
            this.f40618d = iZ;
            int i10 = cVar.f40636b;
            int i11 = (((cVar.f40639e - (i10 * 4)) * 8) / (cVar.f40640f * i10)) + 1;
            if (iZ == i11) {
                int iN = S.n(iMax, iZ);
                this.f40619e = new byte[cVar.f40639e * iN];
                this.f40620f = new C(iN * h(iZ, i10));
                int i12 = ((cVar.f40637c * cVar.f40639e) * 8) / iZ;
                this.f40622h = new C1276u.b().o0("audio/raw").M(i12).j0(i12).f0(h(iMax, i10)).N(cVar.f40636b).p0(cVar.f40637c).i0(2).K();
                return;
            }
            throw J.a("Expected frames per block: " + i11 + "; got: " + iZ, null);
        }

        private void d(byte[] bArr, int i10, C c10) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f40617c.f40636b; i12++) {
                    e(bArr, i11, i12, c10.e());
                }
            }
            int iG = g(this.f40618d * i10);
            c10.U(0);
            c10.T(iG);
        }

        private void e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            p207n2.c cVar = this.f40617c;
            int i12 = cVar.f40639e;
            int i13 = cVar.f40636b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iS = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f40614n[iMin];
            int i18 = ((i10 * this.f40618d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iS & 255);
            bArr2[i18 + 1] = (byte) (iS >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iS = S.s(iS + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iS & 255);
                bArr2[i18 + 1] = (byte) (iS >> 8);
                int i22 = iMin + f40613m[i20];
                int[] iArr = f40614n;
                iMin = S.s(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int f(int i10) {
            return i10 / (this.f40617c.f40636b * 2);
        }

        private int g(int i10) {
            return h(i10, this.f40617c.f40636b);
        }

        private static int h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void i(int i10) {
            long jR1 = this.f40624j + S.r1(this.f40626l, 1000000L, this.f40617c.f40637c);
            int iG = g(i10);
            this.f40616b.a(jR1, 1, iG, this.f40625k - iG, null);
            this.f40626l += (long) i10;
            this.f40625k -= iG;
        }

        @Override // p207n2.b.InterfaceC0455b
        public void a(long j10) {
            this.f40623i = 0;
            this.f40624j = j10;
            this.f40625k = 0;
            this.f40626l = 0L;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p207n2.b.InterfaceC0455b
        public boolean b(G1.InterfaceC0716q r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f40621g
                int r1 = r6.f40625k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f40618d
                int r0 = p037c1.S.n(r0, r1)
                n2.c r1 = r6.f40617c
                int r1 = r1.f40639e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f40623i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f40619e
                int r5 = r6.f40623i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f40623i
                int r4 = r4 + r3
                r6.f40623i = r4
                goto L1e
            L3e:
                int r7 = r6.f40623i
                n2.c r8 = r6.f40617c
                int r8 = r8.f40639e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f40619e
                c1.C r9 = r6.f40620f
                r6.d(r8, r7, r9)
                int r8 = r6.f40623i
                n2.c r9 = r6.f40617c
                int r9 = r9.f40639e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f40623i = r8
                c1.C r7 = r6.f40620f
                int r7 = r7.g()
                G1.O r8 = r6.f40616b
                c1.C r9 = r6.f40620f
                r8.b(r9, r7)
                int r8 = r6.f40625k
                int r8 = r8 + r7
                r6.f40625k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f40621g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f40625k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.b.a.b(G1.q, long):boolean");
        }

        @Override // p207n2.b.InterfaceC0455b
        public void c(int i10, long j10) {
            this.f40615a.o(new e(this.f40617c, this.f40618d, i10, j10));
            this.f40616b.f(this.f40622h);
        }
    }

    /* JADX INFO: renamed from: n2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavExtractor.java */
    private interface InterfaceC0455b {
        void a(long j10);

        boolean b(InterfaceC0716q interfaceC0716q, long j10);

        void c(int i10, long j10);
    }

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class c implements InterfaceC0455b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f40627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f40628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p207n2.c f40629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C1276u f40630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f40631e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f40632f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f40633g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f40634h;

        public c(r rVar, O o10, p207n2.c cVar, String str, int i10) throws J {
            this.f40627a = rVar;
            this.f40628b = o10;
            this.f40629c = cVar;
            int i11 = (cVar.f40636b * cVar.f40640f) / 8;
            if (cVar.f40639e == i11) {
                int i12 = cVar.f40637c;
                int i13 = i12 * i11 * 8;
                int iMax = Math.max(i11, (i12 * i11) / 10);
                this.f40631e = iMax;
                this.f40630d = new C1276u.b().o0(str).M(i13).j0(i13).f0(iMax).N(cVar.f40636b).p0(cVar.f40637c).i0(i10).K();
                return;
            }
            throw J.a("Expected block size: " + i11 + "; got: " + cVar.f40639e, null);
        }

        @Override // p207n2.b.InterfaceC0455b
        public void a(long j10) {
            this.f40632f = j10;
            this.f40633g = 0;
            this.f40634h = 0L;
        }

        @Override // p207n2.b.InterfaceC0455b
        public boolean b(InterfaceC0716q interfaceC0716q, long j10) {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f40633g) < (i11 = this.f40631e)) {
                int iD = this.f40628b.d(interfaceC0716q, (int) Math.min(i11 - i10, j11), true);
                if (iD == -1) {
                    j11 = 0;
                } else {
                    this.f40633g += iD;
                    j11 -= (long) iD;
                }
            }
            p207n2.c cVar = this.f40629c;
            int i12 = cVar.f40639e;
            int i13 = this.f40633g / i12;
            if (i13 > 0) {
                long jR1 = this.f40632f + S.r1(this.f40634h, 1000000L, cVar.f40637c);
                int i14 = i13 * i12;
                int i15 = this.f40633g - i14;
                this.f40628b.a(jR1, 1, i14, i15, null);
                this.f40634h += (long) i13;
                this.f40633g = i15;
            }
            return j11 <= 0;
        }

        @Override // p207n2.b.InterfaceC0455b
        public void c(int i10, long j10) {
            this.f40627a.o(new e(this.f40629c, 1, i10, j10));
            this.f40628b.f(this.f40630d);
        }
    }

    private void e() {
        C1774a.j(this.f40607b);
        S.l(this.f40606a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] f() {
        return new InterfaceC0715p[]{new b()};
    }

    private void j(InterfaceC0716q interfaceC0716q) throws J {
        C1774a.h(interfaceC0716q.getPosition() == 0);
        int i10 = this.f40611f;
        if (i10 != -1) {
            interfaceC0716q.j(i10);
            this.f40608c = 4;
        } else {
            if (!d.a(interfaceC0716q)) {
                throw J.a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC0716q.j((int) (interfaceC0716q.e() - interfaceC0716q.getPosition()));
            this.f40608c = 1;
        }
    }

    private void k(InterfaceC0716q interfaceC0716q) throws J {
        p207n2.c cVarB = d.b(interfaceC0716q);
        int i10 = cVarB.f40635a;
        if (i10 == 17) {
            this.f40610e = new a(this.f40606a, this.f40607b, cVarB);
        } else if (i10 == 6) {
            this.f40610e = new c(this.f40606a, this.f40607b, cVarB, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f40610e = new c(this.f40606a, this.f40607b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = T.a(i10, cVarB.f40640f);
            if (iA == 0) {
                throw J.d("Unsupported WAV format type: " + cVarB.f40635a);
            }
            this.f40610e = new c(this.f40606a, this.f40607b, cVarB, "audio/raw", iA);
        }
        this.f40608c = 3;
    }

    private void l(InterfaceC0716q interfaceC0716q) {
        this.f40609d = d.c(interfaceC0716q);
        this.f40608c = 2;
    }

    private int m(InterfaceC0716q interfaceC0716q) {
        C1774a.h(this.f40612g != -1);
        return ((InterfaceC0455b) C1774a.f(this.f40610e)).b(interfaceC0716q, this.f40612g - interfaceC0716q.getPosition()) ? -1 : 0;
    }

    private void n(InterfaceC0716q interfaceC0716q) throws J {
        Pair<Long, Long> pairE = d.e(interfaceC0716q);
        this.f40611f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j10 = this.f40609d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f40612g = ((long) this.f40611f) + jLongValue;
        long length = interfaceC0716q.getLength();
        if (length != -1 && this.f40612g > length) {
            p037c1.r.i("WavExtractor", "Data exceeds input length: " + this.f40612g + ", " + length);
            this.f40612g = length;
        }
        ((InterfaceC0455b) C1774a.f(this.f40610e)).c(this.f40611f, this.f40612g);
        this.f40608c = 4;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f40606a = rVar;
        this.f40607b = rVar.e(0, 1);
        rVar.g();
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f40608c = j10 == 0 ? 0 : 4;
        InterfaceC0455b interfaceC0455b = this.f40610e;
        if (interfaceC0455b != null) {
            interfaceC0455b.a(j11);
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws J {
        e();
        int i11 = this.f40608c;
        if (i11 == 0) {
            j(interfaceC0716q);
            return 0;
        }
        if (i11 == 1) {
            l(interfaceC0716q);
            return 0;
        }
        if (i11 == 2) {
            k(interfaceC0716q);
            return 0;
        }
        if (i11 == 3) {
            n(interfaceC0716q);
            return 0;
        }
        if (i11 == 4) {
            return m(interfaceC0716q);
        }
        throw new IllegalStateException();
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return d.a(interfaceC0716q);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
