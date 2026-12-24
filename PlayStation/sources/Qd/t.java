package Qd;

import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum t {
    IN("in"),
    OUT("out"),
    INV("");


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f7625y = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7626q;

    t(String str) {
        this.f7626q = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f7626q;
    }
}
