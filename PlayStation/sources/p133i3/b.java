package p133i3;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p017ae.InterfaceC1341x0;

/* JADX INFO: compiled from: RequestDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Li3/b;", "Li3/o;", "Lae/x0;", "job", "f", "(Lae/x0;)Lae/x0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "q", "Lae/x0;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements o {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1341x0 job;

    private /* synthetic */ b(InterfaceC1341x0 interfaceC1341x0) {
        this.job = interfaceC1341x0;
    }

    public static final /* synthetic */ b b(InterfaceC1341x0 interfaceC1341x0) {
        return new b(interfaceC1341x0);
    }

    public static boolean g(InterfaceC1341x0 interfaceC1341x0, Object obj) {
        return (obj instanceof b) && l.c(interfaceC1341x0, ((b) obj).getJob());
    }

    public static int h(InterfaceC1341x0 interfaceC1341x0) {
        return interfaceC1341x0.hashCode();
    }

    public static String i(InterfaceC1341x0 interfaceC1341x0) {
        return "BaseRequestDelegate(job=" + interfaceC1341x0 + ')';
    }

    public boolean equals(Object other) {
        return g(this.job, other);
    }

    public int hashCode() {
        return h(this.job);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ InterfaceC1341x0 getJob() {
        return this.job;
    }

    public String toString() {
        return i(this.job);
    }

    public static InterfaceC1341x0 f(InterfaceC1341x0 interfaceC1341x0) {
        return interfaceC1341x0;
    }
}
