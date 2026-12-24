package p376y6;

import Q5.a;
import U5.b;
import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SystraceRequestListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ5\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\rJ'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010!\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010(R,\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00040+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010,R,\u0010.\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00040+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,¨\u0006/"}, d2 = {"Ly6/d;", "LQ5/a;", "<init>", "()V", "", "requestId", "producerName", "Lqc/E;", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "", "extraMap", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "t", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "d", "eventName", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "LU5/b;", "request", "", "callerContext", "", "isPrefetch", "i", "(LU5/b;Ljava/lang/Object;Ljava/lang/String;Z)V", "a", "(LU5/b;Ljava/lang/String;Z)V", "throwable", "b", "(LU5/b;Ljava/lang/String;Ljava/lang/Throwable;Z)V", "k", "(Ljava/lang/String;)V", "f", "(Ljava/lang/String;)Z", "", "I", "currentId", "", "Landroid/util/Pair;", "Ljava/util/Map;", "producerId", "requestsId", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int currentId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Pair<Integer, String>> producerId = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Pair<Integer, String>> requestsId = new LinkedHashMap();

    @Override // Q5.e
    public void a(b request, String requestId, boolean isPrefetch) {
        Pair<Integer, String> pair;
        l.g(request, "request");
        l.g(requestId, "requestId");
        if (X6.a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            l.f(second, "second");
            Object first = pair.first;
            l.f(first, "first");
            X6.a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // Q5.e
    public void b(b request, String requestId, Throwable throwable, boolean isPrefetch) {
        Pair<Integer, String> pair;
        l.g(request, "request");
        l.g(requestId, "requestId");
        l.g(throwable, "throwable");
        if (X6.a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            l.f(second, "second");
            Object first = pair.first;
            l.f(first, "first");
            X6.a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // Q5.a, com.facebook.imagepipeline.producers.i0
    public void c(String requestId, String producerName) {
        l.g(requestId, "requestId");
        l.g(producerName, "producerName");
        if (X6.a.j(0L)) {
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.currentId), "FRESCO_PRODUCER_" + Zd.l.A(producerName, ':', '_', false, 4, null));
            Object second = pairCreate.second;
            l.f(second, "second");
            X6.a.a(0L, (String) second, this.currentId);
            this.producerId.put(requestId, pairCreate);
            this.currentId++;
        }
    }

    @Override // Q5.a, com.facebook.imagepipeline.producers.i0
    public void d(String requestId, String producerName, Map<String, String> extraMap) {
        Pair<Integer, String> pair;
        l.g(requestId, "requestId");
        l.g(producerName, "producerName");
        if (X6.a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            l.f(second, "second");
            Object first = pair.first;
            l.f(first, "first");
            X6.a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // Q5.a, com.facebook.imagepipeline.producers.i0
    public boolean f(String requestId) {
        l.g(requestId, "requestId");
        return false;
    }

    @Override // Q5.a, com.facebook.imagepipeline.producers.i0
    public void g(String requestId, String producerName, String eventName) {
        l.g(requestId, "requestId");
        l.g(producerName, "producerName");
        l.g(eventName, "eventName");
        if (X6.a.j(0L)) {
            X6.a.n(0L, "FRESCO_PRODUCER_EVENT_" + Zd.l.A(requestId, ':', '_', false, 4, null) + "_" + Zd.l.A(producerName, ':', '_', false, 4, null) + "_" + Zd.l.A(eventName, ':', '_', false, 4, null), X6.a.EnumC0156a.THREAD);
        }
    }

    @Override // Q5.a, com.facebook.imagepipeline.producers.i0
    public void h(String requestId, String producerName, Map<String, String> extraMap) {
        Pair<Integer, String> pair;
        l.g(requestId, "requestId");
        l.g(producerName, "producerName");
        if (X6.a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            l.f(second, "second");
            Object first = pair.first;
            l.f(first, "first");
            X6.a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // Q5.e
    public void i(b request, Object callerContext, String requestId, boolean isPrefetch) {
        l.g(request, "request");
        l.g(callerContext, "callerContext");
        l.g(requestId, "requestId");
        if (X6.a.j(0L)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FRESCO_REQUEST_");
            String string = request.v().toString();
            l.f(string, "toString(...)");
            sb2.append(Zd.l.A(string, ':', '_', false, 4, null));
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.currentId), sb2.toString());
            Object second = pairCreate.second;
            l.f(second, "second");
            X6.a.a(0L, (String) second, this.currentId);
            this.requestsId.put(requestId, pairCreate);
            this.currentId++;
        }
    }

    @Override // Q5.a, com.facebook.imagepipeline.producers.i0
    public void j(String requestId, String producerName, Throwable t10, Map<String, String> extraMap) {
        Pair<Integer, String> pair;
        l.g(requestId, "requestId");
        l.g(producerName, "producerName");
        l.g(t10, "t");
        if (X6.a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            l.f(second, "second");
            Object first = pair.first;
            l.f(first, "first");
            X6.a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // Q5.e
    public void k(String requestId) {
        Pair<Integer, String> pair;
        l.g(requestId, "requestId");
        if (X6.a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            l.f(second, "second");
            Object first = pair.first;
            l.f(first, "first");
            X6.a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }
}
