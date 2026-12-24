package Sc;

import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DefaultBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f8234h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Lazy<g> f8235i = p262qc.h.a(f.f8233q);

    /* JADX INFO: compiled from: DefaultBuiltIns.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return (g) g.f8235i.getValue();
        }

        private a() {
        }
    }

    public g() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g F0() {
        return new g(false, 1, null);
    }

    public g(boolean z10) {
        super(new Ld.f("DefaultBuiltIns"));
        if (z10) {
            f(false);
        }
    }

    public /* synthetic */ g(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }
}
