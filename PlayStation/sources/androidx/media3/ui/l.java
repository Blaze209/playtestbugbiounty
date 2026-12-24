package androidx.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: WebViewSubtitleOutput.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.media3.ui.a f20097q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final WebView f20098u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<p021b1.a> f20099v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p237p2.a f20100w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f20101x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f20102y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f20103z;

    /* JADX INFO: compiled from: WebViewSubtitleOutput.java */
    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    /* JADX INFO: compiled from: WebViewSubtitleOutput.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20105a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f20105a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20105a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20105a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(Context context) {
        this(context, null);
    }

    private static int b(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f20105a[alignment.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String d(p237p2.a aVar) {
        int i10 = aVar.f42285d;
        if (i10 == 1) {
            return S.K("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", androidx.media3.ui.b.b(aVar.f42286e));
        }
        if (i10 == 2) {
            return S.K("0.1em 0.12em 0.15em %s", androidx.media3.ui.b.b(aVar.f42286e));
        }
        if (i10 != 3) {
            return i10 != 4 ? "unset" : S.K("-0.05em -0.05em 0.15em %s", androidx.media3.ui.b.b(aVar.f42286e));
        }
        return S.K("0.06em 0.08em 0.15em %s", androidx.media3.ui.b.b(aVar.f42286e));
    }

    private String e(int i10, float f10) {
        float fH = j.h(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fH == -3.4028235E38f ? "unset" : S.K("%.2fpx", Float.valueOf(fH / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String h(p021b1.a aVar) {
        float f10 = aVar.f21762q;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = aVar.f21761p;
        return S.K("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:28:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:31:0x0119  */
    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0134  */
    /* JADX WARN: Code duplicated, block: B:39:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x013e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x019e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1  */
    private void i() {
        String strK;
        int iB;
        String strK2;
        boolean z10;
        float f10;
        String strK3;
        int i10;
        int i11;
        String str;
        String str2;
        Object obj;
        Object obj2;
        d.b bVarA;
        Layout.Alignment alignment;
        String str3;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        float f11 = 1.2f;
        sb2.append(S.K("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", androidx.media3.ui.b.b(this.f20100w.f42282a), e(this.f20102y, this.f20101x), Float.valueOf(1.2f), d(this.f20100w)));
        HashMap map = new HashMap();
        map.put(androidx.media3.ui.b.a("default_bg"), S.K("background-color:%s;", androidx.media3.ui.b.b(this.f20100w.f42283b)));
        int i12 = 0;
        while (i12 < this.f20099v.size()) {
            p021b1.a aVar = this.f20099v.get(i12);
            float f12 = aVar.f21753h;
            float f13 = f12 != -3.4028235E38f ? f12 * 100.0f : 50.0f;
            int iB2 = b(aVar.f21754i);
            float f14 = aVar.f21750e;
            if (f14 != -3.4028235E38f) {
                if (aVar.f21751f != 1) {
                    strK = S.K("%.2f%%", Float.valueOf(f14 * 100.0f));
                    iB = aVar.f21761p == 1 ? -b(aVar.f21752g) : b(aVar.f21752g);
                } else {
                    if (f14 >= 0.0f) {
                        strK2 = S.K("%.2fem", Float.valueOf(f14 * f11));
                        z10 = false;
                    } else {
                        strK2 = S.K("%.2fem", Float.valueOf(((-f14) - 1.0f) * f11));
                        z10 = true;
                    }
                    iB = 0;
                }
                f10 = aVar.f21755j;
                if (f10 != -3.4028235E38f) {
                    strK3 = S.K("%.2f%%", Float.valueOf(f10 * 100.0f));
                } else {
                    strK3 = "fit-content";
                }
                String str4 = strK3;
                String strC = c(aVar.f21747b);
                String strF = f(aVar.f21761p);
                String strE = e(aVar.f21759n, aVar.f21760o);
                if (aVar.f21757l) {
                    i10 = aVar.f21758m;
                } else {
                    i10 = this.f20100w.f42284c;
                }
                String strB = androidx.media3.ui.b.b(i10);
                i11 = aVar.f21761p;
                str = "right";
                if (i11 != 1) {
                    if (z10) {
                        str = "left";
                    }
                    str2 = str;
                    obj = "top";
                } else if (i11 != 2) {
                    str2 = z10 ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z10) {
                        str = "left";
                    }
                    str2 = str;
                    obj = "top";
                }
                if (i11 != 2 || i11 == 1) {
                    obj2 = Snapshot.HEIGHT;
                    int i13 = iB;
                    iB = iB2;
                    iB2 = i13;
                } else {
                    obj2 = Snapshot.WIDTH;
                }
                bVarA = d.a(aVar.f21746a, getContext().getResources().getDisplayMetrics().density);
                for (String str5 : map.keySet()) {
                    str3 = (String) map.put(str5, (String) map.get(str5));
                    if (str3 != null || str3.equals(map.get(str5))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    C1774a.h(z11);
                }
                sb2.append(S.K("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f13), str2, strK2, obj2, str4, strC, strF, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
                sb2.append(S.K("<span class='%s'>", "default_bg"));
                alignment = aVar.f21748c;
                if (alignment != null) {
                    sb2.append(S.K("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb2.append(bVarA.f20051a);
                    sb2.append("</span>");
                } else {
                    sb2.append(bVarA.f20051a);
                }
                sb2.append("</span>");
                sb2.append("</div>");
                i12++;
                f11 = 1.2f;
            } else {
                strK = S.K("%.2f%%", Float.valueOf((1.0f - this.f20103z) * 100.0f));
                iB = -100;
            }
            strK2 = strK;
            z10 = false;
            f10 = aVar.f21755j;
            if (f10 != -3.4028235E38f) {
                strK3 = S.K("%.2f%%", Float.valueOf(f10 * 100.0f));
            } else {
                strK3 = "fit-content";
            }
            String str6 = strK3;
            String strC2 = c(aVar.f21747b);
            String strF2 = f(aVar.f21761p);
            String strE2 = e(aVar.f21759n, aVar.f21760o);
            if (aVar.f21757l) {
                i10 = aVar.f21758m;
            } else {
                i10 = this.f20100w.f42284c;
            }
            String strB2 = androidx.media3.ui.b.b(i10);
            i11 = aVar.f21761p;
            str = "right";
            if (i11 != 1) {
                if (z10) {
                    str = "left";
                }
                str2 = str;
                obj = "top";
            } else if (i11 != 2) {
                str2 = z10 ? "bottom" : "top";
                obj = "left";
            } else {
                if (!z10) {
                    str = "left";
                }
                str2 = str;
                obj = "top";
            }
            if (i11 != 2) {
                obj2 = Snapshot.HEIGHT;
                int i14 = iB;
                iB = iB2;
                iB2 = i14;
            } else {
                obj2 = Snapshot.HEIGHT;
                int i15 = iB;
                iB = iB2;
                iB2 = i15;
            }
            bVarA = d.a(aVar.f21746a, getContext().getResources().getDisplayMetrics().density);
            while (r5.hasNext()) {
                str3 = (String) map.put(str5, (String) map.get(str5));
                if (str3 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                C1774a.h(z11);
            }
            sb2.append(S.K("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f13), str2, strK2, obj2, str6, strC2, strF2, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
            sb2.append(S.K("<span class='%s'>", "default_bg"));
            alignment = aVar.f21748c;
            if (alignment != null) {
                sb2.append(S.K("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                sb2.append(bVarA.f20051a);
                sb2.append("</span>");
            } else {
                sb2.append(bVarA.f20051a);
            }
            sb2.append("</span>");
            sb2.append("</div>");
            i12++;
            f11 = 1.2f;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<html><head><style>");
        for (String str7 : map.keySet()) {
            sb3.append(str7);
            sb3.append("{");
            sb3.append((String) map.get(str7));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, sb3.toString());
        this.f20098u.loadData(Base64.encodeToString(sb2.toString().getBytes(S8.d.f7951c), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<p021b1.a> list, p237p2.a aVar, float f10, int i10, float f11) {
        this.f20100w = aVar;
        this.f20101x = f10;
        this.f20102y = i10;
        this.f20103z = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            p021b1.a aVar2 = list.get(i11);
            if (aVar2.f21749d != null) {
                arrayList.add(aVar2);
            } else {
                arrayList2.add(aVar2);
            }
        }
        if (!this.f20099v.isEmpty() || !arrayList2.isEmpty()) {
            this.f20099v = arrayList2;
            i();
        }
        this.f20097q.a(arrayList, aVar, f10, i10, f11);
        invalidate();
    }

    public void g() {
        this.f20098u.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f20099v.isEmpty()) {
            return;
        }
        i();
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20099v = Collections.emptyList();
        this.f20100w = p237p2.a.f42281g;
        this.f20101x = 0.0533f;
        this.f20102y = 0;
        this.f20103z = 0.08f;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context, attributeSet);
        this.f20097q = aVar;
        a aVar2 = new a(context, attributeSet);
        this.f20098u = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
