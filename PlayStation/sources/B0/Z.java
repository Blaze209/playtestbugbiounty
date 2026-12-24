package B0;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetCredentialResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"LB0/Z;", "", "LB0/i;", "credential", "<init>", "(LB0/i;)V", "a", "LB0/i;", "()LB0/i;", "credentials_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC0668i credential;

    public Z(AbstractC0668i credential) {
        kotlin.jvm.internal.l.g(credential, "credential");
        this.credential = credential;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AbstractC0668i getCredential() {
        return this.credential;
    }
}
