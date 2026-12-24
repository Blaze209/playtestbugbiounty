package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.uimanager.C1991z0;
import com.facebook.react.uimanager.InterfaceC1989y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: NativeGestureUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/facebook/react/uimanager/events/k;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "Lqc/E;", "b", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f25378a = new k();

    private k() {
    }

    public static final void a(View view, MotionEvent event) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(event, "event");
        InterfaceC1989y0 interfaceC1989y0A = C1991z0.a(view);
        if (interfaceC1989y0A != null) {
            interfaceC1989y0A.d(view, event);
        }
    }

    public static final void b(View view, MotionEvent event) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(event, "event");
        InterfaceC1989y0 interfaceC1989y0A = C1991z0.a(view);
        if (interfaceC1989y0A != null) {
            interfaceC1989y0A.b(view, event);
        }
    }
}
