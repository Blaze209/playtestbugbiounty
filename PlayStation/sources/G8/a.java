package G8;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f3307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0048a f3308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3309c;

    /* JADX INFO: renamed from: G8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0048a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0048a interfaceC0048a, Typeface typeface) {
        this.f3307a = typeface;
        this.f3308b = interfaceC0048a;
    }

    private void d(Typeface typeface) {
        if (this.f3309c) {
            return;
        }
        this.f3308b.a(typeface);
    }

    @Override // G8.f
    public void a(int i10) {
        d(this.f3307a);
    }

    @Override // G8.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f3309c = true;
    }
}
