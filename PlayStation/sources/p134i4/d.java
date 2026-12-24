package p134i4;

import Z3.v;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends b<Drawable> {
    private d(Drawable drawable) {
        super(drawable);
    }

    static v<Drawable> d(Drawable drawable) {
        if (drawable != null) {
            return new d(drawable);
        }
        return null;
    }

    @Override // Z3.v
    public int a() {
        return Math.max(1, this.f36987q.getIntrinsicWidth() * this.f36987q.getIntrinsicHeight() * 4);
    }

    @Override // Z3.v
    public Class<Drawable> b() {
        return this.f36987q.getClass();
    }

    @Override // Z3.v
    public void recycle() {
    }
}
