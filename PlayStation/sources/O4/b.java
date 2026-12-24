package O4;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DecodeBufferHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements p340w0.d<ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6564a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f6565b = 16384;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<ByteBuffer> f6566c = new a();

    /* JADX INFO: compiled from: DecodeBufferHelper.java */
    class a extends ThreadLocal<ByteBuffer> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(b.f6565b);
        }
    }

    public static int e() {
        return f6565b;
    }

    @Override // p340w0.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ByteBuffer b() {
        return f6566c.get();
    }

    @Override // p340w0.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer) {
        return true;
    }
}
