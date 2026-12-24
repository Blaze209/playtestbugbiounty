package p075e7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.github.penfeizhou.animation.decode.b;
import com.github.penfeizhou.animation.io.Reader;
import org.aomedia.avif.android.AvifDecoder;

/* JADX INFO: compiled from: AVIFDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b<p091f7.a, p091f7.b> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AvifDecoder f32026w;

    public a(p182l7.b bVar, b.j jVar) {
        super(bVar, jVar);
        this.f32026w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public int B() {
        return 1;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
        AvifDecoder avifDecoder = this.f32026w;
        if (avifDecoder != null) {
            avifDecoder.release();
            this.f32026w = null;
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a<p091f7.a, p091f7.b> aVar) {
        Bitmap bitmapH = H(this.f32026w.getWidth(), this.f32026w.getHeight());
        AvifDecoder avifDecoder = this.f32026w;
        if (avifDecoder == null) {
            return;
        }
        int i10 = this.f26300e;
        int i11 = ((b) aVar).f32027a;
        if (i10 != i11) {
            avifDecoder.nthFrame(i11, bitmapH);
        } else if (i10 == 0) {
            avifDecoder.nthFrame(0, bitmapH);
        } else {
            avifDecoder.nextFrame(bitmapH);
        }
        this.f26310o.rewind();
        try {
            bitmapH.copyPixelsToBuffer(this.f26310o);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        J(bitmapH);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public p091f7.a A(Reader reader) {
        return new p091f7.a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p091f7.b C() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(p091f7.a aVar) {
        this.f32026w = AvifDecoder.create(aVar.a());
        return new Rect(0, 0, this.f32026w.getWidth(), this.f32026w.getHeight());
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public com.github.penfeizhou.animation.decode.a<p091f7.a, p091f7.b> u(int i10) {
        b bVar = new b(null);
        bVar.f32027a = i10;
        bVar.frameDuration = (int) (this.f32026w.getFrameDurations()[i10] * 1000.0d);
        return bVar;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public Bitmap v(int i10) {
        if (this.f32026w == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(s().width() / B(), s().height() / B(), Bitmap.Config.ARGB_8888);
        this.f32026w.nthFrame(i10, bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public int w() {
        AvifDecoder avifDecoder = this.f32026w;
        if (avifDecoder == null) {
            return 0;
        }
        return avifDecoder.getFrameCount();
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        AvifDecoder avifDecoder = this.f32026w;
        if (avifDecoder == null) {
            return 0;
        }
        if (avifDecoder.getFrameCount() == 1) {
            return 1;
        }
        return this.f32026w.getRepetitionCount();
    }
}
