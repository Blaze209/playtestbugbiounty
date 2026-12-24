package p016ad;

import Vc.i0;
import Vc.j0;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReflectAnnotationSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation f13398b;

    public b(Annotation annotation) {
        l.g(annotation, "annotation");
        this.f13398b = annotation;
    }

    @Override // Vc.i0
    public j0 a() {
        j0 NO_SOURCE_FILE = j0.f10126a;
        l.f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public final Annotation d() {
        return this.f13398b;
    }
}
