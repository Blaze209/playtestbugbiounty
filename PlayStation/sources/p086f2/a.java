package p086f2;

import T8.AbstractC1093y;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import java.util.ArrayList;
import java.util.List;
import p037c1.B;
import p037c1.C;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p054d2.r;

/* JADX INFO: compiled from: DvbParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f32483h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f32484i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f32485j = {0, 17, JsonWriter.QUOTE, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f32486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f32487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f32488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f32489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0395a f32490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f32491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f32492g;

    /* JADX INFO: renamed from: f2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DvbParser.java */
    private static final class C0395a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f32494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f32495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f32496d;

        public C0395a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f32493a = i10;
            this.f32494b = iArr;
            this.f32495c = iArr2;
            this.f32496d = iArr3;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32501e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32502f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f32497a = i10;
            this.f32498b = i11;
            this.f32499c = i12;
            this.f32500d = i13;
            this.f32501e = i14;
            this.f32502f = i15;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f32504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f32505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f32506d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f32503a = i10;
            this.f32504b = z10;
            this.f32505c = bArr;
            this.f32506d = bArr2;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f32510d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f32507a = i10;
            this.f32508b = i11;
            this.f32509c = i12;
            this.f32510d = sparseArray;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32512b;

        public e(int i10, int i11) {
            this.f32511a = i10;
            this.f32512b = i11;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f32514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f32519g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f32520h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f32521i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f32522j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f32523k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f32513a = i10;
            this.f32514b = z10;
            this.f32515c = i11;
            this.f32516d = i12;
            this.f32517e = i13;
            this.f32518f = i14;
            this.f32519g = i15;
            this.f32520h = i16;
            this.f32521i = i17;
            this.f32522j = i18;
            this.f32523k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.f32523k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f32523k.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
            }
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32529f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f32524a = i10;
            this.f32525b = i11;
            this.f32526c = i12;
            this.f32527d = i13;
            this.f32528e = i14;
            this.f32529f = i15;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f32532c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<C0395a> f32533d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f32534e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<C0395a> f32535f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f32536g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f32537h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f32538i;

        public h(int i10, int i11) {
            this.f32530a = i10;
            this.f32531b = i11;
        }

        public void a() {
            this.f32532c.clear();
            this.f32533d.clear();
            this.f32534e.clear();
            this.f32535f.clear();
            this.f32536g.clear();
            this.f32537h = null;
            this.f32538i = null;
        }
    }

    public a(List<byte[]> list) {
        C c10 = new C(list.get(0));
        int iN = c10.N();
        int iN2 = c10.N();
        Paint paint = new Paint();
        this.f32486a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f32487b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f32488c = new Canvas();
        this.f32489d = new b(719, 575, 0, 719, 0, 575);
        this.f32490e = new C0395a(0, e(), f(), g());
        this.f32491f = new h(iN, iN2);
    }

    private static byte[] d(int i10, int i11, B b10) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) b10.h(i11);
        }
        return bArr;
    }

    private static int[] e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = h(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = h(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] g() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = h(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = h(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = h(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = h(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = h(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int h(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int i(B b10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        int i13 = i10;
        boolean z10 = false;
        while (true) {
            int iH3 = b10.h(2);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else {
                if (b10.g()) {
                    iH = b10.h(3) + 3;
                    iH2 = b10.h(2);
                } else {
                    if (b10.g()) {
                        i12 = 1;
                    } else {
                        int iH4 = b10.h(2);
                        if (iH4 == 0) {
                            z10 = true;
                        } else if (iH4 == 1) {
                            i12 = 2;
                        } else if (iH4 == 2) {
                            iH = b10.h(4) + 12;
                            iH2 = b10.h(2);
                        } else if (iH4 != 3) {
                            z10 = z10;
                        } else {
                            iH = b10.h(8) + 29;
                            iH2 = b10.h(2);
                        }
                        iH3 = 0;
                        i12 = 0;
                    }
                    iH3 = 0;
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i13, i11, i13 + i12, i11 + 1, paint);
            }
            i13 += i12;
            if (z10) {
                return i13;
            }
            z10 = z10;
        }
    }

    private static int j(B b10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        int i13 = i10;
        boolean z10 = false;
        while (true) {
            int iH3 = b10.h(4);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else if (b10.g()) {
                if (b10.g()) {
                    int iH4 = b10.h(2);
                    if (iH4 == 0) {
                        i12 = 1;
                    } else if (iH4 == 1) {
                        i12 = 2;
                    } else if (iH4 == 2) {
                        iH = b10.h(4) + 9;
                        iH2 = b10.h(4);
                    } else if (iH4 != 3) {
                        z10 = z10;
                        iH3 = 0;
                        i12 = 0;
                    } else {
                        iH = b10.h(8) + 25;
                        iH2 = b10.h(4);
                    }
                    iH3 = 0;
                } else {
                    iH = b10.h(2) + 4;
                    iH2 = b10.h(4);
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            } else {
                int iH5 = b10.h(3);
                if (iH5 != 0) {
                    i12 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z10 = true;
                    iH3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i13, i11, i13 + i12, i11 + 1, paint);
            }
            i13 += i12;
            if (z10) {
                return i13;
            }
            z10 = z10;
        }
    }

    private static int k(B b10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int iH;
        int i12 = i10;
        boolean z11 = false;
        while (true) {
            int iH2 = b10.h(8);
            if (iH2 != 0) {
                z10 = z11;
                iH = 1;
            } else if (b10.g()) {
                z10 = z11;
                iH = b10.h(7);
                iH2 = b10.h(8);
            } else {
                int iH3 = b10.h(7);
                if (iH3 != 0) {
                    z10 = z11;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z10 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i12, i11, i12 + iH, i11 + 1, paint);
            }
            i12 += iH;
            if (z10) {
                return i12;
            }
            z11 = z10;
        }
    }

    private static void l(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        B b10 = new B(bArr);
        int i13 = i11;
        int i14 = i12;
        byte[] bArrD = null;
        byte[] bArrD2 = null;
        byte[] bArrD3 = null;
        while (b10.b() != 0) {
            int iH = b10.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        if (i10 != 3) {
                            if (i10 == 2) {
                                bArr3 = bArrD3 == null ? f32483h : bArrD3;
                            } else {
                                bArr2 = null;
                            }
                            i13 = i(b10, iArr, bArr2, i13, i14, paint, canvas);
                            b10.c();
                        } else {
                            bArr3 = bArrD == null ? f32484i : bArrD;
                        }
                        bArr2 = bArr3;
                        i13 = i(b10, iArr, bArr2, i13, i14, paint, canvas);
                        b10.c();
                        break;
                    case 17:
                        i13 = j(b10, iArr, i10 == 3 ? bArrD2 == null ? f32485j : bArrD2 : null, i13, i14, paint, canvas);
                        b10.c();
                        break;
                    case 18:
                        i13 = k(b10, iArr, null, i13, i14, paint, canvas);
                        break;
                    default:
                        switch (iH) {
                            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                                bArrD3 = d(4, 4, b10);
                                break;
                            case 33:
                                bArrD = d(4, 8, b10);
                                break;
                            case 34:
                                bArrD2 = d(16, 8, b10);
                                break;
                        }
                        break;
                }
            } else {
                i14 += 2;
                i13 = i11;
            }
        }
    }

    private static void m(c cVar, C0395a c0395a, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = c0395a.f32496d;
        } else {
            iArr = i10 == 2 ? c0395a.f32495c : c0395a.f32494b;
        }
        int[] iArr2 = iArr;
        l(cVar.f32505c, iArr2, i10, i11, i12, paint, canvas);
        l(cVar.f32506d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    private p054d2.d n(B b10) {
        while (b10.b() >= 48 && b10.h(8) == 15) {
            t(b10, this.f32491f);
        }
        h hVar = this.f32491f;
        d dVar = hVar.f32538i;
        if (dVar == null) {
            return new p054d2.d(AbstractC1093y.z(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f32537h;
        if (bVar == null) {
            bVar = this.f32489d;
        }
        Bitmap bitmap = this.f32492g;
        if (bitmap == null || bVar.f32497a + 1 != bitmap.getWidth() || bVar.f32498b + 1 != this.f32492g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f32497a + 1, bVar.f32498b + 1, Bitmap.Config.ARGB_8888);
            this.f32492g = bitmapCreateBitmap;
            this.f32488c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.f32510d;
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            this.f32488c.save();
            e eVarValueAt = sparseArray.valueAt(i10);
            f fVar = this.f32491f.f32532c.get(sparseArray.keyAt(i10));
            int i11 = eVarValueAt.f32511a + bVar.f32499c;
            int i12 = eVarValueAt.f32512b + bVar.f32501e;
            this.f32488c.clipRect(i11, i12, Math.min(fVar.f32515c + i11, bVar.f32500d), Math.min(fVar.f32516d + i12, bVar.f32502f));
            C0395a c0395a = this.f32491f.f32533d.get(fVar.f32519g);
            if (c0395a == null && (c0395a = this.f32491f.f32535f.get(fVar.f32519g)) == null) {
                c0395a = this.f32490e;
            }
            int i13 = 0;
            for (SparseArray<g> sparseArray2 = fVar.f32523k; i13 < sparseArray2.size(); sparseArray2 = sparseArray2) {
                int iKeyAt = sparseArray2.keyAt(i13);
                g gVarValueAt = sparseArray2.valueAt(i13);
                c cVar = this.f32491f.f32534e.get(iKeyAt);
                c cVar2 = cVar == null ? this.f32491f.f32536g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    m(cVar2, c0395a, fVar.f32518f, gVarValueAt.f32526c + i11, i12 + gVarValueAt.f32527d, cVar2.f32504b ? null : this.f32486a, this.f32488c);
                }
                i13++;
            }
            if (fVar.f32514b) {
                int i14 = fVar.f32518f;
                this.f32487b.setColor(i14 == 3 ? c0395a.f32496d[fVar.f32520h] : i14 == 2 ? c0395a.f32495c[fVar.f32521i] : c0395a.f32494b[fVar.f32522j]);
                this.f32488c.drawRect(i11, i12, fVar.f32515c + i11, fVar.f32516d + i12, this.f32487b);
            }
            arrayList.add(new b1.a.b().f(Bitmap.createBitmap(this.f32492g, i11, i12, fVar.f32515c, fVar.f32516d)).k(i11 / bVar.f32497a).l(0).h(i12 / bVar.f32498b, 0).i(0).n(fVar.f32515c / bVar.f32497a).g(fVar.f32516d / bVar.f32498b).a());
            this.f32488c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f32488c.restore();
        }
        return new p054d2.d(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0395a o(B b10, int i10) {
        int[] iArr;
        int iH;
        int i11;
        int iH2;
        int iH3;
        int iH4;
        int i12 = 8;
        int iH5 = b10.h(8);
        b10.r(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrE = e();
        int[] iArrF = f();
        int[] iArrG = g();
        while (i14 > 0) {
            int iH6 = b10.h(i12);
            int iH7 = b10.h(i12);
            if ((iH7 & 128) != 0) {
                iArr = iArrE;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrF : iArrG;
            }
            if ((iH7 & 1) != 0) {
                iH3 = b10.h(i12);
                iH4 = b10.h(i12);
                iH = b10.h(i12);
                iH2 = b10.h(i12);
                i11 = i14 - 6;
            } else {
                int iH8 = b10.h(6) << i13;
                int iH9 = b10.h(4) << 4;
                iH = b10.h(4) << 4;
                i11 = i14 - 4;
                iH2 = b10.h(i13) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d10 = iH3;
            double d11 = iH4 - 128;
            double d12 = iH - 128;
            iArr[iH6] = h((byte) (255 - (iH2 & 255)), S.s((int) (d10 + (1.402d * d11)), 0, 255), S.s((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), S.s((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            iH5 = iH5;
            i12 = 8;
            i13 = 2;
        }
        return new C0395a(iH5, iArrE, iArrF, iArrG);
    }

    private static b p(B b10) {
        int i10;
        int i11;
        int i12;
        int iH;
        b10.r(4);
        boolean zG = b10.g();
        b10.r(3);
        int iH2 = b10.h(16);
        int iH3 = b10.h(16);
        if (zG) {
            int iH4 = b10.h(16);
            int iH5 = b10.h(16);
            int iH6 = b10.h(16);
            iH = b10.h(16);
            i12 = iH5;
            i11 = iH6;
            i10 = iH4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i10, i12, i11, iH);
    }

    private static c q(B b10) {
        byte[] bArr;
        int iH = b10.h(16);
        b10.r(4);
        int iH2 = b10.h(2);
        boolean zG = b10.g();
        b10.r(1);
        byte[] bArr2 = S.f22452f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = b10.h(16);
                int iH4 = b10.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    b10.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    b10.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        b10.r(b10.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d r(B b10, int i10) {
        int iH = b10.h(8);
        int iH2 = b10.h(4);
        int iH3 = b10.h(2);
        b10.r(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH4 = b10.h(8);
            b10.r(8);
            i11 -= 6;
            sparseArray.put(iH4, new e(b10.h(16), b10.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f s(B b10, int i10) {
        int i11;
        int iH;
        int iH2;
        int iH3 = b10.h(8);
        b10.r(4);
        boolean zG = b10.g();
        b10.r(3);
        int i12 = 16;
        int iH4 = b10.h(16);
        int iH5 = b10.h(16);
        int iH6 = b10.h(3);
        int iH7 = b10.h(3);
        int i13 = 2;
        b10.r(2);
        int iH8 = b10.h(8);
        int iH9 = b10.h(8);
        int iH10 = b10.h(4);
        int iH11 = b10.h(2);
        b10.r(2);
        int i14 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i14 > 0) {
            int iH12 = b10.h(i12);
            int iH13 = b10.h(i13);
            int iH14 = b10.h(i13);
            int iH15 = b10.h(12);
            int i15 = iH11;
            b10.r(4);
            int iH16 = b10.h(12);
            int i16 = i14 - 6;
            if (iH13 != 1) {
                i11 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i14 = i16;
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i13 = i11;
                iH11 = i15;
                i12 = 16;
            } else {
                i11 = 2;
            }
            i14 -= 8;
            iH2 = b10.h(8);
            iH = b10.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i13 = i11;
            iH11 = i15;
            i12 = 16;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void t(B b10, h hVar) {
        f fVar;
        int iH = b10.h(8);
        int iH2 = b10.h(16);
        int iH3 = b10.h(16);
        int iD = b10.d() + iH3;
        if (iH3 * 8 > b10.b()) {
            p037c1.r.i("DvbParser", "Data field length exceeds limit");
            b10.r(b10.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.f32530a) {
                    d dVar = hVar.f32538i;
                    d dVarR = r(b10, iH3);
                    if (dVarR.f32509c != 0) {
                        hVar.f32538i = dVarR;
                        hVar.f32532c.clear();
                        hVar.f32533d.clear();
                        hVar.f32534e.clear();
                    } else if (dVar != null && dVar.f32508b != dVarR.f32508b) {
                        hVar.f32538i = dVarR;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f32538i;
                if (iH2 == hVar.f32530a && dVar2 != null) {
                    f fVarS = s(b10, iH3);
                    if (dVar2.f32509c == 0 && (fVar = hVar.f32532c.get(fVarS.f32513a)) != null) {
                        fVarS.a(fVar);
                    }
                    hVar.f32532c.put(fVarS.f32513a, fVarS);
                }
                break;
            case 18:
                if (iH2 == hVar.f32530a) {
                    C0395a c0395aO = o(b10, iH3);
                    hVar.f32533d.put(c0395aO.f32493a, c0395aO);
                } else if (iH2 == hVar.f32531b) {
                    C0395a c0395aO2 = o(b10, iH3);
                    hVar.f32535f.put(c0395aO2.f32493a, c0395aO2);
                }
                break;
            case 19:
                if (iH2 == hVar.f32530a) {
                    c cVarQ = q(b10);
                    hVar.f32534e.put(cVarQ.f32503a, cVarQ);
                } else if (iH2 == hVar.f32531b) {
                    c cVarQ2 = q(b10);
                    hVar.f32536g.put(cVarQ2.f32503a, cVarQ2);
                }
                break;
            case 20:
                if (iH2 == hVar.f32530a) {
                    hVar.f32537h = p(b10);
                }
                break;
        }
        b10.s(iD - b10.d());
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<p054d2.d> interfaceC1782i) {
        B b10 = new B(bArr, i11 + i10);
        b10.p(i10);
        interfaceC1782i.accept(n(b10));
    }

    @Override // p054d2.r
    public int c() {
        return 2;
    }

    @Override // p054d2.r
    public void reset() {
        this.f32491f.a();
    }
}
