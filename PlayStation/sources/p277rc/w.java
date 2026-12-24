package p277rc;

import Lc.f;
import app.notifee.core.event.BlockStateEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"", "", "index", "R", "(Ljava/util/List;I)I", "T", "S", "P", "(Ljava/util/List;)Ljava/util/List;", "", "Q", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class w extends v {
    public static <T> List<T> P(List<? extends T> list) {
        l.g(list, "<this>");
        return new P(list);
    }

    public static <T> List<T> Q(List<T> list) {
        l.g(list, "<this>");
        return new O(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int R(List<?> list, int i10) {
        if (i10 >= 0 && i10 <= C3181o.n(list)) {
            return C3181o.n(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new f(0, C3181o.n(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int S(List<?> list, int i10) {
        return C3181o.n(list) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int T(List<?> list, int i10) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new f(0, list.size()) + "].");
    }
}
