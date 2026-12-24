package p033bd;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2971c;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC1773h implements InterfaceC2971c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Annotation f22343c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f fVar, Annotation annotation) {
        super(fVar, null);
        l.g(annotation, "annotation");
        this.f22343c = annotation;
    }

    @Override // p188ld.InterfaceC2971c
    public InterfaceC2969a a() {
        return new C1772g(this.f22343c);
    }
}
