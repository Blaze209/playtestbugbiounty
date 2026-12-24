package p151j6;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p382yc.a;

/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lj6/f;", "", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "q", "Ljava/lang/String;", "getDisplayName", "u", "v", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum f {
    JS("JS"),
    NATIVE("Native");


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f37627x = a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String displayName;

    f(String str) {
        this.displayName = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.displayName;
    }
}
