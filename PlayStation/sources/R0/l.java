package R0;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: Violation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LR0/l;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/fragment/app/i;", "fragment", "", "violationMessage", "<init>", "(Landroidx/fragment/app/i;Ljava/lang/String;)V", "q", "Landroidx/fragment/app/i;", "a", "()Landroidx/fragment/app/i;", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public abstract class l extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final androidx.fragment.app.i fragment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.fragment.app.i fragment, String str) {
        super(str);
        kotlin.jvm.internal.l.g(fragment, "fragment");
        this.fragment = fragment;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.fragment.app.i getFragment() {
        return this.fragment;
    }
}
