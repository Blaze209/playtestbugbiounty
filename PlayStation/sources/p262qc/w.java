package p262qc;

import kotlin.Metadata;

/* JADX INFO: compiled from: UInt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, d2 = {"Lqc/w;", "", "", "data", "d", "(I)I", "", "h", "(I)Ljava/lang/String;", "f", "", "other", "", "e", "(ILjava/lang/Object;)Z", "q", "I", "getData$annotations", "()V", "u", "a", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class w implements Comparable<w> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int data;

    private /* synthetic */ w(int i10) {
        this.data = i10;
    }

    public static final /* synthetic */ w b(int i10) {
        return new w(i10);
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof w) && i10 == ((w) obj).getData();
    }

    public static int f(int i10) {
        return Integer.hashCode(i10);
    }

    public static String h(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(w wVar) {
        return G.a(getData(), wVar.getData());
    }

    public boolean equals(Object obj) {
        return e(this.data, obj);
    }

    public int hashCode() {
        return f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ int getData() {
        return this.data;
    }

    public String toString() {
        return h(this.data);
    }

    public static int d(int i10) {
        return i10;
    }
}
