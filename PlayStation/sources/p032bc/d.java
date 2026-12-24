package p032bc;

import com.swmansion.rnscreens.M;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: ChildDrawingOrderStrategyImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0005R\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lbc/d;", "Lbc/b;", "<init>", "()V", "", "Lcom/swmansion/rnscreens/M$b;", "Lcom/swmansion/rnscreens/M;", "drawingOperations", "Lqc/E;", "a", "(Ljava/util/List;)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends b {
    public d() {
        super(false, 1, null);
    }

    @Override // p032bc.a
    public void a(List<M.b> drawingOperations) {
        l.g(drawingOperations, "drawingOperations");
        if (getEnabled()) {
            C3181o.U(drawingOperations);
        }
    }
}
