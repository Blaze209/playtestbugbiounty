package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class TextLayoutAlgorithm {

    /* JADX INFO: renamed from: com.horcrux.svg.TextLayoutAlgorithm$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor;

        static {
            int[] iArr = new int[TextProperties.TextAnchor.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = iArr;
            try {
                iArr[TextProperties.TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.horcrux.svg.TextLayoutAlgorithm$1CharacterPositioningResolver, reason: invalid class name */
    class C1CharacterPositioningResolver {
        private int global;
        private boolean horizontal;
        private boolean in_text_path;
        private String[] resolve_dx;
        private String[] resolve_dy;
        private String[] resolve_x;
        private String[] resolve_y;
        private CharacterInformation[] result;

        private void resolveCharacterPositioning(TextView textView) {
            boolean z10 = false;
            if (textView.getClass() != TextView.class && textView.getClass() != TSpanView.class) {
                if (textView.getClass() == TextPathView.class) {
                    this.result[this.global].anchoredChunk = true;
                    this.in_text_path = true;
                    for (int i10 = 0; i10 < textView.getChildCount(); i10++) {
                        resolveCharacterPositioning((TextView) textView.getChildAt(i10));
                    }
                    if (textView instanceof TextPathView) {
                        this.in_text_path = false;
                        return;
                    }
                    return;
                }
                return;
            }
            int i11 = this.global;
            String[] strArr = new String[0];
            String[] strArr2 = new String[0];
            String[] strArr3 = new String[0];
            String[] strArr4 = new String[0];
            double[] dArr = new double[0];
            int iMax = !this.in_text_path ? Math.max(0, 0) : 0;
            String str = ((TSpanView) textView).mContent;
            int length = str == null ? 0 : str.length();
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                CharacterInformation[] characterInformationArr = this.result;
                int i14 = i11 + i12;
                CharacterInformation characterInformation = characterInformationArr[i14];
                if (characterInformation.addressable) {
                    characterInformation.anchoredChunk = i13 < iMax ? true : z10;
                    if (i13 < 0) {
                        this.resolve_x[i14] = strArr[i13];
                    }
                    boolean z11 = this.in_text_path;
                    if (z11 && !this.horizontal) {
                        this.resolve_x[i11] = "";
                    }
                    if (i13 < 0) {
                        this.resolve_y[i14] = strArr2[i13];
                    }
                    if (z11 && this.horizontal) {
                        this.resolve_y[i11] = "";
                    }
                    if (i13 < 0) {
                        this.resolve_dx[i14] = strArr3[i13];
                    }
                    if (i13 < 0) {
                        this.resolve_dy[i14] = strArr4[i13];
                    }
                    if (i13 < 0) {
                        characterInformationArr[i14].rotate = dArr[i13];
                    }
                }
                i13++;
                i12++;
                z10 = false;
            }
        }

        private C1CharacterPositioningResolver(CharacterInformation[] characterInformationArr, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
            this.global = 0;
            this.horizontal = true;
            this.in_text_path = false;
            this.result = characterInformationArr;
            this.resolve_x = strArr;
            this.resolve_y = strArr2;
            this.resolve_dx = strArr3;
            this.resolve_dy = strArr4;
        }
    }

    class CharacterInformation {
        double advance;
        char character;
        TextView element;
        int index;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        double f29146x = 0.0d;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        double f29147y = 0.0d;
        double rotate = 0.0d;
        boolean hidden = false;
        boolean middle = false;
        boolean resolved = false;
        boolean xSpecified = false;
        boolean ySpecified = false;
        boolean addressable = true;
        boolean anchoredChunk = false;
        boolean rotateSpecified = false;
        boolean firstCharacterInResolvedDescendant = false;

        CharacterInformation(int i10, char c10) {
            this.index = i10;
            this.character = c10;
        }
    }

    class LayoutInput {
        boolean horizontal;
        TextView text;

        LayoutInput() {
        }
    }

    TextLayoutAlgorithm() {
    }

    private void getSubTreeTypographicCharacterPositions(ArrayList<TextPathView> arrayList, ArrayList<TextView> arrayList2, StringBuilder sb2, View view, TextPathView textPathView) {
        int i10 = 0;
        if (!(view instanceof TSpanView)) {
            if (view instanceof TextPathView) {
                textPathView = (TextPathView) view;
            }
            while (i10 < textPathView.getChildCount()) {
                getSubTreeTypographicCharacterPositions(arrayList, arrayList2, sb2, textPathView.getChildAt(i10), textPathView);
                i10++;
            }
            return;
        }
        TSpanView tSpanView = (TSpanView) view;
        String str = tSpanView.mContent;
        if (str == null) {
            while (i10 < tSpanView.getChildCount()) {
                getSubTreeTypographicCharacterPositions(arrayList, arrayList2, sb2, tSpanView.getChildAt(i10), textPathView);
                i10++;
            }
        } else {
            while (i10 < str.length()) {
                arrayList2.add(tSpanView);
                arrayList.add(textPathView);
                i10++;
            }
            sb2.append(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0289  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0190  */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x0197  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01aa A[LOOP:6: B:80:0x01a8->B:81:0x01aa, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.horcrux.svg.TextPathView] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.horcrux.svg.TextLayoutAlgorithm$1TextLengthResolver] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.horcrux.svg.TextLayoutAlgorithm] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.Canvas, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v5 */
    CharacterInformation[] layoutText(LayoutInput layoutInput) {
        int i10;
        boolean z10;
        ArrayList arrayList;
        ?? r25;
        int i11;
        boolean z11;
        Object obj;
        Path path;
        ?? r26;
        char c10;
        double d10;
        double d11;
        ArrayList arrayList2;
        double dMax;
        int i12;
        double d12;
        int i13;
        int i14;
        boolean z12 = true;
        TextView textView = layoutInput.text;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        getSubTreeTypographicCharacterPositions(arrayList4, arrayList3, sb2, textView, null);
        char[] charArray = sb2.toString().toCharArray();
        int length = charArray.length;
        final CharacterInformation[] characterInformationArr = new CharacterInformation[length];
        for (int i15 = 0; i15 < length; i15++) {
            characterInformationArr[i15] = new CharacterInformation(i15, charArray[i15]);
        }
        if (length == 0) {
            return characterInformationArr;
        }
        PointF[] pointFArr = new PointF[length];
        for (int i16 = 0; i16 < length; i16++) {
            pointFArr[i16] = new PointF(0.0f, 0.0f);
        }
        int i17 = 0;
        while (i17 < length) {
            CharacterInformation characterInformation = characterInformationArr[i17];
            characterInformation.addressable = true;
            characterInformation.middle = false;
            characterInformation.anchoredChunk = i17 == 0;
            pointFArr[i17].set(0.0f, 0.0f);
            i17++;
        }
        String[] strArr = new String[length];
        String[] strArr2 = new String[length];
        new C1CharacterPositioningResolver(characterInformationArr, strArr, strArr2, new String[length], new String[length]);
        PointF pointF = new PointF(0.0f, 0.0f);
        for (int i18 = 0; i18 < length; i18++) {
            if (strArr[i18].equals("")) {
                strArr[i18] = "0";
            }
            if (strArr2[i18].equals("")) {
                strArr2[i18] = "0";
            }
            pointF.x += Float.parseFloat(strArr[i18]);
            float f10 = pointF.y + Float.parseFloat(strArr2[i18]);
            pointF.y = f10;
            CharacterInformation characterInformation2 = characterInformationArr[i18];
            PointF pointF2 = pointFArr[i18];
            characterInformation2.f29146x = pointF2.x + pointF.x;
            characterInformation2.f29147y = pointF2.y + f10;
        }
        new Object() { // from class: com.horcrux.svg.TextLayoutAlgorithm.1TextLengthResolver
            int global;

            /* JADX INFO: Access modifiers changed from: private */
            public void resolveTextLength(TextView textView2) {
                Class<?> cls = textView2.getClass();
                boolean z13 = textView2.mTextLength != null;
                if (cls == TSpanView.class && z13) {
                    TSpanView tSpanView = (TSpanView) textView2;
                    String str = tSpanView.mContent;
                    int i19 = this.global;
                    int length2 = (str == null ? 0 : str.length()) + i19;
                    double dMax2 = Double.NEGATIVE_INFINITY;
                    int i20 = i19;
                    double dMin = Double.POSITIVE_INFINITY;
                    while (i20 <= length2) {
                        CharacterInformation[] characterInformationArr2 = characterInformationArr;
                        CharacterInformation characterInformation3 = characterInformationArr2[i19];
                        if (characterInformation3.addressable) {
                            char c11 = characterInformation3.character;
                            if (c11 == '\n' || c11 == '\r') {
                                return;
                            }
                            CharacterInformation characterInformation4 = characterInformationArr2[i20];
                            double d13 = characterInformation4.f29146x;
                            double d14 = characterInformation4.advance + d13;
                            dMin = Math.min(dMin, Math.min(d13, d14));
                            dMax2 = Math.max(dMax2, Math.max(d13, d14));
                        }
                        i20++;
                        i19 = i19;
                    }
                    int i21 = i19;
                    if (dMin != Double.POSITIVE_INFINITY) {
                        double d15 = textView2.mTextLength.value - (dMax2 - dMin);
                        int length3 = 0;
                        int i22 = 0;
                        for (int i23 = 0; i23 < textView2.getChildCount(); i23++) {
                            if (((TextPathView) textView2.getChildAt(i23)).mTextLength == null) {
                                String str2 = tSpanView.mContent;
                                length3 += str2 == null ? 0 : str2.length();
                            } else {
                                characterInformationArr[length3].firstCharacterInResolvedDescendant = true;
                                i22++;
                            }
                        }
                        double d16 = d15 / ((double) (length3 + (i22 - 1)));
                        double d17 = 0.0d;
                        for (int i24 = i21; i24 <= length2; i24++) {
                            CharacterInformation characterInformation5 = characterInformationArr[i24];
                            characterInformation5.f29146x += d17;
                            if (!characterInformation5.middle && (!characterInformation5.resolved || characterInformation5.firstCharacterInResolvedDescendant)) {
                                d17 += d16;
                            }
                        }
                    }
                }
            }
        }.resolveTextLength(textView);
        pointF.set(0.0f, 0.0f);
        int i19 = 1;
        while (i19 < length) {
            String str = strArr[i19];
            if (str != null) {
                pointF.x = (float) (Double.parseDouble(str) - characterInformationArr[i19].f29146x);
            }
            String str2 = strArr2[i19];
            if (str2 != null) {
                pointF.y = (float) (Double.parseDouble(str2) - characterInformationArr[i19].f29147y);
            }
            CharacterInformation characterInformation3 = characterInformationArr[i19];
            characterInformation3.f29146x += (double) pointF.x;
            characterInformation3.f29147y += (double) pointF.y;
            if (characterInformation3.middle && characterInformation3.anchoredChunk) {
                characterInformation3.anchoredChunk = false;
            }
            i19++;
            if (i19 < length) {
                characterInformationArr[i19].anchoredChunk = true;
            }
        }
        int i20 = 0;
        int i21 = 0;
        double dMin = Double.POSITIVE_INFINITY;
        double d13 = Double.NEGATIVE_INFINITY;
        double d14 = Double.POSITIVE_INFINITY;
        double d15 = Double.NEGATIVE_INFINITY;
        while (i20 < length) {
            CharacterInformation characterInformation4 = characterInformationArr[i20];
            if (characterInformation4.addressable) {
                if (characterInformation4.anchoredChunk) {
                    d14 = dMin;
                    d15 = d13;
                    dMin = Double.POSITIVE_INFINITY;
                    d11 = Double.NEGATIVE_INFINITY;
                } else {
                    d11 = d13;
                }
                arrayList2 = arrayList4;
                double d16 = characterInformation4.f29146x;
                double d17 = characterInformation4.advance + d16;
                dMin = Math.min(dMin, Math.min(d16, d17));
                dMax = Math.max(d11, Math.max(d16, d17));
                if (i20 > 0 && characterInformationArr[i20].anchoredChunk) {
                    if (d14 != Double.POSITIVE_INFINITY) {
                        TextProperties.TextAnchor textAnchor = TextProperties.TextAnchor.start;
                        TextProperties.Direction direction = TextProperties.Direction.ltr;
                        i12 = length - 1;
                        if (i20 == i12) {
                            d15 = dMax;
                            d14 = dMin;
                        }
                        d12 = characterInformationArr[i21].f29146x;
                        i13 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
                        if (i13 != 1) {
                            d12 -= d14;
                        } else if (i13 != 2) {
                            d12 -= (d14 + d15) / 2.0d;
                        } else if (i13 == 3) {
                            d12 -= d15;
                        }
                        if (i20 == i12) {
                            i14 = i20;
                        } else {
                            i14 = i20 - 1;
                        }
                        while (i21 <= i14) {
                            characterInformationArr[i21].f29146x += d12;
                            i21++;
                        }
                        i21 = i20;
                    }
                }
                if (i20 == length - 1) {
                    TextProperties.TextAnchor textAnchor2 = TextProperties.TextAnchor.start;
                    TextProperties.Direction direction2 = TextProperties.Direction.ltr;
                    i12 = length - 1;
                    if (i20 == i12) {
                        d15 = dMax;
                        d14 = dMin;
                    }
                    d12 = characterInformationArr[i21].f29146x;
                    i13 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor2.ordinal()];
                    if (i13 != 1) {
                        d12 -= d14;
                    } else if (i13 != 2) {
                        d12 -= (d14 + d15) / 2.0d;
                    } else if (i13 == 3) {
                        d12 -= d15;
                    }
                    if (i20 == i12) {
                        i14 = i20;
                    } else {
                        i14 = i20 - 1;
                    }
                    while (i21 <= i14) {
                        characterInformationArr[i21].f29146x += d12;
                        i21++;
                    }
                    i21 = i20;
                }
            } else {
                dMax = d13;
                arrayList2 = arrayList4;
            }
            i20++;
            arrayList4 = arrayList2;
            d13 = dMax;
        }
        ArrayList arrayList5 = arrayList4;
        PointF pointF3 = new PointF(0.0f, 0.0f);
        PathMeasure pathMeasure = new PathMeasure();
        ?? r10 = 0;
        Path path2 = null;
        int i22 = 0;
        boolean z13 = false;
        boolean z14 = false;
        while (i22 < length) {
            ArrayList arrayList6 = arrayList5;
            ?? r11 = (TextPathView) arrayList6.get(i22);
            if (r11 == 0 || !characterInformationArr[i22].addressable) {
                i10 = i22;
                z10 = z14;
                arrayList = arrayList6;
                r25 = r11;
                i11 = length;
                z11 = z13;
            } else {
                Path textPath = r11.getTextPath(r10, r10);
                CharacterInformation characterInformation5 = characterInformationArr[i22];
                if (characterInformation5.middle) {
                    i10 = i22;
                    z10 = z14;
                    path = textPath;
                    arrayList = arrayList6;
                    r26 = r11;
                    i11 = length;
                    CharacterInformation characterInformation6 = characterInformationArr[i10 - 1];
                    characterInformation5.f29146x = characterInformation6.f29146x;
                    characterInformation5.f29147y = characterInformation6.f29147y;
                    characterInformation5.rotate = characterInformation6.rotate;
                } else {
                    r11.getSide();
                    TextProperties.TextPathSide textPathSide = TextProperties.TextPathSide.left;
                    pathMeasure.setPath(textPath, false);
                    double length2 = pathMeasure.getLength();
                    arrayList = arrayList6;
                    double d18 = r11.getStartOffset().value;
                    CharacterInformation characterInformation7 = characterInformationArr[i22];
                    i10 = i22;
                    double d19 = characterInformation7.advance;
                    z10 = z14;
                    path = textPath;
                    double d20 = characterInformation7.f29146x;
                    ?? r27 = r11;
                    i11 = length;
                    double d21 = characterInformation7.f29147y;
                    double d22 = characterInformation7.rotate;
                    double d23 = d20 + (d19 / 2.0d) + d18;
                    if (!pathMeasure.isClosed() && (d23 < 0.0d || d23 > length2)) {
                        characterInformationArr[i10].hidden = true;
                    }
                    if (pathMeasure.isClosed()) {
                        TextProperties.TextAnchor textAnchor3 = TextProperties.TextAnchor.start;
                        TextProperties.Direction direction3 = TextProperties.Direction.ltr;
                        double d24 = characterInformationArr[i21].f29146x;
                        int i23 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor3.ordinal()];
                        if (i23 == 1) {
                            c10 = 1;
                            if (d23 < 0.0d || d23 > length2) {
                                characterInformationArr[i10].hidden = true;
                            }
                        } else if (i23 != 2) {
                            if (i23 == 3 && (d23 < (-length2) || d23 > 0.0d)) {
                                characterInformationArr[i10].hidden = true;
                                c10 = 1;
                            }
                        } else if (d23 < (-length2) / 2.0d || d23 > length2 / 2.0d) {
                            c10 = 1;
                            characterInformationArr[i10].hidden = true;
                        }
                        d10 = d23 % length2;
                        r26 = r27;
                        if (!characterInformationArr[i10].hidden) {
                            float[] fArr = new float[2];
                            pathMeasure.getPosTan((float) d10, new float[2], fArr);
                            double dAtan2 = Math.atan2(fArr[c10], fArr[0]) * 57.29577951308232d;
                            double d25 = 90.0d + dAtan2;
                            Math.cos(d25);
                            Math.sin(d25);
                            characterInformationArr[i10].rotate += dAtan2;
                            r26 = r27;
                        }
                    }
                    c10 = 1;
                    d10 = d23 % length2;
                    r26 = r27;
                    if (!characterInformationArr[i10].hidden) {
                        float[] fArr2 = new float[2];
                        pathMeasure.getPosTan((float) d10, new float[2], fArr2);
                        double dAtan3 = Math.atan2(fArr2[c10], fArr2[0]) * 57.29577951308232d;
                        double d26 = 90.0d + dAtan3;
                        Math.cos(d26);
                        Math.sin(d26);
                        characterInformationArr[i10].rotate += dAtan3;
                        r26 = r27;
                    }
                }
                path2 = path;
                z11 = true;
                r25 = r26;
            }
            if (r25 == 0 && characterInformationArr[i10].addressable) {
                if (z11) {
                    pathMeasure.setPath(path2, false);
                    float[] fArr3 = new float[2];
                    obj = null;
                    pathMeasure.getPosTan(pathMeasure.getLength(), fArr3, null);
                    pointF3.set(fArr3[0], fArr3[1]);
                    z11 = false;
                    z14 = true;
                } else {
                    obj = null;
                    z14 = z10;
                }
                if (z14) {
                    CharacterInformation characterInformation8 = characterInformationArr[i10];
                    if (characterInformation8.anchoredChunk) {
                        z14 = false;
                    } else {
                        characterInformation8.f29146x += (double) pointF3.x;
                        characterInformation8.f29147y += (double) pointF3.y;
                    }
                }
                z11 = z11;
            } else {
                obj = null;
                z14 = z10;
            }
            z12 = true;
            z13 = z11;
            r10 = obj;
            i22 = i10 + 1;
            arrayList5 = arrayList;
            length = i11;
        }
        return characterInformationArr;
    }
}
