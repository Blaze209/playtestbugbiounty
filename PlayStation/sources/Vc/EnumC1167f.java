package Vc;

import kotlin.enums.EnumEntries;

/* JADX INFO: renamed from: Vc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1167f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");


    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10108B = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10115q;

    EnumC1167f(String str) {
        this.f10115q = str;
    }

    public final boolean d() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
