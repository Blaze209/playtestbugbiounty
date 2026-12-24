package p032bc;

import com.swmansion.rnscreens.M;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: ChildDrawingOrderStrategyImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0010\u0010\t\u001a\f\u0012\b\u0012\u00060\u0007R\u00020\b0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lbc/c;", "Lbc/b;", "", "startIndex", "<init>", "(I)V", "", "Lcom/swmansion/rnscreens/M$b;", "Lcom/swmansion/rnscreens/M;", "drawingOperations", "Lqc/E;", "a", "(Ljava/util/List;)V", "b", "I", "getStartIndex", "()I", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int startIndex;

    public c(int i10) {
        super(false, 1, null);
        this.startIndex = i10;
    }

    @Override // p032bc.a
    public void a(List<M.b> drawingOperations) {
        l.g(drawingOperations, "drawingOperations");
        if (getEnabled()) {
            int i10 = this.startIndex;
            for (int iN = C3181o.n(drawingOperations); i10 < iN; iN--) {
                Collections.swap(drawingOperations, i10, iN);
                i10++;
            }
        }
    }
}
