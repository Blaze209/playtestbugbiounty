package Vc;

/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final H<D> f10070a = new H<>("InvalidModuleNotifier");

    public static final void a(I i10) {
        kotlin.jvm.internal.l.g(i10, "<this>");
        D d10 = (D) i10.r0(f10070a);
        if (d10 != null) {
            d10.a(i10);
            return;
        }
        throw new B("Accessing invalid module descriptor " + i10);
    }
}
