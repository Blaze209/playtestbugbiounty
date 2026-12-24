package com.brentvatne.exoplayer;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Process;
import android.util.Rational;
import android.view.View;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.p018lifecycle.AbstractC1440j;
import com.facebook.react.uimanager.D0;
import java.util.ArrayList;
import kotlin.Metadata;
import p002a.ActivityC1291j;
import p277rc.C3181o;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PictureInPictureUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u000fJ7\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0014H\u0003¢\u0006\u0004\b2\u00101J\u0017\u00103\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b3\u0010/J\u0017\u00104\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u0010/¨\u00065"}, d2 = {"Lcom/brentvatne/exoplayer/p;", "", "<init>", "()V", "Lcom/facebook/react/uimanager/D0;", "context", "Lcom/brentvatne/exoplayer/P;", "view", "Ljava/lang/Runnable;", "d", "(Lcom/facebook/react/uimanager/D0;Lcom/brentvatne/exoplayer/P;)Ljava/lang/Runnable;", "Landroid/app/PictureInPictureParams;", "pictureInPictureParams", "Lqc/E;", "p", "(Lcom/facebook/react/uimanager/D0;Landroid/app/PictureInPictureParams;)V", "Landroid/app/PictureInPictureParams$Builder;", "pipParamsBuilder", "LS3/c;", "receiver", "", "isPaused", "i", "(Lcom/facebook/react/uimanager/D0;Landroid/app/PictureInPictureParams$Builder;LS3/c;Z)V", "autoEnterEnabled", "h", "(Lcom/facebook/react/uimanager/D0;Landroid/app/PictureInPictureParams$Builder;Z)V", "Lcom/brentvatne/exoplayer/j;", "playerView", "j", "(Lcom/facebook/react/uimanager/D0;Landroid/app/PictureInPictureParams$Builder;Lcom/brentvatne/exoplayer/j;)V", "pipParams", "t", "Ljava/util/ArrayList;", "Landroid/app/RemoteAction;", "Lkotlin/collections/ArrayList;", "q", "(Lcom/facebook/react/uimanager/D0;ZLS3/c;)Ljava/util/ArrayList;", "Landroid/graphics/Rect;", "l", "(Lcom/brentvatne/exoplayer/j;)Landroid/graphics/Rect;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroid/util/Rational;", "k", "(Landroidx/media3/exoplayer/ExoPlayer;)Landroid/util/Rational;", "r", "(Lcom/facebook/react/uimanager/D0;)Z", "s", "()Z", "m", "n", "o", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1860p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1860p f23203a = new C1860p();

    private C1860p() {
    }

    public static final Runnable d(D0 context, final P view) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(view, "view");
        final ActivityC1291j activityC1291jA = C1861q.a(context);
        final p340w0.a<androidx.core.app.u> aVar = new p340w0.a() { // from class: com.brentvatne.exoplayer.m
            @Override // p340w0.a
            public final void accept(Object obj) {
                C1860p.e(view, activityC1291jA, (androidx.core.app.u) obj);
            }
        };
        final Runnable runnable = new Runnable() { // from class: com.brentvatne.exoplayer.n
            @Override // java.lang.Runnable
            public final void run() {
                C1860p.f(view);
            }
        };
        activityC1291jA.i(aVar);
        if (Build.VERSION.SDK_INT < 31) {
            activityC1291jA.U(runnable);
        }
        return new Runnable() { // from class: com.brentvatne.exoplayer.o
            @Override // java.lang.Runnable
            public final void run() {
                C1860p.g(activityC1291jA, aVar, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(P p10, ActivityC1291j activityC1291j, androidx.core.app.u info) {
        kotlin.jvm.internal.l.g(info, "info");
        p10.setIsInPictureInPicture(info.getIsInPictureInPictureMode());
        if (info.getIsInPictureInPictureMode() || activityC1291j.p().getState() != AbstractC1440j.b.CREATED || p10.f23035B0) {
            return;
        }
        p10.setPausedModifier(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(P p10) {
        if (p10.f23068S) {
            p10.u1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ActivityC1291j activityC1291j, p340w0.a aVar, Runnable runnable) {
        activityC1291j.b(aVar);
        activityC1291j.c0(runnable);
    }

    public static final void h(D0 context, PictureInPictureParams.Builder pipParamsBuilder, boolean autoEnterEnabled) {
        kotlin.jvm.internal.l.g(context, "context");
        if (pipParamsBuilder == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        pipParamsBuilder.setAutoEnterEnabled(autoEnterEnabled);
        C1860p c1860p = f23203a;
        PictureInPictureParams pictureInPictureParamsBuild = pipParamsBuilder.build();
        kotlin.jvm.internal.l.f(pictureInPictureParamsBuild, "build(...)");
        c1860p.t(context, pictureInPictureParamsBuild);
    }

    public static final void i(D0 context, PictureInPictureParams.Builder pipParamsBuilder, S3.c receiver, boolean isPaused) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(receiver, "receiver");
        if (pipParamsBuilder != null) {
            pipParamsBuilder.setActions(q(context, isPaused, receiver));
            C1860p c1860p = f23203a;
            PictureInPictureParams pictureInPictureParamsBuild = pipParamsBuilder.build();
            kotlin.jvm.internal.l.f(pictureInPictureParamsBuild, "build(...)");
            c1860p.t(context, pictureInPictureParamsBuild);
        }
    }

    public static final void j(D0 context, PictureInPictureParams.Builder pipParamsBuilder, C1854j playerView) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(playerView, "playerView");
        if (pipParamsBuilder != null) {
            pipParamsBuilder.setSourceRectHint(l(playerView));
            C1860p c1860p = f23203a;
            PictureInPictureParams pictureInPictureParamsBuild = pipParamsBuilder.build();
            kotlin.jvm.internal.l.f(pictureInPictureParamsBuild, "build(...)");
            c1860p.t(context, pictureInPictureParamsBuild);
        }
    }

    public static final Rational k(ExoPlayer player) {
        kotlin.jvm.internal.l.g(player, "player");
        Rational rational = new Rational(player.E().f12248a, player.E().f12249b);
        Rational rational2 = new Rational(239, 100);
        Rational rational3 = new Rational(100, 239);
        if (rational.floatValue() > rational2.floatValue()) {
            return rational2;
        }
        return rational.floatValue() < rational3.floatValue() ? rational3 : rational;
    }

    private static final Rect l(C1854j playerView) {
        Rect rect = new Rect();
        View surfaceView = playerView.getSurfaceView();
        if (surfaceView != null) {
            surfaceView.getGlobalVisibleRect(rect);
        }
        int[] iArr = new int[2];
        View surfaceView2 = playerView.getSurfaceView();
        if (surfaceView2 != null) {
            surfaceView2.getLocationOnScreen(iArr);
        }
        int i10 = rect.bottom - rect.top;
        int i11 = iArr[1];
        rect.top = i11;
        rect.bottom = i11 + i10;
        return rect;
    }

    private final boolean m() {
        return true;
    }

    private final boolean n(D0 context) throws PackageManager.NameNotFoundException {
        ActivityC1291j activityC1291jA = C1861q.a(context);
        if (activityC1291jA == null) {
            return false;
        }
        ActivityInfo activityInfo = activityC1291jA.getPackageManager().getActivityInfo(activityC1291jA.getComponentName(), 128);
        kotlin.jvm.internal.l.f(activityInfo, "getActivityInfo(...)");
        return ((activityInfo.flags & 4194304) != 0) && activityC1291jA.getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    private final boolean o(D0 context) {
        Activity currentActivity = context.getCurrentActivity();
        return currentActivity != null && androidx.core.app.g.b(currentActivity, "android:picture_in_picture", Process.myUid(), currentActivity.getPackageName()) == 0;
    }

    public static final void p(D0 context, PictureInPictureParams pictureInPictureParams) {
        kotlin.jvm.internal.l.g(context, "context");
        C1860p c1860p = f23203a;
        if (c1860p.r(context)) {
            if (!c1860p.s() || pictureInPictureParams == null) {
                try {
                    C1861q.a(context).enterPictureInPictureMode();
                    return;
                } catch (IllegalStateException e10) {
                    Q3.a.b("PictureInPictureUtil", e10.toString());
                    return;
                }
            }
            try {
                C1861q.a(context).enterPictureInPictureMode(pictureInPictureParams);
            } catch (IllegalStateException e11) {
                Q3.a.b("PictureInPictureUtil", e11.toString());
            }
        }
    }

    public static final ArrayList<RemoteAction> q(D0 context, boolean isPaused, S3.c receiver) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(receiver, "receiver");
        PendingIntent pendingIntentA = receiver.a(isPaused);
        Icon iconCreateWithResource = Icon.createWithResource(context, isPaused ? p237p2.h.f42296d : p237p2.h.f42295c);
        kotlin.jvm.internal.l.f(iconCreateWithResource, "createWithResource(...)");
        String str = isPaused ? "play" : "pause";
        return C3181o.g(new RemoteAction(iconCreateWithResource, str, str, pendingIntentA));
    }

    private final boolean r(D0 context) {
        return m() && n(context) && o(context);
    }

    private final boolean s() {
        return true;
    }

    private final void t(D0 context, PictureInPictureParams pipParams) {
        if (s() && r(context)) {
            try {
                C1861q.a(context).setPictureInPictureParams(pipParams);
            } catch (IllegalStateException e10) {
                Q3.a.b("PictureInPictureUtil", e10.toString());
            }
        }
    }
}
