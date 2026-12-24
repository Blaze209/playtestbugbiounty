package p238p3;

import Mc.d;
import V2.C;
import V2.h;
import V2.n;
import X2.InterfaceC1200i;
import Z2.j;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p006a3.c;
import p133i3.ErrorResult;
import p133i3.ImageRequest;
import p133i3.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0002*\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000e\u001a\u00020\t*\u00020\t2\u001c\u0010\r\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\t*\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b!\u0010\"\"(\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010$0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0018\u0010-\u001a\u00020\u0015*\u00020*8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0018\u00101\u001a\u00020.*\u00020*8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Ljava/io/Closeable;", "Lokio/Closeable;", "Lqc/E;", "h", "(Ljava/io/Closeable;)V", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "i", "(Ljava/lang/AutoCloseable;)V", "LV2/h$a;", "Lqc/n;", "LZ2/j$a;", "LMc/d;", "pair", "e", "(LV2/h$a;Lqc/n;)LV2/h$a;", "LX2/i$a;", "factory", "d", "(LV2/h$a;LX2/i$a;)LV2/h$a;", "", "", "m", "(I)Z", "LV2/C;", "uri", "l", "(LV2/C;)Z", "Li3/f;", "request", "", "throwable", "Li3/e;", "c", "(Li3/f;Ljava/lang/Throwable;)Li3/e;", "Lkotlin/Function1;", "LV2/n;", "a", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "EMPTY_IMAGE_FACTORY", "La3/c$a;", "n", "(La3/c$a;)Z", "isPlaceholderCached", "LV2/j;", "k", "(La3/c$a;)LV2/j;", "eventListener", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1<ImageRequest, n> f42382a = a.f42383q;

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f42383q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ImageRequest imageRequest) {
            return null;
        }
    }

    public static final ErrorResult c(ImageRequest imageRequest, Throwable th) {
        n nVarA;
        if (!(th instanceof l) || (nVarA = imageRequest.b()) == null) {
            nVarA = imageRequest.a();
        }
        return new ErrorResult(nVarA, imageRequest, th);
    }

    public static final h.a d(h.a aVar, final InterfaceC1200i.a aVar2) {
        if (aVar2 != null) {
            aVar.q().add(0, new Fc.a() { // from class: p3.D
                @Override // Fc.a
                public final Object invoke() {
                    return E.g(aVar2);
                }
            });
        }
        return aVar;
    }

    public static final h.a e(h.a aVar, final p262qc.n<? extends j.a<?>, ? extends d<?>> nVar) {
        if (nVar != null) {
            aVar.r().add(0, new Fc.a() { // from class: p3.C
                @Override // Fc.a
                public final Object invoke() {
                    return E.f(nVar);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(p262qc.n nVar) {
        return C3181o.e(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(InterfaceC1200i.a aVar) {
        return C3181o.e(aVar);
    }

    public static final void h(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void i(AutoCloseable autoCloseable) {
        try {
            autoCloseable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final Function1<ImageRequest, n> j() {
        return f42382a;
    }

    public static final V2.j k(c.a aVar) {
        return aVar instanceof p006a3.d ? ((p006a3.d) aVar).getEventListener() : V2.j.f9715b;
    }

    public static final boolean l(C c10) {
        return ((c10.getScheme() != null && !kotlin.jvm.internal.l.c(c10.getScheme(), "file")) || c10.getPath() == null || F.h(c10)) ? false : true;
    }

    public static final boolean m(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    public static final boolean n(c.a aVar) {
        return (aVar instanceof p006a3.d) && ((p006a3.d) aVar).getIsPlaceholderCached();
    }
}
