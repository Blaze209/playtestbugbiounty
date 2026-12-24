package Vc;

import Fd.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScopesHolderForClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g0<T extends Fd.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1166e f10120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<Nd.g, T> f10121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Nd.g f10122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ld.i f10123d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f10119f = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(g0.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10118e = new a(null);

    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T extends Fd.k> g0<T> a(InterfaceC1166e classDescriptor, Ld.n storageManager, Nd.g kotlinTypeRefinerForOwnerModule, Function1<? super Nd.g, ? extends T> scopeFactory) {
            kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
            kotlin.jvm.internal.l.g(storageManager, "storageManager");
            kotlin.jvm.internal.l.g(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            kotlin.jvm.internal.l.g(scopeFactory, "scopeFactory");
            return new g0<>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        private a() {
        }
    }

    public /* synthetic */ g0(InterfaceC1166e interfaceC1166e, Ld.n nVar, Function1 function1, Nd.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1166e, nVar, function1, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fd.k d(g0 g0Var, Nd.g gVar) {
        return g0Var.f10121b.invoke(gVar);
    }

    private final T e() {
        return (T) Ld.m.a(this.f10123d, this, f10119f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fd.k f(g0 g0Var) {
        return g0Var.f10121b.invoke(g0Var.f10122c);
    }

    public final T c(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.d(Cd.e.s(this.f10120a))) {
            return (T) e();
        }
        Md.y0 y0VarL = this.f10120a.l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.e(y0VarL) ? (T) e() : (T) kotlinTypeRefiner.c(this.f10120a, new f0(this, kotlinTypeRefiner));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private g0(InterfaceC1166e interfaceC1166e, Ld.n nVar, Function1<? super Nd.g, ? extends T> function1, Nd.g gVar) {
        this.f10120a = interfaceC1166e;
        this.f10121b = function1;
        this.f10122c = gVar;
        this.f10123d = nVar.f(new e0(this));
    }
}
