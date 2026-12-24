package p027b7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: APNGDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends com.github.penfeizhou.animation.decode.b<p043c7.a, p043c7.b> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f21912A = "b";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p043c7.b f21913w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21914x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f21915y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C0275b f21916z;

    /* JADX INFO: renamed from: b7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: APNGDecoder.java */
    private static class C0275b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte f21917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Rect f21918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ByteBuffer f21919c;

        private C0275b() {
            this.f21918b = new Rect();
        }
    }

    public b(p182l7.b bVar, com.github.penfeizhou.animation.decode.b.j jVar) {
        super(bVar, jVar);
        Paint paint = new Paint();
        this.f21915y = paint;
        this.f21916z = new C0275b();
        paint.setAntiAlias(true);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
        this.f21916z.f21919c = null;
        this.f21913w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a<p043c7.a, p043c7.b> aVar) {
        if (aVar == null || this.f26311p == null) {
            return;
        }
        try {
            Bitmap bitmapH = H(this.f26311p.width() / this.f26306k, this.f26311p.height() / this.f26306k);
            Canvas canvas = this.f26309n.get(bitmapH);
            if (canvas == null) {
                canvas = new Canvas(bitmapH);
                this.f26309n.put(bitmapH, canvas);
            }
            Canvas canvas2 = canvas;
            if (aVar instanceof c) {
                this.f26310o.rewind();
                bitmapH.copyPixelsFromBuffer(this.f26310o);
                if (this.f26300e == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.f21916z.f21918b);
                    C0275b c0275b = this.f21916z;
                    byte b10 = c0275b.f21917a;
                    if (b10 == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b10 == 2) {
                        c0275b.f21919c.rewind();
                        bitmapH.copyPixelsFromBuffer(this.f21916z.f21919c);
                    }
                    canvas2.restore();
                }
                if (((c) aVar).f21924b == 2) {
                    C0275b c0275b2 = this.f21916z;
                    if (c0275b2.f21917a != 2) {
                        c0275b2.f21919c.rewind();
                        bitmapH.copyPixelsToBuffer(this.f21916z.f21919c);
                    }
                }
                this.f21916z.f21917a = ((c) aVar).f21924b;
                canvas2.save();
                if (((c) aVar).f21923a == 0) {
                    int i10 = aVar.frameX;
                    int i11 = this.f26306k;
                    int i12 = aVar.frameY;
                    canvas2.clipRect(i10 / i11, i12 / i11, (i10 + aVar.frameWidth) / i11, (i12 + aVar.frameHeight) / i11);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.f21916z.f21918b;
                int i13 = aVar.frameX;
                int i14 = this.f26306k;
                int i15 = aVar.frameY;
                rect.set(i13 / i14, i15 / i14, (i13 + aVar.frameWidth) / i14, (i15 + aVar.frameHeight) / i14);
                canvas2.restore();
            }
            Bitmap bitmapH2 = H(aVar.frameWidth, aVar.frameHeight);
            J(aVar.draw(canvas2, this.f21915y, this.f26306k, bitmapH2, C()));
            J(bitmapH2);
            this.f26310o.rewind();
            bitmapH.copyPixelsToBuffer(this.f26310o);
            J(bitmapH);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public p043c7.a A(Reader reader) {
        return new p043c7.a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p043c7.b C() {
        if (this.f21913w == null) {
            this.f21913w = new p043c7.b();
        }
        return this.f21913w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(p043c7.a aVar) throws d.a {
        List<e> listB = d.b(aVar);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        c cVar = null;
        boolean z10 = false;
        int i10 = 0;
        int i11 = 0;
        for (e eVar : listB) {
            boolean z11 = eVar instanceof i;
            if (z11) {
                Log.e(f21912A, "chunk read reach to end");
                break;
            }
            if (eVar instanceof p027b7.a) {
                this.f21914x = ((p027b7.a) eVar).f21911f;
                z10 = true;
            } else if (eVar instanceof f) {
                cVar = new c(aVar, (f) eVar);
                cVar.f21927e = arrayList;
                cVar.f21925c = bArr;
                this.f26299d.add(cVar);
            } else if (eVar instanceof g) {
                if (cVar != null) {
                    cVar.f21926d.add(eVar);
                }
            } else if (eVar instanceof h) {
                if (!z10) {
                    k kVar = new k(aVar);
                    kVar.frameWidth = i10;
                    kVar.frameHeight = i11;
                    this.f26299d.add(kVar);
                    this.f21914x = 1;
                    break;
                }
                if (cVar != null) {
                    cVar.f21926d.add(eVar);
                }
            } else if (eVar instanceof j) {
                j jVar = (j) eVar;
                i10 = jVar.f21947e;
                i11 = jVar.f21948f;
                bArr = jVar.f21949g;
            } else if (!z11) {
                arrayList.add(eVar);
            }
        }
        int i12 = i10 * i11;
        int i13 = this.f26306k;
        this.f26310o = ByteBuffer.allocate(((i12 / (i13 * i13)) + 1) * 4);
        C0275b c0275b = this.f21916z;
        int i14 = this.f26306k;
        c0275b.f21919c = ByteBuffer.allocate(((i12 / (i14 * i14)) + 1) * 4);
        return new Rect(0, 0, i10, i11);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f21914x;
    }
}
