package p137i7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.github.penfeizhou.animation.gif.decode.GifFrame;
import com.github.penfeizhou.animation.gif.io.GifReader;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends com.github.penfeizhou.animation.decode.b<GifReader, p152j7.a> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f37005A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p152j7.a f37006w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Paint f37007x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f37008y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final b f37009z;

    /* JADX INFO: compiled from: GifDecoder.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ByteBuffer f37010a;

        private b() {
        }
    }

    public g(p182l7.b bVar, com.github.penfeizhou.animation.decode.b.j jVar) {
        super(bVar, jVar);
        this.f37006w = new p152j7.a();
        Paint paint = new Paint();
        this.f37007x = paint;
        this.f37008y = 0;
        this.f37009z = new b();
        this.f37005A = 1;
        paint.setAntiAlias(true);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
        this.f37009z.f37010a = null;
        this.f37006w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a<GifReader, p152j7.a> aVar) {
        GifFrame gifFrame = (GifFrame) aVar;
        Bitmap bitmapH = H(this.f26311p.width() / this.f26306k, this.f26311p.height() / this.f26306k);
        Canvas canvas = this.f26309n.get(bitmapH);
        if (canvas == null) {
            canvas = new Canvas(bitmapH);
            this.f26309n.put(bitmapH, canvas);
        }
        Canvas canvas2 = canvas;
        this.f26310o.rewind();
        bitmapH.copyPixelsFromBuffer(this.f26310o);
        int i10 = !gifFrame.transparencyFlag() ? this.f37008y : 0;
        int i11 = this.f26300e;
        if (i11 == 0) {
            bitmapH.eraseColor(i10);
        } else {
            GifFrame gifFrame2 = (GifFrame) this.f26299d.get(i11 - 1);
            canvas2.save();
            int i12 = gifFrame2.frameX;
            int i13 = this.f26306k;
            int i14 = gifFrame2.frameY;
            canvas2.clipRect(i12 / i13, i14 / i13, (i12 + gifFrame2.frameWidth) / i13, (i14 + gifFrame2.frameHeight) / i13);
            int i15 = gifFrame2.disposalMethod;
            if (i15 == 2) {
                canvas2.drawColor(this.f37008y, PorterDuff.Mode.CLEAR);
            } else if (i15 == 3) {
                this.f37009z.f37010a.rewind();
                canvas2.drawColor(this.f37008y, PorterDuff.Mode.CLEAR);
                Bitmap bitmapH2 = H(this.f26311p.width() / this.f26306k, this.f26311p.height() / this.f26306k);
                bitmapH2.copyPixelsFromBuffer(this.f37009z.f37010a);
                canvas2.drawBitmap(bitmapH2, 0.0f, 0.0f, this.f37007x);
                J(bitmapH2);
            }
            canvas2.restore();
            if (gifFrame.disposalMethod == 3 && gifFrame2.disposalMethod != 3) {
                this.f26310o.rewind();
                this.f37009z.f37010a.rewind();
                this.f37009z.f37010a.put(this.f26310o);
            }
        }
        int i16 = aVar.frameWidth;
        int i17 = this.f26306k;
        Bitmap bitmapH3 = H(i16 / i17, aVar.frameHeight / i17);
        gifFrame.draw(canvas2, this.f37007x, this.f26306k, bitmapH3, C());
        canvas2.drawColor(i10, PorterDuff.Mode.DST_OVER);
        J(bitmapH3);
        this.f26310o.rewind();
        bitmapH.copyPixelsToBuffer(this.f26310o);
        J(bitmapH);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public GifReader A(Reader reader) {
        return new GifReader(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p152j7.a C() {
        if (this.f37006w == null) {
            this.f37006w = new p152j7.a();
        }
        return this.f37006w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(GifReader gifReader) {
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        c cVar = null;
        i iVar = null;
        for (p137i7.b bVar : h.c(gifReader)) {
            if (bVar instanceof k) {
                k kVar = (k) bVar;
                i11 = kVar.f37023a;
                i12 = kVar.f37024b;
                if (kVar.b()) {
                    i10 = kVar.f37026d & 255;
                }
            } else if (bVar instanceof c) {
                cVar = (c) bVar;
            } else if (bVar instanceof i) {
                iVar = (i) bVar;
            } else if (bVar instanceof j) {
                this.f26299d.add(new GifFrame(gifReader, cVar, iVar, (j) bVar));
            } else if (bVar instanceof p137i7.a) {
                p137i7.a aVar = (p137i7.a) bVar;
                if ("NETSCAPE2.0".equals(aVar.f36999b)) {
                    int i13 = aVar.f36998a;
                    if (i13 == 0) {
                        this.f37005A = 0;
                    } else if (i13 > 0) {
                        this.f37005A = i13 + 1;
                    }
                }
            }
        }
        int i14 = this.f26306k;
        long j10 = (((((long) i11) * ((long) i12)) / (((long) i14) * ((long) i14))) + 1) * 4;
        int i15 = (int) j10;
        try {
            this.f26310o = ByteBuffer.allocate(i15);
            this.f37009z.f37010a = ByteBuffer.allocate(i15);
            if (cVar != null && i10 >= 0 && i10 < cVar.b().length) {
                int i16 = cVar.b()[i10];
                this.f37008y = Color.rgb(i16 & 255, (i16 >> 8) & 255, (i16 >> 16) & 255);
            }
            return new Rect(0, 0, i11, i12);
        } catch (OutOfMemoryError e10) {
            Log.e("GifDecoder", String.format("OutOfMemoryError in GifDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j10 / 1048576.0d), Long.valueOf(j10)));
            this.f26310o = null;
            this.f37009z.f37010a = null;
            throw e10;
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int t(int i10, int i11) {
        return 1;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f37005A;
    }
}
