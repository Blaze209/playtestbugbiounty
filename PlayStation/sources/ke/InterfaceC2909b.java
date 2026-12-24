package ke;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: renamed from: ke.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Authenticator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J#\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lke/b;", "", "Lke/F;", "route", "Lke/D;", "response", "Lke/B;", "a", "(Lke/F;Lke/D;)Lke/B;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public interface InterfaceC2909b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f38260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InterfaceC2909b f38258b = new Companion.C0433a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final InterfaceC2909b f38259c = new me.a(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: ke.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"Lke/b$a;", "", "<init>", "()V", "Lke/b;", "JAVA_NET_AUTHENTICATOR", "Lke/b;", "NONE", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f38260a = new Companion();

        /* JADX INFO: renamed from: ke.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Authenticator.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lke/b$a$a;", "Lke/b;", "<init>", "()V", "Lke/F;", "route", "Lke/D;", "response", "Lke/B;", "a", "(Lke/F;Lke/D;)Lke/B;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        private static final class C0433a implements InterfaceC2909b {
            @Override // ke.InterfaceC2909b
            public B a(F route, D response) {
                kotlin.jvm.internal.l.g(response, "response");
                return null;
            }
        }

        private Companion() {
        }
    }

    B a(F route, D response);
}
