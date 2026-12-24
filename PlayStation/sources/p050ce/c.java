package p050ce;

import kotlin.Metadata;
import p082ee.A;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"T", "value", "Lce/a;", "a", "(Ljava/lang/Object;)Lce/a;", "Lee/A;", "Lee/A;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final A f22819a = new A("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final A f22820b = new A("PENDING");

    public static final <T> a<T> a(T t10) {
        if (t10 == null) {
            t10 = (T) p066de.c.f31229a;
        }
        return new b(t10);
    }
}
