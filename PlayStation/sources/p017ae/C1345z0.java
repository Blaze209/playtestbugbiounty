package p017ae;

import kotlin.Metadata;

/* JADX INFO: renamed from: ae.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, d2 = {"Lae/z0;", "Lae/D0;", "Lae/y;", "Lae/x0;", "parent", "<init>", "(Lae/x0;)V", "", "v0", "()Z", "v", "Z", "C", "handlesException", "E", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1345z0 extends D0 implements InterfaceC1342y {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean handlesException;

    public C1345z0(InterfaceC1341x0 interfaceC1341x0) {
        super(true);
        N(interfaceC1341x0);
        this.handlesException = v0();
    }

    private final boolean v0() {
        D0 d0U;
        InterfaceC1330s interfaceC1330sG = G();
        C1332t c1332t = interfaceC1330sG instanceof C1332t ? (C1332t) interfaceC1330sG : null;
        if (c1332t != null && (d0U = c1332t.u()) != null) {
            while (!d0U.getHandlesException()) {
                InterfaceC1330s interfaceC1330sG2 = d0U.G();
                C1332t c1332t2 = interfaceC1330sG2 instanceof C1332t ? (C1332t) interfaceC1330sG2 : null;
                if (c1332t2 == null || (d0U = c1332t2.u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p017ae.D0
    /* JADX INFO: renamed from: C, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // p017ae.D0
    public boolean E() {
        return true;
    }
}
