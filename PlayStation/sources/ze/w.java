package ze;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"ze/x", "ze/y", "ze/z"}, d2 = {}, k = 4, mv = {1, 9, 0}, xi = 48)
public final class w {
    public static final J a(File file) {
        return x.b(file);
    }

    public static final J b() {
        return y.a();
    }

    public static final InterfaceC3374f c(J j10) {
        return y.b(j10);
    }

    public static final InterfaceC3375g d(L l10) {
        return y.c(l10);
    }

    public static final boolean e(AssertionError assertionError) {
        return x.c(assertionError);
    }

    public static final AbstractC3380l f(AbstractC3380l abstractC3380l, C c10) {
        return z.a(abstractC3380l, c10);
    }

    public static final J g(File file, boolean z10) {
        return x.d(file, z10);
    }

    public static final J h(OutputStream outputStream) {
        return x.e(outputStream);
    }

    public static final J i(Socket socket) {
        return x.f(socket);
    }

    public static final L k(File file) {
        return x.h(file);
    }

    public static final L l(InputStream inputStream) {
        return x.i(inputStream);
    }

    public static final L m(Socket socket) {
        return x.j(socket);
    }
}
