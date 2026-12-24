package Nd;

import Md.AbstractC0904s;
import Md.U;
import Md.y0;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import java.util.Collection;

/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends AbstractC0904s {

    /* JADX INFO: compiled from: KotlinTypeRefiner.kt */
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6348a = new a();

        private a() {
        }

        @Override // Nd.g
        public InterfaceC1166e b(p323ud.b classId) {
            kotlin.jvm.internal.l.g(classId, "classId");
            return null;
        }

        @Override // Nd.g
        public <S extends Fd.k> S c(InterfaceC1166e classDescriptor, Fc.a<? extends S> compute) {
            kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
            kotlin.jvm.internal.l.g(compute, "compute");
            return compute.invoke();
        }

        @Override // Nd.g
        public boolean d(I moduleDescriptor) {
            kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // Nd.g
        public boolean e(y0 typeConstructor) {
            kotlin.jvm.internal.l.g(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // Nd.g
        public Collection<U> g(InterfaceC1166e classDescriptor) {
            kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
            Collection<U> collectionR = classDescriptor.l().r();
            kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
            return collectionR;
        }

        @Override // Md.AbstractC0904s
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public U a(Qd.i type) {
            kotlin.jvm.internal.l.g(type, "type");
            return (U) type;
        }

        @Override // Nd.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public InterfaceC1166e f(InterfaceC1174m descriptor) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            return null;
        }
    }

    public abstract InterfaceC1166e b(p323ud.b bVar);

    public abstract <S extends Fd.k> S c(InterfaceC1166e interfaceC1166e, Fc.a<? extends S> aVar);

    public abstract boolean d(I i10);

    public abstract boolean e(y0 y0Var);

    public abstract InterfaceC1169h f(InterfaceC1174m interfaceC1174m);

    public abstract Collection<U> g(InterfaceC1166e interfaceC1166e);

    /* JADX INFO: renamed from: h */
    public abstract U a(Qd.i iVar);
}
