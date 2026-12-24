package p113gd;

import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.a0;
import Vc.h0;
import Wc.h;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JavaForKotlinOverridePropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends f {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final h0 f35335Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final h0 f35336Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final a0 f35337a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InterfaceC1166e ownerDescriptor, h0 getterMethod, h0 h0Var, a0 overriddenProperty) {
        super(ownerDescriptor, h.f10353d.b(), getterMethod.m(), getterMethod.getVisibility(), h0Var != null, overriddenProperty.getName(), getterMethod.j(), null, InterfaceC1163b.a.DECLARATION, false, null);
        l.g(ownerDescriptor, "ownerDescriptor");
        l.g(getterMethod, "getterMethod");
        l.g(overriddenProperty, "overriddenProperty");
        this.f35335Y = getterMethod;
        this.f35336Z = h0Var;
        this.f35337a0 = overriddenProperty;
    }
}
