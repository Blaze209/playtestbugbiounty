package pe;

import app.notifee.core.event.NotificationEvent;
import ke.D;
import ke.v;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ConnectInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lpe/a;", "Lke/v;", "<init>", "()V", "Lke/v$a;", "chain", "Lke/D;", "a", "(Lke/v$a;)Lke/D;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43838a = new a();

    private a() {
    }

    @Override // ke.v
    public D a(v.a chain) {
        l.g(chain, "chain");
        qe.g gVar = (qe.g) chain;
        return qe.g.c(gVar, 0, gVar.getCall().u(gVar), null, 0, 0, 0, 61, null).a(gVar.getRequest());
    }
}
