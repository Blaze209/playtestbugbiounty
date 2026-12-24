package p254q4;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f44942c;

    /* JADX INFO: renamed from: q4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
    public static class C0497a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f44944b;

        public C0497a(int i10) {
            this.f44943a = i10;
        }

        public a a() {
            return new a(this.f44943a, this.f44944b);
        }
    }

    protected a(int i10, boolean z10) {
        this.f44940a = i10;
        this.f44941b = z10;
    }

    private d<Drawable> b() {
        if (this.f44942c == null) {
            this.f44942c = new b(this.f44940a, this.f44941b);
        }
        return this.f44942c;
    }

    @Override // p254q4.e
    public d<Drawable> a(X3.a aVar, boolean z10) {
        return aVar == X3.a.MEMORY_CACHE ? c.b() : b();
    }
}
