package p218nd;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: nd.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3036g<A, C> extends AbstractC3034e.a<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<A, List<A>> f40966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<A, C> f40967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<A, C> f40968c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3036g(Map<A, ? extends List<? extends A>> memberAnnotations, Map<A, ? extends C> propertyConstants, Map<A, ? extends C> annotationParametersDefaultValues) {
        l.g(memberAnnotations, "memberAnnotations");
        l.g(propertyConstants, "propertyConstants");
        l.g(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f40966a = memberAnnotations;
        this.f40967b = propertyConstants;
        this.f40968c = annotationParametersDefaultValues;
    }

    @Override // p218nd.AbstractC3034e.a
    public Map<A, List<A>> a() {
        return this.f40966a;
    }

    public final Map<A, C> b() {
        return this.f40968c;
    }

    public final Map<A, C> c() {
        return this.f40967b;
    }
}
