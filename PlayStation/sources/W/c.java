package W;

import A.J0;
import com.google.common.util.concurrent.q;

/* JADX INFO: compiled from: BufferProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface c<T> extends J0<a> {

    /* JADX INFO: compiled from: BufferProvider.java */
    public enum a {
        ACTIVE,
        INACTIVE
    }

    q<T> b();
}
