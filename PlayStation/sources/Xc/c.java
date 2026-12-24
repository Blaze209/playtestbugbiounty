package Xc;

import Vc.InterfaceC1166e;
import Vc.h0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10922a = new a();

        private a() {
        }

        @Override // Xc.c
        public boolean c(InterfaceC1166e classDescriptor, h0 functionDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            l.g(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10923a = new b();

        private b() {
        }

        @Override // Xc.c
        public boolean c(InterfaceC1166e classDescriptor, h0 functionDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            l.g(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().j(d.a());
        }
    }

    boolean c(InterfaceC1166e interfaceC1166e, h0 h0Var);
}
