package p134i4;

import Z3.r;
import Z3.v;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p164k4.c;
import p284s4.j;

/* JADX INFO: compiled from: DrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements v<T>, r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final T f36987q;

    public b(T t10) {
        this.f36987q = (T) j.d(t10);
    }

    @Override // Z3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f36987q.getConstantState();
        return constantState == null ? this.f36987q : (T) constantState.newDrawable();
    }

    @Override // Z3.r
    public void initialize() {
        T t10 = this.f36987q;
        if (t10 instanceof BitmapDrawable) {
            ((BitmapDrawable) t10).getBitmap().prepareToDraw();
        } else if (t10 instanceof c) {
            ((c) t10).e().prepareToDraw();
        }
    }
}
