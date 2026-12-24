package p304t9;

import com.google.firebase.messaging.M;
import p139i9.d;

/* JADX INFO: compiled from: MessagingClientEventExtension.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f46848b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p304t9.a f46849a;

    /* JADX INFO: compiled from: MessagingClientEventExtension.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p304t9.a f46850a = null;

        a() {
        }

        public b a() {
            return new b(this.f46850a);
        }

        public a b(p304t9.a aVar) {
            this.f46850a = aVar;
            return this;
        }
    }

    b(p304t9.a aVar) {
        this.f46849a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public p304t9.a a() {
        return this.f46849a;
    }

    public byte[] c() {
        return M.a(this);
    }
}
