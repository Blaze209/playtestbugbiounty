package p071e3;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: e3.o, reason: from toString */
/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Le3/o;", "", "", "url", "method", "Le3/n;", "headers", "Le3/p;", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;Le3/n;Le3/p;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "c", "Le3/n;", "()Le3/n;", "Le3/p;", "()Le3/p;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String method;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final NetworkHeaders headers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final p body;

    public NetworkRequest(String str, String str2, NetworkHeaders networkHeaders, p pVar) {
        this.url = str;
        this.method = str2;
        this.headers = networkHeaders;
        this.body = pVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final p getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final NetworkHeaders getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkRequest)) {
            return false;
        }
        NetworkRequest networkRequest = (NetworkRequest) obj;
        return l.c(this.url, networkRequest.url) && l.c(this.method, networkRequest.method) && l.c(this.headers, networkRequest.headers) && l.c(this.body, networkRequest.body);
    }

    public int hashCode() {
        int iHashCode = ((((this.url.hashCode() * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31;
        p pVar = this.body;
        return iHashCode + (pVar == null ? 0 : pVar.hashCode());
    }

    public String toString() {
        return "NetworkRequest(url=" + this.url + ", method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ')';
    }
}
