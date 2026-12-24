package Md;

import Vc.InterfaceC1169h;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class O extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Vc.n0[] f6089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E0[] f6090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6091e;

    public /* synthetic */ O(Vc.n0[] n0VarArr, E0[] e0Arr, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n0VarArr, e0Arr, (i10 & 4) != 0 ? false : z10);
    }

    @Override // Md.H0
    public boolean b() {
        return this.f6091e;
    }

    @Override // Md.H0
    public E0 e(U key) {
        kotlin.jvm.internal.l.g(key, "key");
        InterfaceC1169h interfaceC1169hT = key.N0().t();
        Vc.n0 n0Var = interfaceC1169hT instanceof Vc.n0 ? (Vc.n0) interfaceC1169hT : null;
        if (n0Var == null) {
            return null;
        }
        int index = n0Var.getIndex();
        Vc.n0[] n0VarArr = this.f6089c;
        if (index >= n0VarArr.length || !kotlin.jvm.internal.l.c(n0VarArr[index].l(), n0Var.l())) {
            return null;
        }
        return this.f6090d[index];
    }

    @Override // Md.H0
    public boolean f() {
        return this.f6090d.length == 0;
    }

    public final E0[] i() {
        return this.f6090d;
    }

    public final Vc.n0[] j() {
        return this.f6089c;
    }

    public O(Vc.n0[] parameters, E0[] arguments, boolean z10) {
        kotlin.jvm.internal.l.g(parameters, "parameters");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        this.f6089c = parameters;
        this.f6090d = arguments;
        this.f6091e = z10;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public O(List<? extends Vc.n0> parameters, List<? extends E0> argumentsList) {
        this((Vc.n0[]) parameters.toArray(new Vc.n0[0]), (E0[]) argumentsList.toArray(new E0[0]), false, 4, null);
        kotlin.jvm.internal.l.g(parameters, "parameters");
        kotlin.jvm.internal.l.g(argumentsList, "argumentsList");
    }
}
