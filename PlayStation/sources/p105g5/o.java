package p105g5;

import V5.b;
import android.graphics.Canvas;
import android.graphics.drawable.NinePatchDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: RoundedNinePatchDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lg5/o;", "Lg5/n;", "Landroid/graphics/drawable/NinePatchDrawable;", "ninePatchDrawable", "<init>", "(Landroid/graphics/drawable/NinePatchDrawable;)V", "Landroid/graphics/Canvas;", "canvas", "Lqc/E;", "draw", "(Landroid/graphics/Canvas;)V", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o extends n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
        l.g(ninePatchDrawable, "ninePatchDrawable");
    }

    @Override // p105g5.n, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        if (b.d()) {
            b.a("RoundedNinePatchDrawable#draw");
        }
        if (!g()) {
            super.draw(canvas);
            if (b.d()) {
                b.b();
                return;
            }
            return;
        }
        k();
        h();
        canvas.clipPath(this.f34023x);
        super.draw(canvas);
        if (b.d()) {
            b.b();
        }
    }
}
