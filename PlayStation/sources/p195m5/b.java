package p195m5;

import P4.a;
import android.graphics.Bitmap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;

/* JADX INFO: compiled from: BitmapFrameCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J/\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lm5/b;", "", "", "frameNumber", "LP4/a;", "Landroid/graphics/Bitmap;", "e", "(I)LP4/a;", "f", Snapshot.WIDTH, Snapshot.HEIGHT, "b", "(III)LP4/a;", "", "a", "(I)Z", "Lqc/E;", "clear", "()V", "bitmapReference", "frameType", "c", "(ILP4/a;I)V", "d", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface b {
    boolean a(int frameNumber);

    a<Bitmap> b(int frameNumber, int width, int height);

    void c(int frameNumber, a<Bitmap> bitmapReference, int frameType);

    void clear();

    void d(int frameNumber, a<Bitmap> bitmapReference, int frameType);

    a<Bitmap> e(int frameNumber);

    a<Bitmap> f(int frameNumber);
}
