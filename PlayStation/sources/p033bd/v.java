package p033bd;

import kotlin.jvm.internal.l;
import p188ld.m;
import p323ud.b;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends AbstractC1773h implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Enum<?> f22362c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f fVar, Enum<?> value) {
        super(fVar, null);
        l.g(value, "value");
        this.f22362c = value;
    }

    @Override // p188ld.m
    public b b() {
        Class<?> enclosingClass = this.f22362c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        l.d(enclosingClass);
        return C1771f.e(enclosingClass);
    }

    @Override // p188ld.m
    public f d() {
        return f.j(this.f22362c.name());
    }
}
