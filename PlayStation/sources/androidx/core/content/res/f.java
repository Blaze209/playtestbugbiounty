package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: GradientColorInflaterCompat.java */
/* JADX INFO: loaded from: classes.dex */
final class f {
    private static a a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayQ = k.q(resources, theme, attributeSet, p265r0.h.f45519A);
        float fJ = k.j(typedArrayQ, xmlPullParser, "startX", p265r0.h.f45528J, 0.0f);
        float fJ2 = k.j(typedArrayQ, xmlPullParser, "startY", p265r0.h.f45529K, 0.0f);
        float fJ3 = k.j(typedArrayQ, xmlPullParser, "endX", p265r0.h.f45530L, 0.0f);
        float fJ4 = k.j(typedArrayQ, xmlPullParser, "endY", p265r0.h.f45531M, 0.0f);
        float fJ5 = k.j(typedArrayQ, xmlPullParser, "centerX", p265r0.h.f45523E, 0.0f);
        float fJ6 = k.j(typedArrayQ, xmlPullParser, "centerY", p265r0.h.f45524F, 0.0f);
        int iK = k.k(typedArrayQ, xmlPullParser, "type", p265r0.h.f45522D, 0);
        int iF = k.f(typedArrayQ, xmlPullParser, "startColor", p265r0.h.f45520B, 0);
        boolean zP = k.p(xmlPullParser, "centerColor");
        int iF2 = k.f(typedArrayQ, xmlPullParser, "centerColor", p265r0.h.f45527I, 0);
        int iF3 = k.f(typedArrayQ, xmlPullParser, "endColor", p265r0.h.f45521C, 0);
        int iK2 = k.k(typedArrayQ, xmlPullParser, "tileMode", p265r0.h.f45526H, 0);
        float fJ7 = k.j(typedArrayQ, xmlPullParser, "gradientRadius", p265r0.h.f45525G, 0.0f);
        typedArrayQ.recycle();
        a aVarA = a(c(resources, xmlPullParser, attributeSet, theme), iF, iF3, zP, iF2);
        if (iK != 1) {
            return iK != 2 ? new LinearGradient(fJ, fJ2, fJ3, fJ4, aVarA.f16150a, aVarA.f16151b, d(iK2)) : new SweepGradient(fJ5, fJ6, aVarA.f16150a, aVarA.f16151b);
        }
        if (fJ7 > 0.0f) {
            return new RadialGradient(fJ5, fJ6, fJ7, aVarA.f16150a, aVarA.f16151b, d(iK2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayQ = k.q(resources, theme, attributeSet, p265r0.h.f45532N);
                boolean zHasValue = typedArrayQ.hasValue(p265r0.h.f45533O);
                boolean zHasValue2 = typedArrayQ.hasValue(p265r0.h.f45534P);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayQ.getColor(p265r0.h.f45533O, 0);
                float f10 = typedArrayQ.getFloat(p265r0.h.f45534P, 0.0f);
                typedArrayQ.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: compiled from: GradientColorInflaterCompat.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f16150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f16151b;

        a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f16150a = new int[size];
            this.f16151b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f16150a[i10] = list.get(i10).intValue();
                this.f16151b[i10] = list2.get(i10).floatValue();
            }
        }

        a(int i10, int i11) {
            this.f16150a = new int[]{i10, i11};
            this.f16151b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f16150a = new int[]{i10, i11, i12};
            this.f16151b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
