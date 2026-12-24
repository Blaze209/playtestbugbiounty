package p033bd;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p188ld.C;
import p188ld.InterfaceC2969a;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReflectJavaWildcardType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H extends E implements C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WildcardType f22317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<InterfaceC2969a> f22318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22319d;

    public H(WildcardType reflectType) {
        l.g(reflectType, "reflectType");
        this.f22317b = reflectType;
        this.f22318c = C3181o.l();
    }

    @Override // p188ld.C
    public boolean K() {
        Type[] upperBounds = R().getUpperBounds();
        l.f(upperBounds, "getUpperBounds(...)");
        return !l.c(C3175i.E(upperBounds), Object.class);
    }

    @Override // p188ld.C
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public E C() {
        Type[] upperBounds = R().getUpperBounds();
        Type[] lowerBounds = R().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + R());
        }
        if (lowerBounds.length == 1) {
            E.a aVar = E.f22311a;
            l.d(lowerBounds);
            Object objD0 = C3175i.d0(lowerBounds);
            l.f(objD0, "single(...)");
            return aVar.a((Type) objD0);
        }
        if (upperBounds.length == 1) {
            l.d(upperBounds);
            Type type = (Type) C3175i.d0(upperBounds);
            if (!l.c(type, Object.class)) {
                E.a aVar2 = E.f22311a;
                l.d(type);
                return aVar2.a(type);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p033bd.E
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public WildcardType R() {
        return this.f22317b;
    }

    @Override // p188ld.InterfaceC2972d
    public Collection<InterfaceC2969a> getAnnotations() {
        return this.f22318c;
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return this.f22319d;
    }
}
