package F;

import com.google.common.util.concurrent.q;

/* JADX INFO: compiled from: AsyncFunction.java */
/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface a<I, O> {
    q<O> apply(I i10);
}
