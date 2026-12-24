package p148j3;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p352wc.d;

/* JADX INFO: renamed from: j3.d, reason: from toString */
/* JADX INFO: compiled from: RealSizeResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lj3/d;", "Lj3/i;", "Lj3/g;", "size", "<init>", "(Lj3/g;)V", "c", "(Lwc/d;)Ljava/lang/Object;", "Lj3/g;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RealSizeResolver implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Size size;

    public RealSizeResolver(Size size) {
        this.size = size;
    }

    @Override // p148j3.i
    public Object c(d<? super Size> dVar) {
        return this.size;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RealSizeResolver) && l.c(this.size, ((RealSizeResolver) obj).size);
    }

    public int hashCode() {
        return this.size.hashCode();
    }

    public String toString() {
        return "RealSizeResolver(size=" + this.size + ')';
    }
}
