package p033bd;

import kotlin.jvm.internal.l;
import p188ld.h;
import p188ld.x;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends AbstractC1773h implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f22358c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(f fVar, Class<?> klass) {
        super(fVar, null);
        l.g(klass, "klass");
        this.f22358c = klass;
    }

    @Override // p188ld.h
    public x c() {
        return E.f22311a.a(this.f22358c);
    }
}
