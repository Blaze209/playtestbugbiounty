package p081ed;

import kotlin.enums.EnumEntries;
import p382yc.a;

/* JADX INFO: renamed from: ed.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationQualifierApplicabilityType.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2139c {
    METHOD_RETURN_TYPE("METHOD"),
    VALUE_PARAMETER("PARAMETER"),
    FIELD("FIELD"),
    TYPE_USE("TYPE_USE"),
    TYPE_PARAMETER_BOUNDS("TYPE_USE"),
    TYPE_PARAMETER("TYPE_PARAMETER");


    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f32231B = a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f32238q;

    EnumC2139c(String str) {
        this.f32238q = str;
    }

    public final String d() {
        return this.f32238q;
    }
}
