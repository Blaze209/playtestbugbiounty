package T6;

import android.content.res.AssetManager;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CustomStyleSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001\u001cB3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006%"}, d2 = {"LT6/c;", "Landroid/text/style/MetricAffectingSpan;", "LT6/j;", "", "privateStyle", "privateWeight", "", "fontFeatureSettings", "fontFamily", "Landroid/content/res/AssetManager;", "assetManager", "<init>", "(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V", "Landroid/text/TextPaint;", "ds", "Lqc/E;", "updateDrawState", "(Landroid/text/TextPaint;)V", "paint", "updateMeasureState", "q", "I", "u", "v", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "w", "a", "x", "Landroid/content/res/AssetManager;", "c", "()I", "style", "d", "weight", "y", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends MetricAffectingSpan implements j {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int privateStyle;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final int privateWeight;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String fontFeatureSettings;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final String fontFamily;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final AssetManager assetManager;

    /* JADX INFO: renamed from: T6.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomStyleSpan.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LT6/c$a;", "", "<init>", "()V", "Landroid/graphics/Paint;", "paint", "", "style", "weight", "", "fontFeatureSettingsParam", "family", "Landroid/content/res/AssetManager;", "assetManager", "Lqc/E;", "b", "(Landroid/graphics/Paint;IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(Paint paint, int style, int weight, String fontFeatureSettingsParam, String family, AssetManager assetManager) {
            Typeface typefaceA = com.facebook.react.views.text.k.a(paint.getTypeface(), style, weight, family, assetManager);
            paint.setFontFeatureSettings(fontFeatureSettingsParam);
            paint.setTypeface(typefaceA);
            paint.setSubpixelText(true);
        }

        private Companion() {
        }
    }

    public c(int i10, int i11, String str, String str2, AssetManager assetManager) {
        kotlin.jvm.internal.l.g(assetManager, "assetManager");
        this.privateStyle = i10;
        this.privateWeight = i11;
        this.fontFeatureSettings = str;
        this.fontFamily = str2;
        this.assetManager = assetManager;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    public final int c() {
        int i10 = this.privateStyle;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    public final int d() {
        int i10 = this.privateWeight;
        if (i10 == -1) {
            return 400;
        }
        return i10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        kotlin.jvm.internal.l.g(ds, "ds");
        INSTANCE.b(ds, this.privateStyle, this.privateWeight, this.fontFeatureSettings, this.fontFamily, this.assetManager);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        kotlin.jvm.internal.l.g(paint, "paint");
        INSTANCE.b(paint, this.privateStyle, this.privateWeight, this.fontFeatureSettings, this.fontFamily, this.assetManager);
    }
}
