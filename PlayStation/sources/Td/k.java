package Td;

import Vc.InterfaceC1186z;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8883a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f8884b = new a();

        private a() {
            super("must be a member function", null);
        }

        @Override // Td.f
        public boolean a(InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.c0() != null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f8885b = new b();

        private b() {
            super("must be a member or an extension function", null);
        }

        @Override // Td.f
        public boolean a(InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.c0() == null && functionDescriptor.j0() == null) ? false : true;
        }
    }

    public /* synthetic */ k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // Td.f
    public String b(InterfaceC1186z interfaceC1186z) {
        return f.a.a(this, interfaceC1186z);
    }

    @Override // Td.f
    public String getDescription() {
        return this.f8883a;
    }

    private k(String str) {
        this.f8883a = str;
    }
}
