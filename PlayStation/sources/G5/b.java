package G5;

import O5.j;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.AbstractC1872d;
import com.facebook.imagepipeline.producers.C1874f;
import com.facebook.imagepipeline.producers.D;
import com.facebook.imagepipeline.producers.InterfaceC1882n;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.f0;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import ke.B;
import ke.C2911d;
import ke.E;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000253B#\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J-\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010,2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b1\u00102R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"LG5/b;", "Lcom/facebook/imagepipeline/producers/d;", "LG5/b$b;", "Lke/e$a;", "callFactory", "Ljava/util/concurrent/Executor;", "cancellationExecutor", "", "disableOkHttpCache", "<init>", "(Lke/e$a;Ljava/util/concurrent/Executor;Z)V", "Lke/z;", "okHttpClient", "(Lke/z;)V", "", "message", "Lke/D;", "response", "Ljava/io/IOException;", "n", "(Ljava/lang/String;Lke/D;)Ljava/io/IOException;", "Lke/e;", "call", "Ljava/lang/Exception;", "e", "Lcom/facebook/imagepipeline/producers/Y$a;", "callback", "Lqc/E;", "m", "(Lke/e;Ljava/lang/Exception;Lcom/facebook/imagepipeline/producers/Y$a;)V", "Lcom/facebook/imagepipeline/producers/n;", "LO5/j;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "context", "i", "(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;)LG5/b$b;", "fetchState", "j", "(LG5/b$b;Lcom/facebook/imagepipeline/producers/Y$a;)V", "", "byteSize", "o", "(LG5/b$b;I)V", "", "l", "(LG5/b$b;I)Ljava/util/Map;", "Lke/B;", "request", "k", "(LG5/b$b;Lcom/facebook/imagepipeline/producers/Y$a;Lke/B;)V", "a", "Lke/e$a;", "b", "Ljava/util/concurrent/Executor;", "Lke/d;", "c", "Lke/d;", "cacheControl", "d", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class b extends AbstractC1872d<C0046b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f3210d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2912e.a callFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Executor cancellationExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C2911d cacheControl;

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"LG5/b$a;", "", "<init>", "()V", "", "QUEUE_TIME", "Ljava/lang/String;", "FETCH_TIME", "TOTAL_TIME", "IMAGE_SIZE", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: G5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"LG5/b$b;", "Lcom/facebook/imagepipeline/producers/D;", "Lcom/facebook/imagepipeline/producers/n;", "LO5/j;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "<init>", "(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;)V", "", "f", "J", "submitTime", "g", "responseTime", "h", "fetchCompleteTime", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0046b extends D {

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public long submitTime;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public long responseTime;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public long fetchCompleteTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0046b(InterfaceC1882n<j> consumer, f0 producerContext) {
            super(consumer, producerContext);
            l.g(consumer, "consumer");
            l.g(producerContext, "producerContext");
        }
    }

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"G5/b$c", "Lcom/facebook/imagepipeline/producers/f;", "Lqc/E;", "a", "()V", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2912e f3217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f3218b;

        c(InterfaceC2912e interfaceC2912e, b bVar) {
            this.f3217a = interfaceC2912e;
            this.f3218b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(InterfaceC2912e interfaceC2912e) {
            interfaceC2912e.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            if (!l.c(Looper.myLooper(), Looper.getMainLooper())) {
                this.f3217a.cancel();
                return;
            }
            Executor executor = this.f3218b.cancellationExecutor;
            final InterfaceC2912e interfaceC2912e = this.f3217a;
            executor.execute(new Runnable() { // from class: G5.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.c.f(interfaceC2912e);
                }
            });
        }
    }

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"G5/b$d", "Lke/f;", "Lke/e;", "call", "Lke/D;", "response", "Lqc/E;", "c", "(Lke/e;Lke/D;)V", "Ljava/io/IOException;", "e", "h", "(Lke/e;Ljava/io/IOException;)V", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements InterfaceC2913f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C0046b f3219q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ b f3220u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Y.a f3221v;

        d(C0046b c0046b, b bVar, Y.a aVar) {
            this.f3219q = c0046b;
            this.f3220u = bVar;
            this.f3221v = aVar;
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e call, ke.D response) throws IOException {
            l.g(call, "call");
            l.g(response, "response");
            this.f3219q.responseTime = SystemClock.elapsedRealtime();
            E body = response.getBody();
            if (body == null) {
                b bVar = this.f3220u;
                bVar.m(call, bVar.n("Response body null: " + response, response), this.f3221v);
                return;
            }
            b bVar2 = this.f3220u;
            Y.a aVar = this.f3221v;
            C0046b c0046b = this.f3219q;
            try {
                try {
                    if (response.h1()) {
                        J5.b bVarC = J5.b.INSTANCE.c(response.S("Content-Range"));
                        if (bVarC != null && (bVarC.from != 0 || bVarC.to != Integer.MAX_VALUE)) {
                            c0046b.j(bVarC);
                            c0046b.i(8);
                        }
                        aVar.c(body.b(), body.getContentLength() < 0 ? 0 : (int) body.getContentLength());
                    } else {
                        bVar2.m(call, bVar2.n("Unexpected HTTP code " + response, response), aVar);
                    }
                } catch (Exception e10) {
                    bVar2.m(call, e10, aVar);
                }
                p262qc.E e11 = p262qc.E.f45250a;
                Cc.a.a(body, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(body, th);
                    throw th2;
                }
            }
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e call, IOException e10) {
            l.g(call, "call");
            l.g(e10, "e");
            this.f3220u.m(call, e10, this.f3221v);
        }
    }

    public /* synthetic */ b(InterfaceC2912e.a aVar, Executor executor, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, executor, (i10 & 4) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(InterfaceC2912e call, Exception e10, Y.a callback) {
        if (call.getCanceled()) {
            callback.b();
        } else {
            callback.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOException n(String message, ke.D response) {
        return new IOException(message, G5.d.INSTANCE.a(response));
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C0046b e(InterfaceC1882n<j> consumer, f0 context) {
        l.g(consumer, "consumer");
        l.g(context, "context");
        return new C0046b(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(C0046b fetchState, Y.a callback) {
        l.g(fetchState, "fetchState");
        l.g(callback, "callback");
        fetchState.submitTime = SystemClock.elapsedRealtime();
        Uri uriG = fetchState.g();
        l.f(uriG, "getUri(...)");
        try {
            B.a aVarD = new B.a().l(uriG.toString()).d();
            C2911d c2911d = this.cacheControl;
            if (c2911d != null) {
                aVarD.c(c2911d);
            }
            J5.b bVarB = fetchState.b().p().b();
            if (bVarB != null) {
                aVarD.a("Range", bVarB.f());
            }
            B b10 = aVarD.b();
            l.f(b10, "build(...)");
            k(fetchState, callback, b10);
        } catch (Exception e10) {
            callback.a(e10);
        }
    }

    protected void k(C0046b fetchState, Y.a callback, B request) {
        l.g(fetchState, "fetchState");
        l.g(callback, "callback");
        l.g(request, "request");
        InterfaceC2912e interfaceC2912eA = this.callFactory.a(request);
        fetchState.b().t(new c(interfaceC2912eA, this));
        interfaceC2912eA.D(new d(fetchState, this, callback));
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Map<String, String> c(C0046b fetchState, int byteSize) {
        l.g(fetchState, "fetchState");
        return I.l(t.a("queue_time", String.valueOf(fetchState.responseTime - fetchState.submitTime)), t.a("fetch_time", String.valueOf(fetchState.fetchCompleteTime - fetchState.responseTime)), t.a("total_time", String.valueOf(fetchState.fetchCompleteTime - fetchState.submitTime)), t.a("image_size", String.valueOf(byteSize)));
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void a(C0046b fetchState, int byteSize) {
        l.g(fetchState, "fetchState");
        fetchState.fetchCompleteTime = SystemClock.elapsedRealtime();
    }

    public b(InterfaceC2912e.a callFactory, Executor cancellationExecutor, boolean z10) {
        l.g(callFactory, "callFactory");
        l.g(cancellationExecutor, "cancellationExecutor");
        this.callFactory = callFactory;
        this.cancellationExecutor = cancellationExecutor;
        this.cacheControl = z10 ? new C2911d.a().e().a() : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(z okHttpClient) {
        l.g(okHttpClient, "okHttpClient");
        ExecutorService executorServiceC = okHttpClient.getDispatcher().c();
        l.f(executorServiceC, "executorService(...)");
        this(okHttpClient, executorServiceC, false, 4, null);
    }
}
