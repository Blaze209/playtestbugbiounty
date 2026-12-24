package V2;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import p238p3.F;

/* JADX INFO: renamed from: V2.i, reason: from toString */
/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"LV2/i;", "LV2/n;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "shareable", "<init>", "(Landroid/graphics/drawable/Drawable;Z)V", "Landroid/graphics/Canvas;", "Lcoil3/Canvas;", "canvas", "Lqc/E;", "c", "(Landroid/graphics/Canvas;)V", "a", "Landroid/graphics/drawable/Drawable;", "d", "()Landroid/graphics/drawable/Drawable;", "b", "Z", "()Z", "", "()J", "size", "", "getWidth", "()I", Snapshot.WIDTH, "getHeight", Snapshot.HEIGHT, "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DrawableImage implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Drawable drawable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean shareable;

    /* JADX INFO: renamed from: V2.i$a */
    /* JADX INFO: compiled from: Image.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"LV2/i$a;", "", "", "a", "()J", "size", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        long a();
    }

    public DrawableImage(Drawable drawable, boolean z10) {
        this.drawable = drawable;
        this.shareable = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // V2.n
    public long a() {
        Drawable drawable = this.drawable;
        return Lc.g.e(drawable instanceof a ? ((a) drawable).a() : ((long) F.g(drawable)) * 4 * ((long) F.b(this.drawable)), 0L);
    }

    @Override // V2.n
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getShareable() {
        return this.shareable;
    }

    @Override // V2.n
    public void c(Canvas canvas) {
        this.drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawableImage)) {
            return false;
        }
        DrawableImage drawableImage = (DrawableImage) obj;
        return kotlin.jvm.internal.l.c(this.drawable, drawableImage.drawable) && this.shareable == drawableImage.shareable;
    }

    @Override // V2.n
    public int getHeight() {
        return F.b(this.drawable);
    }

    @Override // V2.n
    public int getWidth() {
        return F.g(this.drawable);
    }

    public int hashCode() {
        return (this.drawable.hashCode() * 31) + Boolean.hashCode(this.shareable);
    }

    public String toString() {
        return "DrawableImage(drawable=" + this.drawable + ", shareable=" + this.shareable + ')';
    }
}
