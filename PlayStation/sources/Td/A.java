package Td;

import Vc.InterfaceC1186z;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class A implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8856a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8857b;

        public a(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i10);
            sb2.append(" value parameter");
            sb2.append(i10 > 1 ? "s" : "");
            super(sb2.toString(), null);
            this.f8857b = i10;
        }

        @Override // Td.f
        public boolean a(InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().size() >= this.f8857b;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8858b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", null);
            this.f8858b = i10;
        }

        @Override // Td.f
        public boolean a(InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().size() == this.f8858b;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f8859b = new c();

        private c() {
            super("must have no value parameters", null);
        }

        @Override // Td.f
        public boolean a(InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().isEmpty();
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class d extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f8860b = new d();

        private d() {
            super("must have a single value parameter", null);
        }

        @Override // Td.f
        public boolean a(InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().size() == 1;
        }
    }

    public /* synthetic */ A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // Td.f
    public String b(InterfaceC1186z interfaceC1186z) {
        return f.a.a(this, interfaceC1186z);
    }

    @Override // Td.f
    public String getDescription() {
        return this.f8856a;
    }

    private A(String str) {
        this.f8856a = str;
    }
}
