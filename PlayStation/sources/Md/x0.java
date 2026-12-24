package Md;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Qd.o f6201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f6202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC0904s f6203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayDeque<Qd.j> f6206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Set<Qd.j> f6207j;

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public interface a {

        /* JADX INFO: renamed from: Md.x0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C0086a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f6208a;

            @Override // Md.x0.a
            public void a(Fc.a<Boolean> block) {
                kotlin.jvm.internal.l.g(block, "block");
                if (this.f6208a) {
                    return;
                }
                this.f6208a = block.invoke().booleanValue();
            }

            public final boolean b() {
                return this.f6208a;
            }
        }

        void a(Fc.a<Boolean> aVar);
    }

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f6213x = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static abstract class c {

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f6214a = new b();

            private b() {
                super(null);
            }

            @Override // Md.x0.c
            public Qd.j a(x0 state, Qd.i type) {
                kotlin.jvm.internal.l.g(state, "state");
                kotlin.jvm.internal.l.g(type, "type");
                return state.j().m(type);
            }
        }

        /* JADX INFO: renamed from: Md.x0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C0087c extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0087c f6215a = new C0087c();

            private C0087c() {
                super(null);
            }

            @Override // Md.x0.c
            public /* bridge */ /* synthetic */ Qd.j a(x0 x0Var, Qd.i iVar) {
                return (Qd.j) b(x0Var, iVar);
            }

            public Void b(x0 state, Qd.i type) {
                kotlin.jvm.internal.l.g(state, "state");
                kotlin.jvm.internal.l.g(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class d extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f6216a = new d();

            private d() {
                super(null);
            }

            @Override // Md.x0.c
            public Qd.j a(x0 state, Qd.i type) {
                kotlin.jvm.internal.l.g(state, "state");
                kotlin.jvm.internal.l.g(type, "type");
                return state.j().e0(type);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Qd.j a(x0 x0Var, Qd.i iVar);

        private c() {
        }
    }

    public x0(boolean z10, boolean z11, boolean z12, Qd.o typeSystemContext, r kotlinTypePreparator, AbstractC0904s kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f6198a = z10;
        this.f6199b = z11;
        this.f6200c = z12;
        this.f6201d = typeSystemContext;
        this.f6202e = kotlinTypePreparator;
        this.f6203f = kotlinTypeRefiner;
    }

    public static /* synthetic */ Boolean d(x0 x0Var, Qd.i iVar, Qd.i iVar2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return x0Var.c(iVar, iVar2, z10);
    }

    public Boolean c(Qd.i subType, Qd.i superType, boolean z10) {
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        return null;
    }

    public final void e() {
        ArrayDeque<Qd.j> arrayDeque = this.f6206i;
        kotlin.jvm.internal.l.d(arrayDeque);
        arrayDeque.clear();
        Set<Qd.j> set = this.f6207j;
        kotlin.jvm.internal.l.d(set);
        set.clear();
        this.f6205h = false;
    }

    public boolean f(Qd.i subType, Qd.i superType) {
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        return true;
    }

    public b g(Qd.j subType, Qd.d superType) {
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque<Qd.j> h() {
        return this.f6206i;
    }

    public final Set<Qd.j> i() {
        return this.f6207j;
    }

    public final Qd.o j() {
        return this.f6201d;
    }

    public final void k() {
        this.f6205h = true;
        if (this.f6206i == null) {
            this.f6206i = new ArrayDeque<>(4);
        }
        if (this.f6207j == null) {
            this.f6207j = Wd.l.f10459v.a();
        }
    }

    public final boolean l(Qd.i type) {
        kotlin.jvm.internal.l.g(type, "type");
        return this.f6200c && this.f6201d.c0(type);
    }

    public final boolean m() {
        return this.f6198a;
    }

    public final boolean n() {
        return this.f6199b;
    }

    public final Qd.i o(Qd.i type) {
        kotlin.jvm.internal.l.g(type, "type");
        return this.f6202e.a(type);
    }

    public final Qd.i p(Qd.i type) {
        kotlin.jvm.internal.l.g(type, "type");
        return this.f6203f.a(type);
    }

    public boolean q(Function1<? super a, p262qc.E> block) {
        kotlin.jvm.internal.l.g(block, "block");
        a.C0086a c0086a = new a.C0086a();
        block.invoke(c0086a);
        return c0086a.b();
    }
}
