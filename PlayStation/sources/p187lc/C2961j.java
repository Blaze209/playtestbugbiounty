package p187lc;

import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p172kc.a;

/* JADX INFO: renamed from: lc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u001a\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0018R*\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Llc/j;", "", "<init>", "()V", "", "message", "Lqc/E;", "b", "(Ljava/lang/String;)V", "j", "c", "a", "i", "d", "", "h", "()Z", "Ljava/lang/Exception;", "exception", "g", "(Ljava/lang/Exception;)Ljava/lang/String;", "Z", "getLoggingEnabled", "f", "(Z)V", "getLoggingEnabled$annotations", "loggingEnabled", "Lkc/a;", "loggerCallback", "Lkc/a;", "getLoggerCallback", "()Lkc/a;", "e", "(Lkc/a;)V", "getLoggerCallback$annotations", "Branch-SDK_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
public final class C2961j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2961j f39460a = new C2961j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static boolean loggingEnabled;

    private C2961j() {
    }

    public static final void a(String message) {
        if (!loggingEnabled || message == null || message.length() <= 0 || f39460a.h()) {
            return;
        }
        Log.d("BranchSDK", message);
    }

    public static final void b(String message) {
        l.g(message, "message");
        if (!loggingEnabled || message.length() <= 0 || f39460a.h()) {
            return;
        }
        Log.e("BranchSDK", message);
    }

    public static final void c(String message) {
        l.g(message, "message");
        if (!loggingEnabled || message.length() <= 0 || f39460a.h()) {
            return;
        }
        Log.i("BranchSDK", message);
    }

    public static final void d(String message) {
        l.g(message, "message");
        if (message.length() <= 0 || f39460a.h()) {
            return;
        }
        Log.i("BranchSDK", message);
    }

    public static final void f(boolean z10) {
        loggingEnabled = z10;
    }

    public static final String g(Exception exception) {
        l.g(exception, "exception");
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private final boolean h() {
        return false;
    }

    public static final void i(String message) {
        l.g(message, "message");
        if (!loggingEnabled || message.length() <= 0 || f39460a.h()) {
            return;
        }
        Log.v("BranchSDK", message);
    }

    public static final void j(String message) {
        l.g(message, "message");
        if (!loggingEnabled || message.length() <= 0 || f39460a.h()) {
            return;
        }
        Log.w("BranchSDK", message);
    }

    public static final void e(a aVar) {
    }
}
