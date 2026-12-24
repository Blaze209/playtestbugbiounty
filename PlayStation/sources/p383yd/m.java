package p383yd;

import Vc.InterfaceC1163b;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends n {
    @Override // p383yd.n
    public void b(InterfaceC1163b first, InterfaceC1163b second) {
        l.g(first, "first");
        l.g(second, "second");
        e(first, second);
    }

    @Override // p383yd.n
    public void c(InterfaceC1163b fromSuper, InterfaceC1163b fromCurrent) {
        l.g(fromSuper, "fromSuper");
        l.g(fromCurrent, "fromCurrent");
        e(fromSuper, fromCurrent);
    }

    protected abstract void e(InterfaceC1163b interfaceC1163b, InterfaceC1163b interfaceC1163b2);
}
