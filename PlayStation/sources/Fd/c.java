package Fd;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2556a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f2557b;

        static {
            d.a aVar = d.f2559c;
            f2557b = (~(aVar.i() | aVar.d())) & aVar.b();
        }

        private a() {
        }

        @Override // Fd.c
        public int a() {
            return f2557b;
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2558a = new b();

        private b() {
        }

        @Override // Fd.c
        public int a() {
            return 0;
        }
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
