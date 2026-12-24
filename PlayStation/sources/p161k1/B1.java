package p161k1;

import android.media.metrics.LogSessionId;
import java.util.Objects;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: PlayerId.java */
/* JADX INFO: loaded from: classes.dex */
public final class B1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B1 f37787d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f37789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f37790c;

    /* JADX INFO: compiled from: PlayerId.java */
    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f37791b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f37792a;

        public a(LogSessionId logSessionId) {
            this.f37792a = logSessionId;
        }
    }

    static {
        f37787d = S.f22447a < 31 ? new B1("") : new B1(a.f37791b, "");
    }

    public B1(String str) {
        C1774a.h(S.f22447a < 31);
        this.f37788a = str;
        this.f37789b = null;
        this.f37790c = new Object();
    }

    public LogSessionId a() {
        return ((a) C1774a.f(this.f37789b)).f37792a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B1)) {
            return false;
        }
        B1 b10 = (B1) obj;
        return Objects.equals(this.f37788a, b10.f37788a) && Objects.equals(this.f37789b, b10.f37789b) && Objects.equals(this.f37790c, b10.f37790c);
    }

    public int hashCode() {
        return Objects.hash(this.f37788a, this.f37789b, this.f37790c);
    }

    public B1(LogSessionId logSessionId, String str) {
        this(new a(logSessionId), str);
    }

    private B1(a aVar, String str) {
        this.f37789b = aVar;
        this.f37788a = str;
        this.f37790c = new Object();
    }
}
