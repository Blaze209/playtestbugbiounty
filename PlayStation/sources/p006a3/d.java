package p006a3;

import V2.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import p133i3.ImageRequest;
import p133i3.i;
import p133i3.k;
import p148j3.Size;
import p262qc.p;
import p367xc.b;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u0006/"}, d2 = {"La3/d;", "La3/c$a;", "Li3/f;", "initialRequest", "", "La3/c;", "interceptors", "", "index", "request", "Lj3/g;", "size", "LV2/j;", "eventListener", "", "isPlaceholderCached", "<init>", "(Li3/f;Ljava/util/List;ILi3/f;Lj3/g;LV2/j;Z)V", "interceptor", "Lqc/E;", "c", "(Li3/f;La3/c;)V", "d", "(ILi3/f;Lj3/g;)La3/d;", "Li3/i;", "h", "(Lwc/d;)Ljava/lang/Object;", "a", "Li3/f;", "getInitialRequest", "()Li3/f;", "b", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "I", "getIndex", "()I", "e", "Lj3/g;", "()Lj3/g;", "f", "LV2/j;", "()LV2/j;", "g", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<c> interceptors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ImageRequest request;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Size size;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final j eventListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean isPlaceholderCached;

    /* JADX INFO: compiled from: RealInterceptorChain.kt */
    @f(c = "coil3.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", l = {31}, m = "proceed")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f13338q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f13339u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f13340v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f13342x;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f13340v = obj;
            this.f13342x |= Integer.MIN_VALUE;
            return d.this.h(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(ImageRequest imageRequest, List<? extends c> list, int i10, ImageRequest imageRequest2, Size size, j jVar, boolean z10) {
        this.initialRequest = imageRequest;
        this.interceptors = list;
        this.index = i10;
        this.request = imageRequest2;
        this.size = size;
        this.eventListener = jVar;
        this.isPlaceholderCached = z10;
    }

    private final void c(ImageRequest request, c interceptor) {
        if (request.getContext() != this.initialRequest.getContext()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's context.").toString());
        }
        if (request.getData() == k.f36953a) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot set the request's data to null.").toString());
        }
        if (request.getTarget() != this.initialRequest.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's target.").toString());
        }
        if (request.getSizeResolver() == this.initialRequest.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    private final d d(int index, ImageRequest request, Size size) {
        return new d(this.initialRequest, this.interceptors, index, request, size, this.eventListener, this.isPlaceholderCached);
    }

    static /* synthetic */ d e(d dVar, int i10, ImageRequest imageRequest, Size size, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dVar.index;
        }
        if ((i11 & 2) != 0) {
            imageRequest = dVar.getRequest();
        }
        if ((i11 & 4) != 0) {
            size = dVar.getSize();
        }
        return dVar.d(i10, imageRequest, size);
    }

    @Override // a3.c.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public Size getSize() {
        return this.size;
    }

    @Override // a3.c.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public ImageRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final j getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(p352wc.d<? super i> dVar) {
        a aVar;
        c cVar;
        d dVar2;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f13342x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13342x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f13340v;
        Object objE = b.e();
        int i11 = aVar.f13342x;
        if (i11 == 0) {
            p.b(obj);
            c cVar2 = this.interceptors.get(this.index);
            d dVarE = e(this, this.index + 1, null, null, 6, null);
            aVar.f13338q = this;
            aVar.f13339u = cVar2;
            aVar.f13342x = 1;
            Object objA = cVar2.a(dVarE, aVar);
            if (objA == objE) {
                return objE;
            }
            cVar = cVar2;
            obj = objA;
            dVar2 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) aVar.f13339u;
            dVar2 = (d) aVar.f13338q;
            p.b(obj);
        }
        i iVar = (i) obj;
        dVar2.c(iVar.getRequest(), cVar);
        return iVar;
    }
}
