package p255q5;

import Lc.f;
import Lc.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;
import p277rc.G;

/* JADX INFO: compiled from: CircularList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lq5/h;", "", "", "size", "<init>", "(I)V", "from", "target", "length", "", "c", "(III)Z", "a", "(I)I", "", "d", "(II)Ljava/util/List;", "I", "b", "()I", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int size;

    public h(int i10) {
        this.size = i10;
    }

    public final int a(int target) {
        int i10 = target % this.size;
        Integer numValueOf = Integer.valueOf(i10);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i10 + this.size;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final boolean c(int from, int target, int length) {
        int iA = a(length + from);
        if (from < iA) {
            if (from <= target && target <= iA) {
                return true;
            }
        } else {
            if (from <= target && target <= this.size) {
                return true;
            }
            if (target >= 0 && target <= iA) {
                return true;
            }
        }
        return false;
    }

    public final List<Integer> d(int from, int length) {
        f fVarP = g.p(0, length);
        ArrayList arrayList = new ArrayList(C3181o.w(fVarP, 10));
        Iterator<Integer> it = fVarP.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(a(((G) it).c() + from)));
        }
        return arrayList;
    }
}
