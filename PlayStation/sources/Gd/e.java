package Gd;

import Md.AbstractC0880f0;
import Vc.InterfaceC1166e;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ImplicitClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public class e implements g, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1166e f3449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f3450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1166e f3451c;

    public e(InterfaceC1166e classDescriptor, e eVar) {
        l.g(classDescriptor, "classDescriptor");
        this.f3449a = classDescriptor;
        this.f3450b = eVar == null ? this : eVar;
        this.f3451c = classDescriptor;
    }

    @Override // Gd.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 getType() {
        AbstractC0880f0 abstractC0880f0T = this.f3449a.t();
        l.f(abstractC0880f0T, "getDefaultType(...)");
        return abstractC0880f0T;
    }

    public boolean equals(Object obj) {
        InterfaceC1166e interfaceC1166e = this.f3449a;
        e eVar = obj instanceof e ? (e) obj : null;
        return l.c(interfaceC1166e, eVar != null ? eVar.f3449a : null);
    }

    public int hashCode() {
        return this.f3449a.hashCode();
    }

    @Override // Gd.i
    public final InterfaceC1166e s() {
        return this.f3449a;
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }
}
