package G3;

import A3.o;
import E3.k;
import E3.l;
import E3.m;
import F3.q;
import F3.u;
import K3.j;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p358x3.C3296k;
import p358x3.L;
import p358x3.T;
import p358x3.d0;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends G3.b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final StringBuilder f3086E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final RectF f3087F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Matrix f3088G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Paint f3089H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Paint f3090I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Map<D3.d, List<p388z3.d>> f3091J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p145j0.h<String> f3092K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final List<d> f3093L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final o f3094M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final L f3095N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final C3296k f3096O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private u f3097P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private A3.a<Integer, Integer> f3098Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private A3.a<Integer, Integer> f3099R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private A3.a<Integer, Integer> f3100S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private A3.a<Integer, Integer> f3101T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private A3.a<Float, Float> f3102U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private A3.a<Float, Float> f3103V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private A3.a<Float, Float> f3104W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private A3.a<Float, Float> f3105X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private A3.a<Integer, Integer> f3106Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private A3.a<Float, Float> f3107Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private A3.a<Typeface, Typeface> f3108a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private A3.a<Integer, Integer> f3109b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private A3.a<Integer, Integer> f3110c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private A3.a<Integer, Integer> f3111d0;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3114a;

        static {
            int[] iArr = new int[D3.b.a.values().length];
            f3114a = iArr;
            try {
                iArr[D3.b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3114a[D3.b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3114a[D3.b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    i(L l10, e eVar) {
        l lVar;
        l lVar2;
        E3.d dVar;
        l lVar3;
        E3.d dVar2;
        l lVar4;
        E3.d dVar3;
        m mVar;
        E3.d dVar4;
        m mVar2;
        E3.b bVar;
        m mVar3;
        E3.b bVar2;
        m mVar4;
        E3.a aVar;
        m mVar5;
        E3.a aVar2;
        super(l10, eVar);
        this.f3086E = new StringBuilder(2);
        this.f3087F = new RectF();
        this.f3088G = new Matrix();
        this.f3089H = new a(1);
        this.f3090I = new b(1);
        this.f3091J = new HashMap();
        this.f3092K = new p145j0.h<>();
        this.f3093L = new ArrayList();
        this.f3097P = u.INDEX;
        this.f3095N = l10;
        this.f3096O = eVar.c();
        o oVarJ = eVar.t().j();
        this.f3094M = oVarJ;
        oVarJ.a(this);
        i(oVarJ);
        k kVarU = eVar.u();
        if (kVarU != null && (mVar5 = kVarU.f2016a) != null && (aVar2 = mVar5.f2022a) != null) {
            A3.a<Integer, Integer> aVarJ = aVar2.j();
            this.f3098Q = aVarJ;
            aVarJ.a(this);
            i(this.f3098Q);
        }
        if (kVarU != null && (mVar4 = kVarU.f2016a) != null && (aVar = mVar4.f2023b) != null) {
            A3.a<Integer, Integer> aVarJ2 = aVar.j();
            this.f3100S = aVarJ2;
            aVarJ2.a(this);
            i(this.f3100S);
        }
        if (kVarU != null && (mVar3 = kVarU.f2016a) != null && (bVar2 = mVar3.f2024c) != null) {
            A3.d dVarJ = bVar2.j();
            this.f3102U = dVarJ;
            dVarJ.a(this);
            i(this.f3102U);
        }
        if (kVarU != null && (mVar2 = kVarU.f2016a) != null && (bVar = mVar2.f2025d) != null) {
            A3.d dVarJ2 = bVar.j();
            this.f3104W = dVarJ2;
            dVarJ2.a(this);
            i(this.f3104W);
        }
        if (kVarU != null && (mVar = kVarU.f2016a) != null && (dVar4 = mVar.f2026e) != null) {
            A3.a<Integer, Integer> aVarJ3 = dVar4.j();
            this.f3106Y = aVarJ3;
            aVarJ3.a(this);
            i(this.f3106Y);
        }
        if (kVarU != null && (lVar4 = kVarU.f2017b) != null && (dVar3 = lVar4.f2018a) != null) {
            A3.a<Integer, Integer> aVarJ4 = dVar3.j();
            this.f3109b0 = aVarJ4;
            aVarJ4.a(this);
            i(this.f3109b0);
        }
        if (kVarU != null && (lVar3 = kVarU.f2017b) != null && (dVar2 = lVar3.f2019b) != null) {
            A3.a<Integer, Integer> aVarJ5 = dVar2.j();
            this.f3110c0 = aVarJ5;
            aVarJ5.a(this);
            i(this.f3110c0);
        }
        if (kVarU != null && (lVar2 = kVarU.f2017b) != null && (dVar = lVar2.f2020c) != null) {
            A3.a<Integer, Integer> aVarJ6 = dVar.j();
            this.f3111d0 = aVarJ6;
            aVarJ6.a(this);
            i(this.f3111d0);
        }
        if (kVarU == null || (lVar = kVarU.f2017b) == null) {
            return;
        }
        this.f3097P = lVar.f2021d;
    }

    private String Q(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!f0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f3092K.e(j10)) {
            return this.f3092K.f(j10);
        }
        this.f3086E.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.f3086E.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.f3086E.toString();
        this.f3092K.i(j10, string);
        return string;
    }

    private void R(D3.b bVar, int i10, int i11) {
        A3.a<Integer, Integer> aVar = this.f3099R;
        if (aVar != null) {
            this.f3089H.setColor(aVar.h().intValue());
        } else if (this.f3098Q == null || !e0(i11)) {
            this.f3089H.setColor(bVar.f1566h);
        } else {
            this.f3089H.setColor(this.f3098Q.h().intValue());
        }
        A3.a<Integer, Integer> aVar2 = this.f3101T;
        if (aVar2 != null) {
            this.f3090I.setColor(aVar2.h().intValue());
        } else if (this.f3100S == null || !e0(i11)) {
            this.f3090I.setColor(bVar.f1567i);
        } else {
            this.f3090I.setColor(this.f3100S.h().intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.f3017x.h() == null ? 100 : this.f3017x.h().h().intValue();
        if (this.f3106Y != null && e0(i11)) {
            iIntValue = this.f3106Y.h().intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i10) / 255.0f);
        this.f3089H.setAlpha(iRound);
        this.f3090I.setAlpha(iRound);
        A3.a<Float, Float> aVar3 = this.f3103V;
        if (aVar3 != null) {
            this.f3090I.setStrokeWidth(aVar3.h().floatValue());
        } else if (this.f3102U == null || !e0(i11)) {
            this.f3090I.setStrokeWidth(bVar.f1568j * j.e());
        } else {
            this.f3090I.setStrokeWidth(this.f3102U.h().floatValue());
        }
    }

    private void S(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void T(D3.d dVar, float f10, D3.b bVar, Canvas canvas, int i10, int i11) {
        R(bVar, i11, i10);
        List<p388z3.d> listB0 = b0(dVar);
        for (int i12 = 0; i12 < listB0.size(); i12++) {
            Path pathM = listB0.get(i12).m();
            pathM.computeBounds(this.f3087F, false);
            this.f3088G.reset();
            this.f3088G.preTranslate(0.0f, (-bVar.f1565g) * j.e());
            this.f3088G.preScale(f10, f10);
            pathM.transform(this.f3088G);
            if (bVar.f1569k) {
                W(pathM, this.f3089H, canvas);
                W(pathM, this.f3090I, canvas);
            } else {
                W(pathM, this.f3090I, canvas);
                W(pathM, this.f3089H, canvas);
            }
        }
    }

    private void U(String str, D3.b bVar, Canvas canvas, int i10, int i11) {
        R(bVar, i11, i10);
        if (bVar.f1569k) {
            S(str, this.f3089H, canvas);
            S(str, this.f3090I, canvas);
        } else {
            S(str, this.f3090I, canvas);
            S(str, this.f3089H, canvas);
        }
    }

    private void V(String str, D3.b bVar, Canvas canvas, float f10, int i10, int i11) {
        int length = 0;
        while (length < str.length()) {
            String strQ = Q(str, length);
            U(strQ, bVar, canvas, i10 + length, i11);
            canvas.translate(this.f3089H.measureText(strQ) + f10, 0.0f);
            length += strQ.length();
        }
    }

    private void W(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void X(String str, D3.b bVar, D3.c cVar, Canvas canvas, float f10, float f11, float f12, int i10) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            D3.d dVarG = this.f3096O.c().g(D3.d.c(str.charAt(i11), cVar.a(), cVar.c()));
            if (dVarG != null) {
                T(dVarG, f11, bVar, canvas, i11, i10);
                canvas.translate((((float) dVarG.b()) * f11 * j.e()) + f12, 0.0f);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
    private void Y(D3.b bVar, D3.c cVar, Canvas canvas, int i10) {
        float fFloatValue;
        float fE;
        List<String> listC0;
        int size;
        int i11;
        int i12;
        int length;
        PointF pointF;
        float f10;
        List<d> listH0;
        int i13;
        d dVar;
        Typeface typefaceD0 = d0(cVar);
        if (typefaceD0 == null) {
            return;
        }
        String strC = bVar.f1559a;
        d0 d0VarA0 = this.f3095N.a0();
        if (d0VarA0 != null) {
            strC = d0VarA0.c(getName(), strC);
        }
        this.f3089H.setTypeface(typefaceD0);
        A3.a<Float, Float> aVar = this.f3107Z;
        float fFloatValue2 = aVar != null ? aVar.h().floatValue() : bVar.f1561c;
        this.f3089H.setTextSize(j.e() * fFloatValue2);
        this.f3090I.setTypeface(this.f3089H.getTypeface());
        this.f3090I.setTextSize(this.f3089H.getTextSize());
        float f11 = bVar.f1563e / 10.0f;
        A3.a<Float, Float> aVar2 = this.f3105X;
        if (aVar2 == null) {
            A3.a<Float, Float> aVar3 = this.f3104W;
            if (aVar3 != null) {
                fFloatValue = aVar3.h().floatValue();
            }
            fE = ((f11 * j.e()) * fFloatValue2) / 100.0f;
            listC0 = c0(strC);
            size = listC0.size();
            i11 = -1;
            length = 0;
            for (i12 = 0; i12 < size; i12++) {
                String str = listC0.get(i12);
                pointF = bVar.f1571m;
                if (pointF == null) {
                    f10 = 0.0f;
                } else {
                    f10 = pointF.x;
                }
                i13 = 0;
                for (listH0 = h0(str, f10, cVar, 0.0f, fE, false); i13 < listH0.size(); listH0 = listH0) {
                    dVar = listH0.get(i13);
                    i11++;
                    canvas.save();
                    if (g0(canvas, bVar, i11, dVar.f3116b)) {
                        V(dVar.f3115a, bVar, canvas, fE, length, i10);
                    }
                    length += dVar.f3115a.length();
                    canvas.restore();
                    i13++;
                }
            }
        }
        fFloatValue = aVar2.h().floatValue();
        f11 += fFloatValue;
        fE = ((f11 * j.e()) * fFloatValue2) / 100.0f;
        listC0 = c0(strC);
        size = listC0.size();
        i11 = -1;
        length = 0;
        while (i12 < size) {
            String str2 = listC0.get(i12);
            pointF = bVar.f1571m;
            if (pointF == null) {
                f10 = 0.0f;
            } else {
                f10 = pointF.x;
            }
            i13 = 0;
            while (i13 < listH0.size()) {
                dVar = listH0.get(i13);
                i11++;
                canvas.save();
                if (g0(canvas, bVar, i11, dVar.f3116b)) {
                    V(dVar.f3115a, bVar, canvas, fE, length, i10);
                }
                length += dVar.f3115a.length();
                canvas.restore();
                i13++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    private void Z(D3.b bVar, Matrix matrix, D3.c cVar, Canvas canvas, int i10) {
        float fFloatValue;
        float f10;
        int i11;
        int i12;
        PointF pointF;
        float f11;
        List<d> listH0;
        int i13;
        d dVar;
        int i14;
        A3.a<Float, Float> aVar = this.f3107Z;
        float fFloatValue2 = (aVar != null ? aVar.h().floatValue() : bVar.f1561c) / 100.0f;
        float fG = j.g(matrix);
        List<String> listC0 = c0(bVar.f1559a);
        int size = listC0.size();
        float f12 = bVar.f1563e / 10.0f;
        A3.a<Float, Float> aVar2 = this.f3105X;
        if (aVar2 == null) {
            A3.a<Float, Float> aVar3 = this.f3104W;
            if (aVar3 != null) {
                fFloatValue = aVar3.h().floatValue();
            }
            f10 = f12;
            i11 = -1;
            i12 = 0;
            while (i12 < size) {
                String str = listC0.get(i12);
                pointF = bVar.f1571m;
                if (pointF == null) {
                    f11 = 0.0f;
                } else {
                    f11 = pointF.x;
                }
                listH0 = h0(str, f11, cVar, fFloatValue2, f10, true);
                i13 = 0;
                while (i13 < listH0.size()) {
                    dVar = listH0.get(i13);
                    i14 = i11 + 1;
                    canvas.save();
                    if (g0(canvas, bVar, i14, dVar.f3116b)) {
                        X(dVar.f3115a, bVar, cVar, canvas, fG, fFloatValue2, f10, i10);
                    }
                    canvas.restore();
                    i13++;
                    listH0 = listH0;
                    i11 = i14;
                    i12 = i12;
                }
                i12++;
            }
        }
        fFloatValue = aVar2.h().floatValue();
        f12 += fFloatValue;
        f10 = f12;
        i11 = -1;
        i12 = 0;
        while (i12 < size) {
            String str2 = listC0.get(i12);
            pointF = bVar.f1571m;
            if (pointF == null) {
                f11 = 0.0f;
            } else {
                f11 = pointF.x;
            }
            listH0 = h0(str2, f11, cVar, fFloatValue2, f10, true);
            i13 = 0;
            while (i13 < listH0.size()) {
                dVar = listH0.get(i13);
                i14 = i11 + 1;
                canvas.save();
                if (g0(canvas, bVar, i14, dVar.f3116b)) {
                    X(dVar.f3115a, bVar, cVar, canvas, fG, fFloatValue2, f10, i10);
                }
                canvas.restore();
                i13++;
                listH0 = listH0;
                i11 = i14;
                i12 = i12;
            }
            i12++;
        }
    }

    private d a0(int i10) {
        for (int size = this.f3093L.size(); size < i10; size++) {
            this.f3093L.add(new d(null));
        }
        return this.f3093L.get(i10 - 1);
    }

    private List<p388z3.d> b0(D3.d dVar) {
        if (this.f3091J.containsKey(dVar)) {
            return this.f3091J.get(dVar);
        }
        List<q> listA = dVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new p388z3.d(this.f3095N, this, listA.get(i10), this.f3096O));
        }
        this.f3091J.put(dVar, arrayList);
        return arrayList;
    }

    private List<String> c0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private Typeface d0(D3.c cVar) {
        Typeface typefaceH;
        A3.a<Typeface, Typeface> aVar = this.f3108a0;
        if (aVar != null && (typefaceH = aVar.h()) != null) {
            return typefaceH;
        }
        Typeface typefaceB0 = this.f3095N.b0(cVar);
        return typefaceB0 != null ? typefaceB0 : cVar.d();
    }

    private boolean e0(int i10) {
        int length = this.f3094M.h().f1559a.length();
        A3.a<Integer, Integer> aVar = this.f3109b0;
        if (aVar == null || this.f3110c0 == null) {
            return true;
        }
        int iMin = Math.min(aVar.h().intValue(), this.f3110c0.h().intValue());
        int iMax = Math.max(this.f3109b0.h().intValue(), this.f3110c0.h().intValue());
        A3.a<Integer, Integer> aVar2 = this.f3111d0;
        if (aVar2 != null) {
            int iIntValue = aVar2.h().intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.f3097P == u.INDEX) {
            return i10 >= iMin && i10 < iMax;
        }
        float f10 = (i10 / length) * 100.0f;
        return f10 >= ((float) iMin) && f10 < ((float) iMax);
    }

    private boolean f0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    private boolean g0(Canvas canvas, D3.b bVar, int i10, float f10) {
        PointF pointF = bVar.f1570l;
        PointF pointF2 = bVar.f1571m;
        float fE = j.e();
        float f11 = (i10 * bVar.f1564f * fE) + (pointF == null ? 0.0f : (bVar.f1564f * fE) + pointF.y);
        if (this.f3095N.H() && pointF2 != null && pointF != null && f11 >= pointF.y + pointF2.y + bVar.f1561c) {
            return false;
        }
        float f12 = pointF == null ? 0.0f : pointF.x;
        float f13 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = c.f3114a[bVar.f1562d.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f11);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f11);
        } else if (i11 == 3) {
            canvas.translate((f12 + (f13 / 2.0f)) - (f10 / 2.0f), f11);
        }
        return true;
    }

    private List<d> h0(String str, float f10, D3.c cVar, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                D3.d dVarG = this.f3096O.c().g(D3.d.c(cCharAt, cVar.a(), cVar.c()));
                if (dVarG != null) {
                    fMeasureText = ((float) dVarG.b()) * f11 * j.e();
                }
            } else {
                fMeasureText = this.f3089H.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = fMeasureText + f12;
            if (cCharAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = f16;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > 0.0f && f13 >= f10 && cCharAt != ' ') {
                i10++;
                d dVarA0 = a0(i10);
                if (i12 == i11) {
                    String strSubstring = str.substring(i11, i13);
                    String strTrim = strSubstring.trim();
                    dVarA0.c(strTrim, (f13 - f16) - ((strTrim.length() - strSubstring.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i11, i12 - 1);
                    String strTrim2 = strSubstring2.trim();
                    dVarA0.c(strTrim2, ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            a0(i10).c(str.substring(i11), f13);
        }
        return this.f3093L.subList(0, i10);
    }

    @Override // G3.b, D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == T.f49310a) {
            A3.a<Integer, Integer> aVar = this.f3099R;
            if (aVar != null) {
                I(aVar);
            }
            if (cVar == null) {
                this.f3099R = null;
                return;
            }
            A3.q qVar = new A3.q(cVar);
            this.f3099R = qVar;
            qVar.a(this);
            i(this.f3099R);
            return;
        }
        if (t10 == T.f49311b) {
            A3.a<Integer, Integer> aVar2 = this.f3101T;
            if (aVar2 != null) {
                I(aVar2);
            }
            if (cVar == null) {
                this.f3101T = null;
                return;
            }
            A3.q qVar2 = new A3.q(cVar);
            this.f3101T = qVar2;
            qVar2.a(this);
            i(this.f3101T);
            return;
        }
        if (t10 == T.f49328s) {
            A3.a<Float, Float> aVar3 = this.f3103V;
            if (aVar3 != null) {
                I(aVar3);
            }
            if (cVar == null) {
                this.f3103V = null;
                return;
            }
            A3.q qVar3 = new A3.q(cVar);
            this.f3103V = qVar3;
            qVar3.a(this);
            i(this.f3103V);
            return;
        }
        if (t10 == T.f49329t) {
            A3.a<Float, Float> aVar4 = this.f3105X;
            if (aVar4 != null) {
                I(aVar4);
            }
            if (cVar == null) {
                this.f3105X = null;
                return;
            }
            A3.q qVar4 = new A3.q(cVar);
            this.f3105X = qVar4;
            qVar4.a(this);
            i(this.f3105X);
            return;
        }
        if (t10 == T.f49299F) {
            A3.a<Float, Float> aVar5 = this.f3107Z;
            if (aVar5 != null) {
                I(aVar5);
            }
            if (cVar == null) {
                this.f3107Z = null;
                return;
            }
            A3.q qVar5 = new A3.q(cVar);
            this.f3107Z = qVar5;
            qVar5.a(this);
            i(this.f3107Z);
            return;
        }
        if (t10 != T.f49306M) {
            if (t10 == T.f49308O) {
                this.f3094M.r(cVar);
                return;
            }
            return;
        }
        A3.a<Typeface, Typeface> aVar6 = this.f3108a0;
        if (aVar6 != null) {
            I(aVar6);
        }
        if (cVar == null) {
            this.f3108a0 = null;
            return;
        }
        A3.q qVar6 = new A3.q(cVar);
        this.f3108a0 = qVar6;
        qVar6.a(this);
        i(this.f3108a0);
    }

    @Override // G3.b, p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.f3096O.b().width(), this.f3096O.b().height());
    }

    @Override // G3.b
    void u(Canvas canvas, Matrix matrix, int i10) {
        D3.b bVarH = this.f3094M.h();
        D3.c cVar = this.f3096O.g().get(bVarH.f1560b);
        if (cVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        R(bVarH, i10, 0);
        if (this.f3095N.k1()) {
            Z(bVarH, matrix, cVar, canvas, i10);
        } else {
            Y(bVarH, cVar, canvas, i10);
        }
        canvas.restore();
    }

    /* JADX INFO: compiled from: TextLayer.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f3116b;

        private d() {
            this.f3115a = "";
            this.f3116b = 0.0f;
        }

        void c(String str, float f10) {
            this.f3115a = str;
            this.f3116b = f10;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }
}
