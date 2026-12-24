package androidx.room;

import androidx.room.MultiInstanceInvalidationClient$callback$1;
import app.notifee.core.event.NotificationEvent;
import java.util.Arrays;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MultiInstanceInvalidationClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/MultiInstanceInvalidationClient$callback$1", "Landroidx/room/IMultiInstanceInvalidationCallback$Stub;", "", "", "tables", "Lqc/E;", "c1", "([Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class MultiInstanceInvalidationClient$callback$1 extends IMultiInstanceInvalidationCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ MultiInstanceInvalidationClient f20758q;

    MultiInstanceInvalidationClient$callback$1(MultiInstanceInvalidationClient multiInstanceInvalidationClient) {
        this.f20758q = multiInstanceInvalidationClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(MultiInstanceInvalidationClient this$0, String[] tables) {
        l.g(this$0, "this$0");
        l.g(tables, "$tables");
        this$0.getInvalidationTracker().j((String[]) Arrays.copyOf(tables, tables.length));
    }

    @Override // androidx.room.IMultiInstanceInvalidationCallback
    public void c1(final String[] tables) {
        l.g(tables, "tables");
        Executor executor = this.f20758q.getExecutor();
        final MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f20758q;
        executor.execute(new Runnable() { // from class: t2.p
            @Override // java.lang.Runnable
            public final void run() {
                MultiInstanceInvalidationClient$callback$1.o0(multiInstanceInvalidationClient, tables);
            }
        });
    }
}
