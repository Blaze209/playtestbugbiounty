package G5;

import ke.D;
import ke.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OkHttpNetworkFetcherException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00112\u00060\u0001j\u0002`\u0002:\u0001\u0012B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"LG5/d;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "responseCode", "Lke/t;", "responseHeaders", "<init>", "(Ljava/lang/Integer;Lke/t;)V", "q", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "u", "Lke/t;", "getResponseHeaders", "()Lke/t;", "v", "a", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends Exception {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Integer responseCode;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final t responseHeaders;

    /* JADX INFO: renamed from: G5.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OkHttpNetworkFetcherException.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LG5/d$a;", "", "<init>", "()V", "Lke/D;", "response", "LG5/d;", "a", "(Lke/D;)LG5/d;", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(D response) {
            l.g(response, "response");
            D networkResponse = response.getNetworkResponse();
            Integer numValueOf = networkResponse != null ? Integer.valueOf(networkResponse.getCode()) : null;
            D networkResponse2 = response.getNetworkResponse();
            return new d(numValueOf, networkResponse2 != null ? networkResponse2.getHeaders() : null);
        }

        private Companion() {
        }
    }

    public d(Integer num, t tVar) {
        this.responseCode = num;
        this.responseHeaders = tVar;
    }
}
