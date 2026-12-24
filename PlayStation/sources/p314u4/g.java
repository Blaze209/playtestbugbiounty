package p314u4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SVG.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f47043g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F f47044a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47045b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47046c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f47047d = 96.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.r f47048e = new b.r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, L> f47049f = new HashMap();

    /* JADX INFO: compiled from: SVG.java */
    static class A extends C3222z {
        A() {
        }

        @Override // p314u4.g.C3222z, u4.g.N
        String o() {
            return "polygon";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class B extends AbstractC3208l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3212p f47050o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47051p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47052q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47053r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C3212p f47054s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47055t;

        B() {
        }

        @Override // u4.g.N
        String o() {
            return "rect";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class E implements Cloneable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        c f47057A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        d f47058B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        Float f47059C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        C3212p[] f47060D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        C3212p f47061E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        Float f47062F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        C3203f f47063G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        List<String> f47064H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        C3212p f47065I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        Integer f47066J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        b f47067K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        EnumC0544g f47068L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        h f47069M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        f f47070N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        Boolean f47071O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        C3200c f47072P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        String f47073Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        String f47074R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        String f47075S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        Boolean f47076T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        Boolean f47077U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        O f47078V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        Float f47079W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        String f47080X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        a f47081Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        String f47082Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        O f47083a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        Float f47084b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        O f47085c0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        Float f47086d0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        i f47087e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        e f47088f0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f47089q = 0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        O f47090u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        a f47091v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Float f47092w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        O f47093x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Float f47094y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        C3212p f47095z;

        /* JADX INFO: compiled from: SVG.java */
        public enum a {
            NonZero,
            EvenOdd
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum b {
            Normal,
            Italic,
            Oblique
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum c {
            Butt,
            Round,
            Square
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum d {
            Miter,
            Round,
            Bevel
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum f {
            Start,
            Middle,
            End
        }

        /* JADX INFO: renamed from: u4.g$E$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SVG.java */
        public enum EnumC0544g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum h {
            LTR,
            RTL
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum i {
            None,
            NonScalingStroke
        }

        E() {
        }

        static E a() {
            E e10 = new E();
            e10.f47089q = -1L;
            C3203f c3203f = C3203f.f47207u;
            e10.f47090u = c3203f;
            a aVar = a.NonZero;
            e10.f47091v = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e10.f47092w = fValueOf;
            e10.f47093x = null;
            e10.f47094y = fValueOf;
            e10.f47095z = new C3212p(1.0f);
            e10.f47057A = c.Butt;
            e10.f47058B = d.Miter;
            e10.f47059C = Float.valueOf(4.0f);
            e10.f47060D = null;
            e10.f47061E = new C3212p(0.0f);
            e10.f47062F = fValueOf;
            e10.f47063G = c3203f;
            e10.f47064H = null;
            e10.f47065I = new C3212p(12.0f, d0.pt);
            e10.f47066J = 400;
            e10.f47067K = b.Normal;
            e10.f47068L = EnumC0544g.None;
            e10.f47069M = h.LTR;
            e10.f47070N = f.Start;
            Boolean bool = Boolean.TRUE;
            e10.f47071O = bool;
            e10.f47072P = null;
            e10.f47073Q = null;
            e10.f47074R = null;
            e10.f47075S = null;
            e10.f47076T = bool;
            e10.f47077U = bool;
            e10.f47078V = c3203f;
            e10.f47079W = fValueOf;
            e10.f47080X = null;
            e10.f47081Y = aVar;
            e10.f47082Z = null;
            e10.f47083a0 = null;
            e10.f47084b0 = fValueOf;
            e10.f47085c0 = null;
            e10.f47086d0 = fValueOf;
            e10.f47087e0 = i.None;
            e10.f47088f0 = e.auto;
            return e10;
        }

        protected Object clone() {
            E e10 = (E) super.clone();
            C3212p[] c3212pArr = this.f47060D;
            if (c3212pArr != null) {
                e10.f47060D = (C3212p[]) c3212pArr.clone();
            }
            return e10;
        }

        void d(boolean z10) {
            Boolean bool = Boolean.TRUE;
            this.f47076T = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f47071O = bool;
            this.f47072P = null;
            this.f47080X = null;
            this.f47062F = Float.valueOf(1.0f);
            this.f47078V = C3203f.f47207u;
            this.f47079W = Float.valueOf(1.0f);
            this.f47082Z = null;
            this.f47083a0 = null;
            this.f47084b0 = Float.valueOf(1.0f);
            this.f47085c0 = null;
            this.f47086d0 = Float.valueOf(1.0f);
            this.f47087e0 = i.None;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class F extends R {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47131q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47132r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C3212p f47133s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47134t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f47135u;

        F() {
        }

        @Override // u4.g.N
        String o() {
            return "svg";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface G {
        Set<String> c();

        void d(Set<String> set);

        String e();

        void f(Set<String> set);

        void h(Set<String> set);

        Set<String> i();

        void j(String str);

        void l(Set<String> set);

        Set<String> m();

        Set<String> n();
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class H extends K implements J, G {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        List<N> f47136i = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Set<String> f47137j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f47138k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set<String> f47139l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set<String> f47140m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Set<String> f47141n = null;

        H() {
        }

        @Override // u4.g.J
        public List<N> a() {
            return this.f47136i;
        }

        @Override // u4.g.J
        public void b(N n10) {
            this.f47136i.add(n10);
        }

        @Override // u4.g.G
        public Set<String> c() {
            return null;
        }

        @Override // u4.g.G
        public void d(Set<String> set) {
            this.f47140m = set;
        }

        @Override // u4.g.G
        public String e() {
            return this.f47138k;
        }

        @Override // u4.g.G
        public void f(Set<String> set) {
            this.f47141n = set;
        }

        @Override // u4.g.G
        public void h(Set<String> set) {
            this.f47137j = set;
        }

        @Override // u4.g.G
        public Set<String> i() {
            return this.f47137j;
        }

        @Override // u4.g.G
        public void j(String str) {
            this.f47138k = str;
        }

        @Override // u4.g.G
        public void l(Set<String> set) {
            this.f47139l = set;
        }

        @Override // u4.g.G
        public Set<String> m() {
            return this.f47140m;
        }

        @Override // u4.g.G
        public Set<String> n() {
            return this.f47141n;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class I extends K implements G {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Set<String> f47142i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f47143j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Set<String> f47144k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set<String> f47145l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set<String> f47146m = null;

        I() {
        }

        @Override // u4.g.G
        public Set<String> c() {
            return this.f47144k;
        }

        @Override // u4.g.G
        public void d(Set<String> set) {
            this.f47145l = set;
        }

        @Override // u4.g.G
        public String e() {
            return this.f47143j;
        }

        @Override // u4.g.G
        public void f(Set<String> set) {
            this.f47146m = set;
        }

        @Override // u4.g.G
        public void h(Set<String> set) {
            this.f47142i = set;
        }

        @Override // u4.g.G
        public Set<String> i() {
            return this.f47142i;
        }

        @Override // u4.g.G
        public void j(String str) {
            this.f47143j = str;
        }

        @Override // u4.g.G
        public void l(Set<String> set) {
            this.f47144k = set;
        }

        @Override // u4.g.G
        public Set<String> m() {
            return this.f47145l;
        }

        @Override // u4.g.G
        public Set<String> n() {
            return this.f47146m;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface J {
        List<N> a();

        void b(N n10);
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class K extends L {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C3199b f47147h = null;

        K() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class L extends N {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f47148c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Boolean f47149d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        E f47150e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        E f47151f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<String> f47152g = null;

        L() {
        }

        public String toString() {
            return o();
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class M extends AbstractC3206j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C3212p f47153m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C3212p f47154n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3212p f47155o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47156p;

        M() {
        }

        @Override // u4.g.N
        String o() {
            return "linearGradient";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class N {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f47157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        J f47158b;

        N() {
        }

        String o() {
            return "";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class O implements Cloneable {
        O() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class P extends H {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        e f47159o = null;

        P() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class Q extends AbstractC3206j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C3212p f47160m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        C3212p f47161n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3212p f47162o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47163p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47164q;

        Q() {
        }

        @Override // u4.g.N
        String o() {
            return "radialGradient";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class R extends P {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3199b f47165p;

        R() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class S extends C3209m {
        S() {
        }

        @Override // p314u4.g.C3209m, u4.g.N
        String o() {
            return "switch";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class T extends R implements InterfaceC3216t {
        T() {
        }

        @Override // u4.g.N
        String o() {
            return "symbol";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class U extends Y implements X {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f47166o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private b0 f47167p;

        U() {
        }

        @Override // u4.g.X
        public b0 g() {
            return this.f47167p;
        }

        @Override // u4.g.N
        String o() {
            return "tref";
        }

        public void p(b0 b0Var) {
            this.f47167p = b0Var;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class V extends a0 implements X {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private b0 f47168s;

        V() {
        }

        @Override // u4.g.X
        public b0 g() {
            return this.f47168s;
        }

        @Override // u4.g.N
        String o() {
            return "tspan";
        }

        public void p(b0 b0Var) {
            this.f47168s = b0Var;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class W extends a0 implements b0, InterfaceC3210n {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f47169s;

        W() {
        }

        @Override // p314u4.g.InterfaceC3210n
        public void k(Matrix matrix) {
            this.f47169s = matrix;
        }

        @Override // u4.g.N
        String o() {
            return "text";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface X {
        b0 g();
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class Y extends H {
        Y() {
        }

        @Override // u4.g.H, u4.g.J
        public void b(N n10) throws j {
            if (n10 instanceof X) {
                this.f47136i.add(n10);
                return;
            }
            throw new j("Text content elements cannot contain " + n10 + " elements.");
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class Z extends Y implements X {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f47170o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47171p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private b0 f47172q;

        Z() {
        }

        @Override // u4.g.X
        public b0 g() {
            return this.f47172q;
        }

        @Override // u4.g.N
        String o() {
            return "textPath";
        }

        public void p(b0 b0Var) {
            this.f47172q = b0Var;
        }
    }

    /* JADX INFO: renamed from: u4.g$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static /* synthetic */ class C3198a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47173a;

        static {
            int[] iArr = new int[d0.values().length];
            f47173a = iArr;
            try {
                iArr[d0.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47173a[d0.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47173a[d0.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47173a[d0.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47173a[d0.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47173a[d0.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47173a[d0.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f47173a[d0.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f47173a[d0.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class a0 extends Y {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List<C3212p> f47174o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        List<C3212p> f47175p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        List<C3212p> f47176q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        List<C3212p> f47177r;

        a0() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface b0 {
    }

    /* JADX INFO: renamed from: u4.g$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3200c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C3212p f47182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C3212p f47183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C3212p f47184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        C3212p f47185d;

        C3200c(C3212p c3212p, C3212p c3212p2, C3212p c3212p3, C3212p c3212p4) {
            this.f47182a = c3212p;
            this.f47183b = c3212p2;
            this.f47184c = c3212p3;
            this.f47185d = c3212p4;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class c0 extends N implements X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f47186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b0 f47187d;

        c0(String str) {
            this.f47186c = str;
        }

        @Override // u4.g.X
        public b0 g() {
            return this.f47187d;
        }

        public String toString() {
            return "TextChild: '" + this.f47186c + "'";
        }
    }

    /* JADX INFO: renamed from: u4.g$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3201d extends AbstractC3208l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3212p f47188o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47189p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47190q;

        C3201d() {
        }

        @Override // u4.g.N
        String o() {
            return "circle";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    enum d0 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: renamed from: u4.g$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3202e extends C3209m implements InterfaceC3216t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f47201p;

        C3202e() {
        }

        @Override // p314u4.g.C3209m, u4.g.N
        String o() {
            return "clipPath";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class e0 extends C3209m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f47202p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47203q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47204r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C3212p f47205s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47206t;

        e0() {
        }

        @Override // p314u4.g.C3209m, u4.g.N
        String o() {
            return "use";
        }
    }

    /* JADX INFO: renamed from: u4.g$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3203f extends O {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final C3203f f47207u = new C3203f(-16777216);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final C3203f f47208v = new C3203f(0);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f47209q;

        C3203f(int i10) {
            this.f47209q = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f47209q));
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class f0 extends R implements InterfaceC3216t {
        f0() {
        }

        @Override // u4.g.N
        String o() {
            return "view";
        }
    }

    /* JADX INFO: renamed from: u4.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVG.java */
    static class C0545g extends O {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static C0545g f47210q = new C0545g();

        private C0545g() {
        }

        static C0545g a() {
            return f47210q;
        }
    }

    /* JADX INFO: renamed from: u4.g$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3204h extends C3209m implements InterfaceC3216t {
        C3204h() {
        }

        @Override // p314u4.g.C3209m, u4.g.N
        String o() {
            return "defs";
        }
    }

    /* JADX INFO: renamed from: u4.g$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3205i extends AbstractC3208l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3212p f47211o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47212p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47213q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47214r;

        C3205i() {
        }

        @Override // u4.g.N
        String o() {
            return "ellipse";
        }
    }

    /* JADX INFO: renamed from: u4.g$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static abstract class AbstractC3206j extends L implements J {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List<N> f47215h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Boolean f47216i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Matrix f47217j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        EnumC3207k f47218k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f47219l;

        AbstractC3206j() {
        }

        @Override // u4.g.J
        public List<N> a() {
            return this.f47215h;
        }

        @Override // u4.g.J
        public void b(N n10) throws j {
            if (n10 instanceof D) {
                this.f47215h.add(n10);
                return;
            }
            throw new j("Gradient elements cannot contain " + n10 + " elements.");
        }
    }

    /* JADX INFO: renamed from: u4.g$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    enum EnumC3207k {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: renamed from: u4.g$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static abstract class AbstractC3208l extends I implements InterfaceC3210n {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Matrix f47224n;

        AbstractC3208l() {
        }

        @Override // p314u4.g.InterfaceC3210n
        public void k(Matrix matrix) {
            this.f47224n = matrix;
        }
    }

    /* JADX INFO: renamed from: u4.g$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3209m extends H implements InterfaceC3210n {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Matrix f47225o;

        C3209m() {
        }

        @Override // p314u4.g.InterfaceC3210n
        public void k(Matrix matrix) {
            this.f47225o = matrix;
        }

        @Override // u4.g.N
        String o() {
            return "group";
        }
    }

    /* JADX INFO: renamed from: u4.g$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    interface InterfaceC3210n {
        void k(Matrix matrix);
    }

    /* JADX INFO: renamed from: u4.g$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3211o extends P implements InterfaceC3210n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f47226p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47227q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47228r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C3212p f47229s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47230t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Matrix f47231u;

        C3211o() {
        }

        @Override // p314u4.g.InterfaceC3210n
        public void k(Matrix matrix) {
            this.f47231u = matrix;
        }

        @Override // u4.g.N
        String o() {
            return "image";
        }
    }

    /* JADX INFO: renamed from: u4.g$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3213q extends AbstractC3208l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3212p f47234o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        C3212p f47235p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47236q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47237r;

        C3213q() {
        }

        @Override // u4.g.N
        String o() {
            return "line";
        }
    }

    /* JADX INFO: renamed from: u4.g$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3214r extends R implements InterfaceC3216t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f47238q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47239r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C3212p f47240s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47241t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        C3212p f47242u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Float f47243v;

        C3214r() {
        }

        @Override // u4.g.N
        String o() {
            return "marker";
        }
    }

    /* JADX INFO: renamed from: u4.g$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3215s extends H implements InterfaceC3216t {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f47244o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f47245p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C3212p f47246q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        C3212p f47247r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        C3212p f47248s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47249t;

        C3215s() {
        }

        @Override // u4.g.N
        String o() {
            return "mask";
        }
    }

    /* JADX INFO: renamed from: u4.g$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    interface InterfaceC3216t {
    }

    /* JADX INFO: renamed from: u4.g$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3217u extends O {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f47250q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        O f47251u;

        C3217u(String str, O o10) {
            this.f47250q = str;
            this.f47251u = o10;
        }

        public String toString() {
            return this.f47250q + " " + this.f47251u;
        }
    }

    /* JADX INFO: renamed from: u4.g$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3218v extends AbstractC3208l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        C3219w f47252o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Float f47253p;

        C3218v() {
        }

        @Override // u4.g.N
        String o() {
            return "path";
        }
    }

    /* JADX INFO: renamed from: u4.g$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3219w implements InterfaceC3220x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47255b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f47257d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f47254a = new byte[8];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f47256c = new float[16];

        C3219w() {
        }

        private void f(byte b10) {
            int i10 = this.f47255b;
            byte[] bArr = this.f47254a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f47254a = bArr2;
            }
            byte[] bArr3 = this.f47254a;
            int i11 = this.f47255b;
            this.f47255b = i11 + 1;
            bArr3[i11] = b10;
        }

        private void g(int i10) {
            float[] fArr = this.f47256c;
            if (fArr.length < this.f47257d + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f47256c = fArr2;
            }
        }

        @Override // p314u4.g.InterfaceC3220x
        public void a(float f10, float f11, float f12, float f13) {
            f((byte) 3);
            g(4);
            float[] fArr = this.f47256c;
            int i10 = this.f47257d;
            int i11 = i10 + 1;
            this.f47257d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f47257d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f47257d = i13;
            fArr[i12] = f12;
            this.f47257d = i10 + 4;
            fArr[i13] = f13;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void b(float f10, float f11) {
            f((byte) 0);
            g(2);
            float[] fArr = this.f47256c;
            int i10 = this.f47257d;
            int i11 = i10 + 1;
            this.f47257d = i11;
            fArr[i10] = f10;
            this.f47257d = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            f((byte) 2);
            g(6);
            float[] fArr = this.f47256c;
            int i10 = this.f47257d;
            int i11 = i10 + 1;
            this.f47257d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f47257d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f47257d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f47257d = i14;
            fArr[i13] = f13;
            int i15 = i10 + 5;
            this.f47257d = i15;
            fArr[i14] = f14;
            this.f47257d = i10 + 6;
            fArr[i15] = f15;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void close() {
            f((byte) 8);
        }

        @Override // p314u4.g.InterfaceC3220x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            g(5);
            float[] fArr = this.f47256c;
            int i10 = this.f47257d;
            int i11 = i10 + 1;
            this.f47257d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f47257d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f47257d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f47257d = i14;
            fArr[i13] = f13;
            this.f47257d = i10 + 5;
            fArr[i14] = f14;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void e(float f10, float f11) {
            f((byte) 1);
            g(2);
            float[] fArr = this.f47256c;
            int i10 = this.f47257d;
            int i11 = i10 + 1;
            this.f47257d = i11;
            fArr[i10] = f10;
            this.f47257d = i10 + 2;
            fArr[i11] = f11;
        }

        void h(InterfaceC3220x interfaceC3220x) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f47255b; i11++) {
                byte b10 = this.f47254a[i11];
                if (b10 == 0) {
                    float[] fArr = this.f47256c;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    interfaceC3220x.b(f10, fArr[i12]);
                } else if (b10 == 1) {
                    float[] fArr2 = this.f47256c;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    interfaceC3220x.e(f11, fArr2[i13]);
                } else if (b10 == 2) {
                    float[] fArr3 = this.f47256c;
                    float f12 = fArr3[i10];
                    float f13 = fArr3[i10 + 1];
                    float f14 = fArr3[i10 + 2];
                    float f15 = fArr3[i10 + 3];
                    int i14 = i10 + 5;
                    float f16 = fArr3[i10 + 4];
                    i10 += 6;
                    interfaceC3220x.c(f12, f13, f14, f15, f16, fArr3[i14]);
                } else if (b10 == 3) {
                    float[] fArr4 = this.f47256c;
                    float f17 = fArr4[i10];
                    float f18 = fArr4[i10 + 1];
                    int i15 = i10 + 3;
                    float f19 = fArr4[i10 + 2];
                    i10 += 4;
                    interfaceC3220x.a(f17, f18, f19, fArr4[i15]);
                } else if (b10 != 8) {
                    boolean z10 = (b10 & 2) != 0;
                    boolean z11 = (b10 & 1) != 0;
                    float[] fArr5 = this.f47256c;
                    float f20 = fArr5[i10];
                    float f21 = fArr5[i10 + 1];
                    float f22 = fArr5[i10 + 2];
                    int i16 = i10 + 4;
                    float f23 = fArr5[i10 + 3];
                    i10 += 5;
                    interfaceC3220x.d(f20, f21, f22, z10, z11, f23, fArr5[i16]);
                } else {
                    interfaceC3220x.close();
                }
            }
        }

        boolean i() {
            return this.f47255b == 0;
        }
    }

    /* JADX INFO: renamed from: u4.g$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    interface InterfaceC3220x {
        void a(float f10, float f11, float f12, float f13);

        void b(float f10, float f11);

        void c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void e(float f10, float f11);
    }

    /* JADX INFO: renamed from: u4.g$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3221y extends R implements InterfaceC3216t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f47258q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Boolean f47259r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f47260s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        C3212p f47261t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        C3212p f47262u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        C3212p f47263v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        C3212p f47264w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f47265x;

        C3221y() {
        }

        @Override // u4.g.N
        String o() {
            return "pattern";
        }
    }

    /* JADX INFO: renamed from: u4.g$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3222z extends AbstractC3208l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f47266o;

        C3222z() {
        }

        @Override // u4.g.N
        String o() {
            return "polyline";
        }
    }

    g() {
    }

    private String c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    private C3199b e(float f10) {
        d0 d0Var;
        d0 d0Var2;
        d0 d0Var3;
        d0 d0Var4;
        float fD;
        d0 d0Var5;
        F f11 = this.f47044a;
        C3212p c3212p = f11.f47133s;
        C3212p c3212p2 = f11.f47134t;
        if (c3212p == null || c3212p.j() || (d0Var = c3212p.f47233u) == (d0Var2 = d0.percent) || d0Var == (d0Var3 = d0.em) || d0Var == (d0Var4 = d0.ex)) {
            return new C3199b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fD2 = c3212p.d(f10);
        if (c3212p2 == null) {
            C3199b c3199b = this.f47044a.f47165p;
            fD = c3199b != null ? (c3199b.f47181d * fD2) / c3199b.f47180c : fD2;
        } else {
            if (c3212p2.j() || (d0Var5 = c3212p2.f47233u) == d0Var2 || d0Var5 == d0Var3 || d0Var5 == d0Var4) {
                return new C3199b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fD = c3212p2.d(f10);
        }
        return new C3199b(0.0f, 0.0f, fD2, fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private L j(J j10, String str) {
        L lJ;
        L l10 = (L) j10;
        if (str.equals(l10.f47148c)) {
            return l10;
        }
        for (Object obj : j10.a()) {
            if (obj instanceof L) {
                L l11 = (L) obj;
                if (str.equals(l11.f47148c)) {
                    return l11;
                }
                if ((obj instanceof J) && (lJ = j((J) obj, str)) != null) {
                    return lJ;
                }
            }
        }
        return null;
    }

    static i k() {
        return null;
    }

    public static g l(InputStream inputStream) {
        return new k().z(inputStream, f47043g);
    }

    void a(b.r rVar) {
        this.f47048e.b(rVar);
    }

    void b() {
        this.f47048e.e(b.u.RenderOptions);
    }

    List<b.p> d() {
        return this.f47048e.c();
    }

    public float f() {
        if (this.f47044a != null) {
            return e(this.f47047d).f47181d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public RectF g() {
        F f10 = this.f47044a;
        if (f10 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        C3199b c3199b = f10.f47165p;
        if (c3199b == null) {
            return null;
        }
        return c3199b.d();
    }

    public float h() {
        if (this.f47044a != null) {
            return e(this.f47047d).f47180c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    L i(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f47044a.f47148c)) {
            return this.f47044a;
        }
        if (this.f47049f.containsKey(str)) {
            return this.f47049f.get(str);
        }
        L lJ = j(this.f47044a, str);
        this.f47049f.put(str, lJ);
        return lJ;
    }

    F m() {
        return this.f47044a;
    }

    boolean n() {
        return !this.f47048e.d();
    }

    public void o(Canvas canvas, f fVar) {
        if (fVar == null) {
            fVar = new f();
        }
        if (!fVar.g()) {
            fVar.h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new h(canvas, this.f47047d).G0(this, fVar);
    }

    N p(String str) {
        if (str == null) {
            return null;
        }
        String strC = c(str);
        if (strC.length() <= 1 || !strC.startsWith("#")) {
            return null;
        }
        return i(strC.substring(1));
    }

    void q(String str) {
        this.f47046c = str;
    }

    public void r(String str) {
        F f10 = this.f47044a;
        if (f10 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f10.f47134t = k.o0(str);
    }

    public void s(float f10, float f11, float f12, float f13) {
        F f14 = this.f47044a;
        if (f14 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f14.f47165p = new C3199b(f10, f11, f12, f13);
    }

    public void t(String str) {
        F f10 = this.f47044a;
        if (f10 == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f10.f47133s = k.o0(str);
    }

    void u(F f10) {
        this.f47044a = f10;
    }

    void v(String str) {
        this.f47045b = str;
    }

    /* JADX INFO: renamed from: u4.g$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3212p implements Cloneable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f47232q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        d0 f47233u;

        C3212p(float f10, d0 d0Var) {
            this.f47232q = f10;
            this.f47233u = d0Var;
        }

        float a() {
            return this.f47232q;
        }

        float d(float f10) {
            int i10 = C3198a.f47173a[this.f47233u.ordinal()];
            if (i10 == 1) {
                return this.f47232q;
            }
            switch (i10) {
                case 4:
                    return this.f47232q * f10;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return (this.f47232q * f10) / 2.54f;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return (this.f47232q * f10) / 25.4f;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return (this.f47232q * f10) / 72.0f;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return (this.f47232q * f10) / 6.0f;
                default:
                    return this.f47232q;
            }
        }

        float e(h hVar) {
            if (this.f47233u != d0.percent) {
                return g(hVar);
            }
            C3199b c3199bS = hVar.S();
            if (c3199bS == null) {
                return this.f47232q;
            }
            float f10 = c3199bS.f47180c;
            float f11 = c3199bS.f47181d;
            if (f10 == f11) {
                return (this.f47232q * f10) / 100.0f;
            }
            return (this.f47232q * ((float) (Math.sqrt((f10 * f10) + (f11 * f11)) / 1.414213562373095d))) / 100.0f;
        }

        float f(h hVar, float f10) {
            return this.f47233u == d0.percent ? (this.f47232q * f10) / 100.0f : g(hVar);
        }

        float g(h hVar) {
            switch (C3198a.f47173a[this.f47233u.ordinal()]) {
                case 1:
                    return this.f47232q;
                case 2:
                    return this.f47232q * hVar.Q();
                case 3:
                    return this.f47232q * hVar.R();
                case 4:
                    return this.f47232q * hVar.T();
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return (this.f47232q * hVar.T()) / 2.54f;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return (this.f47232q * hVar.T()) / 25.4f;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return (this.f47232q * hVar.T()) / 72.0f;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return (this.f47232q * hVar.T()) / 6.0f;
                case 9:
                    C3199b c3199bS = hVar.S();
                    return c3199bS == null ? this.f47232q : (this.f47232q * c3199bS.f47180c) / 100.0f;
                default:
                    return this.f47232q;
            }
        }

        float h(h hVar) {
            if (this.f47233u != d0.percent) {
                return g(hVar);
            }
            C3199b c3199bS = hVar.S();
            return c3199bS == null ? this.f47232q : (this.f47232q * c3199bS.f47181d) / 100.0f;
        }

        boolean i() {
            return this.f47232q < 0.0f;
        }

        boolean j() {
            return this.f47232q == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f47232q) + this.f47233u;
        }

        C3212p(float f10) {
            this.f47232q = f10;
            this.f47233u = d0.px;
        }
    }

    /* JADX INFO: renamed from: u4.g$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SVG.java */
    static class C3199b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f47178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f47180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f47181d;

        C3199b(float f10, float f11, float f12, float f13) {
            this.f47178a = f10;
            this.f47179b = f11;
            this.f47180c = f12;
            this.f47181d = f13;
        }

        static C3199b a(float f10, float f11, float f12, float f13) {
            return new C3199b(f10, f11, f12 - f10, f13 - f11);
        }

        float b() {
            return this.f47178a + this.f47180c;
        }

        float c() {
            return this.f47179b + this.f47181d;
        }

        RectF d() {
            return new RectF(this.f47178a, this.f47179b, b(), c());
        }

        void e(C3199b c3199b) {
            float f10 = c3199b.f47178a;
            if (f10 < this.f47178a) {
                this.f47178a = f10;
            }
            float f11 = c3199b.f47179b;
            if (f11 < this.f47179b) {
                this.f47179b = f11;
            }
            if (c3199b.b() > b()) {
                this.f47180c = c3199b.b() - this.f47178a;
            }
            if (c3199b.c() > c()) {
                this.f47181d = c3199b.c() - this.f47179b;
            }
        }

        public String toString() {
            return "[" + this.f47178a + " " + this.f47179b + " " + this.f47180c + " " + this.f47181d + "]";
        }

        C3199b(C3199b c3199b) {
            this.f47178a = c3199b.f47178a;
            this.f47179b = c3199b.f47179b;
            this.f47180c = c3199b.f47180c;
            this.f47181d = c3199b.f47181d;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class C extends L implements J {
        C() {
        }

        @Override // u4.g.J
        public List<N> a() {
            return Collections.emptyList();
        }

        @Override // u4.g.N
        String o() {
            return "solidColor";
        }

        @Override // u4.g.J
        public void b(N n10) {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class D extends L implements J {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Float f47056h;

        D() {
        }

        @Override // u4.g.J
        public List<N> a() {
            return Collections.emptyList();
        }

        @Override // u4.g.N
        String o() {
            return "stop";
        }

        @Override // u4.g.J
        public void b(N n10) {
        }
    }
}
