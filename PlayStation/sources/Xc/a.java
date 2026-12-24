package Xc;

import Md.U;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.h0;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: Xc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
    public static final class C0160a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0160a f10921a = new C0160a();

        private C0160a() {
        }

        @Override // Xc.a
        public Collection<f> a(InterfaceC1166e classDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            return C3181o.l();
        }

        @Override // Xc.a
        public Collection<InterfaceC1165d> b(InterfaceC1166e classDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            return C3181o.l();
        }

        @Override // Xc.a
        public Collection<h0> d(f name, InterfaceC1166e classDescriptor) {
            l.g(name, "name");
            l.g(classDescriptor, "classDescriptor");
            return C3181o.l();
        }

        @Override // Xc.a
        public Collection<U> e(InterfaceC1166e classDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            return C3181o.l();
        }
    }

    Collection<f> a(InterfaceC1166e interfaceC1166e);

    Collection<InterfaceC1165d> b(InterfaceC1166e interfaceC1166e);

    Collection<h0> d(f fVar, InterfaceC1166e interfaceC1166e);

    Collection<U> e(InterfaceC1166e interfaceC1166e);
}
