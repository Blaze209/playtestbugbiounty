package p118h3;

import java.io.IOException;
import ke.D;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p017ae.InterfaceC1317l;
import p262qc.E;
import p262qc.o;
import p262qc.p;

/* JADX INFO: compiled from: calls.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lh3/c;", "Lke/f;", "Lkotlin/Function1;", "", "Lqc/E;", "Lkotlinx/coroutines/CompletionHandler;", "Lke/e;", "call", "Lae/l;", "Lke/D;", "continuation", "<init>", "(Lke/e;Lae/l;)V", "response", "c", "(Lke/e;Lke/D;)V", "Ljava/io/IOException;", "Lokio/IOException;", "e", "h", "(Lke/e;Ljava/io/IOException;)V", "cause", "a", "(Ljava/lang/Throwable;)V", "q", "Lke/e;", "u", "Lae/l;", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c implements InterfaceC2913f, Function1<Throwable, E> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2912e call;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1317l<D> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public c(InterfaceC2912e interfaceC2912e, InterfaceC1317l<? super D> interfaceC1317l) {
        this.call = interfaceC2912e;
        this.continuation = interfaceC1317l;
    }

    public void a(Throwable cause) {
        try {
            this.call.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // ke.InterfaceC2913f
    public void c(InterfaceC2912e call, D response) {
        this.continuation.resumeWith(o.b(response));
    }

    @Override // ke.InterfaceC2913f
    public void h(InterfaceC2912e call, IOException e10) {
        if (call.getCanceled()) {
            return;
        }
        InterfaceC1317l<D> interfaceC1317l = this.continuation;
        o.Companion companion = o.INSTANCE;
        interfaceC1317l.resumeWith(o.b(p.a(e10)));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ E invoke(Throwable th) {
        a(th);
        return E.f45250a;
    }
}
