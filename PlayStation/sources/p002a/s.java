package p002a;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\u000e\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\" \u0010\u0011\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"La/j;", "La/K;", "statusBarStyle", "navigationBarStyle", "Lqc/E;", "b", "(La/j;La/K;La/K;)V", "", "a", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "La/B;", "c", "La/B;", "Impl", "activity_release"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f12959a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f12960b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static B f12961c;

    public static final void a(ActivityC1291j activityC1291j) {
        l.g(activityC1291j, "<this>");
        c(activityC1291j, null, null, 3, null);
    }

    public static final void b(ActivityC1291j activityC1291j, K statusBarStyle, K navigationBarStyle) {
        l.g(activityC1291j, "<this>");
        l.g(statusBarStyle, "statusBarStyle");
        l.g(navigationBarStyle, "navigationBarStyle");
        View decorView = activityC1291j.getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        Function1<Resources, Boolean> function1A = statusBarStyle.a();
        Resources resources = decorView.getResources();
        l.f(resources, "view.resources");
        boolean zBooleanValue = function1A.invoke(resources).booleanValue();
        Function1<Resources, Boolean> function1A2 = navigationBarStyle.a();
        Resources resources2 = decorView.getResources();
        l.f(resources2, "view.resources");
        boolean zBooleanValue2 = function1A2.invoke(resources2).booleanValue();
        B vVar = f12961c;
        if (vVar == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                vVar = new z();
            } else if (i10 >= 29) {
                vVar = new y();
            } else {
                vVar = i10 >= 28 ? new v() : new t();
            }
        }
        Window window = activityC1291j.getWindow();
        l.f(window, "window");
        vVar.a(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = activityC1291j.getWindow();
        l.f(window2, "window");
        vVar.b(window2);
    }

    public static /* synthetic */ void c(ActivityC1291j activityC1291j, K k10, K k11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            k10 = K.Companion.b(K.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            k11 = K.Companion.b(K.INSTANCE, f12959a, f12960b, null, 4, null);
        }
        b(activityC1291j, k10, k11);
    }
}
