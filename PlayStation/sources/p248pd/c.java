package p248pd;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p353wd.d;
import p353wd.e;
import p353wd.f;
import p353wd.g;
import p353wd.i;
import p353wd.j;
import p353wd.k;
import p353wd.r;
import p353wd.s;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends i.d<c> implements r {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final c f43346d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static s<c> f43347e0 = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<s> f43348A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List<q> f43349B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<Integer> f43350C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f43351D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List<Integer> f43352E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f43353F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List<q> f43354G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private List<Integer> f43355H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f43356I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List<d> f43357J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private List<i> f43358K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private List<n> f43359L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List<r> f43360M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private List<g> f43361N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private List<Integer> f43362O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f43363P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f43364Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private q f43365R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f43366S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private List<Integer> f43367T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f43368U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private List<q> f43369V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private List<Integer> f43370W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f43371X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private t f43372Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private List<Integer> f43373Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private w f43374a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private byte f43375b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f43376c0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f43377v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43378w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43379x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43380y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f43381z;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends p353wd.b<c> {
        a() {
        }

        @Override // p353wd.s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public c d(e eVar, g gVar) {
            return new c(eVar, gVar);
        }
    }

    /* JADX INFO: renamed from: pd.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum EnumC0491c implements j.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);


        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static j.b<EnumC0491c> f43408B = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f43416q;

        /* JADX INFO: renamed from: pd.c$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements j.b<EnumC0491c> {
            a() {
            }

            @Override // wd.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public EnumC0491c a(int i10) {
                return EnumC0491c.b(i10);
            }
        }

        EnumC0491c(int i10, int i11) {
            this.f43416q = i11;
        }

        public static EnumC0491c b(int i10) {
            switch (i10) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return OBJECT;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }

        @Override // wd.j.a
        public final int a() {
            return this.f43416q;
        }
    }

    static {
        c cVar = new c(true);
        f43346d0 = cVar;
        cVar.u1();
    }

    public static c A0() {
        return f43346d0;
    }

    private void u1() {
        this.f43379x = 6;
        this.f43380y = 0;
        this.f43381z = 0;
        this.f43348A = Collections.emptyList();
        this.f43349B = Collections.emptyList();
        this.f43350C = Collections.emptyList();
        this.f43352E = Collections.emptyList();
        this.f43354G = Collections.emptyList();
        this.f43355H = Collections.emptyList();
        this.f43357J = Collections.emptyList();
        this.f43358K = Collections.emptyList();
        this.f43359L = Collections.emptyList();
        this.f43360M = Collections.emptyList();
        this.f43361N = Collections.emptyList();
        this.f43362O = Collections.emptyList();
        this.f43364Q = 0;
        this.f43365R = q.Z();
        this.f43366S = 0;
        this.f43367T = Collections.emptyList();
        this.f43369V = Collections.emptyList();
        this.f43370W = Collections.emptyList();
        this.f43372Y = t.y();
        this.f43373Z = Collections.emptyList();
        this.f43374a0 = w.w();
    }

    public static b v1() {
        return b.z();
    }

    public static b w1(c cVar) {
        return v1().n(cVar);
    }

    public static c y1(InputStream inputStream, g gVar) {
        return f43347e0.b(inputStream, gVar);
    }

    @Override // p353wd.r
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public c a() {
        return f43346d0;
    }

    public g C0(int i10) {
        return this.f43361N.get(i10);
    }

    public int D0() {
        return this.f43361N.size();
    }

    public List<g> E0() {
        return this.f43361N;
    }

    public int F0() {
        return this.f43379x;
    }

    public int G0() {
        return this.f43380y;
    }

    public i H0(int i10) {
        return this.f43358K.get(i10);
    }

    public int I0() {
        return this.f43358K.size();
    }

    public List<i> J0() {
        return this.f43358K;
    }

    public int K0() {
        return this.f43364Q;
    }

    public q L0() {
        return this.f43365R;
    }

    public int M0() {
        return this.f43366S;
    }

    public int N0() {
        return this.f43367T.size();
    }

    public List<Integer> O0() {
        return this.f43367T;
    }

    public q P0(int i10) {
        return this.f43369V.get(i10);
    }

    public int Q0() {
        return this.f43369V.size();
    }

    public int R0() {
        return this.f43370W.size();
    }

    public List<Integer> S0() {
        return this.f43370W;
    }

    public List<q> T0() {
        return this.f43369V;
    }

    public List<Integer> U0() {
        return this.f43352E;
    }

    public n V0(int i10) {
        return this.f43359L.get(i10);
    }

    public int W0() {
        return this.f43359L.size();
    }

    public List<n> X0() {
        return this.f43359L;
    }

    public List<Integer> Y0() {
        return this.f43362O;
    }

    public q Z0(int i10) {
        return this.f43349B.get(i10);
    }

    public int a1() {
        return this.f43349B.size();
    }

    public List<Integer> b1() {
        return this.f43350C;
    }

    public List<q> c1() {
        return this.f43349B;
    }

    public r d1(int i10) {
        return this.f43360M.get(i10);
    }

    @Override // p353wd.q
    public int e() {
        int i10 = this.f43376c0;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f43378w & 1) == 1 ? f.o(1, this.f43379x) : 0;
        int iP = 0;
        for (int i11 = 0; i11 < this.f43350C.size(); i11++) {
            iP += f.p(this.f43350C.get(i11).intValue());
        }
        int iS = iO + iP;
        if (!b1().isEmpty()) {
            iS = iS + 1 + f.p(iP);
        }
        this.f43351D = iP;
        if ((this.f43378w & 2) == 2) {
            iS += f.o(3, this.f43380y);
        }
        if ((this.f43378w & 4) == 4) {
            iS += f.o(4, this.f43381z);
        }
        for (int i12 = 0; i12 < this.f43348A.size(); i12++) {
            iS += f.s(5, this.f43348A.get(i12));
        }
        for (int i13 = 0; i13 < this.f43349B.size(); i13++) {
            iS += f.s(6, this.f43349B.get(i13));
        }
        int iP2 = 0;
        for (int i14 = 0; i14 < this.f43352E.size(); i14++) {
            iP2 += f.p(this.f43352E.get(i14).intValue());
        }
        int iS2 = iS + iP2;
        if (!U0().isEmpty()) {
            iS2 = iS2 + 1 + f.p(iP2);
        }
        this.f43353F = iP2;
        for (int i15 = 0; i15 < this.f43357J.size(); i15++) {
            iS2 += f.s(8, this.f43357J.get(i15));
        }
        for (int i16 = 0; i16 < this.f43358K.size(); i16++) {
            iS2 += f.s(9, this.f43358K.get(i16));
        }
        for (int i17 = 0; i17 < this.f43359L.size(); i17++) {
            iS2 += f.s(10, this.f43359L.get(i17));
        }
        for (int i18 = 0; i18 < this.f43360M.size(); i18++) {
            iS2 += f.s(11, this.f43360M.get(i18));
        }
        for (int i19 = 0; i19 < this.f43361N.size(); i19++) {
            iS2 += f.s(13, this.f43361N.get(i19));
        }
        int iP3 = 0;
        for (int i20 = 0; i20 < this.f43362O.size(); i20++) {
            iP3 += f.p(this.f43362O.get(i20).intValue());
        }
        int iS3 = iS2 + iP3;
        if (!Y0().isEmpty()) {
            iS3 = iS3 + 2 + f.p(iP3);
        }
        this.f43363P = iP3;
        if ((this.f43378w & 8) == 8) {
            iS3 += f.o(17, this.f43364Q);
        }
        if ((this.f43378w & 16) == 16) {
            iS3 += f.s(18, this.f43365R);
        }
        if ((this.f43378w & 32) == 32) {
            iS3 += f.o(19, this.f43366S);
        }
        for (int i21 = 0; i21 < this.f43354G.size(); i21++) {
            iS3 += f.s(20, this.f43354G.get(i21));
        }
        int iP4 = 0;
        for (int i22 = 0; i22 < this.f43355H.size(); i22++) {
            iP4 += f.p(this.f43355H.get(i22).intValue());
        }
        int iP5 = iS3 + iP4;
        if (!y0().isEmpty()) {
            iP5 = iP5 + 2 + f.p(iP4);
        }
        this.f43356I = iP4;
        int iP6 = 0;
        for (int i23 = 0; i23 < this.f43367T.size(); i23++) {
            iP6 += f.p(this.f43367T.get(i23).intValue());
        }
        int iS4 = iP5 + iP6;
        if (!O0().isEmpty()) {
            iS4 = iS4 + 2 + f.p(iP6);
        }
        this.f43368U = iP6;
        for (int i24 = 0; i24 < this.f43369V.size(); i24++) {
            iS4 += f.s(23, this.f43369V.get(i24));
        }
        int iP7 = 0;
        for (int i25 = 0; i25 < this.f43370W.size(); i25++) {
            iP7 += f.p(this.f43370W.get(i25).intValue());
        }
        int iS5 = iS4 + iP7;
        if (!S0().isEmpty()) {
            iS5 = iS5 + 2 + f.p(iP7);
        }
        this.f43371X = iP7;
        if ((this.f43378w & 64) == 64) {
            iS5 += f.s(30, this.f43372Y);
        }
        int iP8 = 0;
        for (int i26 = 0; i26 < this.f43373Z.size(); i26++) {
            iP8 += f.p(this.f43373Z.get(i26).intValue());
        }
        int size = iS5 + iP8 + (k1().size() * 2);
        if ((this.f43378w & 128) == 128) {
            size += f.s(32, this.f43374a0);
        }
        int iV = size + v() + this.f43377v.size();
        this.f43376c0 = iV;
        return iV;
    }

    public int e1() {
        return this.f43360M.size();
    }

    public List<r> f1() {
        return this.f43360M;
    }

    @Override // p353wd.q
    public void g(f fVar) throws IOException {
        e();
        i.d<MessageType>.a aVarA = A();
        if ((this.f43378w & 1) == 1) {
            fVar.a0(1, this.f43379x);
        }
        if (b1().size() > 0) {
            fVar.o0(18);
            fVar.o0(this.f43351D);
        }
        for (int i10 = 0; i10 < this.f43350C.size(); i10++) {
            fVar.b0(this.f43350C.get(i10).intValue());
        }
        if ((this.f43378w & 2) == 2) {
            fVar.a0(3, this.f43380y);
        }
        if ((this.f43378w & 4) == 4) {
            fVar.a0(4, this.f43381z);
        }
        for (int i11 = 0; i11 < this.f43348A.size(); i11++) {
            fVar.d0(5, this.f43348A.get(i11));
        }
        for (int i12 = 0; i12 < this.f43349B.size(); i12++) {
            fVar.d0(6, this.f43349B.get(i12));
        }
        if (U0().size() > 0) {
            fVar.o0(58);
            fVar.o0(this.f43353F);
        }
        for (int i13 = 0; i13 < this.f43352E.size(); i13++) {
            fVar.b0(this.f43352E.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.f43357J.size(); i14++) {
            fVar.d0(8, this.f43357J.get(i14));
        }
        for (int i15 = 0; i15 < this.f43358K.size(); i15++) {
            fVar.d0(9, this.f43358K.get(i15));
        }
        for (int i16 = 0; i16 < this.f43359L.size(); i16++) {
            fVar.d0(10, this.f43359L.get(i16));
        }
        for (int i17 = 0; i17 < this.f43360M.size(); i17++) {
            fVar.d0(11, this.f43360M.get(i17));
        }
        for (int i18 = 0; i18 < this.f43361N.size(); i18++) {
            fVar.d0(13, this.f43361N.get(i18));
        }
        if (Y0().size() > 0) {
            fVar.o0(130);
            fVar.o0(this.f43363P);
        }
        for (int i19 = 0; i19 < this.f43362O.size(); i19++) {
            fVar.b0(this.f43362O.get(i19).intValue());
        }
        if ((this.f43378w & 8) == 8) {
            fVar.a0(17, this.f43364Q);
        }
        if ((this.f43378w & 16) == 16) {
            fVar.d0(18, this.f43365R);
        }
        if ((this.f43378w & 32) == 32) {
            fVar.a0(19, this.f43366S);
        }
        for (int i20 = 0; i20 < this.f43354G.size(); i20++) {
            fVar.d0(20, this.f43354G.get(i20));
        }
        if (y0().size() > 0) {
            fVar.o0(170);
            fVar.o0(this.f43356I);
        }
        for (int i21 = 0; i21 < this.f43355H.size(); i21++) {
            fVar.b0(this.f43355H.get(i21).intValue());
        }
        if (O0().size() > 0) {
            fVar.o0(178);
            fVar.o0(this.f43368U);
        }
        for (int i22 = 0; i22 < this.f43367T.size(); i22++) {
            fVar.b0(this.f43367T.get(i22).intValue());
        }
        for (int i23 = 0; i23 < this.f43369V.size(); i23++) {
            fVar.d0(23, this.f43369V.get(i23));
        }
        if (S0().size() > 0) {
            fVar.o0(194);
            fVar.o0(this.f43371X);
        }
        for (int i24 = 0; i24 < this.f43370W.size(); i24++) {
            fVar.b0(this.f43370W.get(i24).intValue());
        }
        if ((this.f43378w & 64) == 64) {
            fVar.d0(30, this.f43372Y);
        }
        for (int i25 = 0; i25 < this.f43373Z.size(); i25++) {
            fVar.a0(31, this.f43373Z.get(i25).intValue());
        }
        if ((this.f43378w & 128) == 128) {
            fVar.d0(32, this.f43374a0);
        }
        aVarA.a(19000, fVar);
        fVar.i0(this.f43377v);
    }

    public s g1(int i10) {
        return this.f43348A.get(i10);
    }

    @Override // p353wd.r
    public final boolean h() {
        byte b10 = this.f43375b0;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!o1()) {
            this.f43375b0 = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < h1(); i10++) {
            if (!g1(i10).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < a1(); i11++) {
            if (!Z0(i11).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < x0(); i12++) {
            if (!w0(i12).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < u0(); i13++) {
            if (!t0(i13).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < I0(); i14++) {
            if (!H0(i14).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < W0(); i15++) {
            if (!V0(i15).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < e1(); i16++) {
            if (!d1(i16).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < D0(); i17++) {
            if (!C0(i17).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        if (q1() && !L0().h()) {
            this.f43375b0 = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < Q0(); i18++) {
            if (!P0(i18).h()) {
                this.f43375b0 = (byte) 0;
                return false;
            }
        }
        if (s1() && !j1().h()) {
            this.f43375b0 = (byte) 0;
            return false;
        }
        if (u()) {
            this.f43375b0 = (byte) 1;
            return true;
        }
        this.f43375b0 = (byte) 0;
        return false;
    }

    public int h1() {
        return this.f43348A.size();
    }

    @Override // p353wd.i, p353wd.q
    public s<c> i() {
        return f43347e0;
    }

    public List<s> i1() {
        return this.f43348A;
    }

    public t j1() {
        return this.f43372Y;
    }

    public List<Integer> k1() {
        return this.f43373Z;
    }

    public w l1() {
        return this.f43374a0;
    }

    public boolean m1() {
        return (this.f43378w & 4) == 4;
    }

    public boolean n1() {
        return (this.f43378w & 1) == 1;
    }

    public boolean o1() {
        return (this.f43378w & 2) == 2;
    }

    public boolean p1() {
        return (this.f43378w & 8) == 8;
    }

    public boolean q1() {
        return (this.f43378w & 16) == 16;
    }

    public boolean r1() {
        return (this.f43378w & 32) == 32;
    }

    public int s0() {
        return this.f43381z;
    }

    public boolean s1() {
        return (this.f43378w & 64) == 64;
    }

    public d t0(int i10) {
        return this.f43357J.get(i10);
    }

    public boolean t1() {
        return (this.f43378w & 128) == 128;
    }

    public int u0() {
        return this.f43357J.size();
    }

    public List<d> v0() {
        return this.f43357J;
    }

    public q w0(int i10) {
        return this.f43354G.get(i10);
    }

    public int x0() {
        return this.f43354G.size();
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public b f() {
        return v1();
    }

    public List<Integer> y0() {
        return this.f43355H;
    }

    public List<q> z0() {
        return this.f43354G;
    }

    @Override // p353wd.q
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public b d() {
        return w1(this);
    }

    private c(i.c<c, ?> cVar) {
        super(cVar);
        this.f43351D = -1;
        this.f43353F = -1;
        this.f43356I = -1;
        this.f43363P = -1;
        this.f43368U = -1;
        this.f43371X = -1;
        this.f43375b0 = (byte) -1;
        this.f43376c0 = -1;
        this.f43377v = cVar.m();
    }

    private c(boolean z10) {
        this.f43351D = -1;
        this.f43353F = -1;
        this.f43356I = -1;
        this.f43363P = -1;
        this.f43368U = -1;
        this.f43371X = -1;
        this.f43375b0 = (byte) -1;
        this.f43376c0 = -1;
        this.f43377v = d.f48265q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private c(e eVar, g gVar) {
        boolean z10;
        this.f43351D = -1;
        this.f43353F = -1;
        this.f43356I = -1;
        this.f43363P = -1;
        this.f43368U = -1;
        this.f43371X = -1;
        this.f43375b0 = (byte) -1;
        this.f43376c0 = -1;
        u1();
        d.b bVarW = d.w();
        f fVarJ = f.J(bVarW, 1);
        boolean z11 = false;
        int i10 = 0;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    switch (iK) {
                        case 0:
                            z10 = true;
                            z11 = true;
                            continue;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            z10 = true;
                            this.f43378w |= 1;
                            this.f43379x = eVar.s();
                            continue;
                        case 16:
                            if ((i10 & 32) != 32) {
                                this.f43350C = new ArrayList();
                                i10 |= 32;
                            }
                            this.f43350C.add(Integer.valueOf(eVar.s()));
                            break;
                        case 18:
                            int iJ = eVar.j(eVar.A());
                            if ((i10 & 32) != 32 && eVar.e() > 0) {
                                this.f43350C = new ArrayList();
                                i10 |= 32;
                            }
                            while (eVar.e() > 0) {
                                this.f43350C.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ);
                            break;
                        case 24:
                            this.f43378w |= 2;
                            this.f43380y = eVar.s();
                            break;
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                            this.f43378w |= 4;
                            this.f43381z = eVar.s();
                            break;
                        case 42:
                            if ((i10 & 8) != 8) {
                                this.f43348A = new ArrayList();
                                i10 |= 8;
                            }
                            this.f43348A.add((s) eVar.u(s.f43735H, gVar));
                            break;
                        case 50:
                            if ((i10 & 16) != 16) {
                                this.f43349B = new ArrayList();
                                i10 |= 16;
                            }
                            this.f43349B.add((q) eVar.u(q.f43655O, gVar));
                            break;
                        case 56:
                            if ((i10 & 64) != 64) {
                                this.f43352E = new ArrayList();
                                i10 |= 64;
                            }
                            this.f43352E.add(Integer.valueOf(eVar.s()));
                            break;
                        case 58:
                            int iJ2 = eVar.j(eVar.A());
                            if ((i10 & 64) != 64 && eVar.e() > 0) {
                                this.f43352E = new ArrayList();
                                i10 |= 64;
                            }
                            while (eVar.e() > 0) {
                                this.f43352E.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ2);
                            break;
                        case 66:
                            if ((i10 & 512) != 512) {
                                this.f43357J = new ArrayList();
                                i10 |= 512;
                            }
                            this.f43357J.add((d) eVar.u(d.f43418D, gVar));
                            break;
                        case 74:
                            if ((i10 & 1024) != 1024) {
                                this.f43358K = new ArrayList();
                                i10 |= 1024;
                            }
                            this.f43358K.add((i) eVar.u(i.f43502P, gVar));
                            break;
                        case 82:
                            if ((i10 & 2048) != 2048) {
                                this.f43359L = new ArrayList();
                                i10 |= 2048;
                            }
                            this.f43359L.add((n) eVar.u(n.f43584P, gVar));
                            break;
                        case 90:
                            if ((i10 & 4096) != 4096) {
                                this.f43360M = new ArrayList();
                                i10 |= 4096;
                            }
                            this.f43360M.add((r) eVar.u(r.f43710J, gVar));
                            break;
                        case 106:
                            if ((i10 & 8192) != 8192) {
                                this.f43361N = new ArrayList();
                                i10 |= 8192;
                            }
                            this.f43361N.add((g) eVar.u(g.f43466B, gVar));
                            break;
                        case 128:
                            if ((i10 & 16384) != 16384) {
                                this.f43362O = new ArrayList();
                                i10 |= 16384;
                            }
                            this.f43362O.add(Integer.valueOf(eVar.s()));
                            break;
                        case 130:
                            int iJ3 = eVar.j(eVar.A());
                            if ((i10 & 16384) != 16384 && eVar.e() > 0) {
                                this.f43362O = new ArrayList();
                                i10 |= 16384;
                            }
                            while (eVar.e() > 0) {
                                this.f43362O.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ3);
                            break;
                        case 136:
                            this.f43378w |= 8;
                            this.f43364Q = eVar.s();
                            break;
                        case 146:
                            q.c cVarC0 = (this.f43378w & 16) == 16 ? this.f43365R.d() : null;
                            q qVar = (q) eVar.u(q.f43655O, gVar);
                            this.f43365R = qVar;
                            if (cVarC0 != 0) {
                                cVarC0.n(qVar);
                                this.f43365R = cVarC0.x();
                            }
                            this.f43378w |= 16;
                            break;
                        case 152:
                            this.f43378w |= 32;
                            this.f43366S = eVar.s();
                            break;
                        case 162:
                            if ((i10 & 128) != 128) {
                                this.f43354G = new ArrayList();
                                i10 |= 128;
                            }
                            this.f43354G.add((q) eVar.u(q.f43655O, gVar));
                            break;
                        case 168:
                            if ((i10 & 256) != 256) {
                                this.f43355H = new ArrayList();
                                i10 |= 256;
                            }
                            this.f43355H.add(Integer.valueOf(eVar.s()));
                            break;
                        case 170:
                            int iJ4 = eVar.j(eVar.A());
                            if ((i10 & 256) != 256 && eVar.e() > 0) {
                                this.f43355H = new ArrayList();
                                i10 |= 256;
                            }
                            while (eVar.e() > 0) {
                                this.f43355H.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ4);
                            break;
                        case 176:
                            if ((i10 & 262144) != 262144) {
                                this.f43367T = new ArrayList();
                                i10 |= 262144;
                            }
                            this.f43367T.add(Integer.valueOf(eVar.s()));
                            break;
                        case 178:
                            int iJ5 = eVar.j(eVar.A());
                            if ((i10 & 262144) != 262144 && eVar.e() > 0) {
                                this.f43367T = new ArrayList();
                                i10 |= 262144;
                            }
                            while (eVar.e() > 0) {
                                this.f43367T.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ5);
                            break;
                        case 186:
                            if ((i10 & 524288) != 524288) {
                                this.f43369V = new ArrayList();
                                i10 |= 524288;
                            }
                            this.f43369V.add((q) eVar.u(q.f43655O, gVar));
                            break;
                        case 192:
                            if ((i10 & 1048576) != 1048576) {
                                this.f43370W = new ArrayList();
                                i10 |= 1048576;
                            }
                            this.f43370W.add(Integer.valueOf(eVar.s()));
                            break;
                        case 194:
                            int iJ6 = eVar.j(eVar.A());
                            if ((i10 & 1048576) != 1048576 && eVar.e() > 0) {
                                this.f43370W = new ArrayList();
                                i10 |= 1048576;
                            }
                            while (eVar.e() > 0) {
                                this.f43370W.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ6);
                            break;
                        case 242:
                            t.b bVarI = (this.f43378w & 64) == 64 ? this.f43372Y.d() : null;
                            t tVar = (t) eVar.u(t.f43761B, gVar);
                            this.f43372Y = tVar;
                            if (bVarI != 0) {
                                bVarI.n(tVar);
                                this.f43372Y = bVarI.s();
                            }
                            this.f43378w |= 64;
                            break;
                        case 248:
                            if ((i10 & 4194304) != 4194304) {
                                this.f43373Z = new ArrayList();
                                i10 |= 4194304;
                            }
                            this.f43373Z.add(Integer.valueOf(eVar.s()));
                            break;
                        case 250:
                            int iJ7 = eVar.j(eVar.A());
                            if ((i10 & 4194304) != 4194304 && eVar.e() > 0) {
                                this.f43373Z = new ArrayList();
                                i10 |= 4194304;
                            }
                            while (eVar.e() > 0) {
                                this.f43373Z.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ7);
                            break;
                        case 258:
                            w.b bVarD = (this.f43378w & 128) == 128 ? this.f43374a0.d() : null;
                            w wVar = (w) eVar.u(w.f43822z, gVar);
                            this.f43374a0 = wVar;
                            if (bVarD != 0) {
                                bVarD.n(wVar);
                                this.f43374a0 = bVarD.s();
                            }
                            this.f43378w |= 128;
                            break;
                        default:
                            if (!q(eVar, fVarJ, gVar, iK)) {
                                z11 = true;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f43350C = Collections.unmodifiableList(this.f43350C);
                    }
                    if ((i10 & 8) == 8) {
                        this.f43348A = Collections.unmodifiableList(this.f43348A);
                    }
                    if ((i10 & 16) == 16) {
                        this.f43349B = Collections.unmodifiableList(this.f43349B);
                    }
                    if ((i10 & 64) == 64) {
                        this.f43352E = Collections.unmodifiableList(this.f43352E);
                    }
                    if ((i10 & 512) == 512) {
                        this.f43357J = Collections.unmodifiableList(this.f43357J);
                    }
                    if ((i10 & 1024) == 1024) {
                        this.f43358K = Collections.unmodifiableList(this.f43358K);
                    }
                    if ((i10 & 2048) == 2048) {
                        this.f43359L = Collections.unmodifiableList(this.f43359L);
                    }
                    if ((i10 & 4096) == 4096) {
                        this.f43360M = Collections.unmodifiableList(this.f43360M);
                    }
                    if ((i10 & 8192) == 8192) {
                        this.f43361N = Collections.unmodifiableList(this.f43361N);
                    }
                    if ((i10 & 16384) == 16384) {
                        this.f43362O = Collections.unmodifiableList(this.f43362O);
                    }
                    if ((i10 & 128) == 128) {
                        this.f43354G = Collections.unmodifiableList(this.f43354G);
                    }
                    if ((i10 & 256) == 256) {
                        this.f43355H = Collections.unmodifiableList(this.f43355H);
                    }
                    if ((i10 & 262144) == 262144) {
                        this.f43367T = Collections.unmodifiableList(this.f43367T);
                    }
                    if ((i10 & 524288) == 524288) {
                        this.f43369V = Collections.unmodifiableList(this.f43369V);
                    }
                    if ((i10 & 1048576) == 1048576) {
                        this.f43370W = Collections.unmodifiableList(this.f43370W);
                    }
                    if ((i10 & 4194304) == 4194304) {
                        this.f43373Z = Collections.unmodifiableList(this.f43373Z);
                    }
                    try {
                        fVarJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f43377v = bVarW.t();
                    }
                    n();
                    throw th;
                }
            } catch (k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new k(e11.getMessage()).i(this);
            }
        }
        if ((i10 & 32) == 32) {
            this.f43350C = Collections.unmodifiableList(this.f43350C);
        }
        if ((i10 & 8) == 8) {
            this.f43348A = Collections.unmodifiableList(this.f43348A);
        }
        if ((i10 & 16) == 16) {
            this.f43349B = Collections.unmodifiableList(this.f43349B);
        }
        if ((i10 & 64) == 64) {
            this.f43352E = Collections.unmodifiableList(this.f43352E);
        }
        if ((i10 & 512) == 512) {
            this.f43357J = Collections.unmodifiableList(this.f43357J);
        }
        if ((i10 & 1024) == 1024) {
            this.f43358K = Collections.unmodifiableList(this.f43358K);
        }
        if ((i10 & 2048) == 2048) {
            this.f43359L = Collections.unmodifiableList(this.f43359L);
        }
        if ((i10 & 4096) == 4096) {
            this.f43360M = Collections.unmodifiableList(this.f43360M);
        }
        if ((i10 & 8192) == 8192) {
            this.f43361N = Collections.unmodifiableList(this.f43361N);
        }
        if ((i10 & 16384) == 16384) {
            this.f43362O = Collections.unmodifiableList(this.f43362O);
        }
        if ((i10 & 128) == 128) {
            this.f43354G = Collections.unmodifiableList(this.f43354G);
        }
        if ((i10 & 256) == 256) {
            this.f43355H = Collections.unmodifiableList(this.f43355H);
        }
        if ((i10 & 262144) == 262144) {
            this.f43367T = Collections.unmodifiableList(this.f43367T);
        }
        if ((i10 & 524288) == 524288) {
            this.f43369V = Collections.unmodifiableList(this.f43369V);
        }
        if ((i10 & 1048576) == 1048576) {
            this.f43370W = Collections.unmodifiableList(this.f43370W);
        }
        if ((i10 & 4194304) == 4194304) {
            this.f43373Z = Collections.unmodifiableList(this.f43373Z);
        }
        try {
            fVarJ.I();
        } catch (IOException unused2) {
        } finally {
            this.f43377v = bVarW.t();
        }
        n();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends i.c<c, b> implements r {

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private int f43394M;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private int f43396O;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f43403w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f43405y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f43406z;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f43404x = 6;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private List<s> f43382A = Collections.emptyList();

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private List<q> f43383B = Collections.emptyList();

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List<Integer> f43384C = Collections.emptyList();

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private List<Integer> f43385D = Collections.emptyList();

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private List<q> f43386E = Collections.emptyList();

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private List<Integer> f43387F = Collections.emptyList();

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private List<d> f43388G = Collections.emptyList();

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private List<i> f43389H = Collections.emptyList();

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private List<n> f43390I = Collections.emptyList();

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private List<r> f43391J = Collections.emptyList();

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private List<g> f43392K = Collections.emptyList();

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private List<Integer> f43393L = Collections.emptyList();

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private q f43395N = q.Z();

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private List<Integer> f43397P = Collections.emptyList();

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        private List<q> f43398Q = Collections.emptyList();

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        private List<Integer> f43399R = Collections.emptyList();

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        private t f43400S = t.y();

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        private List<Integer> f43401T = Collections.emptyList();

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        private w f43402U = w.w();

        private b() {
            S();
        }

        private void B() {
            if ((this.f43403w & 512) != 512) {
                this.f43388G = new ArrayList(this.f43388G);
                this.f43403w |= 512;
            }
        }

        private void C() {
            if ((this.f43403w & 256) != 256) {
                this.f43387F = new ArrayList(this.f43387F);
                this.f43403w |= 256;
            }
        }

        private void E() {
            if ((this.f43403w & 128) != 128) {
                this.f43386E = new ArrayList(this.f43386E);
                this.f43403w |= 128;
            }
        }

        private void F() {
            if ((this.f43403w & 8192) != 8192) {
                this.f43392K = new ArrayList(this.f43392K);
                this.f43403w |= 8192;
            }
        }

        private void G() {
            if ((this.f43403w & 1024) != 1024) {
                this.f43389H = new ArrayList(this.f43389H);
                this.f43403w |= 1024;
            }
        }

        private void H() {
            if ((this.f43403w & 262144) != 262144) {
                this.f43397P = new ArrayList(this.f43397P);
                this.f43403w |= 262144;
            }
        }

        private void I() {
            if ((this.f43403w & 1048576) != 1048576) {
                this.f43399R = new ArrayList(this.f43399R);
                this.f43403w |= 1048576;
            }
        }

        private void J() {
            if ((this.f43403w & 524288) != 524288) {
                this.f43398Q = new ArrayList(this.f43398Q);
                this.f43403w |= 524288;
            }
        }

        private void K() {
            if ((this.f43403w & 64) != 64) {
                this.f43385D = new ArrayList(this.f43385D);
                this.f43403w |= 64;
            }
        }

        private void L() {
            if ((this.f43403w & 2048) != 2048) {
                this.f43390I = new ArrayList(this.f43390I);
                this.f43403w |= 2048;
            }
        }

        private void M() {
            if ((this.f43403w & 16384) != 16384) {
                this.f43393L = new ArrayList(this.f43393L);
                this.f43403w |= 16384;
            }
        }

        private void N() {
            if ((this.f43403w & 32) != 32) {
                this.f43384C = new ArrayList(this.f43384C);
                this.f43403w |= 32;
            }
        }

        private void O() {
            if ((this.f43403w & 16) != 16) {
                this.f43383B = new ArrayList(this.f43383B);
                this.f43403w |= 16;
            }
        }

        private void P() {
            if ((this.f43403w & 4096) != 4096) {
                this.f43391J = new ArrayList(this.f43391J);
                this.f43403w |= 4096;
            }
        }

        private void Q() {
            if ((this.f43403w & 8) != 8) {
                this.f43382A = new ArrayList(this.f43382A);
                this.f43403w |= 8;
            }
        }

        private void R() {
            if ((this.f43403w & 4194304) != 4194304) {
                this.f43401T = new ArrayList(this.f43401T);
                this.f43403w |= 4194304;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b z() {
            return new b();
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public b n(c cVar) {
            if (cVar == c.A0()) {
                return this;
            }
            if (cVar.n1()) {
                Z(cVar.F0());
            }
            if (cVar.o1()) {
                a0(cVar.G0());
            }
            if (cVar.m1()) {
                Y(cVar.s0());
            }
            if (!cVar.f43348A.isEmpty()) {
                if (this.f43382A.isEmpty()) {
                    this.f43382A = cVar.f43348A;
                    this.f43403w &= -9;
                } else {
                    Q();
                    this.f43382A.addAll(cVar.f43348A);
                }
            }
            if (!cVar.f43349B.isEmpty()) {
                if (this.f43383B.isEmpty()) {
                    this.f43383B = cVar.f43349B;
                    this.f43403w &= -17;
                } else {
                    O();
                    this.f43383B.addAll(cVar.f43349B);
                }
            }
            if (!cVar.f43350C.isEmpty()) {
                if (this.f43384C.isEmpty()) {
                    this.f43384C = cVar.f43350C;
                    this.f43403w &= -33;
                } else {
                    N();
                    this.f43384C.addAll(cVar.f43350C);
                }
            }
            if (!cVar.f43352E.isEmpty()) {
                if (this.f43385D.isEmpty()) {
                    this.f43385D = cVar.f43352E;
                    this.f43403w &= -65;
                } else {
                    K();
                    this.f43385D.addAll(cVar.f43352E);
                }
            }
            if (!cVar.f43354G.isEmpty()) {
                if (this.f43386E.isEmpty()) {
                    this.f43386E = cVar.f43354G;
                    this.f43403w &= -129;
                } else {
                    E();
                    this.f43386E.addAll(cVar.f43354G);
                }
            }
            if (!cVar.f43355H.isEmpty()) {
                if (this.f43387F.isEmpty()) {
                    this.f43387F = cVar.f43355H;
                    this.f43403w &= -257;
                } else {
                    C();
                    this.f43387F.addAll(cVar.f43355H);
                }
            }
            if (!cVar.f43357J.isEmpty()) {
                if (this.f43388G.isEmpty()) {
                    this.f43388G = cVar.f43357J;
                    this.f43403w &= -513;
                } else {
                    B();
                    this.f43388G.addAll(cVar.f43357J);
                }
            }
            if (!cVar.f43358K.isEmpty()) {
                if (this.f43389H.isEmpty()) {
                    this.f43389H = cVar.f43358K;
                    this.f43403w &= -1025;
                } else {
                    G();
                    this.f43389H.addAll(cVar.f43358K);
                }
            }
            if (!cVar.f43359L.isEmpty()) {
                if (this.f43390I.isEmpty()) {
                    this.f43390I = cVar.f43359L;
                    this.f43403w &= -2049;
                } else {
                    L();
                    this.f43390I.addAll(cVar.f43359L);
                }
            }
            if (!cVar.f43360M.isEmpty()) {
                if (this.f43391J.isEmpty()) {
                    this.f43391J = cVar.f43360M;
                    this.f43403w &= -4097;
                } else {
                    P();
                    this.f43391J.addAll(cVar.f43360M);
                }
            }
            if (!cVar.f43361N.isEmpty()) {
                if (this.f43392K.isEmpty()) {
                    this.f43392K = cVar.f43361N;
                    this.f43403w &= -8193;
                } else {
                    F();
                    this.f43392K.addAll(cVar.f43361N);
                }
            }
            if (!cVar.f43362O.isEmpty()) {
                if (this.f43393L.isEmpty()) {
                    this.f43393L = cVar.f43362O;
                    this.f43403w &= -16385;
                } else {
                    M();
                    this.f43393L.addAll(cVar.f43362O);
                }
            }
            if (cVar.p1()) {
                b0(cVar.K0());
            }
            if (cVar.q1()) {
                V(cVar.L0());
            }
            if (cVar.r1()) {
                c0(cVar.M0());
            }
            if (!cVar.f43367T.isEmpty()) {
                if (this.f43397P.isEmpty()) {
                    this.f43397P = cVar.f43367T;
                    this.f43403w &= -262145;
                } else {
                    H();
                    this.f43397P.addAll(cVar.f43367T);
                }
            }
            if (!cVar.f43369V.isEmpty()) {
                if (this.f43398Q.isEmpty()) {
                    this.f43398Q = cVar.f43369V;
                    this.f43403w &= -524289;
                } else {
                    J();
                    this.f43398Q.addAll(cVar.f43369V);
                }
            }
            if (!cVar.f43370W.isEmpty()) {
                if (this.f43399R.isEmpty()) {
                    this.f43399R = cVar.f43370W;
                    this.f43403w &= -1048577;
                } else {
                    I();
                    this.f43399R.addAll(cVar.f43370W);
                }
            }
            if (cVar.s1()) {
                W(cVar.j1());
            }
            if (!cVar.f43373Z.isEmpty()) {
                if (this.f43401T.isEmpty()) {
                    this.f43401T = cVar.f43373Z;
                    this.f43403w &= -4194305;
                } else {
                    R();
                    this.f43401T.addAll(cVar.f43373Z);
                }
            }
            if (cVar.t1()) {
                X(cVar.l1());
            }
            u(cVar);
            o(m().c(cVar.f43377v));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p353wd.a.AbstractC0571a, wd.q.a
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b t(e eVar, g gVar) throws Throwable {
            c cVar = null;
            try {
                try {
                    c cVarD = c.f43347e0.d(eVar, gVar);
                    if (cVarD != null) {
                        n(cVarD);
                    }
                    return this;
                } catch (k e10) {
                    c cVar2 = (c) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        cVar = cVar2;
                        if (cVar != null) {
                            n(cVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cVar != null) {
                    n(cVar);
                }
                throw th;
            }
        }

        public b V(q qVar) {
            if ((this.f43403w & 65536) != 65536 || this.f43395N == q.Z()) {
                this.f43395N = qVar;
            } else {
                this.f43395N = q.A0(this.f43395N).n(qVar).x();
            }
            this.f43403w |= 65536;
            return this;
        }

        public b W(t tVar) {
            if ((this.f43403w & 2097152) != 2097152 || this.f43400S == t.y()) {
                this.f43400S = tVar;
            } else {
                this.f43400S = t.G(this.f43400S).n(tVar).s();
            }
            this.f43403w |= 2097152;
            return this;
        }

        public b X(w wVar) {
            if ((this.f43403w & 8388608) != 8388608 || this.f43402U == w.w()) {
                this.f43402U = wVar;
            } else {
                this.f43402U = w.B(this.f43402U).n(wVar).s();
            }
            this.f43403w |= 8388608;
            return this;
        }

        public b Y(int i10) {
            this.f43403w |= 4;
            this.f43406z = i10;
            return this;
        }

        public b Z(int i10) {
            this.f43403w |= 1;
            this.f43404x = i10;
            return this;
        }

        public b a0(int i10) {
            this.f43403w |= 2;
            this.f43405y = i10;
            return this;
        }

        public b b0(int i10) {
            this.f43403w |= 32768;
            this.f43394M = i10;
            return this;
        }

        public b c0(int i10) {
            this.f43403w |= 131072;
            this.f43396O = i10;
            return this;
        }

        @Override // wd.q.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public c b() {
            c cVarX = x();
            if (cVarX.h()) {
                return cVarX;
            }
            throw p353wd.a.AbstractC0571a.k(cVarX);
        }

        public c x() {
            c cVar = new c(this);
            int i10 = this.f43403w;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            cVar.f43379x = this.f43404x;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            cVar.f43380y = this.f43405y;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            cVar.f43381z = this.f43406z;
            if ((this.f43403w & 8) == 8) {
                this.f43382A = Collections.unmodifiableList(this.f43382A);
                this.f43403w &= -9;
            }
            cVar.f43348A = this.f43382A;
            if ((this.f43403w & 16) == 16) {
                this.f43383B = Collections.unmodifiableList(this.f43383B);
                this.f43403w &= -17;
            }
            cVar.f43349B = this.f43383B;
            if ((this.f43403w & 32) == 32) {
                this.f43384C = Collections.unmodifiableList(this.f43384C);
                this.f43403w &= -33;
            }
            cVar.f43350C = this.f43384C;
            if ((this.f43403w & 64) == 64) {
                this.f43385D = Collections.unmodifiableList(this.f43385D);
                this.f43403w &= -65;
            }
            cVar.f43352E = this.f43385D;
            if ((this.f43403w & 128) == 128) {
                this.f43386E = Collections.unmodifiableList(this.f43386E);
                this.f43403w &= -129;
            }
            cVar.f43354G = this.f43386E;
            if ((this.f43403w & 256) == 256) {
                this.f43387F = Collections.unmodifiableList(this.f43387F);
                this.f43403w &= -257;
            }
            cVar.f43355H = this.f43387F;
            if ((this.f43403w & 512) == 512) {
                this.f43388G = Collections.unmodifiableList(this.f43388G);
                this.f43403w &= -513;
            }
            cVar.f43357J = this.f43388G;
            if ((this.f43403w & 1024) == 1024) {
                this.f43389H = Collections.unmodifiableList(this.f43389H);
                this.f43403w &= -1025;
            }
            cVar.f43358K = this.f43389H;
            if ((this.f43403w & 2048) == 2048) {
                this.f43390I = Collections.unmodifiableList(this.f43390I);
                this.f43403w &= -2049;
            }
            cVar.f43359L = this.f43390I;
            if ((this.f43403w & 4096) == 4096) {
                this.f43391J = Collections.unmodifiableList(this.f43391J);
                this.f43403w &= -4097;
            }
            cVar.f43360M = this.f43391J;
            if ((this.f43403w & 8192) == 8192) {
                this.f43392K = Collections.unmodifiableList(this.f43392K);
                this.f43403w &= -8193;
            }
            cVar.f43361N = this.f43392K;
            if ((this.f43403w & 16384) == 16384) {
                this.f43393L = Collections.unmodifiableList(this.f43393L);
                this.f43403w &= -16385;
            }
            cVar.f43362O = this.f43393L;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            cVar.f43364Q = this.f43394M;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            cVar.f43365R = this.f43395N;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            cVar.f43366S = this.f43396O;
            if ((this.f43403w & 262144) == 262144) {
                this.f43397P = Collections.unmodifiableList(this.f43397P);
                this.f43403w &= -262145;
            }
            cVar.f43367T = this.f43397P;
            if ((this.f43403w & 524288) == 524288) {
                this.f43398Q = Collections.unmodifiableList(this.f43398Q);
                this.f43403w &= -524289;
            }
            cVar.f43369V = this.f43398Q;
            if ((this.f43403w & 1048576) == 1048576) {
                this.f43399R = Collections.unmodifiableList(this.f43399R);
                this.f43403w &= -1048577;
            }
            cVar.f43370W = this.f43399R;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            cVar.f43372Y = this.f43400S;
            if ((this.f43403w & 4194304) == 4194304) {
                this.f43401T = Collections.unmodifiableList(this.f43401T);
                this.f43403w &= -4194305;
            }
            cVar.f43373Z = this.f43401T;
            if ((i10 & 8388608) == 8388608) {
                i11 |= 128;
            }
            cVar.f43374a0 = this.f43402U;
            cVar.f43378w = i11;
            return cVar;
        }

        @Override // wd.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b l() {
            return z().n(x());
        }

        private void S() {
        }
    }
}
