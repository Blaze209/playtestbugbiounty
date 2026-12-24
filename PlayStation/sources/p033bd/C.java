package p033bd;

import Dd.e;
import Sc.m;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.v;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReflectJavaPrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C extends E implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f22307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<InterfaceC2969a> f22308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22309d;

    public C(Class<?> reflectType) {
        l.g(reflectType, "reflectType");
        this.f22307b = reflectType;
        this.f22308c = C3181o.l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p033bd.E
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public Class<?> R() {
        return this.f22307b;
    }

    @Override // p188ld.InterfaceC2972d
    public Collection<InterfaceC2969a> getAnnotations() {
        return this.f22308c;
    }

    @Override // p188ld.v
    public m getType() {
        if (l.c(R(), Void.TYPE)) {
            return null;
        }
        return e.e(R().getName()).j();
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return this.f22309d;
    }
}
