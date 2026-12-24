package p071e3;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import p087f3.e;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: CacheNetworkResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Le3/a;", "", "<init>", "()V", "Lze/g;", "source", "Le3/q;", "a", "(Lze/g;)Le3/q;", "response", "Lze/f;", "sink", "Lqc/E;", "b", "(Le3/q;Lze/f;)V", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f31894a = new a();

    private a() {
    }

    public final NetworkResponse a(InterfaceC3375g source) {
        int i10 = Integer.parseInt(source.a1());
        long j10 = Long.parseLong(source.a1());
        long j11 = Long.parseLong(source.a1());
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        int i11 = Integer.parseInt(source.a1());
        for (int i12 = 0; i12 < i11; i12++) {
            e.b(aVar, source.a1());
        }
        return new NetworkResponse(i10, j10, j11, aVar.b(), null, null, 48, null);
    }

    public final void b(NetworkResponse response, InterfaceC3374f sink) {
        sink.B1(response.getCode()).Y(10);
        sink.B1(response.getRequestMillis()).Y(10);
        sink.B1(response.getResponseMillis()).Y(10);
        Set<Map.Entry<String, List<String>>> setEntrySet = response.getHeaders().b().entrySet();
        Iterator<T> it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        sink.B1(size).Y(10);
        for (Map.Entry<String, List<String>> entry : setEntrySet) {
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                sink.A0(entry.getKey()).A0(":").A0(it2.next()).Y(10);
            }
        }
    }
}
