package B6;

import io.branch.rnbranch.RNBranchModule;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: NotificationOnlyHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LB6/c;", "LB6/f;", "<init>", "()V", "", RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, "LB6/h;", "responder", "Lqc/E;", "b", "(Ljava/lang/Object;LB6/h;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class c implements f {
    @Override // B6.f
    public final void b(Object params, h responder) {
        l.g(responder, "responder");
        responder.b("Request is not supported");
        M4.a.m(b.class.getSimpleName(), "Request is not supported");
    }
}
