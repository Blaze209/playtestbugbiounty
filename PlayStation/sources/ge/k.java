package ge;

import kotlin.Metadata;
import p017ae.J;
import p082ee.C2168k;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lge/k;", "Lae/J;", "<init>", "()V", "Lwc/g;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lqc/E;", "J1", "(Lwc/g;Ljava/lang/Runnable;)V", "", "parallelism", "", "name", "L1", "(ILjava/lang/String;)Lae/J;", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class k extends J {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k f35399v = new k();

    private k() {
    }

    @Override // p017ae.J
    public void J1(p352wc.g context, Runnable block) {
        c.f35383B.P1(block, true, false);
    }

    @Override // p017ae.J
    public J L1(int parallelism, String name) {
        C2168k.a(parallelism);
        return parallelism >= j.f35396d ? C2168k.b(this, name) : super.L1(parallelism, name);
    }

    @Override // p017ae.J
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "Dispatchers.IO";
    }
}
