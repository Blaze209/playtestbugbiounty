package V3;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: StandardGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f9795u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f9796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0139a f9798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f9799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f9800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f9801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f9802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f9803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f9804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f9805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f9807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f9808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9812q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f9814s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f9815t;

    public e(a.InterfaceC0139a interfaceC0139a, c cVar, ByteBuffer byteBuffer) {
        this(interfaceC0139a, cVar, byteBuffer, 1);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f9811p + i10; i18++) {
            byte[] bArr = this.f9804i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f9796a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f9811p + i20; i21++) {
            byte[] bArr2 = this.f9804i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f9796a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void j(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = this.f9805j;
        int i15 = bVar.f9770d;
        int i16 = this.f9811p;
        int i17 = i15 / i16;
        int i18 = bVar.f9768b / i16;
        int i19 = bVar.f9769c / i16;
        int i20 = bVar.f9767a / i16;
        boolean z10 = this.f9806k == 0;
        int i21 = this.f9813r;
        int i22 = this.f9812q;
        byte[] bArr = this.f9804i;
        int[] iArr2 = this.f9796a;
        Boolean bool = this.f9814s;
        int i23 = 8;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1;
        while (i25 < i17) {
            Boolean bool2 = bool;
            if (bVar.f9771e) {
                if (i24 >= i17) {
                    int i27 = i26 + 1;
                    i10 = i17;
                    if (i27 == 2) {
                        i24 = 4;
                    } else if (i27 == 3) {
                        i23 = 4;
                        i26 = i27;
                        i24 = 2;
                    } else if (i27 == 4) {
                        i26 = i27;
                        i24 = 1;
                        i23 = 2;
                    }
                    i26 = i27;
                } else {
                    i10 = i17;
                }
                i11 = i24 + i23;
            } else {
                i10 = i17;
                i11 = i24;
                i24 = i25;
            }
            int i28 = i24 + i18;
            boolean z11 = i16 == 1;
            if (i28 < i22) {
                int i29 = i28 * i21;
                int i30 = i29 + i20;
                int i31 = i30 + i19;
                int i32 = i29 + i21;
                if (i32 < i31) {
                    i31 = i32;
                }
                i12 = i11;
                int i33 = i25 * i16 * bVar.f9769c;
                if (!z11) {
                    i14 = i18;
                    int i34 = ((i31 - i30) * i16) + i33;
                    int i35 = i30;
                    while (true) {
                        i13 = i19;
                        if (i35 >= i31) {
                            break;
                        }
                        int i36 = i(i33, i34, bVar.f9769c);
                        if (i36 != 0) {
                            iArr[i35] = i36;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i35++;
                        i19 = i13;
                    }
                } else {
                    int i37 = i30;
                    while (i37 < i31) {
                        int i38 = i18;
                        int i39 = iArr2[bArr[i33] & 255];
                        if (i39 != 0) {
                            iArr[i37] = i39;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i37++;
                        i18 = i38;
                    }
                }
                bool = bool2;
                i25++;
                i18 = i14;
                i17 = i10;
                i19 = i13;
                i24 = i12;
            } else {
                i12 = i11;
            }
            i14 = i18;
            i13 = i19;
            bool = bool2;
            i25++;
            i18 = i14;
            i17 = i10;
            i19 = i13;
            i24 = i12;
        }
        Boolean bool3 = bool;
        if (this.f9814s == null) {
            this.f9814s = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f9805j;
        int i10 = bVar2.f9770d;
        int i11 = bVar2.f9768b;
        int i12 = bVar2.f9769c;
        int i13 = bVar2.f9767a;
        boolean z10 = this.f9806k == 0;
        int i14 = this.f9813r;
        byte[] bArr = this.f9804i;
        int[] iArr2 = this.f9796a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f9769c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int i22 = i10;
                int i23 = b11 & 255;
                if (i23 != b10) {
                    int i24 = iArr2[i23];
                    if (i24 != 0) {
                        iArr[i21] = i24;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                i10 = i22;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f9814s;
        this.f9814s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f9814s == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void l(b bVar) {
        int i10;
        int i11;
        short s10;
        this = this;
        if (bVar != null) {
            this.f9799d.position(bVar.f9776j);
        }
        if (bVar == null) {
            c cVar = this.f9807l;
            i10 = cVar.f9783f;
            i11 = cVar.f9784g;
        } else {
            i10 = bVar.f9769c;
            i11 = bVar.f9770d;
        }
        int i12 = i10 * i11;
        byte[] bArr = this.f9804i;
        if (bArr == null || bArr.length < i12) {
            this.f9804i = this.f9798c.e(i12);
        }
        byte[] bArr2 = this.f9804i;
        if (this.f9801f == null) {
            this.f9801f = new short[4096];
        }
        short[] sArr = this.f9801f;
        if (this.f9802g == null) {
            this.f9802g = new byte[4096];
        }
        byte[] bArr3 = this.f9802g;
        if (this.f9803h == null) {
            this.f9803h = new byte[4097];
        }
        byte[] bArr4 = this.f9803h;
        int iP = p();
        int i13 = 1 << iP;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iP + 1;
        int i17 = (1 << i16) - 1;
        int i18 = 0;
        for (int i19 = 0; i19 < i13; i19++) {
            sArr[i19] = 0;
            bArr3[i19] = (byte) i19;
        }
        byte[] bArr5 = this.f9800e;
        int i20 = i16;
        int i21 = i15;
        int i22 = i17;
        int iO = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i18 < i12) {
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    this.f9810o = 3;
                    break;
                }
                i23 = 0;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iO--;
            int i30 = i24 + 8;
            i21 = i21;
            i20 = i20;
            i29 = i29;
            i16 = i16;
            i27 = i27;
            while (true) {
                if (i30 < i20) {
                    i24 = i30;
                    break;
                }
                int i31 = i15;
                int i32 = i25 & i22;
                i25 >>= i20;
                i30 -= i20;
                if (i32 == i13) {
                    i22 = i17;
                    i20 = i16;
                    i21 = i31;
                    i15 = i21;
                    i29 = -1;
                } else {
                    if (i32 == i14) {
                        i24 = i30;
                        i15 = i31;
                        break;
                    }
                    if (i29 == -1) {
                        bArr2[i26] = bArr3[i32];
                        i26++;
                        i18++;
                        i29 = i32;
                        i27 = i29;
                        i15 = i31;
                        i30 = i30;
                    } else {
                        if (i32 >= i21) {
                            bArr4[i28] = (byte) i27;
                            i28++;
                            s10 = i29;
                        } else {
                            s10 = i32;
                        }
                        while (s10 >= i13) {
                            bArr4[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr[s10];
                        }
                        i27 = bArr3[s10] & 255;
                        byte b10 = (byte) i27;
                        bArr2[i26] = b10;
                        while (true) {
                            i26++;
                            i18++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr4[i28];
                        }
                        byte[] bArr6 = bArr4;
                        if (i21 < 4096) {
                            sArr[i21] = (short) i29;
                            bArr3[i21] = b10;
                            i21++;
                            if ((i21 & i22) == 0 && i21 < 4096) {
                                i20++;
                                i22 += i21;
                            }
                        }
                        i29 = i32;
                        i15 = i31;
                        i30 = i30;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i26, i12, (byte) 0);
    }

    private Bitmap n() {
        Boolean bool = this.f9814s;
        Bitmap bitmapA = this.f9798c.a(this.f9813r, this.f9812q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f9815t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f9799d;
        byteBuffer.get(this.f9800e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f9799d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f9805j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f9808m;
            if (bitmap2 != null) {
                this.f9798c.c(bitmap2);
            }
            this.f9808m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f9773g == 3 && this.f9808m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f9773g) > 0) {
            if (i11 == 2) {
                if (!bVar.f9772f) {
                    c cVar = this.f9807l;
                    int i13 = cVar.f9789l;
                    if (bVar.f9777k == null || cVar.f9787j != bVar.f9774h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f9770d;
                int i15 = this.f9811p;
                int i16 = i14 / i15;
                int i17 = bVar2.f9768b / i15;
                int i18 = bVar2.f9769c / i15;
                int i19 = bVar2.f9767a / i15;
                int i20 = this.f9813r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f9813r;
                }
            } else if (i11 == 3 && (bitmap = this.f9808m) != null) {
                int i25 = this.f9813r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f9812q);
            }
        }
        l(bVar);
        if (bVar.f9771e || this.f9811p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f9809n && ((i10 = bVar.f9773g) == 0 || i10 == 1)) {
            if (this.f9808m == null) {
                this.f9808m = n();
            }
            Bitmap bitmap3 = this.f9808m;
            int i26 = this.f9813r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f9812q);
        }
        Bitmap bitmapN = n();
        int i27 = this.f9813r;
        bitmapN.setPixels(iArr, 0, i27, 0, 0, i27, this.f9812q);
        return bitmapN;
    }

    @Override // V3.a
    public int a() {
        return this.f9807l.f9780c;
    }

    @Override // V3.a
    public synchronized Bitmap b() {
        try {
            if (this.f9807l.f9780c <= 0 || this.f9806k < 0) {
                String str = f9795u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f9807l.f9780c + ", framePointer=" + this.f9806k);
                }
                this.f9810o = 1;
            }
            int i10 = this.f9810o;
            if (i10 != 1 && i10 != 2) {
                this.f9810o = 0;
                if (this.f9800e == null) {
                    this.f9800e = this.f9798c.e(255);
                }
                b bVar = this.f9807l.f9782e.get(this.f9806k);
                int i11 = this.f9806k - 1;
                b bVar2 = i11 >= 0 ? this.f9807l.f9782e.get(i11) : null;
                int[] iArr = bVar.f9777k;
                if (iArr == null) {
                    iArr = this.f9807l.f9778a;
                }
                this.f9796a = iArr;
                if (iArr == null) {
                    String str2 = f9795u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f9806k);
                    }
                    this.f9810o = 1;
                    return null;
                }
                if (bVar.f9772f) {
                    System.arraycopy(iArr, 0, this.f9797b, 0, iArr.length);
                    int[] iArr2 = this.f9797b;
                    this.f9796a = iArr2;
                    iArr2[bVar.f9774h] = 0;
                    if (bVar.f9773g == 2 && this.f9806k == 0) {
                        this.f9814s = Boolean.TRUE;
                    }
                }
                return r(bVar, bVar2);
            }
            String str3 = f9795u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f9810o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // V3.a
    public void c() {
        this.f9806k = (this.f9806k + 1) % this.f9807l.f9780c;
    }

    @Override // V3.a
    public void clear() {
        this.f9807l = null;
        byte[] bArr = this.f9804i;
        if (bArr != null) {
            this.f9798c.d(bArr);
        }
        int[] iArr = this.f9805j;
        if (iArr != null) {
            this.f9798c.f(iArr);
        }
        Bitmap bitmap = this.f9808m;
        if (bitmap != null) {
            this.f9798c.c(bitmap);
        }
        this.f9808m = null;
        this.f9799d = null;
        this.f9814s = null;
        byte[] bArr2 = this.f9800e;
        if (bArr2 != null) {
            this.f9798c.d(bArr2);
        }
    }

    @Override // V3.a
    public int d() {
        int i10;
        if (this.f9807l.f9780c <= 0 || (i10 = this.f9806k) < 0) {
            return 0;
        }
        return m(i10);
    }

    @Override // V3.a
    public void e(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f9815t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // V3.a
    public void f() {
        this.f9806k = -1;
    }

    @Override // V3.a
    public int g() {
        return this.f9806k;
    }

    @Override // V3.a
    public ByteBuffer getData() {
        return this.f9799d;
    }

    @Override // V3.a
    public int h() {
        return this.f9799d.limit() + this.f9804i.length + (this.f9805j.length * 4);
    }

    public int m(int i10) {
        if (i10 >= 0) {
            c cVar = this.f9807l;
            if (i10 < cVar.f9780c) {
                return cVar.f9782e.get(i10).f9775i;
            }
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f9810o = 0;
            this.f9807l = cVar;
            this.f9806k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f9799d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f9799d.order(ByteOrder.LITTLE_ENDIAN);
            this.f9809n = false;
            Iterator<b> it = cVar.f9782e.iterator();
            while (it.hasNext()) {
                if (it.next().f9773g == 3) {
                    this.f9809n = true;
                    break;
                }
            }
            this.f9811p = iHighestOneBit;
            int i11 = cVar.f9783f;
            this.f9813r = i11 / iHighestOneBit;
            int i12 = cVar.f9784g;
            this.f9812q = i12 / iHighestOneBit;
            this.f9804i = this.f9798c.e(i11 * i12);
            this.f9805j = this.f9798c.b(this.f9813r * this.f9812q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0139a interfaceC0139a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0139a);
        q(cVar, byteBuffer, i10);
    }

    public e(a.InterfaceC0139a interfaceC0139a) {
        this.f9797b = new int[256];
        this.f9815t = Bitmap.Config.ARGB_8888;
        this.f9798c = interfaceC0139a;
        this.f9807l = new c();
    }
}
