package androidx.p018lifecycle;

import U0.c;
import android.view.View;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: androidx.lifecycle.V, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ViewTreeViewModelStoreOwner.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/T;", "viewModelStoreOwner", "Lqc/E;", "a", "(Landroid/view/View;Landroidx/lifecycle/T;)V", "lifecycle-viewmodel_release"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C1430V {
    public static final void a(View view, T t10) {
        l.g(view, "<this>");
        view.setTag(c.f9354a, t10);
    }
}
