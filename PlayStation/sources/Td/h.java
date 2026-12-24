package Td;

import Vc.InterfaceC1186z;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323ud.f f8872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Zd.j f8873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<p323ud.f> f8874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1<InterfaceC1186z, String> f8875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f8876e;

    /* JADX INFO: compiled from: modifierChecks.kt */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f8877q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InterfaceC1186z interfaceC1186z) {
            kotlin.jvm.internal.l.g(interfaceC1186z, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    static final class b implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f8878q = new b();

        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InterfaceC1186z interfaceC1186z) {
            kotlin.jvm.internal.l.g(interfaceC1186z, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    static final class c implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f8879q = new c();

        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InterfaceC1186z interfaceC1186z) {
            kotlin.jvm.internal.l.g(interfaceC1186z, "<this>");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(p323ud.f fVar, Zd.j jVar, Collection<p323ud.f> collection, Function1<? super InterfaceC1186z, String> function1, f... fVarArr) {
        this.f8872a = fVar;
        this.f8873b = jVar;
        this.f8874c = collection;
        this.f8875d = function1;
        this.f8876e = fVarArr;
    }

    public final g a(InterfaceC1186z functionDescriptor) {
        kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
        for (f fVar : this.f8876e) {
            String strB = fVar.b(functionDescriptor);
            if (strB != null) {
                return new g.b(strB);
            }
        }
        String strInvoke = this.f8875d.invoke(functionDescriptor);
        return strInvoke != null ? new g.b(strInvoke) : g.c.f8871b;
    }

    public final boolean b(InterfaceC1186z functionDescriptor) {
        kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
        if (this.f8872a != null && !kotlin.jvm.internal.l.c(functionDescriptor.getName(), this.f8872a)) {
            return false;
        }
        if (this.f8873b != null) {
            String strD = functionDescriptor.getName().d();
            kotlin.jvm.internal.l.f(strD, "asString(...)");
            if (!this.f8873b.b(strD)) {
                return false;
            }
        }
        Collection<p323ud.f> collection = this.f8874c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ h(p323ud.f fVar, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, fVarArr, (Function1<? super InterfaceC1186z, String>) ((i10 & 4) != 0 ? a.f8877q : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(p323ud.f name, f[] checks, Function1<? super InterfaceC1186z, String> additionalChecks) {
        this(name, (Zd.j) null, (Collection<p323ud.f>) null, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(checks, "checks");
        kotlin.jvm.internal.l.g(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(Zd.j jVar, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, fVarArr, (Function1<? super InterfaceC1186z, String>) ((i10 & 4) != 0 ? b.f8878q : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Zd.j regex, f[] checks, Function1<? super InterfaceC1186z, String> additionalChecks) {
        this((p323ud.f) null, regex, (Collection<p323ud.f>) null, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.l.g(regex, "regex");
        kotlin.jvm.internal.l.g(checks, "checks");
        kotlin.jvm.internal.l.g(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(Collection collection, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<p323ud.f>) collection, fVarArr, (Function1<? super InterfaceC1186z, String>) ((i10 & 4) != 0 ? c.f8879q : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Collection<p323ud.f> nameList, f[] checks, Function1<? super InterfaceC1186z, String> additionalChecks) {
        this((p323ud.f) null, (Zd.j) null, nameList, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.l.g(nameList, "nameList");
        kotlin.jvm.internal.l.g(checks, "checks");
        kotlin.jvm.internal.l.g(additionalChecks, "additionalChecks");
    }
}
