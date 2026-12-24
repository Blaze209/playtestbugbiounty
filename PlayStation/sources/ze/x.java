package ze;

import app.notifee.core.event.BlockStateEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u0001*\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0001*\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0005*\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015\"\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001c\u0010\u001f\u001a\u00020\u000e*\u00060\u001bj\u0002`\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ljava/io/OutputStream;", "Lze/J;", "e", "(Ljava/io/OutputStream;)Lze/J;", "Ljava/io/InputStream;", "Lze/L;", "i", "(Ljava/io/InputStream;)Lze/L;", "Ljava/net/Socket;", "f", "(Ljava/net/Socket;)Lze/J;", "j", "(Ljava/net/Socket;)Lze/L;", "Ljava/io/File;", "", "append", "d", "(Ljava/io/File;Z)Lze/J;", "b", "(Ljava/io/File;)Lze/J;", "h", "(Ljava/io/File;)Lze/L;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "c", "(Ljava/lang/AssertionError;)Z", "isAndroidGetsocknameError", "okio"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 48, xs = "okio/Okio")
public final /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f50904a = Logger.getLogger("okio.Okio");

    public static final J b(File file) {
        kotlin.jvm.internal.l.g(file, "<this>");
        return w.h(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        kotlin.jvm.internal.l.g(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? Zd.l.M(message, "getsockname failed", false, 2, null) : false;
    }

    public static final J d(File file, boolean z10) {
        kotlin.jvm.internal.l.g(file, "<this>");
        return w.h(new FileOutputStream(file, z10));
    }

    public static final J e(OutputStream outputStream) {
        kotlin.jvm.internal.l.g(outputStream, "<this>");
        return new sink(outputStream, new M());
    }

    public static final J f(Socket socket) throws IOException {
        kotlin.jvm.internal.l.g(socket, "<this>");
        K k10 = new K(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.l.f(outputStream, "getOutputStream(...)");
        return k10.z(new sink(outputStream, k10));
    }

    public static /* synthetic */ J g(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return w.g(file, z10);
    }

    public static final L h(File file) {
        kotlin.jvm.internal.l.g(file, "<this>");
        return new source(new FileInputStream(file), M.f50823e);
    }

    public static final L i(InputStream inputStream) {
        kotlin.jvm.internal.l.g(inputStream, "<this>");
        return new source(inputStream, new M());
    }

    public static final L j(Socket socket) throws IOException {
        kotlin.jvm.internal.l.g(socket, "<this>");
        K k10 = new K(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.l.f(inputStream, "getInputStream(...)");
        return k10.A(new source(inputStream, k10));
    }
}
