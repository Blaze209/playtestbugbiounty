package p148j3;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: j3.e, reason: from toString */
/* JADX INFO: compiled from: RealViewSizeResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lj3/e;", "Landroid/view/View;", "T", "Lj3/k;", "view", "", "subtractPadding", "<init>", "(Landroid/view/View;Z)V", "c", "Landroid/view/View;", "b", "()Landroid/view/View;", "d", "Z", "f", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RealViewSizeResolver<T extends View> implements k<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final T view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean subtractPadding;

    public RealViewSizeResolver(T t10, boolean z10) {
        this.view = t10;
        this.subtractPadding = z10;
    }

    @Override // p148j3.k
    public T b() {
        return this.view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealViewSizeResolver)) {
            return false;
        }
        RealViewSizeResolver realViewSizeResolver = (RealViewSizeResolver) obj;
        return l.c(this.view, realViewSizeResolver.view) && this.subtractPadding == realViewSizeResolver.subtractPadding;
    }

    @Override // p148j3.k
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getSubtractPadding() {
        return this.subtractPadding;
    }

    public int hashCode() {
        return (this.view.hashCode() * 31) + Boolean.hashCode(this.subtractPadding);
    }

    public String toString() {
        return "RealViewSizeResolver(view=" + this.view + ", subtractPadding=" + this.subtractPadding + ')';
    }
}
