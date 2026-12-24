package Td;

import Vc.InterfaceC1174m;

/* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface l {

    /* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8886a = new a();

        private a() {
        }

        @Override // Td.l
        public boolean a(InterfaceC1174m what, InterfaceC1174m from) {
            kotlin.jvm.internal.l.g(what, "what");
            kotlin.jvm.internal.l.g(from, "from");
            return true;
        }
    }

    boolean a(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2);
}
