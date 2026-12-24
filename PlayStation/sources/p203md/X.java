package p203md;

import Dd.e;
import java.util.Map;
import kotlin.jvm.internal.l;
import p218nd.F;
import p262qc.E;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2993h f40322a = new C2993h(EnumC2996k.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2993h f40323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2993h f40324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, Y> f40325d;

    static {
        EnumC2996k enumC2996k = EnumC2996k.NOT_NULL;
        f40323b = new C2993h(enumC2996k, null, false, false, 8, null);
        f40324c = new C2993h(enumC2996k, null, true, false, 8, null);
        F f10 = F.f40920a;
        String strH = f10.h("Object");
        String strG = f10.g("Predicate");
        String strG2 = f10.g("Function");
        String strG3 = f10.g("Consumer");
        String strG4 = f10.g("BiFunction");
        String strG5 = f10.g("BiConsumer");
        String strG6 = f10.g("UnaryOperator");
        String strI = f10.i("stream/Stream");
        String strI2 = f10.i("Optional");
        f0 f0Var = new f0();
        f0.a.b(new f0.a(f0Var, f10.i("Iterator")), "forEachRemaining", null, new C2998m(strG3), 2, null);
        f0.a.b(new f0.a(f0Var, f10.h("Iterable")), "spliterator", null, new C3008x(f10), 2, null);
        f0.a aVar = new f0.a(f0Var, f10.i("Collection"));
        f0.a.b(aVar, "removeIf", null, new I(strG), 2, null);
        f0.a.b(aVar, "stream", null, new P(strI), 2, null);
        f0.a.b(aVar, "parallelStream", null, new Q(strI), 2, null);
        f0.a aVar2 = new f0.a(f0Var, f10.i("List"));
        f0.a.b(aVar2, "replaceAll", null, new S(strG6), 2, null);
        aVar2.a("addFirst", "2.1", new T(strH));
        aVar2.a("addLast", "2.1", new U(strH));
        aVar2.a("removeFirst", "2.1", new V(strH));
        aVar2.a("removeLast", "2.1", new W(strH));
        f0.a aVar3 = new f0.a(f0Var, f10.i("LinkedList"));
        aVar3.a("addFirst", "2.1", new C2999n(strH));
        aVar3.a("addLast", "2.1", new C3000o(strH));
        aVar3.a("removeFirst", "2.1", new C3001p(strH));
        aVar3.a("removeLast", "2.1", new C3002q(strH));
        f0.a aVar4 = new f0.a(f0Var, f10.i("Map"));
        f0.a.b(aVar4, "forEach", null, new r(strG5), 2, null);
        f0.a.b(aVar4, "putIfAbsent", null, new C3003s(strH), 2, null);
        f0.a.b(aVar4, "replace", null, new C3004t(strH), 2, null);
        f0.a.b(aVar4, "replace", null, new C3005u(strH), 2, null);
        f0.a.b(aVar4, "replaceAll", null, new C3006v(strG4), 2, null);
        f0.a.b(aVar4, "compute", null, new C3007w(strH, strG4), 2, null);
        f0.a.b(aVar4, "computeIfAbsent", null, new C3009y(strH, strG2), 2, null);
        f0.a.b(aVar4, "computeIfPresent", null, new C3010z(strH, strG4), 2, null);
        f0.a.b(aVar4, "merge", null, new A(strH, strG4), 2, null);
        f0.a aVar5 = new f0.a(f0Var, strI2);
        f0.a.b(aVar5, "empty", null, new B(strI2), 2, null);
        f0.a.b(aVar5, "of", null, new C(strH, strI2), 2, null);
        f0.a.b(aVar5, "ofNullable", null, new D(strH, strI2), 2, null);
        f0.a.b(aVar5, "get", null, new E(strH), 2, null);
        f0.a.b(aVar5, "ifPresent", null, new F(strG3), 2, null);
        f0.a.b(new f0.a(f0Var, f10.h("ref/Reference")), "get", null, new G(strH), 2, null);
        f0.a.b(new f0.a(f0Var, strG), "test", null, new H(strH), 2, null);
        f0.a.b(new f0.a(f0Var, f10.g("BiPredicate")), "test", null, new J(strH), 2, null);
        f0.a.b(new f0.a(f0Var, strG3), "accept", null, new K(strH), 2, null);
        f0.a.b(new f0.a(f0Var, strG5), "accept", null, new L(strH), 2, null);
        f0.a.b(new f0.a(f0Var, strG2), "apply", null, new M(strH), 2, null);
        f0.a.b(new f0.a(f0Var, strG4), "apply", null, new N(strH), 2, null);
        f0.a.b(new f0.a(f0Var, f10.g("Supplier")), "get", null, new O(strH), 2, null);
        f40325d = f0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E A(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b);
        function.c(e.BOOLEAN);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E B(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str, c2993h);
        function.c(e.BOOLEAN);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E C(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E D(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E E(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.d(str, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E F(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str, c2993h);
        function.d(str, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E G(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E H(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h, c2993h);
        function.c(e.BOOLEAN);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E I(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.d(str, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E J(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.d(str, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E a(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E b(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E c(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E d(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E e(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E f(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E g(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E h(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E i(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E j(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40323b);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E k(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E l(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str, c2993h);
        function.d(str, f40322a);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E m(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str, c2993h);
        function.d(str, f40322a);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E n(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str, c2993h);
        function.b(str, c2993h);
        function.c(e.BOOLEAN);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E o(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h, c2993h, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E p(String str, String str2, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        C2993h c2993h2 = f40322a;
        function.b(str2, c2993h, c2993h, c2993h2, c2993h2);
        function.d(str, c2993h2);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E q(String str, String str2, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        function.b(str2, c2993h, c2993h, c2993h);
        function.d(str, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E r(String str, String str2, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        C2993h c2993h2 = f40324c;
        C2993h c2993h3 = f40322a;
        function.b(str2, c2993h, c2993h, c2993h2, c2993h3);
        function.d(str, c2993h3);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E s(String str, String str2, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40323b;
        function.b(str, c2993h);
        C2993h c2993h2 = f40324c;
        function.b(str, c2993h2);
        C2993h c2993h3 = f40322a;
        function.b(str2, c2993h, c2993h2, c2993h2, c2993h3);
        function.d(str, c2993h3);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E t(F f10, f0.a.C0453a function) {
        l.g(function, "$this$function");
        String strI = f10.i("Spliterator");
        C2993h c2993h = f40323b;
        function.d(strI, c2993h, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E u(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40323b, f40324c);
        return E.f45250a;
    }

    public static final Map<String, Y> u0() {
        return f40325d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E v(String str, String str2, f0.a.C0453a function) {
        l.g(function, "$this$function");
        C2993h c2993h = f40324c;
        function.b(str, c2993h);
        function.d(str2, f40323b, c2993h);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E w(String str, String str2, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40322a);
        function.d(str2, f40323b, f40324c);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E x(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40324c);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E y(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.b(str, f40323b, f40324c);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E z(String str, f0.a.C0453a function) {
        l.g(function, "$this$function");
        function.d(str, f40322a);
        return E.f45250a;
    }
}
