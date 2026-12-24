package Pc;

import Vc.InterfaceC1186z;
import Yc.C1247o;
import kotlin.Metadata;

/* JADX INFO: renamed from: Pc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LPc/j;", "LYc/o;", "LPc/A;", "Lqc/E;", "LPc/d0;", "container", "<init>", "(LPc/d0;)V", "LVc/a0;", "descriptor", "data", "visitPropertyDescriptor", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lqc/E;)LPc/A;", "LVc/z;", "visitFunctionDescriptor", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lqc/E;)LPc/A;", "a", "LPc/d0;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1027j extends C1247o<A<?>, p262qc.E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1016d0 container;

    public C1027j(AbstractC1016d0 container) {
        kotlin.jvm.internal.l.g(container, "container");
        this.container = container;
    }

    @Override // Yc.C1247o, Vc.InterfaceC1176o
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public A<?> e(InterfaceC1186z descriptor, p262qc.E data) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(data, "data");
        return new C1026i0(this.container, descriptor);
    }

    @Override // Vc.InterfaceC1176o
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public A<?> g(Vc.a0 descriptor, p262qc.E data) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(data, "data");
        int i10 = (descriptor.c0() != null ? 1 : 0) + (descriptor.j0() != null ? 1 : 0);
        if (descriptor.g0()) {
            if (i10 == 0) {
                return new C1030k0(this.container, descriptor);
            }
            if (i10 == 1) {
                return new C1034m0(this.container, descriptor);
            }
            if (i10 == 2) {
                return new C1038o0(this.container, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new B0(this.container, descriptor);
            }
            if (i10 == 1) {
                return new E0(this.container, descriptor);
            }
            if (i10 == 2) {
                return new H0(this.container, descriptor);
            }
        }
        throw new Y0("Unsupported property: " + descriptor);
    }
}
