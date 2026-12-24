package com.facebook.react.views.text;

import T6.r;
import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.dylanvann.fastimage.FastImageErrorConstants;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C1944b0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1954g0;
import com.facebook.react.uimanager.C1977s0;
import com.facebook.react.uimanager.InterfaceC1975r0;
import com.facebook.react.uimanager.O;
import com.facebook.react.uimanager.T;
import com.facebook.yoga.YogaValue;
import com.facebook.yoga.w;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ReactBaseTextShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends T {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected Map<Integer, InterfaceC1975r0> f25847A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n f25848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f25849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f25850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f25851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f25852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C1954g0.e f25853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected C1954g0.f f25854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f25855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f25856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f25857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f25858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f25859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected float f25860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected float f25861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected float f25862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f25863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f25864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f25865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f25866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f25867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected float f25868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f25869v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f25870w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected String f25871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected String f25872y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected boolean f25873z;

    public c() {
        this(null);
    }

    private static void b(c cVar, SpannableStringBuilder spannableStringBuilder, List<T6.o> list, n nVar, boolean z10, Map<Integer, InterfaceC1975r0> map, int i10) {
        float layoutWidth;
        float layoutHeight;
        n nVarA = nVar != null ? nVar.a(cVar.f25848a) : cVar.f25848a;
        int childCount = cVar.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            C1977s0 childAt = cVar.getChildAt(i11);
            if (childAt instanceof e) {
                spannableStringBuilder.append((CharSequence) p.d(((e) childAt).b(), nVarA.l()));
            } else if (childAt instanceof c) {
                b((c) childAt, spannableStringBuilder, list, nVarA, z10, map, spannableStringBuilder.length());
            } else {
                if (childAt instanceof S6.a) {
                    spannableStringBuilder.append("0");
                    list.add(new T6.o(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), ((S6.a) childAt).b()));
                } else {
                    if (!z10) {
                        throw new O("Unexpected view type nested under a <Text> or <TextInput> node: " + childAt.getClass());
                    }
                    int reactTag = childAt.getReactTag();
                    YogaValue styleWidth = childAt.getStyleWidth();
                    YogaValue styleHeight = childAt.getStyleHeight();
                    w wVar = styleWidth.f26206b;
                    w wVar2 = w.POINT;
                    if (wVar == wVar2 && styleHeight.f26206b == wVar2) {
                        layoutWidth = styleWidth.f26205a;
                        layoutHeight = styleHeight.f26205a;
                    } else {
                        childAt.calculateLayout();
                        layoutWidth = childAt.getLayoutWidth();
                        layoutHeight = childAt.getLayoutHeight();
                    }
                    spannableStringBuilder.append("0");
                    list.add(new T6.o(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new r(reactTag, (int) layoutWidth, (int) layoutHeight)));
                    map.put(Integer.valueOf(reactTag), childAt);
                }
                childAt.markUpdateSeen();
            }
            childAt.markUpdateSeen();
        }
        int length = spannableStringBuilder.length();
        if (length >= i10) {
            if (cVar.f25849b) {
                list.add(new T6.o(i10, length, new T6.h(cVar.f25850c)));
            }
            if (cVar.f25851d) {
                list.add(new T6.o(i10, length, new T6.f(cVar.f25852e)));
            }
            C1954g0.f fVar = cVar.f25854g;
            if (fVar == null ? cVar.f25853f == C1954g0.e.LINK : fVar == C1954g0.f.LINK) {
                list.add(new T6.o(i10, length, new T6.g(cVar.getReactTag())));
            }
            float fD = nVarA.d();
            if (!Float.isNaN(fD) && (nVar == null || nVar.d() != fD)) {
                list.add(new T6.o(i10, length, new T6.a(fD)));
            }
            int iC = nVarA.c();
            if (nVar == null || nVar.c() != iC) {
                list.add(new T6.o(i10, length, new T6.e(iC)));
            }
            if (cVar.f25869v != -1 || cVar.f25870w != -1 || cVar.f25871x != null) {
                list.add(new T6.o(i10, length, new T6.c(cVar.f25869v, cVar.f25870w, cVar.f25872y, cVar.f25871x, cVar.getThemedContext().getAssets())));
            }
            if (cVar.f25864q) {
                list.add(new T6.o(i10, length, new T6.n()));
            }
            if (cVar.f25865r) {
                list.add(new T6.o(i10, length, new T6.k()));
            }
            if ((cVar.f25860m != 0.0f || cVar.f25861n != 0.0f || cVar.f25862o != 0.0f) && Color.alpha(cVar.f25863p) != 0) {
                list.add(new T6.o(i10, length, new T6.p(cVar.f25860m, cVar.f25861n, cVar.f25862o, cVar.f25863p)));
            }
            float fE = nVarA.e();
            if (!Float.isNaN(fE) && (nVar == null || nVar.e() != fE)) {
                if (p211n6.b.d()) {
                    list.add(new T6.o(i10, length, new T6.b(fE)));
                } else {
                    list.add(new T6.o(i10, length, new T6.d(fE)));
                }
            }
            list.add(new T6.o(i10, length, new T6.l(cVar.getReactTag())));
        }
    }

    protected Spannable c(c cVar, String str, boolean z10, C1944b0 c1944b0) {
        int iB;
        p009a6.a.b((z10 && c1944b0 == null) ? false : true, "nativeViewHierarchyOptimizer is required when inline views are supported");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        HashMap map = z10 ? new HashMap() : null;
        if (str != null) {
            spannableStringBuilder.append((CharSequence) p.d(str, cVar.f25848a.l()));
        }
        b(cVar, spannableStringBuilder, arrayList, null, z10, map, 0);
        cVar.f25873z = false;
        cVar.f25847A = map;
        float f10 = Float.NaN;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            T6.o oVar = (T6.o) arrayList.get((arrayList.size() - i10) - 1);
            T6.j jVar = oVar.what;
            boolean z11 = jVar instanceof T6.q;
            if (z11 || (jVar instanceof r)) {
                if (z11) {
                    iB = ((T6.q) jVar).b();
                    cVar.f25873z = true;
                } else {
                    r rVar = (r) jVar;
                    int i11 = rVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String();
                    InterfaceC1975r0 interfaceC1975r0 = (InterfaceC1975r0) map.get(Integer.valueOf(rVar.getReactTag()));
                    c1944b0.h(interfaceC1975r0);
                    interfaceC1975r0.setLayoutParent(cVar);
                    iB = i11;
                }
                if (Float.isNaN(f10) || iB > f10) {
                    f10 = iB;
                }
            }
            oVar.a(spannableStringBuilder, i10);
        }
        cVar.f25848a.o(f10);
        return spannableStringBuilder;
    }

    @F6.a(name = "accessibilityRole")
    public void setAccessibilityRole(String str) {
        if (isVirtual()) {
            this.f25853f = C1954g0.e.e(str);
            markUpdated();
        }
    }

    @F6.a(name = "adjustsFontSizeToFit")
    public void setAdjustFontSizeToFit(boolean z10) {
        if (z10 != this.f25867t) {
            this.f25867t = z10;
            markUpdated();
        }
    }

    @F6.a(defaultBoolean = true, name = "allowFontScaling")
    public void setAllowFontScaling(boolean z10) {
        if (z10 != this.f25848a.b()) {
            this.f25848a.m(z10);
            markUpdated();
        }
    }

    @F6.a(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(Integer num) {
        if (isVirtual()) {
            boolean z10 = num != null;
            this.f25851d = z10;
            if (z10) {
                this.f25852e = num.intValue();
            }
            markUpdated();
        }
    }

    @F6.a(customType = "Color", name = "color")
    public void setColor(Integer num) {
        boolean z10 = num != null;
        this.f25849b = z10;
        if (z10) {
            this.f25850c = num.intValue();
        }
        markUpdated();
    }

    @F6.a(name = "fontFamily")
    public void setFontFamily(String str) {
        this.f25871x = str;
        markUpdated();
    }

    @F6.a(defaultFloat = Float.NaN, name = "fontSize")
    public void setFontSize(float f10) {
        this.f25848a.n(f10);
        markUpdated();
    }

    @F6.a(name = "fontStyle")
    public void setFontStyle(String str) {
        int iB = k.b(str);
        if (iB != this.f25869v) {
            this.f25869v = iB;
            markUpdated();
        }
    }

    @F6.a(name = "fontVariant")
    public void setFontVariant(ReadableArray readableArray) {
        String strC = k.c(readableArray);
        if (TextUtils.equals(strC, this.f25872y)) {
            return;
        }
        this.f25872y = strC;
        markUpdated();
    }

    @F6.a(name = "fontWeight")
    public void setFontWeight(String str) {
        int iD = k.d(str);
        if (iD != this.f25870w) {
            this.f25870w = iD;
            markUpdated();
        }
    }

    @F6.a(defaultBoolean = true, name = "includeFontPadding")
    public void setIncludeFontPadding(boolean z10) {
        this.f25866s = z10;
    }

    @F6.a(defaultFloat = 0.0f, name = "letterSpacing")
    public void setLetterSpacing(float f10) {
        this.f25848a.p(f10);
        markUpdated();
    }

    @F6.a(defaultFloat = Float.NaN, name = "lineHeight")
    public void setLineHeight(float f10) {
        this.f25848a.q(f10);
        markUpdated();
    }

    @F6.a(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public void setMaxFontSizeMultiplier(float f10) {
        if (f10 != this.f25848a.k()) {
            this.f25848a.r(f10);
            markUpdated();
        }
    }

    @F6.a(name = "minimumFontScale")
    public void setMinimumFontScale(float f10) {
        if (f10 != this.f25868u) {
            this.f25868u = f10;
            markUpdated();
        }
    }

    @F6.a(defaultInt = FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR, name = "numberOfLines")
    public void setNumberOfLines(int i10) {
        if (i10 == 0) {
            i10 = -1;
        }
        this.f25855h = i10;
        markUpdated();
    }

    @F6.a(name = "role")
    public void setRole(String str) {
        if (isVirtual()) {
            this.f25854g = C1954g0.f.d(str);
            markUpdated();
        }
    }

    @F6.a(name = "textAlign")
    public void setTextAlign(String str) {
        if ("justify".equals(str)) {
            this.f25859l = 1;
            this.f25856i = 3;
        } else {
            this.f25859l = 0;
            if (str == null || "auto".equals(str)) {
                this.f25856i = 0;
            } else if ("left".equals(str)) {
                this.f25856i = 3;
            } else if ("right".equals(str)) {
                this.f25856i = 5;
            } else if ("center".equals(str)) {
                this.f25856i = 1;
            } else {
                M4.a.J("ReactNative", "Invalid textAlign: " + str);
                this.f25856i = 0;
            }
        }
        markUpdated();
    }

    @F6.a(name = "textBreakStrategy")
    public void setTextBreakStrategy(String str) {
        if (str == null || "highQuality".equals(str)) {
            this.f25857j = 1;
        } else if ("simple".equals(str)) {
            this.f25857j = 0;
        } else if ("balanced".equals(str)) {
            this.f25857j = 2;
        } else {
            M4.a.J("ReactNative", "Invalid textBreakStrategy: " + str);
            this.f25857j = 1;
        }
        markUpdated();
    }

    @F6.a(name = "textDecorationLine")
    public void setTextDecorationLine(String str) {
        this.f25864q = false;
        this.f25865r = false;
        if (str != null) {
            for (String str2 : str.split(" ")) {
                if ("underline".equals(str2)) {
                    this.f25864q = true;
                } else if ("line-through".equals(str2)) {
                    this.f25865r = true;
                }
            }
        }
        markUpdated();
    }

    @F6.a(customType = "Color", defaultInt = 1426063360, name = "textShadowColor")
    public void setTextShadowColor(int i10) {
        if (i10 != this.f25863p) {
            this.f25863p = i10;
            markUpdated();
        }
    }

    @F6.a(name = "textShadowOffset")
    public void setTextShadowOffset(ReadableMap readableMap) {
        this.f25860m = 0.0f;
        this.f25861n = 0.0f;
        if (readableMap != null) {
            if (readableMap.hasKey(Snapshot.WIDTH) && !readableMap.isNull(Snapshot.WIDTH)) {
                this.f25860m = C1950e0.g(readableMap.getDouble(Snapshot.WIDTH));
            }
            if (readableMap.hasKey(Snapshot.HEIGHT) && !readableMap.isNull(Snapshot.HEIGHT)) {
                this.f25861n = C1950e0.g(readableMap.getDouble(Snapshot.HEIGHT));
            }
        }
        markUpdated();
    }

    @F6.a(defaultInt = 1, name = "textShadowRadius")
    public void setTextShadowRadius(float f10) {
        if (f10 != this.f25862o) {
            this.f25862o = f10;
            markUpdated();
        }
    }

    @F6.a(name = "textTransform")
    public void setTextTransform(String str) {
        if (str == null) {
            this.f25848a.s(p.UNSET);
        } else if ("none".equals(str)) {
            this.f25848a.s(p.NONE);
        } else if ("uppercase".equals(str)) {
            this.f25848a.s(p.UPPERCASE);
        } else if ("lowercase".equals(str)) {
            this.f25848a.s(p.LOWERCASE);
        } else if ("capitalize".equals(str)) {
            this.f25848a.s(p.CAPITALIZE);
        } else {
            M4.a.J("ReactNative", "Invalid textTransform: " + str);
            this.f25848a.s(p.UNSET);
        }
        markUpdated();
    }

    public c(j jVar) {
        this.f25849b = false;
        this.f25851d = false;
        this.f25853f = null;
        this.f25854g = null;
        this.f25855h = -1;
        this.f25856i = 0;
        this.f25857j = 1;
        this.f25858k = 0;
        this.f25859l = 0;
        this.f25860m = 0.0f;
        this.f25861n = 0.0f;
        this.f25862o = 0.0f;
        this.f25863p = 1426063360;
        this.f25864q = false;
        this.f25865r = false;
        this.f25866s = true;
        this.f25867t = false;
        this.f25868u = 0.0f;
        this.f25869v = -1;
        this.f25870w = -1;
        this.f25871x = null;
        this.f25872y = null;
        this.f25873z = false;
        this.f25848a = new n();
    }
}
