package O5;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultCloseableXml.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LO5/i;", "LO5/g;", "", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "", "q", "()I", "Lqc/E;", "close", "()V", "", "isClosed", "()Z", "getWidth", "getHeight", "w", "Landroid/graphics/drawable/Drawable;", "x", "Z", "closed", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i extends g implements e {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Drawable drawable;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    public i(Drawable drawable) {
        this.drawable = drawable;
    }

    @Override // O5.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.drawable = null;
        this.closed = true;
    }

    @Override // O5.e, O5.l
    public int getHeight() {
        Drawable drawable = this.drawable;
        if (drawable != null) {
            Integer numValueOf = Integer.valueOf(drawable.getIntrinsicHeight());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // O5.e, O5.l
    public int getWidth() {
        Drawable drawable = this.drawable;
        if (drawable != null) {
            Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // O5.e
    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public boolean getClosed() {
        return this.closed;
    }

    @Override // O5.e
    public int q() {
        return getWidth() * getHeight() * 4;
    }
}
