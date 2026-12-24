package M7;

import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: renamed from: M7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0859i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final E f5961a = new B();

    /* JADX INFO: renamed from: M7.i$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface a<R extends L7.m, T> {
        T a(R r10);
    }

    public static <R extends L7.m, T> AbstractC3022l<T> a(L7.i<R> iVar, a<R, T> aVar) {
        E e10 = f5961a;
        C3023m c3023m = new C3023m();
        iVar.b(new C(iVar, c3023m, aVar, e10));
        return c3023m.a();
    }

    public static <R extends L7.m> AbstractC3022l<Void> b(L7.i<R> iVar) {
        return a(iVar, new D());
    }
}
