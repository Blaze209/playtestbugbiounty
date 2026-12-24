package p143id;

import kotlin.jvm.functions.Function1;
import p128hd.k;
import p323ud.f;

/* JADX INFO: renamed from: id.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2835t implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2841z f37241q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final k f37242u;

    public C2835t(C2841z c2841z, k kVar) {
        this.f37241q = c2841z;
        this.f37242u = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C2841z.i1(this.f37241q, this.f37242u, (f) obj);
    }
}
