package p027b7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.github.penfeizhou.animation.decode.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import p043c7.b;

/* JADX INFO: compiled from: APNGFrame.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends a<p043c7.a, b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f21920f = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f21921g = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal<CRC32> f21922h = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f21923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f21924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f21925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List<e> f21926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<e> f21927e;

    public c(p043c7.a aVar, f fVar) {
        super(aVar);
        this.f21926d = new ArrayList();
        this.f21927e = new ArrayList();
        this.f21923a = fVar.f21941m;
        this.f21924b = fVar.f21940l;
        int i10 = fVar.f21938j * 1000;
        short s10 = fVar.f21939k;
        int i11 = i10 / (s10 == 0 ? (short) 100 : s10);
        this.frameDuration = i11;
        if (i11 < 10) {
            this.frameDuration = 100;
        }
        this.frameWidth = fVar.f21934f;
        this.frameHeight = fVar.f21935g;
        this.frameX = fVar.f21936h;
        this.frameY = fVar.f21937i;
    }

    private int b(b bVar) {
        int i10;
        Iterator<e> it = this.f21927e.iterator();
        int i11 = 33;
        while (it.hasNext()) {
            i11 += it.next().f21928a + 12;
        }
        for (e eVar : this.f21926d) {
            if (eVar instanceof h) {
                i10 = eVar.f21928a + 12;
            } else if (eVar instanceof g) {
                i10 = eVar.f21928a + 8;
            }
            i11 += i10;
        }
        int length = i11 + f21921g.length;
        bVar.d(length);
        bVar.c(f21920f);
        bVar.h(13);
        int iA = bVar.a();
        bVar.g(j.f21946h);
        bVar.h(this.frameWidth);
        bVar.h(this.frameHeight);
        bVar.c(this.f21925c);
        CRC32 crc32C = c();
        crc32C.reset();
        crc32C.update(bVar.f(), iA, 17);
        bVar.h((int) crc32C.getValue());
        for (e eVar2 : this.f21927e) {
            if (!(eVar2 instanceof i)) {
                ((p043c7.a) this.reader).reset();
                ((p043c7.a) this.reader).skip(eVar2.f21931d);
                ((p043c7.a) this.reader).read(bVar.f(), bVar.a(), eVar2.f21928a + 12);
                bVar.e(eVar2.f21928a + 12);
            }
        }
        for (e eVar3 : this.f21926d) {
            if (eVar3 instanceof h) {
                ((p043c7.a) this.reader).reset();
                ((p043c7.a) this.reader).skip(eVar3.f21931d);
                ((p043c7.a) this.reader).read(bVar.f(), bVar.a(), eVar3.f21928a + 12);
                bVar.e(eVar3.f21928a + 12);
            } else if (eVar3 instanceof g) {
                bVar.h(eVar3.f21928a - 4);
                int iA2 = bVar.a();
                bVar.g(h.f21944e);
                ((p043c7.a) this.reader).reset();
                ((p043c7.a) this.reader).skip(eVar3.f21931d + 12);
                ((p043c7.a) this.reader).read(bVar.f(), bVar.a(), eVar3.f21928a - 4);
                bVar.e(eVar3.f21928a - 4);
                crc32C.reset();
                crc32C.update(bVar.f(), iA2, eVar3.f21928a);
                bVar.h((int) crc32C.getValue());
            }
        }
        bVar.c(f21921g);
        return length;
    }

    private CRC32 c() {
        ThreadLocal<CRC32> threadLocal = f21922h;
        CRC32 crc32 = threadLocal.get();
        if (crc32 != null) {
            return crc32;
        }
        CRC32 crc33 = new CRC32();
        threadLocal.set(crc33);
        return crc33;
    }

    @Override // com.github.penfeizhou.animation.decode.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap draw(Canvas canvas, Paint paint, int i10, Bitmap bitmap, b bVar) {
        Bitmap bitmapDecodeByteArray;
        try {
            int iB = b(bVar);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i10;
            options.inMutable = true;
            options.inBitmap = bitmap;
            byte[] bArrF = bVar.f();
            try {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrF, 0, iB, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i10;
                options2.inMutable = true;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrF, 0, iB, options2);
            }
            Rect rect = this.srcRect;
            rect.left = 0;
            rect.top = 0;
            rect.right = bitmapDecodeByteArray.getWidth();
            this.srcRect.bottom = bitmapDecodeByteArray.getHeight();
            Rect rect2 = this.dstRect;
            int i11 = this.frameX;
            float f10 = i10;
            rect2.left = (int) (i11 / f10);
            rect2.top = (int) (this.frameY / f10);
            rect2.right = (int) ((i11 / f10) + bitmapDecodeByteArray.getWidth());
            this.dstRect.bottom = (int) ((this.frameY / f10) + bitmapDecodeByteArray.getHeight());
            canvas.drawBitmap(bitmapDecodeByteArray, this.srcRect, this.dstRect, paint);
            return bitmapDecodeByteArray;
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
