package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f15393d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SparseIntArray f15394e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.b> f15395a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15396b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<Integer, a> f15397c = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f15399b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f15400c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f15401d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0196e f15402e = new C0196e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.b> f15403f = new HashMap<>();

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i10, ConstraintLayout.b bVar) {
            this.f15398a = i10;
            b bVar2 = this.f15401d;
            bVar2.f15445h = bVar.f15307d;
            bVar2.f15447i = bVar.f15309e;
            bVar2.f15449j = bVar.f15311f;
            bVar2.f15451k = bVar.f15313g;
            bVar2.f15452l = bVar.f15315h;
            bVar2.f15453m = bVar.f15317i;
            bVar2.f15454n = bVar.f15319j;
            bVar2.f15455o = bVar.f15321k;
            bVar2.f15456p = bVar.f15323l;
            bVar2.f15457q = bVar.f15331p;
            bVar2.f15458r = bVar.f15332q;
            bVar2.f15459s = bVar.f15333r;
            bVar2.f15460t = bVar.f15334s;
            bVar2.f15461u = bVar.f15341z;
            bVar2.f15462v = bVar.f15275A;
            bVar2.f15463w = bVar.f15276B;
            bVar2.f15464x = bVar.f15325m;
            bVar2.f15465y = bVar.f15327n;
            bVar2.f15466z = bVar.f15329o;
            bVar2.f15405A = bVar.f15291Q;
            bVar2.f15406B = bVar.f15292R;
            bVar2.f15407C = bVar.f15293S;
            bVar2.f15443g = bVar.f15305c;
            bVar2.f15439e = bVar.f15301a;
            bVar2.f15441f = bVar.f15303b;
            bVar2.f15435c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f15437d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f15408D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f15409E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f15410F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f15411G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f15420P = bVar.f15280F;
            bVar2.f15421Q = bVar.f15279E;
            bVar2.f15423S = bVar.f15282H;
            bVar2.f15422R = bVar.f15281G;
            bVar2.f15446h0 = bVar.f15294T;
            bVar2.f15448i0 = bVar.f15295U;
            bVar2.f15424T = bVar.f15283I;
            bVar2.f15425U = bVar.f15284J;
            bVar2.f15426V = bVar.f15287M;
            bVar2.f15427W = bVar.f15288N;
            bVar2.f15428X = bVar.f15285K;
            bVar2.f15429Y = bVar.f15286L;
            bVar2.f15430Z = bVar.f15289O;
            bVar2.f15432a0 = bVar.f15290P;
            bVar2.f15444g0 = bVar.f15296V;
            bVar2.f15415K = bVar.f15336u;
            bVar2.f15417M = bVar.f15338w;
            bVar2.f15414J = bVar.f15335t;
            bVar2.f15416L = bVar.f15337v;
            bVar2.f15419O = bVar.f15339x;
            bVar2.f15418N = bVar.f15340y;
            bVar2.f15412H = bVar.getMarginEnd();
            this.f15401d.f15413I = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i10, f.a aVar) {
            f(i10, aVar);
            this.f15399b.f15478d = aVar.f15497p0;
            C0196e c0196e = this.f15402e;
            c0196e.f15482b = aVar.f15500s0;
            c0196e.f15483c = aVar.f15501t0;
            c0196e.f15484d = aVar.f15502u0;
            c0196e.f15485e = aVar.f15503v0;
            c0196e.f15486f = aVar.f15504w0;
            c0196e.f15487g = aVar.f15505x0;
            c0196e.f15488h = aVar.f15506y0;
            c0196e.f15489i = aVar.f15507z0;
            c0196e.f15490j = aVar.f15495A0;
            c0196e.f15491k = aVar.f15496B0;
            c0196e.f15493m = aVar.f15499r0;
            c0196e.f15492l = aVar.f15498q0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(androidx.constraintlayout.widget.c cVar, int i10, f.a aVar) {
            g(i10, aVar);
            if (cVar instanceof androidx.constraintlayout.widget.a) {
                b bVar = this.f15401d;
                bVar.f15438d0 = 1;
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) cVar;
                bVar.f15434b0 = aVar2.getType();
                this.f15401d.f15440e0 = aVar2.getReferencedIds();
                this.f15401d.f15436c0 = aVar2.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f15401d;
            bVar.f15307d = bVar2.f15445h;
            bVar.f15309e = bVar2.f15447i;
            bVar.f15311f = bVar2.f15449j;
            bVar.f15313g = bVar2.f15451k;
            bVar.f15315h = bVar2.f15452l;
            bVar.f15317i = bVar2.f15453m;
            bVar.f15319j = bVar2.f15454n;
            bVar.f15321k = bVar2.f15455o;
            bVar.f15323l = bVar2.f15456p;
            bVar.f15331p = bVar2.f15457q;
            bVar.f15332q = bVar2.f15458r;
            bVar.f15333r = bVar2.f15459s;
            bVar.f15334s = bVar2.f15460t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f15408D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f15409E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f15410F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f15411G;
            bVar.f15339x = bVar2.f15419O;
            bVar.f15340y = bVar2.f15418N;
            bVar.f15336u = bVar2.f15415K;
            bVar.f15338w = bVar2.f15417M;
            bVar.f15341z = bVar2.f15461u;
            bVar.f15275A = bVar2.f15462v;
            bVar.f15325m = bVar2.f15464x;
            bVar.f15327n = bVar2.f15465y;
            bVar.f15329o = bVar2.f15466z;
            bVar.f15276B = bVar2.f15463w;
            bVar.f15291Q = bVar2.f15405A;
            bVar.f15292R = bVar2.f15406B;
            bVar.f15280F = bVar2.f15420P;
            bVar.f15279E = bVar2.f15421Q;
            bVar.f15282H = bVar2.f15423S;
            bVar.f15281G = bVar2.f15422R;
            bVar.f15294T = bVar2.f15446h0;
            bVar.f15295U = bVar2.f15448i0;
            bVar.f15283I = bVar2.f15424T;
            bVar.f15284J = bVar2.f15425U;
            bVar.f15287M = bVar2.f15426V;
            bVar.f15288N = bVar2.f15427W;
            bVar.f15285K = bVar2.f15428X;
            bVar.f15286L = bVar2.f15429Y;
            bVar.f15289O = bVar2.f15430Z;
            bVar.f15290P = bVar2.f15432a0;
            bVar.f15293S = bVar2.f15407C;
            bVar.f15305c = bVar2.f15443g;
            bVar.f15301a = bVar2.f15439e;
            bVar.f15303b = bVar2.f15441f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f15435c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f15437d;
            String str = bVar2.f15444g0;
            if (str != null) {
                bVar.f15296V = str;
            }
            bVar.setMarginStart(bVar2.f15413I);
            bVar.setMarginEnd(this.f15401d.f15412H);
            bVar.a();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f15401d.a(this.f15401d);
            aVar.f15400c.a(this.f15400c);
            aVar.f15399b.a(this.f15399b);
            aVar.f15402e.a(this.f15402e);
            aVar.f15398a = this.f15398a;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private static SparseIntArray f15404k0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15437d;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f15440e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f15442f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f15444g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15431a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15433b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15439e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15441f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f15443g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f15445h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f15447i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15449j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f15451k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f15452l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f15453m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f15454n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f15455o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f15456p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f15457q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f15458r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f15459s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f15460t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f15461u = 0.5f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f15462v = 0.5f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f15463w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f15464x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f15465y = 0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f15466z = 0.0f;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f15405A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f15406B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f15407C = -1;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f15408D = -1;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f15409E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f15410F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f15411G = -1;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f15412H = -1;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f15413I = -1;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f15414J = -1;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f15415K = -1;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f15416L = -1;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f15417M = -1;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f15418N = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f15419O = -1;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f15420P = -1.0f;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public float f15421Q = -1.0f;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f15422R = 0;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f15423S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f15424T = 0;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f15425U = 0;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public int f15426V = -1;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public int f15427W = -1;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f15428X = -1;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f15429Y = -1;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public float f15430Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f15432a0 = 1.0f;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f15434b0 = -1;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f15436c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f15438d0 = -1;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f15446h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f15448i0 = false;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f15450j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f15404k0 = sparseIntArray;
            sparseIntArray.append(k.f15701d4, 24);
            f15404k0.append(k.f15708e4, 25);
            f15404k0.append(k.f15722g4, 28);
            f15404k0.append(k.f15729h4, 29);
            f15404k0.append(k.f15764m4, 35);
            f15404k0.append(k.f15757l4, 34);
            f15404k0.append(k.f15607O3, 4);
            f15404k0.append(k.f15601N3, 3);
            f15404k0.append(k.f15589L3, 1);
            f15404k0.append(k.f15799r4, 6);
            f15404k0.append(k.f15806s4, 7);
            f15404k0.append(k.f15649V3, 17);
            f15404k0.append(k.f15655W3, 18);
            f15404k0.append(k.f15661X3, 19);
            f15404k0.append(k.f15833w3, 26);
            f15404k0.append(k.f15736i4, 31);
            f15404k0.append(k.f15743j4, 32);
            f15404k0.append(k.f15643U3, 10);
            f15404k0.append(k.f15637T3, 9);
            f15404k0.append(k.f15827v4, 13);
            f15404k0.append(k.f15848y4, 16);
            f15404k0.append(k.f15834w4, 14);
            f15404k0.append(k.f15813t4, 11);
            f15404k0.append(k.f15841x4, 15);
            f15404k0.append(k.f15820u4, 12);
            f15404k0.append(k.f15785p4, 38);
            f15404k0.append(k.f15687b4, 37);
            f15404k0.append(k.f15680a4, 39);
            f15404k0.append(k.f15778o4, 40);
            f15404k0.append(k.f15673Z3, 20);
            f15404k0.append(k.f15771n4, 36);
            f15404k0.append(k.f15631S3, 5);
            f15404k0.append(k.f15694c4, 76);
            f15404k0.append(k.f15750k4, 76);
            f15404k0.append(k.f15715f4, 76);
            f15404k0.append(k.f15595M3, 76);
            f15404k0.append(k.f15583K3, 76);
            f15404k0.append(k.f15854z3, 23);
            f15404k0.append(k.f15522B3, 27);
            f15404k0.append(k.f15536D3, 30);
            f15404k0.append(k.f15543E3, 8);
            f15404k0.append(k.f15515A3, 33);
            f15404k0.append(k.f15529C3, 2);
            f15404k0.append(k.f15840x3, 22);
            f15404k0.append(k.f15847y3, 21);
            f15404k0.append(k.f15613P3, 61);
            f15404k0.append(k.f15625R3, 62);
            f15404k0.append(k.f15619Q3, 63);
            f15404k0.append(k.f15792q4, 69);
            f15404k0.append(k.f15667Y3, 70);
            f15404k0.append(k.f15571I3, 71);
            f15404k0.append(k.f15557G3, 72);
            f15404k0.append(k.f15564H3, 73);
            f15404k0.append(k.f15577J3, 74);
            f15404k0.append(k.f15550F3, 75);
        }

        public void a(b bVar) {
            this.f15431a = bVar.f15431a;
            this.f15435c = bVar.f15435c;
            this.f15433b = bVar.f15433b;
            this.f15437d = bVar.f15437d;
            this.f15439e = bVar.f15439e;
            this.f15441f = bVar.f15441f;
            this.f15443g = bVar.f15443g;
            this.f15445h = bVar.f15445h;
            this.f15447i = bVar.f15447i;
            this.f15449j = bVar.f15449j;
            this.f15451k = bVar.f15451k;
            this.f15452l = bVar.f15452l;
            this.f15453m = bVar.f15453m;
            this.f15454n = bVar.f15454n;
            this.f15455o = bVar.f15455o;
            this.f15456p = bVar.f15456p;
            this.f15457q = bVar.f15457q;
            this.f15458r = bVar.f15458r;
            this.f15459s = bVar.f15459s;
            this.f15460t = bVar.f15460t;
            this.f15461u = bVar.f15461u;
            this.f15462v = bVar.f15462v;
            this.f15463w = bVar.f15463w;
            this.f15464x = bVar.f15464x;
            this.f15465y = bVar.f15465y;
            this.f15466z = bVar.f15466z;
            this.f15405A = bVar.f15405A;
            this.f15406B = bVar.f15406B;
            this.f15407C = bVar.f15407C;
            this.f15408D = bVar.f15408D;
            this.f15409E = bVar.f15409E;
            this.f15410F = bVar.f15410F;
            this.f15411G = bVar.f15411G;
            this.f15412H = bVar.f15412H;
            this.f15413I = bVar.f15413I;
            this.f15414J = bVar.f15414J;
            this.f15415K = bVar.f15415K;
            this.f15416L = bVar.f15416L;
            this.f15417M = bVar.f15417M;
            this.f15418N = bVar.f15418N;
            this.f15419O = bVar.f15419O;
            this.f15420P = bVar.f15420P;
            this.f15421Q = bVar.f15421Q;
            this.f15422R = bVar.f15422R;
            this.f15423S = bVar.f15423S;
            this.f15424T = bVar.f15424T;
            this.f15425U = bVar.f15425U;
            this.f15426V = bVar.f15426V;
            this.f15427W = bVar.f15427W;
            this.f15428X = bVar.f15428X;
            this.f15429Y = bVar.f15429Y;
            this.f15430Z = bVar.f15430Z;
            this.f15432a0 = bVar.f15432a0;
            this.f15434b0 = bVar.f15434b0;
            this.f15436c0 = bVar.f15436c0;
            this.f15438d0 = bVar.f15438d0;
            this.f15444g0 = bVar.f15444g0;
            int[] iArr = bVar.f15440e0;
            if (iArr != null) {
                this.f15440e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f15440e0 = null;
            }
            this.f15442f0 = bVar.f15442f0;
            this.f15446h0 = bVar.f15446h0;
            this.f15448i0 = bVar.f15448i0;
            this.f15450j0 = bVar.f15450j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15826v3);
            this.f15433b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f15404k0.get(index);
                if (i11 == 80) {
                    this.f15446h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f15446h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f15456p = e.n(typedArrayObtainStyledAttributes, index, this.f15456p);
                            break;
                        case 2:
                            this.f15411G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15411G);
                            break;
                        case 3:
                            this.f15455o = e.n(typedArrayObtainStyledAttributes, index, this.f15455o);
                            break;
                        case 4:
                            this.f15454n = e.n(typedArrayObtainStyledAttributes, index, this.f15454n);
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            this.f15463w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            this.f15405A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15405A);
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            this.f15406B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15406B);
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            this.f15412H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15412H);
                            break;
                        case 9:
                            this.f15460t = e.n(typedArrayObtainStyledAttributes, index, this.f15460t);
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            this.f15459s = e.n(typedArrayObtainStyledAttributes, index, this.f15459s);
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            this.f15417M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15417M);
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                            this.f15418N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15418N);
                            break;
                        case 13:
                            this.f15414J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15414J);
                            break;
                        case 14:
                            this.f15416L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15416L);
                            break;
                        case 15:
                            this.f15419O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15419O);
                            break;
                        case 16:
                            this.f15415K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15415K);
                            break;
                        case 17:
                            this.f15439e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15439e);
                            break;
                        case 18:
                            this.f15441f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15441f);
                            break;
                        case 19:
                            this.f15443g = typedArrayObtainStyledAttributes.getFloat(index, this.f15443g);
                            break;
                        case 20:
                            this.f15461u = typedArrayObtainStyledAttributes.getFloat(index, this.f15461u);
                            break;
                        case 21:
                            this.f15437d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f15437d);
                            break;
                        case 22:
                            this.f15435c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f15435c);
                            break;
                        case 23:
                            this.f15408D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15408D);
                            break;
                        case 24:
                            this.f15445h = e.n(typedArrayObtainStyledAttributes, index, this.f15445h);
                            break;
                        case 25:
                            this.f15447i = e.n(typedArrayObtainStyledAttributes, index, this.f15447i);
                            break;
                        case 26:
                            this.f15407C = typedArrayObtainStyledAttributes.getInt(index, this.f15407C);
                            break;
                        case 27:
                            this.f15409E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15409E);
                            break;
                        case 28:
                            this.f15449j = e.n(typedArrayObtainStyledAttributes, index, this.f15449j);
                            break;
                        case 29:
                            this.f15451k = e.n(typedArrayObtainStyledAttributes, index, this.f15451k);
                            break;
                        case 30:
                            this.f15413I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15413I);
                            break;
                        case 31:
                            this.f15457q = e.n(typedArrayObtainStyledAttributes, index, this.f15457q);
                            break;
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                            this.f15458r = e.n(typedArrayObtainStyledAttributes, index, this.f15458r);
                            break;
                        case 33:
                            this.f15410F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15410F);
                            break;
                        case 34:
                            this.f15453m = e.n(typedArrayObtainStyledAttributes, index, this.f15453m);
                            break;
                        case 35:
                            this.f15452l = e.n(typedArrayObtainStyledAttributes, index, this.f15452l);
                            break;
                        case SessionFilenameInfo.uuidLength /* 36 */:
                            this.f15462v = typedArrayObtainStyledAttributes.getFloat(index, this.f15462v);
                            break;
                        case 37:
                            this.f15421Q = typedArrayObtainStyledAttributes.getFloat(index, this.f15421Q);
                            break;
                        case 38:
                            this.f15420P = typedArrayObtainStyledAttributes.getFloat(index, this.f15420P);
                            break;
                        case 39:
                            this.f15422R = typedArrayObtainStyledAttributes.getInt(index, this.f15422R);
                            break;
                        case 40:
                            this.f15423S = typedArrayObtainStyledAttributes.getInt(index, this.f15423S);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.f15424T = typedArrayObtainStyledAttributes.getInt(index, this.f15424T);
                                    break;
                                case 55:
                                    this.f15425U = typedArrayObtainStyledAttributes.getInt(index, this.f15425U);
                                    break;
                                case 56:
                                    this.f15426V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15426V);
                                    break;
                                case 57:
                                    this.f15427W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15427W);
                                    break;
                                case 58:
                                    this.f15428X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15428X);
                                    break;
                                case 59:
                                    this.f15429Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15429Y);
                                    break;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.f15464x = e.n(typedArrayObtainStyledAttributes, index, this.f15464x);
                                            break;
                                        case 62:
                                            this.f15465y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15465y);
                                            break;
                                        case 63:
                                            this.f15466z = typedArrayObtainStyledAttributes.getFloat(index, this.f15466z);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.f15430Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f15432a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f15434b0 = typedArrayObtainStyledAttributes.getInt(index, this.f15434b0);
                                                    break;
                                                case 73:
                                                    this.f15436c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15436c0);
                                                    break;
                                                case 74:
                                                    this.f15442f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f15450j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f15450j0);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f15404k0.get(index));
                                                    break;
                                                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                                                    this.f15444g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f15404k0.get(index));
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f15448i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f15448i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static SparseIntArray f15467h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15468a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15469b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f15470c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15471d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15472e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f15473f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f15474g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f15467h = sparseIntArray;
            sparseIntArray.append(k.f15578J4, 1);
            f15467h.append(k.f15590L4, 2);
            f15467h.append(k.f15596M4, 3);
            f15467h.append(k.f15572I4, 4);
            f15467h.append(k.f15565H4, 5);
            f15467h.append(k.f15584K4, 6);
        }

        public void a(c cVar) {
            this.f15468a = cVar.f15468a;
            this.f15469b = cVar.f15469b;
            this.f15470c = cVar.f15470c;
            this.f15471d = cVar.f15471d;
            this.f15472e = cVar.f15472e;
            this.f15474g = cVar.f15474g;
            this.f15473f = cVar.f15473f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15558G4);
            this.f15468a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f15467h.get(index)) {
                    case 1:
                        this.f15474g = typedArrayObtainStyledAttributes.getFloat(index, this.f15474g);
                        break;
                    case 2:
                        this.f15471d = typedArrayObtainStyledAttributes.getInt(index, this.f15471d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f15470c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f15470c = p175l0.a.f38678c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f15472e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        this.f15469b = e.n(typedArrayObtainStyledAttributes, index, this.f15469b);
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        this.f15473f = typedArrayObtainStyledAttributes.getFloat(index, this.f15473f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15475a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15476b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15477c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f15478d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f15479e = Float.NaN;

        public void a(d dVar) {
            this.f15475a = dVar.f15475a;
            this.f15476b = dVar.f15476b;
            this.f15478d = dVar.f15478d;
            this.f15479e = dVar.f15479e;
            this.f15477c = dVar.f15477c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15650V4);
            this.f15475a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15662X4) {
                    this.f15478d = typedArrayObtainStyledAttributes.getFloat(index, this.f15478d);
                } else if (index == k.f15656W4) {
                    this.f15476b = typedArrayObtainStyledAttributes.getInt(index, this.f15476b);
                    this.f15476b = e.f15393d[this.f15476b];
                } else if (index == k.f15674Z4) {
                    this.f15477c = typedArrayObtainStyledAttributes.getInt(index, this.f15477c);
                } else if (index == k.f15668Y4) {
                    this.f15479e = typedArrayObtainStyledAttributes.getFloat(index, this.f15479e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0196e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static SparseIntArray f15480n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15481a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f15482b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f15483c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f15484d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f15485e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f15486f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f15487g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f15488h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f15489i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f15490j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f15491k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f15492l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f15493m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f15480n = sparseIntArray;
            sparseIntArray.append(k.f15814t5, 1);
            f15480n.append(k.f15821u5, 2);
            f15480n.append(k.f15828v5, 3);
            f15480n.append(k.f15800r5, 4);
            f15480n.append(k.f15807s5, 5);
            f15480n.append(k.f15772n5, 6);
            f15480n.append(k.f15779o5, 7);
            f15480n.append(k.f15786p5, 8);
            f15480n.append(k.f15793q5, 9);
            f15480n.append(k.f15835w5, 10);
            f15480n.append(k.f15842x5, 11);
        }

        public void a(C0196e c0196e) {
            this.f15481a = c0196e.f15481a;
            this.f15482b = c0196e.f15482b;
            this.f15483c = c0196e.f15483c;
            this.f15484d = c0196e.f15484d;
            this.f15485e = c0196e.f15485e;
            this.f15486f = c0196e.f15486f;
            this.f15487g = c0196e.f15487g;
            this.f15488h = c0196e.f15488h;
            this.f15489i = c0196e.f15489i;
            this.f15490j = c0196e.f15490j;
            this.f15491k = c0196e.f15491k;
            this.f15492l = c0196e.f15492l;
            this.f15493m = c0196e.f15493m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15765m5);
            this.f15481a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f15480n.get(index)) {
                    case 1:
                        this.f15482b = typedArrayObtainStyledAttributes.getFloat(index, this.f15482b);
                        break;
                    case 2:
                        this.f15483c = typedArrayObtainStyledAttributes.getFloat(index, this.f15483c);
                        break;
                    case 3:
                        this.f15484d = typedArrayObtainStyledAttributes.getFloat(index, this.f15484d);
                        break;
                    case 4:
                        this.f15485e = typedArrayObtainStyledAttributes.getFloat(index, this.f15485e);
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        this.f15486f = typedArrayObtainStyledAttributes.getFloat(index, this.f15486f);
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        this.f15487g = typedArrayObtainStyledAttributes.getDimension(index, this.f15487g);
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        this.f15488h = typedArrayObtainStyledAttributes.getDimension(index, this.f15488h);
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        this.f15489i = typedArrayObtainStyledAttributes.getDimension(index, this.f15489i);
                        break;
                    case 9:
                        this.f15490j = typedArrayObtainStyledAttributes.getDimension(index, this.f15490j);
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        this.f15491k = typedArrayObtainStyledAttributes.getDimension(index, this.f15491k);
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                        this.f15492l = true;
                        this.f15493m = typedArrayObtainStyledAttributes.getDimension(index, this.f15493m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f15394e = sparseIntArray;
        sparseIntArray.append(k.f15816u0, 25);
        f15394e.append(k.f15823v0, 26);
        f15394e.append(k.f15837x0, 29);
        f15394e.append(k.f15844y0, 30);
        f15394e.append(k.f15540E0, 36);
        f15394e.append(k.f15533D0, 35);
        f15394e.append(k.f15690c0, 4);
        f15394e.append(k.f15683b0, 3);
        f15394e.append(k.f15669Z, 1);
        f15394e.append(k.f15592M0, 6);
        f15394e.append(k.f15598N0, 7);
        f15394e.append(k.f15739j0, 17);
        f15394e.append(k.f15746k0, 18);
        f15394e.append(k.f15753l0, 19);
        f15394e.append(k.f15801s, 27);
        f15394e.append(k.f15851z0, 32);
        f15394e.append(k.f15512A0, 33);
        f15394e.append(k.f15732i0, 10);
        f15394e.append(k.f15725h0, 9);
        f15394e.append(k.f15616Q0, 13);
        f15394e.append(k.f15634T0, 16);
        f15394e.append(k.f15622R0, 14);
        f15394e.append(k.f15604O0, 11);
        f15394e.append(k.f15628S0, 15);
        f15394e.append(k.f15610P0, 12);
        f15394e.append(k.f15561H0, 40);
        f15394e.append(k.f15802s0, 39);
        f15394e.append(k.f15795r0, 41);
        f15394e.append(k.f15554G0, 42);
        f15394e.append(k.f15788q0, 20);
        f15394e.append(k.f15547F0, 37);
        f15394e.append(k.f15718g0, 5);
        f15394e.append(k.f15809t0, 82);
        f15394e.append(k.f15526C0, 82);
        f15394e.append(k.f15830w0, 82);
        f15394e.append(k.f15676a0, 82);
        f15394e.append(k.f15663Y, 82);
        f15394e.append(k.f15836x, 24);
        f15394e.append(k.f15850z, 28);
        f15394e.append(k.f15585L, 31);
        f15394e.append(k.f15591M, 8);
        f15394e.append(k.f15843y, 34);
        f15394e.append(k.f15511A, 2);
        f15394e.append(k.f15822v, 23);
        f15394e.append(k.f15829w, 21);
        f15394e.append(k.f15815u, 22);
        f15394e.append(k.f15518B, 43);
        f15394e.append(k.f15603O, 44);
        f15394e.append(k.f15573J, 45);
        f15394e.append(k.f15579K, 46);
        f15394e.append(k.f15567I, 60);
        f15394e.append(k.f15553G, 47);
        f15394e.append(k.f15560H, 48);
        f15394e.append(k.f15525C, 49);
        f15394e.append(k.f15532D, 50);
        f15394e.append(k.f15539E, 51);
        f15394e.append(k.f15546F, 52);
        f15394e.append(k.f15597N, 53);
        f15394e.append(k.f15568I0, 54);
        f15394e.append(k.f15760m0, 55);
        f15394e.append(k.f15574J0, 56);
        f15394e.append(k.f15767n0, 57);
        f15394e.append(k.f15580K0, 58);
        f15394e.append(k.f15774o0, 59);
        f15394e.append(k.f15697d0, 61);
        f15394e.append(k.f15711f0, 62);
        f15394e.append(k.f15704e0, 63);
        f15394e.append(k.f15609P, 64);
        f15394e.append(k.f15658X0, 65);
        f15394e.append(k.f15645V, 66);
        f15394e.append(k.f15664Y0, 67);
        f15394e.append(k.f15646V0, 79);
        f15394e.append(k.f15808t, 38);
        f15394e.append(k.f15640U0, 68);
        f15394e.append(k.f15586L0, 69);
        f15394e.append(k.f15781p0, 70);
        f15394e.append(k.f15633T, 71);
        f15394e.append(k.f15621R, 72);
        f15394e.append(k.f15627S, 73);
        f15394e.append(k.f15639U, 74);
        f15394e.append(k.f15615Q, 75);
        f15394e.append(k.f15652W0, 76);
        f15394e.append(k.f15519B0, 77);
        f15394e.append(k.f15670Z0, 78);
        f15394e.append(k.f15657X, 80);
        f15394e.append(k.f15651W, 81);
    }

    private int[] i(View view, String str) {
        int iIntValue;
        Object objF;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = j.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objF = ((ConstraintLayout) view.getParent()).f(0, strTrim)) != null && (objF instanceof Integer)) {
                iIntValue = ((Integer) objF).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private a j(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15794r);
        o(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a k(int i10) {
        if (!this.f15397c.containsKey(Integer.valueOf(i10))) {
            this.f15397c.put(Integer.valueOf(i10), new a());
        }
        return this.f15397c.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    private void o(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != k.f15808t && k.f15585L != index && k.f15591M != index) {
                aVar.f15400c.f15468a = true;
                aVar.f15401d.f15433b = true;
                aVar.f15399b.f15475a = true;
                aVar.f15402e.f15481a = true;
            }
            switch (f15394e.get(index)) {
                case 1:
                    b bVar = aVar.f15401d;
                    bVar.f15456p = n(typedArray, index, bVar.f15456p);
                    break;
                case 2:
                    b bVar2 = aVar.f15401d;
                    bVar2.f15411G = typedArray.getDimensionPixelSize(index, bVar2.f15411G);
                    break;
                case 3:
                    b bVar3 = aVar.f15401d;
                    bVar3.f15455o = n(typedArray, index, bVar3.f15455o);
                    break;
                case 4:
                    b bVar4 = aVar.f15401d;
                    bVar4.f15454n = n(typedArray, index, bVar4.f15454n);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    aVar.f15401d.f15463w = typedArray.getString(index);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    b bVar5 = aVar.f15401d;
                    bVar5.f15405A = typedArray.getDimensionPixelOffset(index, bVar5.f15405A);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    b bVar6 = aVar.f15401d;
                    bVar6.f15406B = typedArray.getDimensionPixelOffset(index, bVar6.f15406B);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    b bVar7 = aVar.f15401d;
                    bVar7.f15412H = typedArray.getDimensionPixelSize(index, bVar7.f15412H);
                    break;
                case 9:
                    b bVar8 = aVar.f15401d;
                    bVar8.f15460t = n(typedArray, index, bVar8.f15460t);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    b bVar9 = aVar.f15401d;
                    bVar9.f15459s = n(typedArray, index, bVar9.f15459s);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    b bVar10 = aVar.f15401d;
                    bVar10.f15417M = typedArray.getDimensionPixelSize(index, bVar10.f15417M);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    b bVar11 = aVar.f15401d;
                    bVar11.f15418N = typedArray.getDimensionPixelSize(index, bVar11.f15418N);
                    break;
                case 13:
                    b bVar12 = aVar.f15401d;
                    bVar12.f15414J = typedArray.getDimensionPixelSize(index, bVar12.f15414J);
                    break;
                case 14:
                    b bVar13 = aVar.f15401d;
                    bVar13.f15416L = typedArray.getDimensionPixelSize(index, bVar13.f15416L);
                    break;
                case 15:
                    b bVar14 = aVar.f15401d;
                    bVar14.f15419O = typedArray.getDimensionPixelSize(index, bVar14.f15419O);
                    break;
                case 16:
                    b bVar15 = aVar.f15401d;
                    bVar15.f15415K = typedArray.getDimensionPixelSize(index, bVar15.f15415K);
                    break;
                case 17:
                    b bVar16 = aVar.f15401d;
                    bVar16.f15439e = typedArray.getDimensionPixelOffset(index, bVar16.f15439e);
                    break;
                case 18:
                    b bVar17 = aVar.f15401d;
                    bVar17.f15441f = typedArray.getDimensionPixelOffset(index, bVar17.f15441f);
                    break;
                case 19:
                    b bVar18 = aVar.f15401d;
                    bVar18.f15443g = typedArray.getFloat(index, bVar18.f15443g);
                    break;
                case 20:
                    b bVar19 = aVar.f15401d;
                    bVar19.f15461u = typedArray.getFloat(index, bVar19.f15461u);
                    break;
                case 21:
                    b bVar20 = aVar.f15401d;
                    bVar20.f15437d = typedArray.getLayoutDimension(index, bVar20.f15437d);
                    break;
                case 22:
                    d dVar = aVar.f15399b;
                    dVar.f15476b = typedArray.getInt(index, dVar.f15476b);
                    d dVar2 = aVar.f15399b;
                    dVar2.f15476b = f15393d[dVar2.f15476b];
                    break;
                case 23:
                    b bVar21 = aVar.f15401d;
                    bVar21.f15435c = typedArray.getLayoutDimension(index, bVar21.f15435c);
                    break;
                case 24:
                    b bVar22 = aVar.f15401d;
                    bVar22.f15408D = typedArray.getDimensionPixelSize(index, bVar22.f15408D);
                    break;
                case 25:
                    b bVar23 = aVar.f15401d;
                    bVar23.f15445h = n(typedArray, index, bVar23.f15445h);
                    break;
                case 26:
                    b bVar24 = aVar.f15401d;
                    bVar24.f15447i = n(typedArray, index, bVar24.f15447i);
                    break;
                case 27:
                    b bVar25 = aVar.f15401d;
                    bVar25.f15407C = typedArray.getInt(index, bVar25.f15407C);
                    break;
                case 28:
                    b bVar26 = aVar.f15401d;
                    bVar26.f15409E = typedArray.getDimensionPixelSize(index, bVar26.f15409E);
                    break;
                case 29:
                    b bVar27 = aVar.f15401d;
                    bVar27.f15449j = n(typedArray, index, bVar27.f15449j);
                    break;
                case 30:
                    b bVar28 = aVar.f15401d;
                    bVar28.f15451k = n(typedArray, index, bVar28.f15451k);
                    break;
                case 31:
                    b bVar29 = aVar.f15401d;
                    bVar29.f15413I = typedArray.getDimensionPixelSize(index, bVar29.f15413I);
                    break;
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                    b bVar30 = aVar.f15401d;
                    bVar30.f15457q = n(typedArray, index, bVar30.f15457q);
                    break;
                case 33:
                    b bVar31 = aVar.f15401d;
                    bVar31.f15458r = n(typedArray, index, bVar31.f15458r);
                    break;
                case 34:
                    b bVar32 = aVar.f15401d;
                    bVar32.f15410F = typedArray.getDimensionPixelSize(index, bVar32.f15410F);
                    break;
                case 35:
                    b bVar33 = aVar.f15401d;
                    bVar33.f15453m = n(typedArray, index, bVar33.f15453m);
                    break;
                case SessionFilenameInfo.uuidLength /* 36 */:
                    b bVar34 = aVar.f15401d;
                    bVar34.f15452l = n(typedArray, index, bVar34.f15452l);
                    break;
                case 37:
                    b bVar35 = aVar.f15401d;
                    bVar35.f15462v = typedArray.getFloat(index, bVar35.f15462v);
                    break;
                case 38:
                    aVar.f15398a = typedArray.getResourceId(index, aVar.f15398a);
                    break;
                case 39:
                    b bVar36 = aVar.f15401d;
                    bVar36.f15421Q = typedArray.getFloat(index, bVar36.f15421Q);
                    break;
                case 40:
                    b bVar37 = aVar.f15401d;
                    bVar37.f15420P = typedArray.getFloat(index, bVar37.f15420P);
                    break;
                case 41:
                    b bVar38 = aVar.f15401d;
                    bVar38.f15422R = typedArray.getInt(index, bVar38.f15422R);
                    break;
                case 42:
                    b bVar39 = aVar.f15401d;
                    bVar39.f15423S = typedArray.getInt(index, bVar39.f15423S);
                    break;
                case 43:
                    d dVar3 = aVar.f15399b;
                    dVar3.f15478d = typedArray.getFloat(index, dVar3.f15478d);
                    break;
                case 44:
                    C0196e c0196e = aVar.f15402e;
                    c0196e.f15492l = true;
                    c0196e.f15493m = typedArray.getDimension(index, c0196e.f15493m);
                    break;
                case 45:
                    C0196e c0196e2 = aVar.f15402e;
                    c0196e2.f15483c = typedArray.getFloat(index, c0196e2.f15483c);
                    break;
                case 46:
                    C0196e c0196e3 = aVar.f15402e;
                    c0196e3.f15484d = typedArray.getFloat(index, c0196e3.f15484d);
                    break;
                case 47:
                    C0196e c0196e4 = aVar.f15402e;
                    c0196e4.f15485e = typedArray.getFloat(index, c0196e4.f15485e);
                    break;
                case 48:
                    C0196e c0196e5 = aVar.f15402e;
                    c0196e5.f15486f = typedArray.getFloat(index, c0196e5.f15486f);
                    break;
                case 49:
                    C0196e c0196e6 = aVar.f15402e;
                    c0196e6.f15487g = typedArray.getDimension(index, c0196e6.f15487g);
                    break;
                case 50:
                    C0196e c0196e7 = aVar.f15402e;
                    c0196e7.f15488h = typedArray.getDimension(index, c0196e7.f15488h);
                    break;
                case 51:
                    C0196e c0196e8 = aVar.f15402e;
                    c0196e8.f15489i = typedArray.getDimension(index, c0196e8.f15489i);
                    break;
                case 52:
                    C0196e c0196e9 = aVar.f15402e;
                    c0196e9.f15490j = typedArray.getDimension(index, c0196e9.f15490j);
                    break;
                case 53:
                    C0196e c0196e10 = aVar.f15402e;
                    c0196e10.f15491k = typedArray.getDimension(index, c0196e10.f15491k);
                    break;
                case 54:
                    b bVar40 = aVar.f15401d;
                    bVar40.f15424T = typedArray.getInt(index, bVar40.f15424T);
                    break;
                case 55:
                    b bVar41 = aVar.f15401d;
                    bVar41.f15425U = typedArray.getInt(index, bVar41.f15425U);
                    break;
                case 56:
                    b bVar42 = aVar.f15401d;
                    bVar42.f15426V = typedArray.getDimensionPixelSize(index, bVar42.f15426V);
                    break;
                case 57:
                    b bVar43 = aVar.f15401d;
                    bVar43.f15427W = typedArray.getDimensionPixelSize(index, bVar43.f15427W);
                    break;
                case 58:
                    b bVar44 = aVar.f15401d;
                    bVar44.f15428X = typedArray.getDimensionPixelSize(index, bVar44.f15428X);
                    break;
                case 59:
                    b bVar45 = aVar.f15401d;
                    bVar45.f15429Y = typedArray.getDimensionPixelSize(index, bVar45.f15429Y);
                    break;
                case 60:
                    C0196e c0196e11 = aVar.f15402e;
                    c0196e11.f15482b = typedArray.getFloat(index, c0196e11.f15482b);
                    break;
                case 61:
                    b bVar46 = aVar.f15401d;
                    bVar46.f15464x = n(typedArray, index, bVar46.f15464x);
                    break;
                case 62:
                    b bVar47 = aVar.f15401d;
                    bVar47.f15465y = typedArray.getDimensionPixelSize(index, bVar47.f15465y);
                    break;
                case 63:
                    b bVar48 = aVar.f15401d;
                    bVar48.f15466z = typedArray.getFloat(index, bVar48.f15466z);
                    break;
                case 64:
                    c cVar = aVar.f15400c;
                    cVar.f15469b = n(typedArray, index, cVar.f15469b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f15400c.f15470c = typedArray.getString(index);
                    } else {
                        aVar.f15400c.f15470c = p175l0.a.f38678c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f15400c.f15472e = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f15400c;
                    cVar2.f15474g = typedArray.getFloat(index, cVar2.f15474g);
                    break;
                case 68:
                    d dVar4 = aVar.f15399b;
                    dVar4.f15479e = typedArray.getFloat(index, dVar4.f15479e);
                    break;
                case 69:
                    aVar.f15401d.f15430Z = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f15401d.f15432a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f15401d;
                    bVar49.f15434b0 = typedArray.getInt(index, bVar49.f15434b0);
                    break;
                case 73:
                    b bVar50 = aVar.f15401d;
                    bVar50.f15436c0 = typedArray.getDimensionPixelSize(index, bVar50.f15436c0);
                    break;
                case 74:
                    aVar.f15401d.f15442f0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f15401d;
                    bVar51.f15450j0 = typedArray.getBoolean(index, bVar51.f15450j0);
                    break;
                case 76:
                    c cVar3 = aVar.f15400c;
                    cVar3.f15471d = typedArray.getInt(index, cVar3.f15471d);
                    break;
                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                    aVar.f15401d.f15444g0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f15399b;
                    dVar5.f15477c = typedArray.getInt(index, dVar5.f15477c);
                    break;
                case 79:
                    c cVar4 = aVar.f15400c;
                    cVar4.f15473f = typedArray.getFloat(index, cVar4.f15473f);
                    break;
                case 80:
                    b bVar52 = aVar.f15401d;
                    bVar52.f15446h0 = typedArray.getBoolean(index, bVar52.f15446h0);
                    break;
                case 81:
                    b bVar53 = aVar.f15401d;
                    bVar53.f15448i0 = typedArray.getBoolean(index, bVar53.f15448i0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f15394e.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f15394e.get(index));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f15397c.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f15397c.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + p190m0.a.a(childAt));
            } else {
                if (this.f15396b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (this.f15397c.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = this.f15397c.get(Integer.valueOf(id2));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f15401d.f15438d0 = 1;
                        }
                        int i11 = aVar.f15401d.f15438d0;
                        if (i11 != -1 && i11 == 1) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id2);
                            aVar2.setType(aVar.f15401d.f15434b0);
                            aVar2.setMargin(aVar.f15401d.f15436c0);
                            aVar2.setAllowsGoneWidget(aVar.f15401d.f15450j0);
                            b bVar = aVar.f15401d;
                            int[] iArr = bVar.f15440e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f15442f0;
                                if (str != null) {
                                    bVar.f15440e0 = i(aVar2, str);
                                    aVar2.setReferencedIds(aVar.f15401d.f15440e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.d(bVar2);
                        if (z10) {
                            androidx.constraintlayout.widget.b.c(childAt, aVar.f15403f);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f15399b;
                        if (dVar.f15477c == 0) {
                            childAt.setVisibility(dVar.f15476b);
                        }
                        childAt.setAlpha(aVar.f15399b.f15478d);
                        childAt.setRotation(aVar.f15402e.f15482b);
                        childAt.setRotationX(aVar.f15402e.f15483c);
                        childAt.setRotationY(aVar.f15402e.f15484d);
                        childAt.setScaleX(aVar.f15402e.f15485e);
                        childAt.setScaleY(aVar.f15402e.f15486f);
                        if (!Float.isNaN(aVar.f15402e.f15487g)) {
                            childAt.setPivotX(aVar.f15402e.f15487g);
                        }
                        if (!Float.isNaN(aVar.f15402e.f15488h)) {
                            childAt.setPivotY(aVar.f15402e.f15488h);
                        }
                        childAt.setTranslationX(aVar.f15402e.f15489i);
                        childAt.setTranslationY(aVar.f15402e.f15490j);
                        childAt.setTranslationZ(aVar.f15402e.f15491k);
                        C0196e c0196e = aVar.f15402e;
                        if (c0196e.f15492l) {
                            childAt.setElevation(c0196e.f15493m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar3 = this.f15397c.get(num);
            int i12 = aVar3.f15401d.f15438d0;
            if (i12 != -1 && i12 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                b bVar3 = aVar3.f15401d;
                int[] iArr2 = bVar3.f15440e0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f15442f0;
                    if (str2 != null) {
                        bVar3.f15440e0 = i(aVar4, str2);
                        aVar4.setReferencedIds(aVar3.f15401d.f15440e0);
                    }
                }
                aVar4.setType(aVar3.f15401d.f15434b0);
                aVar4.setMargin(aVar3.f15401d.f15436c0);
                ConstraintLayout.b bVarD = constraintLayout.generateDefaultLayoutParams();
                aVar4.m();
                aVar3.d(bVarD);
                constraintLayout.addView(aVar4, bVarD);
            }
            if (aVar3.f15401d.f15431a) {
                View hVar = new h(constraintLayout.getContext());
                hVar.setId(num.intValue());
                ConstraintLayout.b bVarD2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.d(bVarD2);
                constraintLayout.addView(hVar, bVarD2);
            }
        }
    }

    public void e(Context context, int i10) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f15397c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f15396b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f15397c.containsKey(Integer.valueOf(id2))) {
                this.f15397c.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f15397c.get(Integer.valueOf(id2));
            aVar.f15403f = androidx.constraintlayout.widget.b.a(this.f15395a, childAt);
            aVar.f(id2, bVar);
            aVar.f15399b.f15476b = childAt.getVisibility();
            aVar.f15399b.f15478d = childAt.getAlpha();
            aVar.f15402e.f15482b = childAt.getRotation();
            aVar.f15402e.f15483c = childAt.getRotationX();
            aVar.f15402e.f15484d = childAt.getRotationY();
            aVar.f15402e.f15485e = childAt.getScaleX();
            aVar.f15402e.f15486f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                C0196e c0196e = aVar.f15402e;
                c0196e.f15487g = pivotX;
                c0196e.f15488h = pivotY;
            }
            aVar.f15402e.f15489i = childAt.getTranslationX();
            aVar.f15402e.f15490j = childAt.getTranslationY();
            aVar.f15402e.f15491k = childAt.getTranslationZ();
            C0196e c0196e2 = aVar.f15402e;
            if (c0196e2.f15492l) {
                c0196e2.f15493m = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                aVar.f15401d.f15450j0 = aVar2.n();
                aVar.f15401d.f15440e0 = aVar2.getReferencedIds();
                aVar.f15401d.f15434b0 = aVar2.getType();
                aVar.f15401d.f15436c0 = aVar2.getMargin();
            }
        }
    }

    public void g(f fVar) {
        int childCount = fVar.getChildCount();
        this.f15397c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = fVar.getChildAt(i10);
            f.a aVar = (f.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f15396b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f15397c.containsKey(Integer.valueOf(id2))) {
                this.f15397c.put(Integer.valueOf(id2), new a());
            }
            a aVar2 = this.f15397c.get(Integer.valueOf(id2));
            if (childAt instanceof androidx.constraintlayout.widget.c) {
                aVar2.h((androidx.constraintlayout.widget.c) childAt, id2, aVar);
            }
            aVar2.g(id2, aVar);
        }
    }

    public void h(int i10, int i11, int i12, float f10) {
        b bVar = k(i10).f15401d;
        bVar.f15464x = i11;
        bVar.f15465y = i12;
        bVar.f15466z = f10;
    }

    public void l(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarJ = j(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarJ.f15401d.f15431a = true;
                    }
                    this.f15397c.put(Integer.valueOf(aVarJ.f15398a), aVarJ);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    public void m(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarJ = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlPullParser.getName()) {
                            case "Constraint":
                                aVarJ = j(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case "Guideline":
                                aVarJ = j(context, Xml.asAttributeSet(xmlPullParser));
                                b bVar = aVarJ.f15401d;
                                bVar.f15431a = true;
                                bVar.f15433b = true;
                                break;
                            case "Barrier":
                                aVarJ = j(context, Xml.asAttributeSet(xmlPullParser));
                                aVarJ.f15401d.f15438d0 = 1;
                                break;
                            case "PropertySet":
                                if (aVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarJ.f15399b.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Transform":
                                if (aVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarJ.f15402e.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Layout":
                                if (aVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarJ.f15401d.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Motion":
                                if (aVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarJ.f15400c.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "CustomAttribute":
                                if (aVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                androidx.constraintlayout.widget.b.b(context, xmlPullParser, aVarJ.f15403f);
                                break;
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.f15397c.put(Integer.valueOf(aVarJ.f15398a), aVarJ);
                            aVarJ = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
