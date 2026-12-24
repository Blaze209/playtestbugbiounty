package U;

import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: U.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Quality.java */
/* JADX INFO: loaded from: classes.dex */
public class C1129x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1129x f9305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1129x f9306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1129x f9307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1129x f9308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1129x f9309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1129x f9310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final C1129x f9311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<C1129x> f9312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<C1129x> f9313i;

    /* JADX INFO: renamed from: U.x$b */
    /* JADX INFO: compiled from: Quality.java */
    public static abstract class b extends C1129x {
        public b() {
            super();
        }

        static b f(int i10, String str, List<Size> list) {
            return new C1114j(i10, str, list);
        }

        public abstract String c();

        public abstract List<Size> d();

        public abstract int e();
    }

    static {
        b bVarF = b.f(4, "SD", Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        f9305a = bVarF;
        b bVarF2 = b.f(5, "HD", Collections.singletonList(new Size(1280, 720)));
        f9306b = bVarF2;
        b bVarF3 = b.f(6, "FHD", Collections.singletonList(new Size(1920, 1080)));
        f9307c = bVarF3;
        b bVarF4 = b.f(8, "UHD", Collections.singletonList(new Size(3840, 2160)));
        f9308d = bVarF4;
        b bVarF5 = b.f(0, "LOWEST", Collections.emptyList());
        f9309e = bVarF5;
        b bVarF6 = b.f(1, "HIGHEST", Collections.emptyList());
        f9310f = bVarF6;
        f9311g = b.f(-1, "NONE", Collections.emptyList());
        f9312h = new HashSet(Arrays.asList(bVarF5, bVarF6, bVarF, bVarF2, bVarF3, bVarF4));
        f9313i = Arrays.asList(bVarF4, bVarF3, bVarF2, bVarF);
    }

    static boolean a(C1129x c1129x) {
        return f9312h.contains(c1129x);
    }

    public static List<C1129x> b() {
        return new ArrayList(f9313i);
    }

    private C1129x() {
    }
}
