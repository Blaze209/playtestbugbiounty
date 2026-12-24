package p087f3;

import kotlin.Metadata;
import p071e3.NetworkRequest;
import p071e3.NetworkResponse;
import p071e3.b;
import p133i3.Options;
import p352wc.d;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lf3/a;", "Le3/b;", "<init>", "()V", "Le3/q;", "cacheResponse", "Le3/o;", "networkRequest", "Li3/n;", "options", "Le3/b$b;", "a", "(Le3/q;Le3/o;Li3/n;Lwc/d;)Ljava/lang/Object;", "networkResponse", "Le3/b$c;", "b", "(Le3/q;Le3/o;Le3/q;Li3/n;Lwc/d;)Ljava/lang/Object;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements b {
    @Override // p071e3.b
    public Object a(NetworkResponse networkResponse, NetworkRequest networkRequest, Options options, d<? super b.ReadResult> dVar) {
        return new b.ReadResult(networkResponse);
    }

    @Override // p071e3.b
    public Object b(NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, Options options, d<? super b.WriteResult> dVar) {
        return (networkResponse2.getCode() != 304 || networkResponse == null) ? new b.WriteResult(networkResponse2) : new b.WriteResult(networkResponse2.a((39 & 1) != 0 ? networkResponse2.code : 0, (39 & 2) != 0 ? networkResponse2.requestMillis : 0L, (39 & 4) != 0 ? networkResponse2.responseMillis : 0L, (39 & 8) != 0 ? networkResponse2.headers : e.d(networkResponse.getHeaders(), networkResponse2.getHeaders()), (39 & 16) != 0 ? networkResponse2.body : null, (39 & 32) != 0 ? networkResponse2.delegate : null));
    }
}
