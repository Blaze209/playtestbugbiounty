package p058d6;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DebugServerException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\u0018\u0000 \u000e2\u00060\u0001j\u0002`\u0002:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Ld6/c;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "detailMessage", "", "throwable", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "q", "Ljava/lang/String;", "getOriginalMessage", "()Ljava/lang/String;", "originalMessage", "u", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends RuntimeException {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f31011v = "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n";

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String originalMessage;

    /* JADX INFO: renamed from: d6.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DebugServerException.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ld6/c$a;", "", "<init>", "()V", "", "url", "reason", "", "t", "Ld6/c;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ld6/c;", "extra", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ld6/c;", "GENERIC_ERROR_MESSAGE", "Ljava/lang/String;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(String url, String reason, String extra, Throwable t10) {
            l.g(url, "url");
            l.g(reason, "reason");
            l.g(extra, "extra");
            return new c(reason + Zd.l.B(c.f31011v, "<PORT>", String.valueOf(Uri.parse(url).getPort()), false, 4, null) + extra, t10);
        }

        public final c b(String url, String reason, Throwable t10) {
            l.g(url, "url");
            l.g(reason, "reason");
            return a(url, reason, "", t10);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String detailMessage, Throwable th) {
        super(detailMessage, th);
        l.g(detailMessage, "detailMessage");
        this.originalMessage = detailMessage;
    }

    public static final c b(String str, String str2, Throwable th) {
        return INSTANCE.b(str, str2, th);
    }
}
