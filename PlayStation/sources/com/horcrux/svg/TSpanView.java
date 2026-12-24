package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewParent;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.text.d;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class TSpanView extends TextView {
    private static final String FONTS = "fonts/";
    private static final String OTF = ".otf";
    private static final String TTF = ".ttf";
    static final String additionalLigatures = "'hlig', 'cala', ";
    static final String defaultFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', ";
    static final String disableDiscretionaryLigatures = "'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, ";
    static final String fontWeightTag = "'wght' ";
    private static final double radToDeg = 57.29577951308232d;
    static final String requiredFontFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk',";
    private static final double tau = 6.283185307179586d;
    private final AssetManager assets;
    private final ArrayList<String> emoji;
    private final ArrayList<Matrix> emojiTransforms;
    private Path mCachedPath;
    String mContent;
    private TextPathView textPath;

    /* JADX INFO: renamed from: com.horcrux.svg.TSpanView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline;
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor;
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust;

        static {
            int[] iArr = new int[TextProperties.AlignmentBaseline.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline = iArr;
            try {
                iArr[TextProperties.AlignmentBaseline.baseline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.afterEdge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textAfterEdge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.alphabetic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.ideographic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.middle.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.central.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.mathematical.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.hanging.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.beforeEdge.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBeforeEdge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.bottom.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.center.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.top.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr2 = new int[TextProperties.TextLengthAdjust.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust = iArr2;
            try {
                iArr2[TextProperties.TextLengthAdjust.spacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[TextProperties.TextLengthAdjust.spacingAndGlyphs.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr3 = new int[TextProperties.TextAnchor.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = iArr3;
            try {
                iArr3[TextProperties.TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    public TSpanView(ReactContext reactContext) {
        super(reactContext);
        this.emoji = new ArrayList<>();
        this.emojiTransforms = new ArrayList<>();
        this.assets = this.mContext.getResources().getAssets();
    }

    private void applySpacingAndFeatures(Paint paint, FontData fontData) {
        double d10 = fontData.letterSpacing;
        paint.setLetterSpacing((float) (d10 / (fontData.fontSize * ((double) this.mScale))));
        if (d10 == 0.0d && fontData.fontVariantLigatures == TextProperties.FontVariantLigatures.normal) {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + fontData.fontFeatureSettings);
        } else {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + fontData.fontFeatureSettings);
        }
        paint.setFontVariationSettings(fontWeightTag + fontData.absoluteFontWeight + fontData.fontVariationSettings);
    }

    private void applyTextPropertiesToPaint(Paint paint, FontData fontData) {
        Typeface typefaceE;
        int i10 = 0;
        boolean z10 = fontData.fontWeight == TextProperties.FontWeight.Bold || fontData.absoluteFontWeight >= 550;
        boolean z11 = fontData.fontStyle == TextProperties.FontStyle.italic;
        if (z10 && z11) {
            i10 = 3;
        } else if (z10) {
            i10 = 1;
        } else if (z11) {
            i10 = 2;
        }
        int i11 = fontData.absoluteFontWeight;
        String str = fontData.fontFamily;
        if (str == null || str.length() <= 0) {
            typefaceE = null;
        } else {
            String str2 = FONTS + str + OTF;
            String str3 = FONTS + str + TTF;
            Typeface.Builder builder = new Typeface.Builder(this.assets, str2);
            builder.setFontVariationSettings(fontWeightTag + i11 + fontData.fontVariationSettings);
            builder.setWeight(i11);
            builder.setItalic(z11);
            typefaceE = builder.build();
            if (typefaceE == null) {
                Typeface.Builder builder2 = new Typeface.Builder(this.assets, str3);
                builder2.setFontVariationSettings(fontWeightTag + i11 + fontData.fontVariationSettings);
                builder2.setWeight(i11);
                builder2.setItalic(z11);
                typefaceE = builder2.build();
            }
        }
        if (typefaceE == null) {
            try {
                typefaceE = d.c().e(str, i10, this.assets);
            } catch (Exception unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typefaceE = Typeface.create(typefaceE, i11, z11);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typefaceE);
        paint.setTextSize((float) (fontData.fontSize * ((double) this.mScale)));
        paint.setLetterSpacing(0.0f);
    }

    private void drawWrappedText(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        pushGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        TextPaint textPaint = new TextPaint(paint);
        applyTextPropertiesToPaint(textPaint, font);
        applySpacingAndFeatures(textPaint, font);
        double fontSize = textRootGlyphContext.getFontSize();
        int i10 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[font.textAnchor.ordinal()];
        if (i10 != 2) {
            alignment = i10 != 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        StaticLayout staticLayout = getStaticLayout(textPaint, alignment, true, new SpannableString(this.mContent), (int) PropHelper.fromRelative(this.mInlineSize, canvas.getWidth(), 0.0d, this.mScale, fontSize));
        int lineAscent = staticLayout.getLineAscent(0);
        float fNextX = (float) textRootGlyphContext.nextX(0.0d);
        float fNextY = (float) (textRootGlyphContext.nextY() + ((double) lineAscent));
        popGlyphContext();
        canvas.save();
        canvas.translate(fNextX, fNextY);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    private double getAbsoluteStartOffset(SVGLength sVGLength, double d10, double d11) {
        return PropHelper.fromRelative(sVGLength, d10, 0.0d, this.mScale, d11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0317  */
    /* JADX WARN: Code duplicated, block: B:125:0x0321  */
    /* JADX WARN: Code duplicated, block: B:126:0x032a  */
    /* JADX WARN: Code duplicated, block: B:136:0x036e  */
    /* JADX WARN: Code duplicated, block: B:139:0x037a  */
    /* JADX WARN: Code duplicated, block: B:140:0x037c  */
    /* JADX WARN: Code duplicated, block: B:142:0x037f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0382  */
    /* JADX WARN: Code duplicated, block: B:146:0x038a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0391  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:30:0x0102  */
    /* JADX WARN: Code duplicated, block: B:31:0x0105  */
    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:35:0x0114  */
    /* JADX WARN: Code duplicated, block: B:38:0x0135  */
    /* JADX WARN: Code duplicated, block: B:40:0x013b  */
    /* JADX WARN: Code duplicated, block: B:41:0x013d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0147  */
    /* JADX WARN: Code duplicated, block: B:45:0x014b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0160  */
    /* JADX WARN: Code duplicated, block: B:50:0x0180  */
    /* JADX WARN: Code duplicated, block: B:52:0x018d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0196  */
    /* JADX WARN: Code duplicated, block: B:55:0x0199  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01de  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ec A[PHI: r11
      0x01ec: PHI (r11v26 double) = (r11v8 double), (r11v23 double), (r11v24 double), (r11v28 double) binds: [B:61:0x01db, B:71:0x0201, B:69:0x01fb, B:65:0x01ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:71:0x0201  */
    /* JADX WARN: Code duplicated, block: B:72:0x0205  */
    /* JADX WARN: Code duplicated, block: B:73:0x021d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0224  */
    /* JADX WARN: Code duplicated, block: B:84:0x0250  */
    /* JADX WARN: Code duplicated, block: B:99:0x028a A[PHI: r3
      0x028a: PHI (r3v17 double) = 
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v16 double)
      (r3v34 double)
     binds: [B:75:0x022b, B:77:0x0231, B:79:0x023d, B:81:0x0241, B:97:0x0276, B:100:0x028e, B:102:0x0294, B:104:0x029a, B:106:0x02a8, B:108:0x02b4, B:98:0x0279] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0083, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x009e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    private Path getLinePath(String str, Paint paint, Canvas canvas) {
        PathMeasure pathMeasure;
        boolean z10;
        double d10;
        boolean[] zArr;
        boolean z11;
        Paint paint2;
        float[] fArr;
        TextProperties.TextAnchor textAnchor;
        double subtreeTextChunksTotalAdvance;
        double textAnchorOffset;
        double fontSize;
        float[] fArr2;
        double d11;
        double d12;
        boolean z12;
        int i10;
        SVGLength sVGLength;
        double d13;
        double d14;
        boolean z13;
        double d15;
        double d16;
        double d17;
        double d18;
        double d19;
        int i11;
        double dFromRelative;
        double d20;
        double d21;
        double d22;
        String baselineShift;
        TextProperties.AlignmentBaseline alignmentBaseline;
        boolean z14;
        double d23;
        Matrix matrix;
        float[] fArr3;
        double d24;
        int i12;
        char c10;
        String strValueOf;
        boolean z15;
        int i13;
        String str2;
        boolean z16;
        int i14;
        double d25;
        String str3;
        double dMeasureText;
        boolean z17;
        double d26;
        double d27;
        double d28;
        GlyphContext glyphContext;
        char c11;
        GlyphPathBag glyphPathBag;
        String str4;
        boolean z18;
        Path orCreateAndCache;
        int i15;
        double d29;
        int i16;
        ?? r21;
        double d30;
        double dFromRelative2;
        boolean z19;
        int i17;
        double absoluteStartOffset;
        double d31;
        double d32;
        TSpanView tSpanView = this;
        int length = str.length();
        Path path = new Path();
        tSpanView.emoji.clear();
        tSpanView.emojiTransforms.clear();
        if (length == 0) {
            return path;
        }
        boolean z20 = tSpanView.textPath != null;
        if (z20) {
            PathMeasure pathMeasure2 = new PathMeasure(tSpanView.textPath.getTextPath(canvas, paint), false);
            double length2 = pathMeasure2.getLength();
            boolean zIsClosed = pathMeasure2.isClosed();
            if (length2 == 0.0d) {
                return path;
            }
            pathMeasure = pathMeasure2;
            d10 = length2;
            z10 = zIsClosed;
        } else {
            pathMeasure = null;
            z10 = false;
            d10 = 0.0d;
        }
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        tSpanView.applyTextPropertiesToPaint(paint, font);
        GlyphPathBag glyphPathBag2 = new GlyphPathBag(paint);
        boolean[] zArr2 = new boolean[length];
        char[] charArray = str.toCharArray();
        PathMeasure pathMeasure3 = pathMeasure;
        double d33 = font.kerning;
        double d34 = font.wordSpacing;
        double d35 = font.letterSpacing;
        double d36 = d34;
        boolean z21 = font.manualKerning;
        if (d35 == 0.0d) {
            zArr = zArr2;
            z11 = font.fontVariantLigatures == TextProperties.FontVariantLigatures.normal;
            if (z11) {
                paint2 = paint;
                paint2.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
            } else {
                paint2 = paint;
                paint2.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
            }
            paint2.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
            ReadableMap readableMap = font.fontData;
            fArr = new float[length];
            paint2.getTextWidths(str, fArr);
            textAnchor = font.textAnchor;
            subtreeTextChunksTotalAdvance = getTextAnchorRoot().getSubtreeTextChunksTotalAdvance(paint2);
            textAnchorOffset = tSpanView.getTextAnchorOffset(textAnchor, subtreeTextChunksTotalAdvance);
            fontSize = textRootGlyphContext.getFontSize();
            if (z20) {
                if (tSpanView.textPath.getMidLine() == TextProperties.TextPathMidLine.sharp) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (tSpanView.textPath.getSide() == TextProperties.TextPathSide.right) {
                    i17 = -1;
                } else {
                    i17 = 1;
                }
                fArr2 = fArr;
                d11 = d10;
                absoluteStartOffset = getAbsoluteStartOffset(tSpanView.textPath.getStartOffset(), d10, fontSize);
                textAnchorOffset += absoluteStartOffset;
                if (z10) {
                    d31 = d11 / 2.0d;
                    if (textAnchor == TextProperties.TextAnchor.middle) {
                        d32 = -d31;
                    } else {
                        d32 = 0.0d;
                    }
                    d12 = absoluteStartOffset + d32;
                    d10 = d12 + d11;
                } else {
                    d10 = d11;
                    d12 = 0.0d;
                }
                z12 = z19;
                i10 = i17;
            } else {
                fArr2 = fArr;
                d11 = d10;
                d12 = 0.0d;
                z12 = false;
                i10 = 1;
            }
            sVGLength = tSpanView.mTextLength;
            d13 = 1.0d;
            if (sVGLength != null) {
                d15 = d11;
                z13 = z12;
                d14 = d12;
                dFromRelative2 = PropHelper.fromRelative(sVGLength, canvas.getWidth(), 0.0d, tSpanView.mScale, fontSize);
                if (dFromRelative2 >= 0.0d) {
                    throw new IllegalArgumentException("Negative textLength value");
                }
                if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView.mLengthAdjust.ordinal()] != 2) {
                    d35 += (dFromRelative2 - subtreeTextChunksTotalAdvance) / ((double) (length - 1));
                } else {
                    d13 = dFromRelative2 / subtreeTextChunksTotalAdvance;
                }
            } else {
                d14 = d12;
                z13 = z12;
                d15 = d11;
            }
            d16 = d35;
            double d37 = i10;
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            d17 = fontMetrics.descent;
            float f10 = fontMetrics.leading;
            d18 = d13 * d37;
            d19 = ((double) f10) + d17;
            i11 = i10;
            double d38 = d10;
            dFromRelative = (-fontMetrics.ascent) + f10;
            d20 = d37;
            d21 = -fontMetrics.top;
            d22 = d21 + d19;
            baselineShift = getBaselineShift();
            alignmentBaseline = getAlignmentBaseline();
            if (alignmentBaseline != null) {
                switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) {
                    case 2:
                    case 3:
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        paint = paint;
                        z14 = false;
                        dFromRelative = -d17;
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        paint = paint;
                        z14 = false;
                        dFromRelative = 0.0d;
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        Rect rect = new Rect();
                        paint = paint;
                        z14 = false;
                        paint.getTextBounds("x", 0, 1, rect);
                        dFromRelative = ((double) rect.height()) / 2.0d;
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        d19 = (dFromRelative - d17) / 2.0d;
                        dFromRelative = d19;
                        z14 = false;
                        paint = paint;
                        break;
                    case 9:
                        d30 = 0.5d;
                        d19 = dFromRelative * d30;
                        dFromRelative = d19;
                        z14 = false;
                        paint = paint;
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        d30 = 0.8d;
                        d19 = dFromRelative * d30;
                        dFromRelative = d19;
                        z14 = false;
                        paint = paint;
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    case 13:
                        z14 = false;
                        break;
                    case 14:
                        dFromRelative = d19;
                        z14 = false;
                        paint = paint;
                        break;
                    case 15:
                        d19 = d22 / 2.0d;
                        dFromRelative = d19;
                        z14 = false;
                        paint = paint;
                        break;
                    case 16:
                        dFromRelative = d21;
                        z14 = false;
                        break;
                    default:
                        dFromRelative = 0.0d;
                        z14 = false;
                        break;
                }
            } else {
                paint = paint;
                z14 = false;
                dFromRelative = 0.0d;
            }
            if (baselineShift == null && !baselineShift.isEmpty() && (i16 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) != 14 && i16 != 16) {
                switch (baselineShift.hashCode()) {
                    case -1720785339:
                        if (!baselineShift.equals("baseline")) {
                            r21 = -1;
                        } else {
                            r21 = z14;
                        }
                        break;
                    case 114240:
                        if (!baselineShift.equals("sub")) {
                            r21 = -1;
                        } else {
                            r21 = 1;
                        }
                        break;
                    case 109801339:
                        if (!baselineShift.equals("super")) {
                            r21 = -1;
                        } else {
                            r21 = 2;
                        }
                        break;
                    default:
                        r21 = -1;
                        break;
                }
                switch (r21) {
                    case 0:
                        d23 = d15;
                        break;
                    case 1:
                        d23 = d15;
                        if (r30 != 0 && r30.hasKey("tables") && r30.hasKey("unitsPerEm")) {
                            int i18 = r30.getInt("unitsPerEm");
                            ReadableMap map = r30.getMap("tables");
                            if (map.hasKey("os2")) {
                                ReadableMap map2 = map.getMap("os2");
                                if (map2.hasKey("ySubscriptYOffset")) {
                                    dFromRelative += ((((double) tSpanView.mScale) * fontSize) * map2.getDouble("ySubscriptYOffset")) / ((double) i18);
                                }
                            }
                        }
                        break;
                    case 2:
                        if (r30 != 0 && r30.hasKey("tables") && r30.hasKey("unitsPerEm")) {
                            int i19 = r30.getInt("unitsPerEm");
                            ReadableMap map3 = readableMap.getMap("tables");
                            if (!map3.hasKey("os2")) {
                                d23 = d15;
                            } else {
                                ReadableMap map4 = map3.getMap("os2");
                                if (!map4.hasKey("ySuperscriptYOffset")) {
                                    d23 = d15;
                                } else {
                                    d23 = d15;
                                    dFromRelative -= ((((double) tSpanView.mScale) * fontSize) * map4.getDouble("ySuperscriptYOffset")) / ((double) i19);
                                }
                            }
                        } else {
                            d23 = d15;
                        }
                        break;
                    default:
                        float f11 = tSpanView.mScale;
                        dFromRelative -= PropHelper.fromRelative(baselineShift, ((double) f11) * fontSize, f11, fontSize);
                        d23 = d15;
                        break;
                }
            } else {
                d23 = d15;
            }
            matrix = new Matrix();
            Matrix matrix2 = new Matrix();
            Matrix matrix3 = new Matrix();
            float[] fArr4 = new float[9];
            fArr3 = new float[9];
            d24 = d33;
            i12 = 0;
            while (i12 < length) {
                c10 = charArray[i12];
                strValueOf = String.valueOf(c10);
                z15 = zArr[i12];
                if (z15) {
                    d25 = d24;
                    str3 = "";
                    z16 = false;
                } else {
                    i13 = i12;
                    str2 = strValueOf;
                    z16 = false;
                    while (true) {
                        i14 = i13 + 1;
                        if (i14 >= length && fArr2[i14] <= 0.0f) {
                            str2 = str2 + charArray[i14];
                            zArr[i14] = true;
                            i13 = i14;
                            d24 = d24;
                            z16 = true;
                        }
                    }
                    d25 = d24;
                    str3 = str2;
                }
                dMeasureText = ((double) paint.measureText(str3)) * d13;
                if (!z21) {
                    d25 = (((double) fArr2[i12]) * d13) - dMeasureText;
                }
                if (c10 == ' ') {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (z17) {
                    d26 = d36;
                } else {
                    d26 = 0.0d;
                }
                d27 = dMeasureText + d26 + d16;
                if (z15) {
                    d28 = 0.0d;
                } else {
                    d28 = d25 + d27;
                }
                double dNextX = textRootGlyphContext.nextX(d28);
                double d39 = dFromRelative;
                double dNextY = textRootGlyphContext.nextY();
                double dNextDeltaX = textRootGlyphContext.nextDeltaX();
                double dNextDeltaY = textRootGlyphContext.nextDeltaY();
                double dNextRotation = textRootGlyphContext.nextRotation();
                if (!z15 || z17) {
                    glyphContext = textRootGlyphContext;
                } else {
                    double d40 = dMeasureText * d20;
                    double d41 = (textAnchorOffset + ((dNextX + dNextDeltaX) * d20)) - (d27 * d20);
                    if (z20) {
                        double d42 = d41 + d40;
                        double d43 = d40 / 2.0d;
                        double d44 = d41 + d43;
                        if (d44 <= d38 && d44 >= d14) {
                            if (z13) {
                                glyphContext = textRootGlyphContext;
                                PathMeasure pathMeasure4 = pathMeasure3;
                                pathMeasure4.getMatrix((float) d44, matrix2, 3);
                                str3 = str3;
                                d23 = d23;
                                c11 = 2;
                                pathMeasure3 = pathMeasure4;
                            } else {
                                PathMeasure pathMeasure5 = pathMeasure3;
                                if (d41 < 0.0d) {
                                    glyphContext = textRootGlyphContext;
                                    pathMeasure5.getMatrix(0.0f, matrix, 3);
                                    matrix.preTranslate((float) d41, 0.0f);
                                    i15 = 1;
                                } else {
                                    glyphContext = textRootGlyphContext;
                                    i15 = 1;
                                    pathMeasure5.getMatrix((float) d41, matrix, 1);
                                }
                                pathMeasure5.getMatrix((float) d44, matrix2, i15);
                                if (d42 > d23) {
                                    d29 = d23;
                                    pathMeasure5.getMatrix((float) d29, matrix3, 3);
                                    matrix3.preTranslate((float) (d42 - d29), 0.0f);
                                } else {
                                    d29 = d23;
                                    pathMeasure5.getMatrix((float) d42, matrix3, i15);
                                }
                                matrix.getValues(fArr4);
                                matrix3.getValues(fArr3);
                                c11 = 2;
                                d23 = d29;
                                pathMeasure3 = pathMeasure5;
                                matrix2.preRotate((float) (Math.atan2(((double) fArr3[5]) - ((double) fArr4[5]), ((double) fArr3[2]) - ((double) fArr4[2])) * radToDeg * d20));
                            }
                            matrix2.preTranslate((float) (-d43), (float) (dNextDeltaY + d39));
                            d18 = d18;
                            i11 = i11;
                            matrix2.preScale((float) d18, i11);
                            matrix2.postTranslate(0.0f, (float) dNextY);
                        } else {
                            glyphContext = textRootGlyphContext;
                            glyphContext = textRootGlyphContext;
                            glyphContext = glyphContext;
                        }
                    } else {
                        str3 = str3;
                        glyphContext = textRootGlyphContext;
                        i11 = i11;
                        pathMeasure3 = pathMeasure3;
                        d23 = d23;
                        c11 = 2;
                        matrix = matrix;
                        c10 = c10;
                        d18 = d18;
                        matrix2.setTranslate((float) d41, (float) (dNextY + dNextDeltaY + d39));
                    }
                    matrix2.preRotate((float) dNextRotation);
                    if (z16) {
                        Path path2 = new Path();
                        str4 = str3;
                        z18 = true;
                        paint.getTextPath(str4, 0, str3.length(), 0.0f, 0.0f, path2);
                        orCreateAndCache = path2;
                        glyphPathBag = glyphPathBag2;
                    } else {
                        glyphPathBag = glyphPathBag2;
                        str4 = str3;
                        z18 = true;
                        orCreateAndCache = glyphPathBag.getOrCreateAndCache(c10, str4);
                    }
                    RectF rectF = new RectF();
                    orCreateAndCache.computeBounds(rectF, z18);
                    if (rectF.width() == 0.0f) {
                        canvas.save();
                        glyphPathBag2 = glyphPathBag;
                        canvas.concat(matrix2);
                        this = this;
                        this.emoji.add(str4);
                        this.emojiTransforms.add(new Matrix(matrix2));
                        canvas.drawText(str4, 0.0f, 0.0f, paint);
                        canvas.restore();
                    } else {
                        this = this;
                        glyphPathBag2 = glyphPathBag;
                        orCreateAndCache.transform(matrix2);
                        path.addPath(orCreateAndCache);
                    }
                    i12++;
                    paint = paint;
                    path = path;
                    glyphPathBag2 = glyphPathBag2;
                    tSpanView = this;
                    length = r32;
                    z21 = z21;
                    fArr3 = fArr3;
                    d36 = d36;
                    d24 = d25;
                    d20 = d20;
                    matrix = matrix;
                    pathMeasure3 = pathMeasure3;
                    d23 = d23;
                    d18 = d18;
                    d16 = d16;
                    textRootGlyphContext = glyphContext;
                    i11 = i11;
                    dFromRelative = d39;
                }
                paint = paint;
                i12++;
                paint = paint;
                path = path;
                glyphPathBag2 = glyphPathBag2;
                tSpanView = this;
                length = r32;
                z21 = z21;
                fArr3 = fArr3;
                d36 = d36;
                d24 = d25;
                d20 = d20;
                matrix = matrix;
                pathMeasure3 = pathMeasure3;
                d23 = d23;
                d18 = d18;
                d16 = d16;
                textRootGlyphContext = glyphContext;
                i11 = i11;
                dFromRelative = d39;
            }
            return path;
        }
        zArr = zArr2;
        if (z11) {
            paint2 = paint;
            paint2.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
        } else {
            paint2 = paint;
            paint2.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
        }
        paint2.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
        ReadableMap readableMap2 = font.fontData;
        fArr = new float[length];
        paint2.getTextWidths(str, fArr);
        textAnchor = font.textAnchor;
        subtreeTextChunksTotalAdvance = getTextAnchorRoot().getSubtreeTextChunksTotalAdvance(paint2);
        textAnchorOffset = tSpanView.getTextAnchorOffset(textAnchor, subtreeTextChunksTotalAdvance);
        fontSize = textRootGlyphContext.getFontSize();
        if (z20) {
            if (tSpanView.textPath.getMidLine() == TextProperties.TextPathMidLine.sharp) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (tSpanView.textPath.getSide() == TextProperties.TextPathSide.right) {
                i17 = -1;
            } else {
                i17 = 1;
            }
            fArr2 = fArr;
            d11 = d10;
            absoluteStartOffset = getAbsoluteStartOffset(tSpanView.textPath.getStartOffset(), d10, fontSize);
            textAnchorOffset += absoluteStartOffset;
            if (z10) {
                d31 = d11 / 2.0d;
                if (textAnchor == TextProperties.TextAnchor.middle) {
                    d32 = -d31;
                } else {
                    d32 = 0.0d;
                }
                d12 = absoluteStartOffset + d32;
                d10 = d12 + d11;
            } else {
                d10 = d11;
                d12 = 0.0d;
            }
            z12 = z19;
            i10 = i17;
        } else {
            fArr2 = fArr;
            d11 = d10;
            d12 = 0.0d;
            z12 = false;
            i10 = 1;
        }
        sVGLength = tSpanView.mTextLength;
        d13 = 1.0d;
        if (sVGLength != null) {
            d15 = d11;
            z13 = z12;
            d14 = d12;
            dFromRelative2 = PropHelper.fromRelative(sVGLength, canvas.getWidth(), 0.0d, tSpanView.mScale, fontSize);
            if (dFromRelative2 >= 0.0d) {
                throw new IllegalArgumentException("Negative textLength value");
            }
            if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView.mLengthAdjust.ordinal()] != 2) {
                d35 += (dFromRelative2 - subtreeTextChunksTotalAdvance) / ((double) (length - 1));
            } else {
                d13 = dFromRelative2 / subtreeTextChunksTotalAdvance;
            }
        } else {
            d14 = d12;
            z13 = z12;
            d15 = d11;
        }
        d16 = d35;
        double d310 = i10;
        Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
        d17 = fontMetrics2.descent;
        float f12 = fontMetrics2.leading;
        d18 = d13 * d310;
        d19 = ((double) f12) + d17;
        i11 = i10;
        double d311 = d10;
        dFromRelative = (-fontMetrics2.ascent) + f12;
        d20 = d310;
        d21 = -fontMetrics2.top;
        d22 = d21 + d19;
        baselineShift = getBaselineShift();
        alignmentBaseline = getAlignmentBaseline();
        if (alignmentBaseline != null) {
            switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) {
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    paint = paint;
                    z14 = false;
                    dFromRelative = -d17;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    paint = paint;
                    z14 = false;
                    dFromRelative = 0.0d;
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    Rect rect2 = new Rect();
                    paint = paint;
                    z14 = false;
                    paint.getTextBounds("x", 0, 1, rect2);
                    dFromRelative = ((double) rect2.height()) / 2.0d;
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    d19 = (dFromRelative - d17) / 2.0d;
                    dFromRelative = d19;
                    z14 = false;
                    paint = paint;
                    break;
                case 9:
                    d30 = 0.5d;
                    d19 = dFromRelative * d30;
                    dFromRelative = d19;
                    z14 = false;
                    paint = paint;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    d30 = 0.8d;
                    d19 = dFromRelative * d30;
                    dFromRelative = d19;
                    z14 = false;
                    paint = paint;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                    z14 = false;
                    break;
                case 14:
                    dFromRelative = d19;
                    z14 = false;
                    paint = paint;
                    break;
                case 15:
                    d19 = d22 / 2.0d;
                    dFromRelative = d19;
                    z14 = false;
                    paint = paint;
                    break;
                case 16:
                    dFromRelative = d21;
                    z14 = false;
                    break;
                default:
                    dFromRelative = 0.0d;
                    z14 = false;
                    break;
            }
        } else {
            paint = paint;
            z14 = false;
            dFromRelative = 0.0d;
        }
        if (baselineShift == null) {
            d23 = d15;
        } else {
            d23 = d15;
        }
        matrix = new Matrix();
        Matrix matrix4 = new Matrix();
        Matrix matrix5 = new Matrix();
        float[] fArr5 = new float[9];
        fArr3 = new float[9];
        d24 = d33;
        i12 = 0;
        while (i12 < length) {
            c10 = charArray[i12];
            strValueOf = String.valueOf(c10);
            z15 = zArr[i12];
            if (z15) {
                d25 = d24;
                str3 = "";
                z16 = false;
            } else {
                i13 = i12;
                str2 = strValueOf;
                z16 = false;
                while (true) {
                    i14 = i13 + 1;
                    if (i14 >= length) {
                    }
                    d25 = d24;
                    str3 = str2;
                    str2 = str2 + charArray[i14];
                    zArr[i14] = true;
                    i13 = i14;
                    d24 = d24;
                    z16 = true;
                }
            }
            dMeasureText = ((double) paint.measureText(str3)) * d13;
            if (!z21) {
                d25 = (((double) fArr2[i12]) * d13) - dMeasureText;
            }
            if (c10 == ' ') {
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                d26 = d36;
            } else {
                d26 = 0.0d;
            }
            d27 = dMeasureText + d26 + d16;
            if (z15) {
                d28 = 0.0d;
            } else {
                d28 = d25 + d27;
            }
            double dNextX2 = textRootGlyphContext.nextX(d28);
            double d312 = dFromRelative;
            double dNextY2 = textRootGlyphContext.nextY();
            double dNextDeltaX2 = textRootGlyphContext.nextDeltaX();
            double dNextDeltaY2 = textRootGlyphContext.nextDeltaY();
            double dNextRotation2 = textRootGlyphContext.nextRotation();
            if (z15) {
                glyphContext = textRootGlyphContext;
                paint = paint;
            } else {
                glyphContext = textRootGlyphContext;
                paint = paint;
            }
            i12++;
            paint = paint;
            path = path;
            glyphPathBag2 = glyphPathBag2;
            tSpanView = this;
            length = r32;
            z21 = z21;
            fArr3 = fArr3;
            d36 = d36;
            d24 = d25;
            d20 = d20;
            matrix = matrix;
            pathMeasure3 = pathMeasure3;
            d23 = d23;
            d18 = d18;
            d16 = d16;
            textRootGlyphContext = glyphContext;
            i11 = i11;
            dFromRelative = d312;
        }
        return path;
    }

    private StaticLayout getStaticLayout(TextPaint textPaint, Layout.Alignment alignment, boolean z10, SpannableString spannableString, int i10) {
        return StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, i10).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(1).setHyphenationFrequency(1).build();
    }

    private double getTextAnchorOffset(TextProperties.TextAnchor textAnchor, double d10) {
        int i10 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
        if (i10 == 2) {
            return (-d10) / 2.0d;
        }
        if (i10 != 3) {
            return 0.0d;
        }
        return -d10;
    }

    private void setupTextPath() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass() == TextPathView.class) {
                this.textPath = (TextPathView) parent;
                return;
            } else {
                if (!(parent instanceof TextView)) {
                    return;
                }
            }
        }
    }

    public static String visualToLogical(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Bidi bidi = new Bidi(str, -2);
        if (bidi.isLeftToRight()) {
            return str;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i10 = 0; i10 < runCount; i10++) {
            bArr[i10] = (byte) bidi.getRunLevel(i10);
            numArr[i10] = Integer.valueOf(i10);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < runCount; i11++) {
            int iIntValue = numArr[i11].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            if ((bArr[iIntValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit >= runStart) {
                        sb2.append(str.charAt(runLimit));
                    }
                }
            } else {
                sb2.append((CharSequence) str, runStart, runLimit);
            }
        }
        return sb2.toString();
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.VirtualView
    void clearCache() {
        this.mCachedPath = null;
        super.clearCache();
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f10) {
        if (this.mContent == null) {
            clip(canvas, paint);
            drawGroup(canvas, paint, f10);
            return;
        }
        SVGLength sVGLength = this.mInlineSize;
        if (sVGLength != null && sVGLength.value != 0.0d) {
            if (setupFillPaint(paint, this.fillOpacity * f10)) {
                drawWrappedText(canvas, paint);
            }
            if (setupStrokePaint(paint, f10 * this.strokeOpacity)) {
                drawWrappedText(canvas, paint);
                return;
            }
            return;
        }
        int size = this.emoji.size();
        if (size > 0) {
            applyTextPropertiesToPaint(paint, getTextRootGlyphContext().getFont());
            for (int i10 = 0; i10 < size; i10++) {
                String str = this.emoji.get(i10);
                Matrix matrix = this.emojiTransforms.get(i10);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawText(str, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
        drawPath(canvas, paint, f10);
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mCachedPath;
        if (path != null) {
            return path;
        }
        if (this.mContent == null) {
            Path groupPath = getGroupPath(canvas, paint);
            this.mCachedPath = groupPath;
            return groupPath;
        }
        setupTextPath();
        pushGlyphContext();
        this.mCachedPath = getLinePath(visualToLogical(this.mContent), paint, canvas);
        popGlyphContext();
        return this.mCachedPath;
    }

    @Override // com.horcrux.svg.TextView
    double getSubtreeTextChunksTotalAdvance(Paint paint) {
        if (!Double.isNaN(this.cachedAdvance)) {
            return this.cachedAdvance;
        }
        String str = this.mContent;
        double subtreeTextChunksTotalAdvance = 0.0d;
        if (str == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (childAt instanceof TextView) {
                    subtreeTextChunksTotalAdvance += ((TextView) childAt).getSubtreeTextChunksTotalAdvance(paint);
                }
            }
            this.cachedAdvance = subtreeTextChunksTotalAdvance;
            return subtreeTextChunksTotalAdvance;
        }
        if (str.length() == 0) {
            this.cachedAdvance = 0.0d;
            return 0.0d;
        }
        FontData font = getTextRootGlyphContext().getFont();
        applyTextPropertiesToPaint(paint, font);
        applySpacingAndFeatures(paint, font);
        double dMeasureText = paint.measureText(str);
        this.cachedAdvance = dMeasureText;
        return dMeasureText;
    }

    @Override // com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    int hitTest(float[] fArr) {
        Region region;
        if (this.mContent == null) {
            return super.hitTest(fArr);
        }
        if (this.mPath != null && this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            this.mInvTransform.mapPoints(fArr2);
            int iRound = Math.round(fArr2[0]);
            int iRound2 = Math.round(fArr2[1]);
            initBounds();
            Region region2 = this.mRegion;
            if ((region2 != null && region2.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && region.contains(iRound, iRound2))) {
                if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        this.mCachedPath = null;
        super.invalidate();
    }

    public void setContent(String str) {
        this.mContent = str;
        invalidate();
    }
}
