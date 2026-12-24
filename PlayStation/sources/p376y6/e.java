package p376y6;

import B5.f;
import O5.g;
import O5.j;
import O5.o;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: XmlFormat.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\b\u0014\u000b\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0015"}, d2 = {"Ly6/e;", "", "<init>", "()V", "LM5/d$a;", "builder", "Landroid/content/Context;", "context", "c", "(LM5/d$a;Landroid/content/Context;)LM5/d$a;", "LN5/a;", "d", "()LN5/a;", "LB5/c;", "b", "LB5/c;", "FORMAT", "", "[B", "BINARY_XML_HEADER", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f49892a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final B5.c FORMAT = new B5.c("XML", "xml");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final byte[] BINARY_XML_HEADER = {3, 0, 8, 0};

    /* JADX INFO: compiled from: XmlFormat.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ly6/e$a;", "LO5/g;", "", "name", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "", "q", "()I", "Lqc/E;", "close", "()V", "", "isClosed", "()Z", "getWidth", "getHeight", "w", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "x", "Landroid/graphics/drawable/Drawable;", "B0", "()Landroid/graphics/drawable/Drawable;", "y", "Z", "closed", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends g {

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private final Drawable drawable;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public a(String name, Drawable drawable) {
            l.g(name, "name");
            l.g(drawable, "drawable");
            this.name = name;
            this.drawable = drawable;
        }

        /* JADX INFO: renamed from: B0, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        @Override // O5.e, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.closed = true;
        }

        @Override // O5.e, O5.l
        public int getHeight() {
            Integer numValueOf = Integer.valueOf(this.drawable.getIntrinsicHeight());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 0;
        }

        @Override // O5.e, O5.l
        public int getWidth() {
            Integer numValueOf = Integer.valueOf(this.drawable.getIntrinsicWidth());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 0;
        }

        @Override // O5.e
        /* JADX INFO: renamed from: isClosed, reason: from getter */
        public boolean getClosed() {
            return this.closed;
        }

        @Override // O5.e
        public int q() {
            return getWidth() * getHeight() * 4;
        }
    }

    /* JADX INFO: compiled from: XmlFormat.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ly6/e$b;", "LN5/a;", "<init>", "()V", "LO5/e;", "image", "", "b", "(LO5/e;)Z", "Landroid/graphics/drawable/Drawable;", "a", "(LO5/e;)Landroid/graphics/drawable/Drawable;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements N5.a {
        @Override // N5.a
        public Drawable a(O5.e image) {
            l.g(image, "image");
            return ((a) image).getDrawable();
        }

        @Override // N5.a
        public boolean b(O5.e image) {
            l.g(image, "image");
            return image instanceof a;
        }
    }

    /* JADX INFO: compiled from: XmlFormat.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Ly6/e$c;", "LB5/c$b;", "<init>", "()V", "", "headerBytes", "", "headerSize", "LB5/c;", "b", "([BI)LB5/c;", "a", "I", "()I", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c implements B5.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int headerSize = e.BINARY_XML_HEADER.length;

        @Override // B5.c.b
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getHeaderSize() {
            return this.headerSize;
        }

        @Override // B5.c.b
        public B5.c b(byte[] headerBytes, int headerSize) {
            l.g(headerBytes, "headerBytes");
            if (headerSize < e.BINARY_XML_HEADER.length) {
                return B5.c.f970d;
            }
            return f.c(headerBytes, e.BINARY_XML_HEADER) ? e.FORMAT : B5.c.f970d;
        }
    }

    /* JADX INFO: compiled from: XmlFormat.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Ly6/e$d;", "LM5/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "xmlResource", "", "b", "(Landroid/net/Uri;)I", "LO5/j;", "encodedImage", "length", "LO5/o;", "qualityInfo", "LJ5/c;", "options", "LO5/e;", "a", "(LO5/j;ILO5/o;LJ5/c;)LO5/e;", "Landroid/content/Context;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class d implements M5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        public d(Context context) {
            l.g(context, "context");
            this.context = context;
        }

        private final int b(Uri xmlResource) {
            Integer numJ;
            List<String> pathSegments = xmlResource.getPathSegments();
            l.f(pathSegments, "getPathSegments(...)");
            String str = (String) C3181o.t0(pathSegments);
            if (str == null || (numJ = Zd.l.j(str)) == null) {
                throw new IllegalStateException("Invalid resource id");
            }
            return numJ.intValue();
        }

        @Override // M5.c
        public O5.e a(j encodedImage, int length, o qualityInfo, J5.c options) {
            l.g(encodedImage, "encodedImage");
            l.g(qualityInfo, "qualityInfo");
            l.g(options, "options");
            try {
                String strM0 = encodedImage.m0();
                if (strM0 == null) {
                    throw new IllegalStateException("No source in encoded image");
                }
                Uri uri = Uri.parse(strM0);
                l.d(uri);
                Drawable drawable = this.context.getApplicationContext().getResources().getDrawable(b(uri), null);
                l.d(drawable);
                return new a(strM0, drawable);
            } catch (Throwable th) {
                M4.a.n("XmlFormat", "Cannot decode xml " + th, th);
                return null;
            }
        }
    }

    private e() {
    }

    public final M5.d.a c(M5.d.a builder, Context context) {
        l.g(builder, "builder");
        l.g(context, "context");
        M5.d.a aVarC = builder.c(FORMAT, new c(), new d(context));
        l.f(aVarC, "addDecodingCapability(...)");
        return aVarC;
    }

    public final N5.a d() {
        return new b();
    }
}
