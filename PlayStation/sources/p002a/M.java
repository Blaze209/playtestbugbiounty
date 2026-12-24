package p002a;

import android.view.View;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "La/I;", "onBackPressedDispatcherOwner", "Lqc/E;", "a", "(Landroid/view/View;La/I;)V", "activity_release"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class M {
    public static final void a(View view, I onBackPressedDispatcherOwner) {
        l.g(view, "<this>");
        l.g(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(J.f12892b, onBackPressedDispatcherOwner);
    }
}
