package p056d4;

import X3.i;
import com.bumptech.glide.h;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteArrayLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0378b<Data> f30860a;

    /* JADX INFO: renamed from: d4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public interface InterfaceC0378b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public b(InterfaceC0378b<Data> interfaceC0378b) {
        this.f30860a = interfaceC0378b;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(byte[] bArr, int i10, int i11, i iVar) {
        return new n.a<>(new p269r4.d(bArr), new c(bArr, this.f30860a));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(byte[] bArr) {
        return true;
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class a implements o<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: d4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class C0377a implements InterfaceC0378b<ByteBuffer> {
            C0377a() {
            }

            @Override // p056d4.b.InterfaceC0378b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // p056d4.b.InterfaceC0378b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p056d4.o
        public n<byte[], ByteBuffer> a(r rVar) {
            return new b(new C0377a());
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final byte[] f30862q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final InterfaceC0378b<Data> f30863u;

        c(byte[] bArr, InterfaceC0378b<Data> interfaceC0378b) {
            this.f30862q = bArr;
            this.f30863u = interfaceC0378b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f30863u.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public X3.a d() {
            return X3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.f(this.f30863u.b(this.f30862q));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class d implements o<byte[], InputStream> {

        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class a implements InterfaceC0378b<InputStream> {
            a() {
            }

            @Override // p056d4.b.InterfaceC0378b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // p056d4.b.InterfaceC0378b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p056d4.o
        public n<byte[], InputStream> a(r rVar) {
            return new b(new a());
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
