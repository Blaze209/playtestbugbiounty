package Yc;

import Vc.InterfaceC1174m;
import Vc.i0;

/* JADX INFO: compiled from: VariableDescriptorWithInitializerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Y extends X {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected Fc.a<Ld.j<Ad.g<?>>> f11471A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f11472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected Ld.j<Ad.g<?>> f11473z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(InterfaceC1174m interfaceC1174m, Wc.h hVar, p323ud.f fVar, Md.U u10, boolean z10, i0 i0Var) {
        super(interfaceC1174m, hVar, fVar, u10, i0Var);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (fVar == null) {
            G(2);
        }
        if (i0Var == null) {
            G(3);
        }
        this.f11472y = z10;
    }

    private static /* synthetic */ void G(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public void K0(Ld.j<Ad.g<?>> jVar, Fc.a<Ld.j<Ad.g<?>>> aVar) {
        if (aVar == null) {
            G(5);
        }
        this.f11471A = aVar;
        if (jVar == null) {
            jVar = aVar.invoke();
        }
        this.f11473z = jVar;
    }

    public void L0(Fc.a<Ld.j<Ad.g<?>>> aVar) {
        if (aVar == null) {
            G(4);
        }
        K0(null, aVar);
    }

    @Override // Vc.v0
    public Ad.g<?> T() {
        Ld.j<Ad.g<?>> jVar = this.f11473z;
        if (jVar != null) {
            return jVar.invoke();
        }
        return null;
    }

    @Override // Vc.v0
    public boolean g0() {
        return this.f11472y;
    }
}
