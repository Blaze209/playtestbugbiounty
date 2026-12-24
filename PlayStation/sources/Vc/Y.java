package Vc;

import Md.E0;
import java.util.List;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1170i f10095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<E0> f10096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y f10097c;

    /* JADX WARN: Multi-variable type inference failed */
    public Y(InterfaceC1170i classifierDescriptor, List<? extends E0> arguments, Y y10) {
        kotlin.jvm.internal.l.g(classifierDescriptor, "classifierDescriptor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        this.f10095a = classifierDescriptor;
        this.f10096b = arguments;
        this.f10097c = y10;
    }

    public final List<E0> a() {
        return this.f10096b;
    }

    public final InterfaceC1170i b() {
        return this.f10095a;
    }

    public final Y c() {
        return this.f10097c;
    }
}
