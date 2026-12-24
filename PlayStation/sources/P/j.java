package P;

import A.InterfaceC0643u0;
import A.L0;
import A.Z;
import A.q1;
import A.r1;
import java.util.List;

/* JADX INFO: compiled from: StreamSharingConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements q1<h>, InterfaceC0643u0, G.n {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final Z.a<List<r1.b>> f6863L = Z.a.a("camerax.core.streamSharing.captureTypes", List.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final L0 f6864K;

    j(L0 l10) {
        this.f6864K = l10;
    }

    public List<r1.b> b0() {
        return (List) f(f6863L);
    }

    @Override // A.U0
    public Z p() {
        return this.f6864K;
    }
}
