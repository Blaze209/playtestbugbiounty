package Md;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0877e extends AbstractC0880f0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f6132x = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Nd.r f6133u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f6134v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Fd.k f6135w;

    /* JADX INFO: renamed from: Md.e$a */
    /* JADX INFO: compiled from: StubTypes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC0877e(Nd.r originalTypeVariable, boolean z10) {
        kotlin.jvm.internal.l.g(originalTypeVariable, "originalTypeVariable");
        this.f6133u = originalTypeVariable;
        this.f6134v = z10;
        this.f6135w = Od.l.b(Od.h.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // Md.U
    public List<E0> L0() {
        return C3181o.l();
    }

    @Override // Md.U
    public u0 M0() {
        return u0.f6192u.j();
    }

    @Override // Md.U
    public boolean O0() {
        return this.f6134v;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        return z10 == O0() ? this : X0(z10);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return this;
    }

    public final Nd.r W0() {
        return this.f6133u;
    }

    public abstract AbstractC0877e X0(boolean z10);

    @Override // Md.P0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public AbstractC0877e X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Md.U
    public Fd.k r() {
        return this.f6135w;
    }
}
