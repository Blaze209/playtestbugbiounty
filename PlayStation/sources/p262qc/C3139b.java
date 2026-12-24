package p262qc;

import app.notifee.core.event.BlockStateEvent;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p397zc.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: qc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", "b", "(Ljava/lang/Throwable;)Ljava/lang/String;", "exception", "Lqc/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/ExceptionsKt")
public class C3139b {
    public static void a(Throwable th, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        l.g(th, "<this>");
        l.g(exception, "exception");
        if (th != exception) {
            b.f50775a.a(th, exception);
        }
    }

    public static String b(Throwable th) {
        l.g(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        l.f(string, "toString(...)");
        return string;
    }
}
