package androidx.core.text;

import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f16293a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f16294b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f16295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f16296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f16297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f16298f;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f16299b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f16300a;

        private a(boolean z10) {
            this.f16300a = z10;
        }

        @Override // androidx.core.text.t.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = t.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f16300a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f16300a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f16300a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f16301a = new b();

        private b() {
        }

        @Override // androidx.core.text.t.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = t.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static abstract class d implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f16302a;

        d(c cVar) {
            this.f16302a = cVar;
        }

        private boolean c(CharSequence charSequence, int i10, int i11) {
            int iA = this.f16302a.a(charSequence, i10, i11);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return b();
            }
            return false;
        }

        @Override // androidx.core.text.s
        public boolean a(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f16302a == null ? b() : c(charSequence, i10, i11);
        }

        protected abstract boolean b();
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f16303b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f16303b = z10;
        }

        @Override // androidx.core.text.t.d
        protected boolean b() {
            return this.f16303b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f16304b = new f();

        f() {
            super(null);
        }

        @Override // androidx.core.text.t.d
        protected boolean b() {
            return u.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f16301a;
        f16295c = new e(bVar, false);
        f16296d = new e(bVar, true);
        f16297e = new e(a.f16299b, false);
        f16298f = f.f16304b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
