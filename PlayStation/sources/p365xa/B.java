package p365xa;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PushClusterException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lxa/B;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lxa/A;", "error", "", "message", "<init>", "(Lxa/A;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "q", "Lxa/A;", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class B extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final A error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(A error, String str) {
        super(str);
        l.g(error, "error");
        this.error = error;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ", " + this.error;
    }
}
