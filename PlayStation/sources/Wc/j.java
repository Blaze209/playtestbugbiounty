package Wc;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final h a(h first, h second) {
        kotlin.jvm.internal.l.g(first, "first");
        kotlin.jvm.internal.l.g(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new o(first, second);
    }
}
