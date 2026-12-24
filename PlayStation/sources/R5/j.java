package R5;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: compiled from: BitmapPoolBackend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"LR5/j;", "LR5/u;", "Landroid/graphics/Bitmap;", "<init>", "()V", "bitmap", "Lqc/E;", "h", "(Landroid/graphics/Bitmap;)V", "", "size", "b", "(I)Landroid/graphics/Bitmap;", "f", "(Landroid/graphics/Bitmap;)I", "", "g", "(Landroid/graphics/Bitmap;)Z", "c", "a", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class j extends u<Bitmap> {
    @Override // R5.u, R5.A
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int size) {
        Bitmap bitmap = (Bitmap) super.get(size);
        if (bitmap == null || !g(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    @Override // R5.A
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int d(Bitmap bitmap) {
        kotlin.jvm.internal.l.g(bitmap, "bitmap");
        return Z5.c.j(bitmap);
    }

    protected final boolean g(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            M4.a.P("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        M4.a.P("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }

    @Override // R5.u, R5.A
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(Bitmap bitmap) {
        kotlin.jvm.internal.l.g(bitmap, "bitmap");
        if (g(bitmap)) {
            super.c(bitmap);
        }
    }
}
