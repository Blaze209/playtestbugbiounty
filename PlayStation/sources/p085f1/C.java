package p085f1;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: PlaceholderDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f32346a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InterfaceC2176g.a f32347b = new InterfaceC2176g.a() { // from class: f1.B
        @Override // p085f1.InterfaceC2176g.a
        public final InterfaceC2176g a() {
            return C.o();
        }
    };

    private C() {
    }

    public static /* synthetic */ C o() {
        return new C();
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return null;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
    }
}
