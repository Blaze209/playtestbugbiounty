package Od;

import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: ErrorEntity.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum b {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");


    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f6694C = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f6701q;

    b(String str) {
        this.f6701q = str;
    }

    public final String d() {
        return this.f6701q;
    }
}
