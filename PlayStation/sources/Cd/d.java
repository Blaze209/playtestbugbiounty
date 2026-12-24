package Cd;

import Vc.InterfaceC1163b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class d implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f1436q;

    public d(boolean z10) {
        this.f1436q = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return e.A(this.f1436q, (InterfaceC1163b) obj);
    }
}
