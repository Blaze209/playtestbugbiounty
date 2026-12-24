package Yd;

import java.util.Iterator;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LYd/k;", "T", "", "<init>", "()V", "value", "Lqc/E;", "g", "(Ljava/lang/Object;Lwc/d;)Ljava/lang/Object;", "", "iterator", "n", "(Ljava/util/Iterator;Lwc/d;)Ljava/lang/Object;", "LYd/i;", "sequence", "l", "(LYd/i;Lwc/d;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class k<T> {
    public abstract Object g(T t10, p352wc.d<? super E> dVar);

    public final Object l(i<? extends T> iVar, p352wc.d<? super E> dVar) {
        Object objN = n(iVar.iterator(), dVar);
        return objN == p367xc.b.e() ? objN : E.f45250a;
    }

    public abstract Object n(Iterator<? extends T> it, p352wc.d<? super E> dVar);
}
