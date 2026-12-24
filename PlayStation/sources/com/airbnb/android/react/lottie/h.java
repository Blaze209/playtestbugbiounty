package com.airbnb.android.react.lottie;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import p262qc.o;
import p262qc.p;
import p277rc.C3181o;
import p358x3.C3287b;
import p358x3.C3295j;
import p358x3.T;
import p358x3.b0;
import p358x3.c0;
import p358x3.d0;

/* JADX INFO: compiled from: LottieAnimationViewPropertyManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R.\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010&\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010\u001aR$\u0010-\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00101\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R$\u00107\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u00103\u001a\u0004\b4\u00105\"\u0004\b.\u00106R$\u0010:\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00103\u001a\u0004\b8\u00105\"\u0004\b9\u00106R$\u0010A\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010H\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bC\u0010GR$\u0010K\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0016\u001a\u0004\bJ\u0010\u0018\"\u0004\b\u0015\u0010\u001aR$\u0010N\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0016\u001a\u0004\bM\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010Q\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0016\u001a\u0004\bO\u0010\u0018\"\u0004\bP\u0010\u001aR$\u0010W\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010S\u001a\u0004\bT\u0010U\"\u0004\bL\u0010VR$\u0010Y\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010(\u001a\u0004\bX\u0010*\"\u0004\bI\u0010,R$\u0010\\\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010(\u001a\u0004\b[\u0010*\"\u0004\b'\u0010,R$\u0010^\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010S\u001a\u0004\b]\u0010U\"\u0004\bZ\u0010V¨\u0006_"}, d2 = {"Lcom/airbnb/android/react/lottie/h;", "", "Lx3/j;", "view", "<init>", "(Lx3/j;)V", "Lcom/facebook/react/bridge/ReadableMap;", "colorFilter", "Lqc/E;", "b", "(Lcom/facebook/react/bridge/ReadableMap;Lx3/j;)V", "a", "()V", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "viewWeakReference", "", "Z", "animationNameDirty", "", "value", "c", "Ljava/lang/String;", "getAnimationName", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "animationName", "Landroid/widget/ImageView$ScaleType;", "Landroid/widget/ImageView$ScaleType;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "o", "(Landroid/widget/ImageView$ScaleType;)V", "scaleType", "e", "getImageAssetsFolder", "j", "imageAssetsFolder", "f", "Ljava/lang/Boolean;", "getEnableMergePaths", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "enableMergePaths", "g", "getEnableSafeMode", "i", "enableSafeMode", "Lcom/facebook/react/bridge/ReadableArray;", "Lcom/facebook/react/bridge/ReadableArray;", "getColorFilters", "()Lcom/facebook/react/bridge/ReadableArray;", "(Lcom/facebook/react/bridge/ReadableArray;)V", "colorFilters", "getTextFilters", "r", "textFilters", "Lx3/b0;", "Lx3/b0;", "getRenderMode", "()Lx3/b0;", "n", "(Lx3/b0;)V", "renderMode", "", "k", "Ljava/lang/Integer;", "getLayerType", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "layerType", "l", "getAnimationJson", "animationJson", "m", "getAnimationURL", "animationURL", "getSourceDotLottie", "p", "sourceDotLottie", "", "Ljava/lang/Float;", "getProgress", "()Ljava/lang/Float;", "(Ljava/lang/Float;)V", ReactProgressBarViewManager.PROP_PROGRESS, "getLoop", "loop", "q", "getAutoPlay", "autoPlay", "getSpeed", "speed", "lottie-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final WeakReference<C3295j> viewWeakReference;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean animationNameDirty;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String animationName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageView.ScaleType scaleType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String imageAssetsFolder;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Boolean enableMergePaths;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Boolean enableSafeMode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ReadableArray colorFilters;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ReadableArray textFilters;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private b0 renderMode;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Integer layerType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String animationJson;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String animationURL;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String sourceDotLottie;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Float progress;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Boolean loop;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Boolean autoPlay;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Float speed;

    /* JADX INFO: compiled from: LottieAnimationViewPropertyManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/airbnb/android/react/lottie/h$a", "Lx3/b;", "", "fontFamily", "Landroid/graphics/Typeface;", "a", "(Ljava/lang/String;)Landroid/graphics/Typeface;", "fontStyle", "fontName", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Typeface;", "lottie-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends C3287b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3295j f22995a;

        a(C3295j c3295j) {
            this.f22995a = c3295j;
        }

        @Override // p358x3.C3287b
        public Typeface a(String fontFamily) {
            kotlin.jvm.internal.l.g(fontFamily, "fontFamily");
            com.facebook.react.views.text.d dVarA = com.facebook.react.views.text.d.INSTANCE.a();
            AssetManager assets = this.f22995a.getContext().getAssets();
            kotlin.jvm.internal.l.f(assets, "getAssets(...)");
            return dVarA.d(fontFamily, -1, -1, assets);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        @Override // p358x3.C3287b
        public Typeface b(String fontFamily, String fontStyle, String fontName) {
            int i10;
            kotlin.jvm.internal.l.g(fontFamily, "fontFamily");
            kotlin.jvm.internal.l.g(fontStyle, "fontStyle");
            kotlin.jvm.internal.l.g(fontName, "fontName");
            switch (fontStyle) {
                case "Medium":
                    i10 = 500;
                    break;
                case "Normal":
                case "Regular":
                    i10 = 400;
                    break;
                case "Bold":
                    i10 = 700;
                    break;
                case "Thin":
                    i10 = 100;
                    break;
                case "Black":
                    i10 = 900;
                    break;
                case "Light":
                    i10 = 200;
                    break;
                default:
                    i10 = -1;
                    break;
            }
            com.facebook.react.views.text.d dVarA = com.facebook.react.views.text.d.INSTANCE.a();
            AssetManager assets = this.f22995a.getContext().getAssets();
            kotlin.jvm.internal.l.f(assets, "getAssets(...)");
            return dVarA.d(fontName, -1, i10, assets);
        }
    }

    public h(C3295j view) {
        kotlin.jvm.internal.l.g(view, "view");
        this.viewWeakReference = new WeakReference<>(view);
        view.setFontAssetDelegate(new a(view));
    }

    private final void b(ReadableMap colorFilter, C3295j view) {
        int iIntValue;
        List listL;
        if (colorFilter.getType("color") == ReadableType.Map) {
            Integer color = ColorPropConverter.getColor(colorFilter.getMap("color"), view.getContext());
            kotlin.jvm.internal.l.d(color);
            iIntValue = color.intValue();
        } else {
            iIntValue = colorFilter.getInt("color");
        }
        String str = colorFilter.getString("keypath") + ".**";
        String strQuote = Pattern.quote(".");
        kotlin.jvm.internal.l.f(strQuote, "quote(...)");
        List<String> listD = new Zd.j(strQuote).d(str, 0);
        if (listD.isEmpty()) {
            listL = C3181o.l();
        } else {
            ListIterator<String> listIterator = listD.listIterator(listD.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listL = C3181o.K0(listD, listIterator.nextIndex() + 1);
                }
            }
            listL = C3181o.l();
        }
        String[] strArr = (String[]) listL.toArray(new String[0]);
        view.k(new D3.e((String[]) Arrays.copyOf(strArr, strArr.length)), T.f49304K, new L3.c(new c0(iIntValue)));
    }

    public final void a() {
        Object objB;
        C3295j c3295j = this.viewWeakReference.get();
        if (c3295j == null) {
            return;
        }
        ReadableArray readableArray = this.textFilters;
        if (readableArray != null && readableArray.size() > 0) {
            d0 d0Var = new d0(c3295j);
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map != null) {
                    d0Var.e(map.getString("find"), map.getString("replace"));
                }
            }
            c3295j.setTextDelegate(d0Var);
        }
        String str = this.animationJson;
        if (str != null) {
            c3295j.C(str, String.valueOf(str.hashCode()));
            this.animationJson = null;
        }
        String str2 = this.animationURL;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                c3295j.A(new FileInputStream(file), String.valueOf(str2.hashCode()));
            } else {
                c3295j.D(str2, String.valueOf(str2.hashCode()));
            }
            this.animationURL = null;
        }
        String str3 = this.sourceDotLottie;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                c3295j.B(new ZipInputStream(new FileInputStream(file2)), String.valueOf(str3.hashCode()));
                this.sourceDotLottie = null;
                return;
            }
            try {
                o.Companion companion = o.INSTANCE;
                objB = o.b(Uri.parse(str3).getScheme());
            } catch (Throwable th) {
                o.Companion companion2 = o.INSTANCE;
                objB = o.b(p.a(th));
            }
            if (o.f(objB)) {
                objB = null;
            }
            if (((String) objB) != null) {
                c3295j.setAnimationFromUrl(str3);
                this.sourceDotLottie = null;
                return;
            }
            int identifier = c3295j.getResources().getIdentifier(str3, "raw", c3295j.getContext().getPackageName());
            if (identifier == 0) {
                M6.c.a("Animation for " + str3 + " was not found in raw resources");
                return;
            }
            c3295j.setAnimation(identifier);
            this.animationNameDirty = false;
            this.sourceDotLottie = null;
        }
        if (this.animationNameDirty) {
            c3295j.setAnimation(this.animationName);
            this.animationNameDirty = false;
        }
        Float f10 = this.progress;
        if (f10 != null) {
            c3295j.setProgress(f10.floatValue());
            this.progress = null;
        }
        Boolean bool = this.loop;
        if (bool != null) {
            c3295j.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.loop = null;
        }
        Boolean bool2 = this.autoPlay;
        if (bool2 != null && bool2.booleanValue() && !c3295j.s()) {
            c3295j.x();
        }
        Float f11 = this.speed;
        if (f11 != null) {
            c3295j.setSpeed(f11.floatValue());
            this.speed = null;
        }
        ImageView.ScaleType scaleType = this.scaleType;
        if (scaleType != null) {
            c3295j.setScaleType(scaleType);
            this.scaleType = null;
        }
        b0 b0Var = this.renderMode;
        if (b0Var != null) {
            c3295j.setRenderMode(b0Var);
            this.renderMode = null;
        }
        Integer num = this.layerType;
        if (num != null) {
            c3295j.setLayerType(num.intValue(), null);
        }
        String str4 = this.imageAssetsFolder;
        if (str4 != null) {
            c3295j.setImageAssetsFolder(str4);
            this.imageAssetsFolder = null;
        }
        Boolean bool3 = this.enableMergePaths;
        if (bool3 != null) {
            c3295j.o(bool3.booleanValue());
            this.enableMergePaths = null;
        }
        Boolean bool4 = this.enableSafeMode;
        if (bool4 != null) {
            c3295j.setSafeMode(bool4.booleanValue());
            this.enableSafeMode = null;
        }
        ReadableArray readableArray2 = this.colorFilters;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ReadableMap map2 = readableArray2.getMap(i11);
            if (map2 != null) {
                b(map2, c3295j);
            }
        }
    }

    public final void c(String str) {
        this.animationJson = str;
    }

    public final void d(String str) {
        this.animationName = str;
        this.animationNameDirty = true;
    }

    public final void e(String str) {
        this.animationURL = str;
    }

    public final void f(Boolean bool) {
        this.autoPlay = bool;
    }

    public final void g(ReadableArray readableArray) {
        this.colorFilters = readableArray;
    }

    public final void h(Boolean bool) {
        this.enableMergePaths = bool;
    }

    public final void i(Boolean bool) {
        this.enableSafeMode = bool;
    }

    public final void j(String str) {
        this.imageAssetsFolder = str;
    }

    public final void k(Integer num) {
        this.layerType = num;
    }

    public final void l(Boolean bool) {
        this.loop = bool;
    }

    public final void m(Float f10) {
        this.progress = f10;
    }

    public final void n(b0 b0Var) {
        this.renderMode = b0Var;
    }

    public final void o(ImageView.ScaleType scaleType) {
        this.scaleType = scaleType;
    }

    public final void p(String str) {
        this.sourceDotLottie = str;
    }

    public final void q(Float f10) {
        this.speed = f10;
    }

    public final void r(ReadableArray readableArray) {
        this.textFilters = readableArray;
    }
}
