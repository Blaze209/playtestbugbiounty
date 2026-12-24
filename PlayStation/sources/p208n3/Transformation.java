package p208n3;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p148j3.Size;
import p352wc.d;

/* JADX INFO: renamed from: n3.a, reason: from toString */
/* JADX INFO: compiled from: Transformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0016"}, d2 = {"Ln3/a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "input", "Lj3/g;", "size", "b", "(Landroid/graphics/Bitmap;Lj3/g;Lwc/d;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "cacheKey", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Transformation {
    public abstract String a();

    public abstract Object b(Bitmap bitmap, Size size, d<? super Bitmap> dVar);

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Transformation) && l.c(a(), ((Transformation) other).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return "Transformation(cacheKey=" + a() + ')';
    }
}
