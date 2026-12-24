package L4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
public class f<E> extends ArrayList<E> {
    private f(int i10) {
        super(i10);
    }

    public static <E> f<E> f(List<E> list) {
        return new f<>(list);
    }

    public static <E> f<E> m(E... eArr) {
        f<E> fVar = new f<>(eArr.length);
        Collections.addAll(fVar, eArr);
        return fVar;
    }

    private f(List<E> list) {
        super(list);
    }
}
