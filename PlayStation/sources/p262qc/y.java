package p262qc;

import kotlin.Metadata;

/* JADX INFO: compiled from: ULong.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0017"}, d2 = {"Lqc/y;", "", "", "data", "d", "(J)J", "", "h", "(J)Ljava/lang/String;", "", "f", "(J)I", "", "other", "", "e", "(JLjava/lang/Object;)Z", "q", "J", "getData$annotations", "()V", "u", "a", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class y implements Comparable<y> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final long data;

    private /* synthetic */ y(long j10) {
        this.data = j10;
    }

    public static final /* synthetic */ y b(long j10) {
        return new y(j10);
    }

    public static boolean e(long j10, Object obj) {
        return (obj instanceof y) && j10 == ((y) obj).getData();
    }

    public static int f(long j10) {
        return Long.hashCode(j10);
    }

    public static String h(long j10) {
        return G.c(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(y yVar) {
        return G.b(getData(), yVar.getData());
    }

    public boolean equals(Object obj) {
        return e(this.data, obj);
    }

    public int hashCode() {
        return f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getData() {
        return this.data;
    }

    public String toString() {
        return h(this.data);
    }

    public static long d(long j10) {
        return j10;
    }
}
