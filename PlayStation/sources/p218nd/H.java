package p218nd;

import Md.U;
import Vc.InterfaceC1166e;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H implements G<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f40921a = new H();

    private H() {
    }

    @Override // p218nd.G
    public String a(InterfaceC1166e classDescriptor) {
        l.g(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p218nd.G
    public U b(Collection<? extends U> types) {
        l.g(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + C3181o.p0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // p218nd.G
    public U d(U kotlinType) {
        l.g(kotlinType, "kotlinType");
        return null;
    }

    @Override // p218nd.G
    public String e(InterfaceC1166e classDescriptor) {
        l.g(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p218nd.G
    public void f(U kotlinType, InterfaceC1166e descriptor) {
        l.g(kotlinType, "kotlinType");
        l.g(descriptor, "descriptor");
    }

    @Override // p218nd.G
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s c(InterfaceC1166e classDescriptor) {
        l.g(classDescriptor, "classDescriptor");
        return null;
    }
}
