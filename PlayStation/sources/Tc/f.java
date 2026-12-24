package Tc;

import Sc.p;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: FunctionTypeKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323ud.c f8842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p323ud.b f8845d;

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class a extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8846e = new a();

        private a() {
            super(p.f8283A, "Function", false, null);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f8847e = new b();

        private b() {
            super(p.f8314x, "KFunction", true, null);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f8848e = new c();

        private c() {
            super(p.f8314x, "KSuspendFunction", true, null);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class d extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f8849e = new d();

        private d() {
            super(p.f8309s, "SuspendFunction", false, null);
        }
    }

    public f(p323ud.c packageFqName, String classNamePrefix, boolean z10, p323ud.b bVar) {
        l.g(packageFqName, "packageFqName");
        l.g(classNamePrefix, "classNamePrefix");
        this.f8842a = packageFqName;
        this.f8843b = classNamePrefix;
        this.f8844c = z10;
        this.f8845d = bVar;
    }

    public final String a() {
        return this.f8843b;
    }

    public final p323ud.c b() {
        return this.f8842a;
    }

    public final p323ud.f c(int i10) {
        p323ud.f fVarJ = p323ud.f.j(this.f8843b + i10);
        l.f(fVarJ, "identifier(...)");
        return fVarJ;
    }

    public String toString() {
        return this.f8842a + '.' + this.f8843b + 'N';
    }
}
