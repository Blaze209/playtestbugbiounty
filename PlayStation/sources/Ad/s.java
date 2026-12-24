package Ad;

import Md.U;
import Md.y0;
import Vc.I;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: IntegerValueTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<U> f577c;

    public Void c() {
        return null;
    }

    @Override // Md.y0
    public List<n0> getParameters() {
        return C3181o.l();
    }

    @Override // Md.y0
    public Sc.j q() {
        return this.f576b.q();
    }

    @Override // Md.y0
    public Collection<U> r() {
        return this.f577c;
    }

    @Override // Md.y0
    public y0 s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Md.y0
    public /* bridge */ /* synthetic */ InterfaceC1169h t() {
        return (InterfaceC1169h) c();
    }

    public String toString() {
        return "IntegerValueType(" + this.f575a + ')';
    }

    @Override // Md.y0
    public boolean u() {
        return false;
    }
}
