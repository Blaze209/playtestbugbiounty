package B5;

import L4.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.h;
import p262qc.k;

/* JADX INFO: compiled from: ImageFormatChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"LB5/e;", "", "<init>", "()V", "Lqc/E;", "i", "", "LB5/c$b;", "customImageFormatCheckers", "h", "(Ljava/util/List;)LB5/e;", "", "binaryXmlEnabled", "g", "(Z)LB5/e;", "Ljava/io/InputStream;", "is", "LB5/c;", "c", "(Ljava/io/InputStream;)LB5/c;", "", "a", "I", "maxHeaderLength", "b", "Ljava/util/List;", "LB5/a;", "LB5/a;", "defaultFormatChecker", "d", "Z", "e", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Lazy<e> f974f = h.b(k.SYNCHRONIZED, new Fc.a() { // from class: B5.d
        @Override // Fc.a
        public final Object invoke() {
            return e.f();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int maxHeaderLength;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends c.b> customImageFormatCheckers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a defaultFormatChecker = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean binaryXmlEnabled;

    /* JADX INFO: renamed from: B5.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ImageFormatChecker.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"LB5/e$a;", "", "<init>", "()V", "", "maxHeaderLength", "Ljava/io/InputStream;", "is", "", "imageHeaderBytes", "e", "(ILjava/io/InputStream;[B)I", "LB5/c;", "b", "(Ljava/io/InputStream;)LB5/c;", "c", "LB5/e;", "instance$delegate", "Lkotlin/Lazy;", "d", "()LB5/e;", "instance", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int e(int maxHeaderLength, InputStream is, byte[] imageHeaderBytes) throws IOException {
            if (imageHeaderBytes.length < maxHeaderLength) {
                throw new IllegalStateException("Check failed.");
            }
            if (!is.markSupported()) {
                return L4.a.b(is, imageHeaderBytes, 0, maxHeaderLength);
            }
            try {
                is.mark(maxHeaderLength);
                return L4.a.b(is, imageHeaderBytes, 0, maxHeaderLength);
            } finally {
                is.reset();
            }
        }

        public final c b(InputStream is) {
            l.g(is, "is");
            return d().c(is);
        }

        public final c c(InputStream is) {
            l.g(is, "is");
            try {
                return b(is);
            } catch (IOException e10) {
                throw p.a(e10);
            }
        }

        public final e d() {
            return (e) e.f974f.getValue();
        }

        private Companion() {
        }
    }

    private e() {
        i();
    }

    public static final c d(InputStream inputStream) {
        return INSTANCE.c(inputStream);
    }

    public static final e e() {
        return INSTANCE.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e f() {
        return new e();
    }

    private final void i() {
        this.maxHeaderLength = this.defaultFormatChecker.getHeaderSize();
        List<? extends c.b> list = this.customImageFormatCheckers;
        if (list != null) {
            l.d(list);
            Iterator<? extends c.b> it = list.iterator();
            while (it.hasNext()) {
                this.maxHeaderLength = Math.max(this.maxHeaderLength, it.next().getHeaderSize());
            }
        }
    }

    public final c c(InputStream is) throws IOException {
        l.g(is, "is");
        int i10 = this.maxHeaderLength;
        byte[] bArr = new byte[i10];
        int iE = INSTANCE.e(i10, is, bArr);
        c cVarB = this.defaultFormatChecker.b(bArr, iE);
        if (l.c(cVarB, b.BINARY_XML) && !this.binaryXmlEnabled) {
            cVarB = c.f970d;
        }
        if (cVarB != c.f970d) {
            return cVarB;
        }
        List<? extends c.b> list = this.customImageFormatCheckers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                c cVarB2 = ((c.b) it.next()).b(bArr, iE);
                if (cVarB2 != c.f970d) {
                    return cVarB2;
                }
            }
        }
        return c.f970d;
    }

    public final e g(boolean binaryXmlEnabled) {
        this.binaryXmlEnabled = binaryXmlEnabled;
        return this;
    }

    public final e h(List<? extends c.b> customImageFormatCheckers) {
        this.customImageFormatCheckers = customImageFormatCheckers;
        i();
        return this;
    }
}
