package p033bd;

import kotlin.jvm.internal.l;
import p188ld.o;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends AbstractC1773h implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f22364c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f fVar, Object value) {
        super(fVar, null);
        l.g(value, "value");
        this.f22364c = value;
    }

    @Override // p188ld.o
    public Object getValue() {
        return this.f22364c;
    }
}
