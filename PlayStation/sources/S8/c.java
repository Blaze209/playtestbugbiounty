package S8;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements o<Character> {

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class a extends c {
        a() {
        }

        @Override // S8.o
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.b(ch);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b extends a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final char f7946q;

        b(char c10) {
            this.f7946q = c10;
        }

        @Override // S8.c
        public boolean e(char c10) {
            return c10 == this.f7946q;
        }

        public String toString() {
            return "CharMatcher.is('" + c.g(this.f7946q) + "')";
        }
    }

    /* JADX INFO: renamed from: S8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class AbstractC0118c extends a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f7947q;

        AbstractC0118c(String str) {
            this.f7947q = (String) n.j(str);
        }

        public final String toString() {
            return this.f7947q;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends AbstractC0118c {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final c f7948u = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // S8.c
        public int c(CharSequence charSequence, int i10) {
            n.m(i10, charSequence.length());
            return -1;
        }

        @Override // S8.c
        public boolean e(char c10) {
            return false;
        }
    }

    protected c() {
    }

    public static c d(char c10) {
        return new b(c10);
    }

    public static c f() {
        return d.f7948u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        n.m(i10, length);
        while (i10 < length) {
            if (e(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean e(char c10);
}
