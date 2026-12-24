package Td;

import Md.AbstractC0880f0;
import Md.U;
import Vc.InterfaceC1186z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<Sc.j, U> f8962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8963c;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f8964d = new a();

        private a() {
            super("Boolean", u.f8960q, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final U c(Sc.j jVar) {
            kotlin.jvm.internal.l.g(jVar, "<this>");
            AbstractC0880f0 abstractC0880f0N = jVar.n();
            kotlin.jvm.internal.l.f(abstractC0880f0N, "getBooleanType(...)");
            return abstractC0880f0N;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f8965d = new b();

        private b() {
            super("Int", w.f8967q, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final U c(Sc.j jVar) {
            kotlin.jvm.internal.l.g(jVar, "<this>");
            AbstractC0880f0 abstractC0880f0D = jVar.D();
            kotlin.jvm.internal.l.f(abstractC0880f0D, "getIntType(...)");
            return abstractC0880f0D;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f8966d = new c();

        private c() {
            super("Unit", x.f8968q, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final U c(Sc.j jVar) {
            kotlin.jvm.internal.l.g(jVar, "<this>");
            AbstractC0880f0 abstractC0880f0Z = jVar.Z();
            kotlin.jvm.internal.l.f(abstractC0880f0Z, "getUnitType(...)");
            return abstractC0880f0Z;
        }
    }

    public /* synthetic */ v(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // Td.f
    public boolean a(InterfaceC1186z functionDescriptor) {
        kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
        return kotlin.jvm.internal.l.c(functionDescriptor.getReturnType(), this.f8962b.invoke(Cd.e.m(functionDescriptor)));
    }

    @Override // Td.f
    public String b(InterfaceC1186z interfaceC1186z) {
        return f.a.a(this, interfaceC1186z);
    }

    @Override // Td.f
    public String getDescription() {
        return this.f8963c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private v(String str, Function1<? super Sc.j, ? extends U> function1) {
        this.f8961a = str;
        this.f8962b = function1;
        this.f8963c = "must return " + str;
    }
}
