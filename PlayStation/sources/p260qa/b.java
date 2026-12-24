package p260qa;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: NativePartyCoreRejectionError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lqa/b;", "Ljava/lang/Exception;", "", "code", "message", "userInfoJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "q", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "u", "b", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String code;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final String userInfoJson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String code, String message, String userInfoJson) {
        super(message);
        l.g(code, "code");
        l.g(message, "message");
        l.g(userInfoJson, "userInfoJson");
        this.code = code;
        this.userInfoJson = userInfoJson;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUserInfoJson() {
        return this.userInfoJson;
    }
}
