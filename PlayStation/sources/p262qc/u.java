package p262qc;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: UByte.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0017"}, d2 = {"Lqc/u;", "", "", "data", "d", "(B)B", "", "h", "(B)Ljava/lang/String;", "", "f", "(B)I", "", "other", "", "e", "(BLjava/lang/Object;)Z", "q", "B", "getData$annotations", "()V", "u", "a", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class u implements Comparable<u> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final byte data;

    private /* synthetic */ u(byte b10) {
        this.data = b10;
    }

    public static final /* synthetic */ u b(byte b10) {
        return new u(b10);
    }

    public static boolean e(byte b10, Object obj) {
        return (obj instanceof u) && b10 == ((u) obj).getData();
    }

    public static int f(byte b10) {
        return Byte.hashCode(b10);
    }

    public static String h(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(u uVar) {
        return l.h(getData() & 255, uVar.getData() & 255);
    }

    public boolean equals(Object obj) {
        return e(this.data, obj);
    }

    public int hashCode() {
        return f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ byte getData() {
        return this.data;
    }

    public String toString() {
        return h(this.data);
    }

    public static byte d(byte b10) {
        return b10;
    }
}
