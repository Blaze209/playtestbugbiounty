package se;

import app.notifee.core.event.NotificationEvent;
import java.util.List;
import kotlin.Metadata;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: PushObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lse/l;", "", "", "streamId", "", "Lse/c;", "requestHeaders", "", "c", "(ILjava/util/List;)Z", "responseHeaders", "last", "d", "(ILjava/util/List;Z)Z", "Lze/g;", "source", "byteCount", "a", "(ILze/g;IZ)Z", "Lse/b;", "errorCode", "Lqc/E;", "b", "(ILse/b;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f46571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f46570b = new Companion.C0534a();

    /* JADX INFO: renamed from: se.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PushObserver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"Lse/l$a;", "", "<init>", "()V", "Lse/l;", "CANCEL", "Lse/l;", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f46571a = new Companion();

        /* JADX INFO: renamed from: se.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PushObserver.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lse/l$a$a;", "Lse/l;", "<init>", "()V", "", "streamId", "", "Lse/c;", "requestHeaders", "", "c", "(ILjava/util/List;)Z", "responseHeaders", "last", "d", "(ILjava/util/List;Z)Z", "Lze/g;", "source", "byteCount", "a", "(ILze/g;IZ)Z", "Lse/b;", "errorCode", "Lqc/E;", "b", "(ILse/b;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        private static final class C0534a implements l {
            @Override // se.l
            public boolean a(int streamId, InterfaceC3375g source, int byteCount, boolean last) {
                kotlin.jvm.internal.l.g(source, "source");
                source.skip(byteCount);
                return true;
            }

            @Override // se.l
            public void b(int streamId, b errorCode) {
                kotlin.jvm.internal.l.g(errorCode, "errorCode");
            }

            @Override // se.l
            public boolean c(int streamId, List<c> requestHeaders) {
                kotlin.jvm.internal.l.g(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // se.l
            public boolean d(int streamId, List<c> responseHeaders, boolean last) {
                kotlin.jvm.internal.l.g(responseHeaders, "responseHeaders");
                return true;
            }
        }

        private Companion() {
        }
    }

    boolean a(int streamId, InterfaceC3375g source, int byteCount, boolean last);

    void b(int streamId, b errorCode);

    boolean c(int streamId, List<c> requestHeaders);

    boolean d(int streamId, List<c> responseHeaders, boolean last);
}
