package V2;

import X2.DecodeResult;
import X2.InterfaceC1200i;
import android.graphics.Bitmap;
import kotlin.Metadata;
import p133i3.ErrorResult;
import p133i3.ImageRequest;
import p133i3.Options;
import p133i3.SuccessResult;
import p148j3.Size;

/* JADX INFO: compiled from: EventListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 72\u00020\u0001:\u0002\u00075B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J1\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010(J1\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020,H\u0016¢\u0006\u0004\b/\u0010.J\u001f\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u0010\bJ\u001f\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"LV2/j;", "Li3/f$d;", "<init>", "()V", "Li3/f;", "request", "Lqc/E;", "c", "(Li3/f;)V", "Lj3/i;", "sizeResolver", "n", "(Li3/f;Lj3/i;)V", "Lj3/g;", "size", "m", "(Li3/f;Lj3/g;)V", "", "input", "l", "(Li3/f;Ljava/lang/Object;)V", "output", "k", "j", "", "i", "(Li3/f;Ljava/lang/String;)V", "LZ2/j;", "fetcher", "Li3/n;", "options", "h", "(Li3/f;LZ2/j;Li3/n;)V", "LZ2/i;", "result", "g", "(Li3/f;LZ2/j;Li3/n;LZ2/i;)V", "LX2/i;", "decoder", "f", "(Li3/f;LX2/i;Li3/n;)V", "LX2/g;", "e", "(Li3/f;LX2/i;Li3/n;LX2/g;)V", "Landroid/graphics/Bitmap;", "p", "(Li3/f;Landroid/graphics/Bitmap;)V", "o", "Lo3/b;", "transition", "r", "(Li3/f;Lo3/b;)V", "q", "b", "Li3/e;", "a", "(Li3/f;Li3/e;)V", "Li3/r;", "d", "(Li3/f;Li3/r;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class j implements ImageRequest.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f9715b = new a();

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"V2/j$a", "LV2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends j {
        a() {
        }
    }

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"LV2/j$c;", "", "Li3/f;", "request", "LV2/j;", "a", "(Li3/f;)LV2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f9718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f9717b = new c() { // from class: V2.k
            @Override // V2.j.c
            public final j a(ImageRequest imageRequest) {
                return j.c.b(imageRequest);
            }
        };

        /* JADX INFO: renamed from: V2.j$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: EventListener.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"LV2/j$c$a;", "", "<init>", "()V", "LV2/j$c;", "NONE", "LV2/j$c;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f9718a = new Companion();

            private Companion() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        static j b(ImageRequest imageRequest) {
            return j.f9715b;
        }

        j a(ImageRequest request);
    }

    @Override // p133i3.ImageRequest.d
    public void b(ImageRequest request) {
    }

    @Override // p133i3.ImageRequest.d
    public void c(ImageRequest request) {
    }

    @Override // p133i3.ImageRequest.d
    public void a(ImageRequest request, ErrorResult result) {
    }

    @Override // p133i3.ImageRequest.d
    public void d(ImageRequest request, SuccessResult result) {
    }

    public void i(ImageRequest request, String output) {
    }

    public void j(ImageRequest request, Object input) {
    }

    public void k(ImageRequest request, Object output) {
    }

    public void l(ImageRequest request, Object input) {
    }

    public void m(ImageRequest request, Size size) {
    }

    public void n(ImageRequest request, p148j3.i sizeResolver) {
    }

    public void o(ImageRequest request, Bitmap output) {
    }

    public void p(ImageRequest request, Bitmap input) {
    }

    public void q(ImageRequest request, p223o3.b transition) {
    }

    public void r(ImageRequest request, p223o3.b transition) {
    }

    public void f(ImageRequest request, InterfaceC1200i decoder, Options options) {
    }

    public void h(ImageRequest request, Z2.j fetcher, Options options) {
    }

    public void e(ImageRequest request, InterfaceC1200i decoder, Options options, DecodeResult result) {
    }

    public void g(ImageRequest request, Z2.j fetcher, Options options, Z2.i result) {
    }
}
