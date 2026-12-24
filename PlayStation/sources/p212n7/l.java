package p212n7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.decode.b;
import com.github.penfeizhou.animation.io.Reader;
import p227o7.a;

/* JADX INFO: compiled from: WebPDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends b<a, p227o7.b> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f40742A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f40743B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f40744C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p227o7.b f40745D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Paint f40746w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Paint f40747x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40748y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f40749z;

    public l(p182l7.b bVar, b.j jVar) {
        super(bVar, jVar);
        Paint paint = new Paint();
        this.f40746w = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a<a, p227o7.b> aVar) {
        Bitmap bitmapH;
        Bitmap bitmapH2;
        int i10;
        if (aVar == null || this.f26311p == null || this.f26311p.width() <= 0 || this.f26311p.height() <= 0 || (bitmapH = H(this.f26311p.width() / this.f26306k, this.f26311p.height() / this.f26306k)) == null) {
            return;
        }
        Canvas canvas = this.f26309n.get(bitmapH);
        if (canvas == null) {
            canvas = new Canvas(bitmapH);
            this.f26309n.put(bitmapH, canvas);
        }
        this.f26310o.rewind();
        bitmapH.copyPixelsFromBuffer(this.f26310o);
        int i11 = this.f26300e;
        if (i11 != 0) {
            com.github.penfeizhou.animation.decode.a aVar2 = (com.github.penfeizhou.animation.decode.a) this.f26299d.get(i11 - 1);
            if ((aVar2 instanceof d) && ((d) aVar2).f40729d) {
                int i12 = aVar2.frameX;
                int i13 = this.f26306k;
                int i14 = aVar2.frameY;
                canvas.drawRect((i12 * 2.0f) / i13, (i14 * 2.0f) / i13, ((i12 * 2) + aVar2.frameWidth) / i13, ((i14 * 2) + aVar2.frameHeight) / i13, this.f40746w);
            }
        } else if (this.f40743B) {
            canvas.drawColor(0, PorterDuff.Mode.SRC);
        } else {
            canvas.drawColor(this.f40744C, PorterDuff.Mode.SRC);
        }
        int i15 = aVar.frameWidth;
        if (i15 <= 0 || (i10 = aVar.frameHeight) <= 0) {
            bitmapH2 = null;
        } else {
            int i16 = this.f26306k;
            bitmapH2 = H(i15 / i16, i10 / i16);
        }
        J(aVar.draw(canvas, this.f40747x, this.f26306k, bitmapH2, C()));
        J(bitmapH2);
        this.f26310o.rewind();
        bitmapH.copyPixelsToBuffer(this.f26310o);
        J(bitmapH);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public a A(Reader reader) {
        return new a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p227o7.b C() {
        if (this.f40745D == null) {
            this.f40745D = new p227o7.b();
        }
        return this.f40745D;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(a aVar) {
        boolean z10 = false;
        boolean z11 = false;
        for (e eVar : m.b(aVar)) {
            if (eVar instanceof k) {
                k kVar = (k) eVar;
                this.f40749z = kVar.f40740e;
                this.f40742A = kVar.f40741f;
                this.f40743B = kVar.d();
                z11 = true;
            } else if (eVar instanceof b) {
                b bVar = (b) eVar;
                this.f40744C = bVar.f40712d;
                this.f40748y = bVar.f40713e;
                z10 = true;
            } else if (eVar instanceof c) {
                this.f26299d.add(new d(aVar, (c) eVar));
            }
        }
        if (!z10) {
            if (!z11) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(aVar.toInputStream(), null, options);
                this.f40749z = options.outWidth;
                this.f40742A = options.outHeight;
            }
            this.f26299d.add(new h(aVar, this.f40749z, this.f40742A));
            this.f40748y = 1;
        }
        Paint paint = new Paint();
        this.f40747x = paint;
        paint.setAntiAlias(true);
        if (!this.f40743B) {
            this.f40746w.setColor(this.f40744C);
        }
        return new Rect(0, 0, this.f40749z, this.f40742A);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f40748y;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
    }
}
