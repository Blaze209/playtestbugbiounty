package Vc;

import Qd.j;

/* JADX INFO: compiled from: InlineClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A<Type extends Qd.j> extends s0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323ud.f f10068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f10069b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(p323ud.f underlyingPropertyName, Type underlyingType) {
        super(null);
        kotlin.jvm.internal.l.g(underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.l.g(underlyingType, "underlyingType");
        this.f10068a = underlyingPropertyName;
        this.f10069b = underlyingType;
    }

    @Override // Vc.s0
    public boolean a(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return kotlin.jvm.internal.l.c(this.f10068a, name);
    }

    public final p323ud.f c() {
        return this.f10068a;
    }

    public final Type d() {
        return this.f10069b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f10068a + ", underlyingType=" + this.f10069b + ')';
    }
}
