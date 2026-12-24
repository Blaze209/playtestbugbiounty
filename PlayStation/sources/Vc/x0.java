package Vc;

import java.util.Map;

/* JADX INFO: compiled from: Visibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f10151a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<y0, Integer> f10152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f10153c;

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class a extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f10154c = new a();

        private a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class b extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f10155c = new b();

        private b() {
            super("internal", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class c extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f10156c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class d extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f10157c = new d();

        private d() {
            super("local", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class e extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f10158c = new e();

        private e() {
            super("private", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class f extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f10159c = new f();

        private f() {
            super("private_to_this", false);
        }

        @Override // Vc.y0
        public String b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class g extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f10160c = new g();

        private g() {
            super("protected", true);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class h extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f10161c = new h();

        private h() {
            super("public", true);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class i extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f10162c = new i();

        private i() {
            super("unknown", false);
        }
    }

    static {
        Map mapC = p277rc.I.c();
        mapC.put(f.f10159c, 0);
        mapC.put(e.f10158c, 0);
        mapC.put(b.f10155c, 1);
        mapC.put(g.f10160c, 1);
        h hVar = h.f10161c;
        mapC.put(hVar, 2);
        f10152b = p277rc.I.b(mapC);
        f10153c = hVar;
    }

    private x0() {
    }

    public final Integer a(y0 first, y0 second) {
        kotlin.jvm.internal.l.g(first, "first");
        kotlin.jvm.internal.l.g(second, "second");
        if (first == second) {
            return 0;
        }
        Map<y0, Integer> map = f10152b;
        Integer num = map.get(first);
        Integer num2 = map.get(second);
        if (num == null || num2 == null || kotlin.jvm.internal.l.c(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean b(y0 visibility) {
        kotlin.jvm.internal.l.g(visibility, "visibility");
        return visibility == e.f10158c || visibility == f.f10159c;
    }
}
