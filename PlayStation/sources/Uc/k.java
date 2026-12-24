package Uc;

import Vc.I;
import Yc.F;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.D;
import p277rc.C3181o;

/* JADX INFO: compiled from: JvmBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends Sc.j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f9608k = {D.h(new kotlin.jvm.internal.x(D.b(k.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f9609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Fc.a<b> f9610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Ld.i f9611j;

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f9616x = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I f9617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9618b;

        public b(I ownerModuleDescriptor, boolean z10) {
            kotlin.jvm.internal.l.g(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f9617a = ownerModuleDescriptor;
            this.f9618b = z10;
        }

        public final I a() {
            return this.f9617a;
        }

        public final boolean b() {
            return this.f9618b;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9619a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9619a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Ld.n storageManager, a kind) {
        super(storageManager);
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(kind, "kind");
        this.f9609h = kind;
        this.f9611j = storageManager.f(new h(this, storageManager));
        int i10 = c.f9619a[kind.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                f(false);
            } else {
                if (i10 != 3) {
                    throw new p262qc.l();
                }
                f(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u I0(k kVar, Ld.n nVar) {
        F fR = kVar.r();
        kotlin.jvm.internal.l.f(fR, "getBuiltInsModule(...)");
        return new u(fR, nVar, new j(kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b J0(k kVar) {
        Fc.a<b> aVar = kVar.f9610i;
        if (aVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        b bVarInvoke = aVar.invoke();
        kVar.f9610i = null;
        return bVarInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b N0(I i10, boolean z10) {
        return new b(i10, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Sc.j
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public List<Xc.b> v() {
        Iterable<Xc.b> iterableV = super.v();
        kotlin.jvm.internal.l.f(iterableV, "getClassDescriptorFactories(...)");
        Ld.n nVarU = U();
        kotlin.jvm.internal.l.f(nVarU, "getStorageManager(...)");
        F fR = r();
        kotlin.jvm.internal.l.f(fR, "getBuiltInsModule(...)");
        return C3181o.y0(iterableV, new g(nVarU, fR, null, 4, null));
    }

    public final u L0() {
        return (u) Ld.m.a(this.f9611j, this, f9608k[0]);
    }

    @Override // Sc.j
    protected Xc.c M() {
        return L0();
    }

    public final void M0(I moduleDescriptor, boolean z10) {
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        O0(new i(moduleDescriptor, z10));
    }

    public final void O0(Fc.a<b> computation) {
        kotlin.jvm.internal.l.g(computation, "computation");
        this.f9610i = computation;
    }

    @Override // Sc.j
    protected Xc.a g() {
        return L0();
    }
}
