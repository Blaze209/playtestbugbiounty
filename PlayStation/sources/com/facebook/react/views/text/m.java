package com.facebook.react.views.text;

import android.text.TextUtils;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1954g0;
import com.facebook.react.uimanager.C1979t0;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TextAttributeProps.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int f25931F = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f25941e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f25943g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f25937a = Float.NaN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f25938b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f25939c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f25940d = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f25942f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected float f25944h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f25945i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f25946j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f25947k = -1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected float f25948l = -1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected float f25949m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f25950n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f25951o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected p f25952p = p.NONE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected float f25953q = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected float f25954r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected float f25955s = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f25956t = 1426063360;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f25957u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f25958v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f25959w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected C1954g0.e f25960x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected C1954g0.f f25961y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f25962z = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected int f25932A = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected String f25933B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected String f25934C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected boolean f25935D = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected float f25936E = Float.NaN;

    private m() {
    }

    private void A(float f10) {
        this.f25944h = f10;
    }

    private void B(C1954g0.f fVar) {
        this.f25961y = fVar;
    }

    private void C(String str) {
        this.f25957u = false;
        this.f25958v = false;
        if (str != null) {
            for (String str2 : str.split("-")) {
                if ("underline".equals(str2)) {
                    this.f25957u = true;
                } else if ("strikethrough".equals(str2)) {
                    this.f25958v = true;
                }
            }
        }
    }

    private void D(int i10) {
        if (i10 != this.f25956t) {
            this.f25956t = i10;
        }
    }

    private void E(float f10) {
        this.f25953q = C1950e0.h(f10);
    }

    private void F(float f10) {
        this.f25954r = C1950e0.h(f10);
    }

    private void G(float f10) {
        if (f10 != this.f25955s) {
            this.f25955s = f10;
        }
    }

    private void H(String str) {
        if (str == null || "none".equals(str)) {
            this.f25952p = p.NONE;
            return;
        }
        if ("uppercase".equals(str)) {
            this.f25952p = p.UPPERCASE;
            return;
        }
        if ("lowercase".equals(str)) {
            this.f25952p = p.LOWERCASE;
            return;
        }
        if ("capitalize".equals(str)) {
            this.f25952p = p.CAPITALIZE;
            return;
        }
        M4.a.J("ReactNative", "Invalid textTransform: " + str);
        this.f25952p = p.NONE;
    }

    public static m a(com.facebook.react.common.mapbuffer.a aVar) {
        m mVar = new m();
        for (com.facebook.react.common.mapbuffer.a.c cVar : aVar) {
            switch (cVar.getKey()) {
                case 0:
                    mVar.q(Integer.valueOf(cVar.d()));
                    break;
                case 1:
                    mVar.p(Integer.valueOf(cVar.d()));
                    break;
                case 2:
                    mVar.A((float) cVar.b());
                    break;
                case 3:
                    mVar.r(cVar.c());
                    break;
                case 4:
                    mVar.s((float) cVar.b());
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    mVar.v(cVar.c());
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    mVar.t(cVar.c());
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    mVar.u(cVar.e());
                    break;
                case 9:
                    mVar.o(cVar.f());
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    mVar.x((float) cVar.b());
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    mVar.y((float) cVar.b());
                    break;
                case 15:
                    mVar.C(cVar.c());
                    break;
                case 18:
                    mVar.G((float) cVar.b());
                    break;
                case 19:
                    mVar.D(cVar.d());
                    break;
                case 20:
                    mVar.E((float) cVar.b());
                    break;
                case 21:
                    mVar.F((float) cVar.b());
                    break;
                case 23:
                    mVar.w(cVar.c());
                    break;
                case 24:
                    mVar.n(cVar.c());
                    break;
                case 26:
                    mVar.B(C1954g0.f.values()[cVar.d()]);
                    break;
                case 27:
                    mVar.H(cVar.c());
                    break;
                case 29:
                    mVar.z((float) cVar.b());
                    break;
            }
        }
        return mVar;
    }

    public static int g(String str) {
        if (str == null) {
            return 0;
        }
        if (str.equals("normal")) {
            return 1;
        }
        return !str.equals("none") ? 2 : 0;
    }

    public static int h(C1979t0 c1979t0, int i10) {
        if (!c1979t0.c("textAlign")) {
            return i10;
        }
        if ("justify".equals(c1979t0.b("textAlign"))) {
            return 1;
        }
        return f25931F;
    }

    public static int i(String str) {
        if (str == null || "undefined".equals(str)) {
            return -1;
        }
        if ("rtl".equals(str)) {
            return 1;
        }
        if ("ltr".equals(str)) {
            return 0;
        }
        M4.a.J("ReactNative", "Invalid layoutDirection: " + str);
        return -1;
    }

    public static int l(C1979t0 c1979t0, boolean z10, int i10) {
        if (!c1979t0.c("textAlign")) {
            return i10;
        }
        String strB = c1979t0.b("textAlign");
        if ("justify".equals(strB)) {
            return 3;
        }
        if (strB != null && !"auto".equals(strB)) {
            if ("left".equals(strB)) {
                return z10 ? 5 : 3;
            }
            if ("right".equals(strB)) {
                return z10 ? 3 : 5;
            }
            if ("center".equals(strB)) {
                return 1;
            }
            M4.a.J("ReactNative", "Invalid textAlign: " + strB);
        }
        return 0;
    }

    public static int m(String str) {
        if (str == null) {
            return 1;
        }
        if (str.equals("balanced")) {
            return 2;
        }
        return !str.equals("simple") ? 1 : 0;
    }

    private void n(String str) {
        if (str == null) {
            this.f25960x = null;
        } else {
            this.f25960x = C1954g0.e.e(str);
        }
    }

    private void o(boolean z10) {
        if (z10 != this.f25939c) {
            this.f25939c = z10;
            s(this.f25947k);
            y(this.f25948l);
        }
    }

    private void p(Integer num) {
        boolean z10 = num != null;
        this.f25942f = z10;
        if (z10) {
            this.f25943g = num.intValue();
        }
    }

    private void q(Integer num) {
        boolean z10 = num != null;
        this.f25938b = z10;
        if (z10) {
            this.f25941e = num.intValue();
        }
    }

    private void r(String str) {
        this.f25933B = str;
    }

    private void s(float f10) {
        this.f25947k = f10;
        if (f10 != -1.0f) {
            f10 = (float) (this.f25939c ? Math.ceil(C1950e0.k(f10, this.f25940d)) : Math.ceil(C1950e0.h(f10)));
        }
        this.f25946j = (int) f10;
    }

    private void t(String str) {
        this.f25962z = k.b(str);
    }

    private void u(com.facebook.react.common.mapbuffer.a aVar) {
        if (aVar == null || aVar.getCount() == 0) {
            this.f25934C = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<com.facebook.react.common.mapbuffer.a.c> it = aVar.iterator();
        while (it.hasNext()) {
            String strC = it.next().c();
            if (strC != null) {
                switch (strC) {
                    case "stylistic-thirteen":
                        arrayList.add("'ss13'");
                        break;
                    case "stylistic-fifteen":
                        arrayList.add("'ss15'");
                        break;
                    case "stylistic-eighteen":
                        arrayList.add("'ss18'");
                        break;
                    case "proportional-nums":
                        arrayList.add("'pnum'");
                        break;
                    case "lining-nums":
                        arrayList.add("'lnum'");
                        break;
                    case "tabular-nums":
                        arrayList.add("'tnum'");
                        break;
                    case "oldstyle-nums":
                        arrayList.add("'onum'");
                        break;
                    case "stylistic-eight":
                        arrayList.add("'ss08'");
                        break;
                    case "stylistic-seven":
                        arrayList.add("'ss07'");
                        break;
                    case "stylistic-three":
                        arrayList.add("'ss03'");
                        break;
                    case "stylistic-eleven":
                        arrayList.add("'ss11'");
                        break;
                    case "stylistic-five":
                        arrayList.add("'ss05'");
                        break;
                    case "stylistic-four":
                        arrayList.add("'ss04'");
                        break;
                    case "stylistic-nine":
                        arrayList.add("'ss09'");
                        break;
                    case "stylistic-one":
                        arrayList.add("'ss01'");
                        break;
                    case "stylistic-six":
                        arrayList.add("'ss06'");
                        break;
                    case "stylistic-ten":
                        arrayList.add("'ss10'");
                        break;
                    case "stylistic-two":
                        arrayList.add("'ss02'");
                        break;
                    case "stylistic-sixteen":
                        arrayList.add("'ss16'");
                        break;
                    case "stylistic-twelve":
                        arrayList.add("'ss12'");
                        break;
                    case "stylistic-twenty":
                        arrayList.add("'ss20'");
                        break;
                    case "small-caps":
                        arrayList.add("'smcp'");
                        break;
                    case "stylistic-nineteen":
                        arrayList.add("'ss19'");
                        break;
                    case "stylistic-fourteen":
                        arrayList.add("'ss14'");
                        break;
                    case "stylistic-seventeen":
                        arrayList.add("'ss17'");
                        break;
                }
            }
        }
        this.f25934C = TextUtils.join(", ", arrayList);
    }

    private void v(String str) {
        this.f25932A = k.d(str);
    }

    private void w(String str) {
        this.f25951o = i(str);
    }

    private void x(float f10) {
        this.f25949m = f10;
    }

    private void y(float f10) {
        this.f25948l = f10;
        if (f10 == -1.0f) {
            this.f25937a = Float.NaN;
        } else {
            this.f25937a = this.f25939c ? C1950e0.j(f10) : C1950e0.h(f10);
        }
    }

    private void z(float f10) {
        if (f10 != this.f25940d) {
            this.f25940d = f10;
            s(this.f25947k);
            y(this.f25948l);
        }
    }

    public int b() {
        return this.f25946j;
    }

    public float c() {
        if (!Float.isNaN(this.f25937a) && !Float.isNaN(this.f25936E)) {
            float f10 = this.f25936E;
            if (f10 > this.f25937a) {
                return f10;
            }
        }
        return this.f25937a;
    }

    public String d() {
        return this.f25933B;
    }

    public int e() {
        return this.f25962z;
    }

    public int f() {
        return this.f25932A;
    }

    public float j() {
        float fJ = this.f25939c ? C1950e0.j(this.f25949m) : C1950e0.h(this.f25949m);
        int i10 = this.f25946j;
        if (i10 > 0) {
            return fJ / i10;
        }
        throw new IllegalArgumentException("FontSize should be a positive value. Current value: " + this.f25946j);
    }

    public float k() {
        return this.f25944h;
    }
}
