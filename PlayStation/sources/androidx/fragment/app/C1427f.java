package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.C1382f0;
import androidx.core.view.C1392k0;
import androidx.core.view.P;
import androidx.fragment.app.C1427f;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0003345B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0014\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JS\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0 H\u0002¢\u0006\u0004\b\"\u0010#J/\u0010(\u001a\u00020\t2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u001f0$j\b\u0012\u0004\u0012\u00020\u001f`%2\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J+\u0010,\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0*2\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u00100J%\u00101\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u00102¨\u00066"}, d2 = {"Landroidx/fragment/app/f;", "Landroidx/fragment/app/F;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/F$c;", "operations", "Lqc/E;", "Q", "(Ljava/util/List;)V", "Landroidx/fragment/app/f$a;", "animationInfos", "", "awaitingContainerChanges", "", "startedAnyTransition", "", "startedTransitions", "I", "(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V", "Landroidx/fragment/app/f$c;", "transitionInfos", "isPop", "firstOut", "lastIn", "L", "(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;)Ljava/util/Map;", "Lj0/a;", "", "Landroid/view/View;", "", "names", "H", "(Lj0/a;Ljava/util/Collection;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "transitioningViews", "view", "E", "(Ljava/util/ArrayList;Landroid/view/View;)V", "", "namedViews", "G", "(Ljava/util/Map;Landroid/view/View;)V", "operation", "D", "(Landroidx/fragment/app/F$c;)V", "j", "(Ljava/util/List;Z)V", "a", "b", "c", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C1427f extends F {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$a */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/fragment/app/f$a;", "Landroidx/fragment/app/f$b;", "Landroidx/fragment/app/F$c;", "operation", "Landroidx/core/os/d;", "signal", "", "isPop", "<init>", "(Landroidx/fragment/app/F$c;Landroidx/core/os/d;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/k$a;", "e", "(Landroid/content/Context;)Landroidx/fragment/app/k$a;", "c", "Z", "d", "isAnimLoaded", "Landroidx/fragment/app/k$a;", "animation", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    static final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean isAnimLoaded;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private k.a animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F.c operation, androidx.core.os.d signal, boolean z10) {
            super(operation, signal);
            kotlin.jvm.internal.l.g(operation, "operation");
            kotlin.jvm.internal.l.g(signal, "signal");
            this.isPop = z10;
        }

        public final k.a e(Context context) {
            kotlin.jvm.internal.l.g(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            k.a aVarB = k.b(context, getOperation().getFragment(), getOperation().getFinalState() == F.c.b.VISIBLE, this.isPop);
            this.animation = aVarB;
            this.isAnimLoaded = true;
            return aVarB;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$b */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/fragment/app/f$b;", "", "Landroidx/fragment/app/F$c;", "operation", "Landroidx/core/os/d;", "signal", "<init>", "(Landroidx/fragment/app/F$c;Landroidx/core/os/d;)V", "Lqc/E;", "a", "()V", "Landroidx/fragment/app/F$c;", "b", "()Landroidx/fragment/app/F$c;", "Landroidx/core/os/d;", "c", "()Landroidx/core/os/d;", "", "d", "()Z", "isVisibilityUnchanged", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final F.c operation;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final androidx.core.os.d signal;

        public b(F.c operation, androidx.core.os.d signal) {
            kotlin.jvm.internal.l.g(operation, "operation");
            kotlin.jvm.internal.l.g(signal, "signal");
            this.operation = operation;
            this.signal = signal;
        }

        public final void a() {
            this.operation.f(this.signal);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final F.c getOperation() {
            return this.operation;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final androidx.core.os.d getSignal() {
            return this.signal;
        }

        public final boolean d() {
            F.c.b bVar;
            F.c.b.Companion companion = F.c.b.INSTANCE;
            View view = this.operation.getFragment().f16887b0;
            kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
            F.c.b bVarA = companion.a(view);
            F.c.b finalState = this.operation.getFinalState();
            return bVarA == finalState || !(bVarA == (bVar = F.c.b.VISIBLE) || finalState == bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$c */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/fragment/app/f$c;", "Landroidx/fragment/app/f$b;", "Landroidx/fragment/app/F$c;", "operation", "Landroidx/core/os/d;", "signal", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/F$c;Landroidx/core/os/d;ZZ)V", "", "transition", "Landroidx/fragment/app/A;", "f", "(Ljava/lang/Object;)Landroidx/fragment/app/A;", "i", "()Z", "c", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "d", "Z", "j", "isOverlapAllowed", "e", "g", "sharedElementTransition", "()Landroidx/fragment/app/A;", "handlingImpl", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    static final class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Object transition;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final boolean isOverlapAllowed;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(F.c operation, androidx.core.os.d signal, boolean z10, boolean z11) {
            Object objC0;
            super(operation, signal);
            kotlin.jvm.internal.l.g(operation, "operation");
            kotlin.jvm.internal.l.g(signal, "signal");
            F.c.b finalState = operation.getFinalState();
            F.c.b bVar = F.c.b.VISIBLE;
            if (finalState == bVar) {
                i fragment = operation.getFragment();
                objC0 = z10 ? fragment.Z() : fragment.H();
            } else {
                i fragment2 = operation.getFragment();
                objC0 = z10 ? fragment2.c0() : fragment2.K();
            }
            this.transition = objC0;
            this.isOverlapAllowed = operation.getFinalState() == bVar ? z10 ? operation.getFragment().B() : operation.getFragment().z() : true;
            this.sharedElementTransition = z11 ? z10 ? operation.getFragment().e0() : operation.getFragment().d0() : null;
        }

        private final A f(Object transition) {
            if (transition == null) {
                return null;
            }
            A a10 = y.PLATFORM_IMPL;
            if (a10 != null && a10.e(transition)) {
                return a10;
            }
            A a11 = y.SUPPORT_IMPL;
            if (a11 != null && a11.e(transition)) {
                return a11;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final A e() {
            A aF = f(this.transition);
            A aF2 = f(this.sharedElementTransition);
            if (aF == null || aF2 == null || aF == aF2) {
                return aF == null ? aF2 : aF;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Object getTransition() {
            return this.transition;
        }

        public final boolean i() {
            return this.sharedElementTransition != null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getIsOverlapAllowed() {
            return this.isOverlapAllowed;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$d */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", "", "a", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class d extends kotlin.jvm.internal.n implements Function1<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Collection<String> f16824q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Collection<String> collection) {
            super(1);
            this.f16824q = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry<String, View> entry) {
            kotlin.jvm.internal.l.g(entry, "entry");
            return Boolean.valueOf(C3181o.Y(this.f16824q, C1382f0.I(entry.getValue())));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$e */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/fragment/app/f$e", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "Lqc/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f16826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ F.c f16828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f16829e;

        e(View view, boolean z10, F.c cVar, a aVar) {
            this.f16826b = view;
            this.f16827c = z10;
            this.f16828d = cVar;
            this.f16829e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator anim) {
            kotlin.jvm.internal.l.g(anim, "anim");
            C1427f.this.getContainer().endViewTransition(this.f16826b);
            if (this.f16827c) {
                F.c.b finalState = this.f16828d.getFinalState();
                View viewToAnimate = this.f16826b;
                kotlin.jvm.internal.l.f(viewToAnimate, "viewToAnimate");
                finalState.d(viewToAnimate);
            }
            this.f16829e.a();
            if (q.I0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f16828d + " has ended.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"androidx/fragment/app/f$f", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lqc/E;", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class AnimationAnimationListenerC0223f implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ F.c f16830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1427f f16831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f16833d;

        AnimationAnimationListenerC0223f(F.c cVar, C1427f c1427f, View view, a aVar) {
            this.f16830a = cVar;
            this.f16831b = c1427f;
            this.f16832c = view;
            this.f16833d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(C1427f this$0, View view, a animationInfo) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            kotlin.jvm.internal.l.g(animationInfo, "$animationInfo");
            this$0.getContainer().endViewTransition(view);
            animationInfo.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            ViewGroup container = this.f16831b.getContainer();
            final C1427f c1427f = this.f16831b;
            final View view = this.f16832c;
            final a aVar = this.f16833d;
            container.post(new Runnable() { // from class: androidx.fragment.app.g
                @Override // java.lang.Runnable
                public final void run() {
                    C1427f.AnimationAnimationListenerC0223f.b(c1427f, view, aVar);
                }
            });
            if (q.I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f16830a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            if (q.I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f16830a + " has reached onAnimationStart.");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1427f(ViewGroup container) {
        super(container);
        kotlin.jvm.internal.l.g(container, "container");
    }

    private final void D(F.c operation) {
        View view = operation.getFragment().f16887b0;
        F.c.b finalState = operation.getFinalState();
        kotlin.jvm.internal.l.f(view, "view");
        finalState.d(view);
    }

    private final void E(ArrayList<View> transitioningViews, View view) {
        if (!(view instanceof ViewGroup)) {
            if (transitioningViews.contains(view)) {
                return;
            }
            transitioningViews.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (C1392k0.a(viewGroup)) {
            if (transitioningViews.contains(view)) {
                return;
            }
            transitioningViews.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View child = viewGroup.getChildAt(i10);
            if (child.getVisibility() == 0) {
                kotlin.jvm.internal.l.f(child, "child");
                E(transitioningViews, child);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List awaitingContainerChanges, F.c operation, C1427f this$0) {
        kotlin.jvm.internal.l.g(awaitingContainerChanges, "$awaitingContainerChanges");
        kotlin.jvm.internal.l.g(operation, "$operation");
        kotlin.jvm.internal.l.g(this$0, "this$0");
        if (awaitingContainerChanges.contains(operation)) {
            awaitingContainerChanges.remove(operation);
            this$0.D(operation);
        }
    }

    private final void G(Map<String, View> namedViews, View view) {
        String strI = C1382f0.I(view);
        if (strI != null) {
            namedViews.put(strI, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.l.f(child, "child");
                    G(namedViews, child);
                }
            }
        }
    }

    private final void H(p145j0.a<String, View> aVar, Collection<String> collection) {
        Set<Map.Entry<String, View>> entries = aVar.entrySet();
        kotlin.jvm.internal.l.f(entries, "entries");
        C3181o.K(entries, new d(collection));
    }

    private final void I(List<a> animationInfos, List<F.c> awaitingContainerChanges, boolean startedAnyTransition, Map<F.c, Boolean> startedTransitions) {
        Context context = getContainer().getContext();
        ArrayList<a> arrayList = new ArrayList();
        boolean z10 = false;
        for (a aVar : animationInfos) {
            if (aVar.d()) {
                aVar.a();
            } else {
                kotlin.jvm.internal.l.f(context, "context");
                k.a aVarE = aVar.e(context);
                if (aVarE == null) {
                    aVar.a();
                } else {
                    final Animator animator = aVarE.f16950b;
                    if (animator == null) {
                        arrayList.add(aVar);
                    } else {
                        final F.c operation = aVar.getOperation();
                        i fragment = operation.getFragment();
                        if (kotlin.jvm.internal.l.c(startedTransitions.get(operation), Boolean.TRUE)) {
                            if (q.I0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                            }
                            aVar.a();
                        } else {
                            boolean z11 = operation.getFinalState() == F.c.b.GONE;
                            if (z11) {
                                awaitingContainerChanges.remove(operation);
                            }
                            View view = fragment.f16887b0;
                            getContainer().startViewTransition(view);
                            animator.addListener(new e(view, z11, operation, aVar));
                            animator.setTarget(view);
                            animator.start();
                            if (q.I0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
                            }
                            aVar.getSignal().c(new androidx.core.os.d.a() { // from class: Q0.b
                                @Override // androidx.core.os.d.a
                                public final void onCancel() {
                                    C1427f.J(animator, operation);
                                }
                            });
                            z10 = true;
                        }
                    }
                }
            }
        }
        for (final a aVar2 : arrayList) {
            final F.c operation2 = aVar2.getOperation();
            i fragment2 = operation2.getFragment();
            if (startedAnyTransition) {
                if (q.I0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
                }
                aVar2.a();
            } else if (z10) {
                if (q.I0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
                aVar2.a();
            } else {
                final View view2 = fragment2.f16887b0;
                kotlin.jvm.internal.l.f(context, "context");
                k.a aVarE2 = aVar2.e(context);
                if (aVarE2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation = aVarE2.f16949a;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (operation2.getFinalState() != F.c.b.REMOVED) {
                    view2.startAnimation(animation);
                    aVar2.a();
                } else {
                    getContainer().startViewTransition(view2);
                    k.b bVar = new k.b(animation, getContainer(), view2);
                    bVar.setAnimationListener(new AnimationAnimationListenerC0223f(operation2, this, view2, aVar2));
                    view2.startAnimation(bVar);
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + operation2 + " has started.");
                    }
                }
                aVar2.getSignal().c(new androidx.core.os.d.a() { // from class: androidx.fragment.app.d
                    @Override // androidx.core.os.d.a
                    public final void onCancel() {
                        C1427f.K(view2, this, aVar2, operation2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Animator animator, F.c operation) {
        kotlin.jvm.internal.l.g(operation, "$operation");
        animator.end();
        if (q.I0(2)) {
            Log.v("FragmentManager", "Animator from operation " + operation + " has been canceled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(View view, C1427f this$0, a animationInfo, F.c operation) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        kotlin.jvm.internal.l.g(animationInfo, "$animationInfo");
        kotlin.jvm.internal.l.g(operation, "$operation");
        view.clearAnimation();
        this$0.getContainer().endViewTransition(view);
        animationInfo.a();
        if (q.I0(2)) {
            Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
        }
    }

    private final Map<F.c, Boolean> L(List<c> transitionInfos, List<F.c> awaitingContainerChanges, boolean isPop, final F.c firstOut, final F.c lastIn) {
        String str;
        String str2;
        Object obj;
        View view;
        Object obj2;
        String str3;
        Object obj3;
        ArrayList arrayList;
        View view2;
        final ArrayList<View> arrayList2;
        F.c cVar;
        View view3;
        A a10;
        LinkedHashMap linkedHashMap;
        View view4;
        Rect rect;
        A a11;
        final A a12;
        Object obj4;
        View view5;
        final Rect rect2;
        final View view6;
        C1427f c1427f = this;
        final boolean z10 = isPop;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : transitionInfos) {
            if (!((c) obj5).d()) {
                arrayList3.add(obj5);
            }
        }
        ArrayList<c> arrayList4 = new ArrayList();
        for (Object obj6 : arrayList3) {
            if (((c) obj6).e() != null) {
                arrayList4.add(obj6);
            }
        }
        A a13 = null;
        for (c cVar2 : arrayList4) {
            A aE = cVar2.e();
            if (a13 != null && aE != a13) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar2.getOperation().getFragment() + " returned Transition " + cVar2.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            a13 = aE;
        }
        if (a13 == null) {
            for (c cVar3 : transitionInfos) {
                linkedHashMap2.put(cVar3.getOperation(), Boolean.FALSE);
                cVar3.a();
            }
            return linkedHashMap2;
        }
        View view7 = new View(getContainer().getContext());
        Rect rect3 = new Rect();
        ArrayList<View> arrayList5 = new ArrayList<>();
        ArrayList<View> arrayList6 = new ArrayList<>();
        p145j0.a aVar = new p145j0.a();
        Iterator<c> it = transitionInfos.iterator();
        View view8 = null;
        Object obj7 = null;
        boolean z11 = false;
        while (true) {
            str = "FragmentManager";
            if (!it.hasNext()) {
                break;
            }
            c next = it.next();
            if (!next.i() || firstOut == null || lastIn == null) {
                a10 = a13;
                Rect rect4 = rect3;
                linkedHashMap = linkedHashMap2;
                view4 = view7;
                rect = rect4;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                aVar = aVar;
                view8 = view8;
                a13 = a10;
                z10 = isPop;
                Rect rect5 = rect;
                view7 = view4;
                linkedHashMap2 = linkedHashMap;
                rect3 = rect5;
            } else {
                Object objU = a13.u(a13.f(next.getSharedElementTransition()));
                ArrayList<String> arrayListF0 = lastIn.getFragment().f0();
                kotlin.jvm.internal.l.f(arrayListF0, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> arrayListF1 = firstOut.getFragment().f0();
                View view9 = view8;
                kotlin.jvm.internal.l.f(arrayListF1, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> arrayListG0 = firstOut.getFragment().g0();
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                kotlin.jvm.internal.l.f(arrayListG0, "firstOut.fragment.sharedElementTargetNames");
                int size = arrayListG0.size();
                View view10 = view7;
                Rect rect6 = rect3;
                int i10 = 0;
                while (i10 < size) {
                    int i11 = size;
                    int iIndexOf = arrayListF0.indexOf(arrayListG0.get(i10));
                    if (iIndexOf != -1) {
                        arrayListF0.set(iIndexOf, arrayListF1.get(i10));
                    }
                    i10++;
                    size = i11;
                }
                ArrayList<String> arrayListG1 = lastIn.getFragment().g0();
                kotlin.jvm.internal.l.f(arrayListG1, "lastIn.fragment.sharedElementTargetNames");
                p262qc.n nVarA = !z10 ? p262qc.t.a(firstOut.getFragment().L(), lastIn.getFragment().I()) : p262qc.t.a(firstOut.getFragment().I(), lastIn.getFragment().L());
                androidx.core.app.w wVar = (androidx.core.app.w) nVarA.a();
                androidx.core.app.w wVar2 = (androidx.core.app.w) nVarA.b();
                int size2 = arrayListF0.size();
                int i12 = 0;
                while (i12 < size2) {
                    aVar.put(arrayListF0.get(i12), arrayListG1.get(i12));
                    i12++;
                    size2 = size2;
                    objU = objU;
                }
                Object obj8 = objU;
                if (q.I0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator<String> it2 = arrayListG1.iterator(); it2.hasNext(); it2 = it2) {
                        Log.v("FragmentManager", "Name: " + it2.next());
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it3 = arrayListF0.iterator(); it3.hasNext(); it3 = it3) {
                        Log.v("FragmentManager", "Name: " + it3.next());
                    }
                }
                p145j0.a<String, View> aVar2 = new p145j0.a<>();
                View view11 = firstOut.getFragment().f16887b0;
                kotlin.jvm.internal.l.f(view11, "firstOut.fragment.mView");
                c1427f.G(aVar2, view11);
                aVar2.o(arrayListF0);
                if (wVar != null) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + firstOut);
                    }
                    wVar.a(arrayListF0, aVar2);
                    int size3 = arrayListF0.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i13 = size3 - 1;
                            String str4 = arrayListF0.get(size3);
                            View view12 = aVar2.get(str4);
                            if (view12 == null) {
                                aVar.remove(str4);
                                a11 = a13;
                            } else {
                                a11 = a13;
                                if (!kotlin.jvm.internal.l.c(str4, C1382f0.I(view12))) {
                                    aVar.put(C1382f0.I(view12), (String) aVar.remove(str4));
                                }
                            }
                            if (i13 < 0) {
                                break;
                            }
                            size3 = i13;
                            a13 = a11;
                        }
                    } else {
                        a11 = a13;
                    }
                } else {
                    a11 = a13;
                    aVar.o(aVar2.keySet());
                }
                final p145j0.a<String, View> aVar3 = new p145j0.a<>();
                View view13 = lastIn.getFragment().f16887b0;
                kotlin.jvm.internal.l.f(view13, "lastIn.fragment.mView");
                c1427f.G(aVar3, view13);
                aVar3.o(arrayListG1);
                aVar3.o(aVar.values());
                if (wVar2 != null) {
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + lastIn);
                    }
                    wVar2.a(arrayListG1, aVar3);
                    int size4 = arrayListG1.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i14 = size4 - 1;
                            String name = arrayListG1.get(size4);
                            View view14 = aVar3.get(name);
                            if (view14 == null) {
                                kotlin.jvm.internal.l.f(name, "name");
                                String strB = y.b(aVar, name);
                                if (strB != null) {
                                    aVar.remove(strB);
                                }
                            } else if (!kotlin.jvm.internal.l.c(name, C1382f0.I(view14))) {
                                kotlin.jvm.internal.l.f(name, "name");
                                String strB2 = y.b(aVar, name);
                                if (strB2 != null) {
                                    aVar.put(strB2, C1382f0.I(view14));
                                }
                            }
                            if (i14 < 0) {
                                break;
                            }
                            size4 = i14;
                        }
                    }
                } else {
                    y.d(aVar, aVar3);
                }
                Collection<String> collectionKeySet = aVar.keySet();
                kotlin.jvm.internal.l.f(collectionKeySet, "sharedElementNameMapping.keys");
                c1427f.H(aVar2, collectionKeySet);
                Collection<String> collectionValues = aVar.values();
                kotlin.jvm.internal.l.f(collectionValues, "sharedElementNameMapping.values");
                c1427f.H(aVar3, collectionValues);
                if (aVar.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    view8 = view9;
                    linkedHashMap2 = linkedHashMap3;
                    view7 = view10;
                    rect3 = rect6;
                    a13 = a11;
                    obj7 = null;
                } else {
                    y.a(lastIn.getFragment(), firstOut.getFragment(), z10, aVar2, true);
                    P.a(getContainer(), new Runnable() { // from class: Q0.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1427f.P(lastIn, firstOut, z10, aVar3);
                        }
                    });
                    arrayList5.addAll(aVar2.values());
                    if (arrayListF0.isEmpty()) {
                        a12 = a11;
                        obj4 = obj8;
                        view5 = view9;
                    } else {
                        view5 = aVar2.get(arrayListF0.get(0));
                        a12 = a11;
                        obj4 = obj8;
                        a12.p(obj4, view5);
                    }
                    arrayList6.addAll(aVar3.values());
                    if (arrayListG1.isEmpty() || (view6 = aVar3.get(arrayListG1.get(0))) == null) {
                        rect2 = rect6;
                    } else {
                        rect2 = rect6;
                        P.a(getContainer(), new Runnable() { // from class: Q0.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1427f.M(a12, view6, rect2);
                            }
                        });
                        z11 = true;
                    }
                    view4 = view10;
                    a12.s(obj4, view4, arrayList5);
                    Object obj9 = obj4;
                    ArrayList<View> arrayList7 = arrayList6;
                    View view15 = view5;
                    a10 = a12;
                    rect = rect2;
                    a12.n(obj4, null, null, null, null, obj9, arrayList7);
                    Boolean bool = Boolean.TRUE;
                    linkedHashMap = linkedHashMap3;
                    linkedHashMap.put(firstOut, bool);
                    linkedHashMap.put(lastIn, bool);
                    arrayList6 = arrayList7;
                    arrayList5 = arrayList5;
                    view8 = view15;
                    aVar = aVar;
                    obj7 = obj9;
                    a13 = a10;
                    z10 = isPop;
                    Rect rect7 = rect;
                    view7 = view4;
                    linkedHashMap2 = linkedHashMap;
                    rect3 = rect7;
                }
            }
        }
        View view16 = view8;
        p145j0.a aVar4 = aVar;
        ArrayList<View> arrayList8 = arrayList6;
        A a14 = a13;
        Rect rect8 = rect3;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        View view17 = view7;
        ArrayList arrayList9 = new ArrayList();
        Object objK = null;
        Object objK2 = null;
        for (c cVar4 : transitionInfos) {
            if (cVar4.d()) {
                linkedHashMap4.put(cVar4.getOperation(), Boolean.FALSE);
                cVar4.a();
            } else {
                Object objF = a14.f(cVar4.getTransition());
                F.c operation = cVar4.getOperation();
                boolean z12 = obj7 != null && (operation == firstOut || operation == lastIn);
                if (objF != null) {
                    LinkedHashMap linkedHashMap5 = linkedHashMap4;
                    ArrayList<View> arrayList10 = new ArrayList<>();
                    Object obj10 = objK;
                    View view18 = operation.getFragment().f16887b0;
                    Object obj11 = obj7;
                    kotlin.jvm.internal.l.f(view18, "operation.fragment.mView");
                    c1427f.E(arrayList10, view18);
                    if (z12) {
                        if (operation == firstOut) {
                            arrayList10.removeAll(C3181o.T0(arrayList5));
                        } else {
                            arrayList10.removeAll(C3181o.T0(arrayList8));
                        }
                    }
                    if (arrayList10.isEmpty()) {
                        a14.a(objF, view17);
                        obj = obj10;
                        view2 = view17;
                        cVar = operation;
                        str3 = str;
                        obj3 = objK2;
                        arrayList = arrayList9;
                        arrayList2 = arrayList10;
                        view = view16;
                        linkedHashMap4 = linkedHashMap5;
                        obj2 = obj11;
                        arrayList5 = arrayList5;
                    } else {
                        a14.b(objF, arrayList10);
                        obj = obj10;
                        view = view16;
                        obj2 = obj11;
                        str3 = str;
                        obj3 = objK2;
                        arrayList = arrayList9;
                        arrayList5 = arrayList5;
                        view2 = view17;
                        arrayList2 = arrayList10;
                        linkedHashMap4 = linkedHashMap5;
                        a14.n(objF, objF, arrayList10, null, null, null, null);
                        if (operation.getFinalState() == F.c.b.GONE) {
                            cVar = operation;
                            awaitingContainerChanges.remove(cVar);
                            ArrayList<View> arrayList11 = new ArrayList<>(arrayList2);
                            arrayList11.remove(cVar.getFragment().f16887b0);
                            a14.m(objF, cVar.getFragment().f16887b0, arrayList11);
                            P.a(getContainer(), new Runnable() { // from class: Q0.e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1427f.N(arrayList2);
                                }
                            });
                        } else {
                            cVar = operation;
                        }
                    }
                    if (cVar.getFinalState() == F.c.b.VISIBLE) {
                        arrayList9 = arrayList;
                        arrayList9.addAll(arrayList2);
                        if (z11) {
                            a14.o(objF, rect8);
                        }
                        view3 = view;
                    } else {
                        view3 = view;
                        arrayList9 = arrayList;
                        a14.p(objF, view3);
                    }
                    linkedHashMap4.put(cVar, Boolean.TRUE);
                    if (cVar4.getIsOverlapAllowed()) {
                        objK2 = a14.k(obj3, objF, null);
                        objK = obj;
                    } else {
                        objK2 = obj3;
                        objK = a14.k(obj, objF, null);
                    }
                    obj7 = obj2;
                    str = str3;
                    c1427f = this;
                    view16 = view3;
                    view17 = view2;
                } else if (!z12) {
                    linkedHashMap4.put(operation, Boolean.FALSE);
                    cVar4.a();
                }
            }
        }
        String str5 = str;
        ArrayList<View> arrayList12 = arrayList5;
        LinkedHashMap linkedHashMap6 = linkedHashMap4;
        Object obj12 = obj7;
        ArrayList arrayList13 = arrayList9;
        Object objJ = a14.j(objK2, objK, obj12);
        if (objJ == null) {
            return linkedHashMap6;
        }
        ArrayList<c> arrayList14 = new ArrayList();
        for (Object obj13 : transitionInfos) {
            if (!((c) obj13).d()) {
                arrayList14.add(obj13);
            }
        }
        for (final c cVar5 : arrayList14) {
            Object transition = cVar5.getTransition();
            final F.c operation2 = cVar5.getOperation();
            boolean z13 = obj12 != null && (operation2 == firstOut || operation2 == lastIn);
            if (transition == null && !z13) {
                str2 = str5;
            } else if (C1382f0.R(getContainer())) {
                str2 = str5;
                a14.q(cVar5.getOperation().getFragment(), objJ, cVar5.getSignal(), new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1427f.O(cVar5, operation2);
                    }
                });
            } else {
                if (q.I0(2)) {
                    str2 = str5;
                    Log.v(str2, "SpecialEffectsController: Container " + getContainer() + " has not been laid out. Completing operation " + operation2);
                } else {
                    str2 = str5;
                }
                cVar5.a();
            }
            str5 = str2;
        }
        String str6 = str5;
        if (!C1382f0.R(getContainer())) {
            return linkedHashMap6;
        }
        y.e(arrayList13, 4);
        ArrayList<String> arrayListL = a14.l(arrayList8);
        if (q.I0(2)) {
            Log.v(str6, ">>>>> Beginning transition <<<<<");
            Log.v(str6, ">>>>> SharedElementFirstOutViews <<<<<");
            for (View sharedElementFirstOutViews : arrayList12) {
                kotlin.jvm.internal.l.f(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                View view19 = sharedElementFirstOutViews;
                Log.v(str6, "View: " + view19 + " Name: " + C1382f0.I(view19));
            }
            Log.v(str6, ">>>>> SharedElementLastInViews <<<<<");
            for (View sharedElementLastInViews : arrayList8) {
                kotlin.jvm.internal.l.f(sharedElementLastInViews, "sharedElementLastInViews");
                View view20 = sharedElementLastInViews;
                Log.v(str6, "View: " + view20 + " Name: " + C1382f0.I(view20));
            }
        }
        a14.c(getContainer(), objJ);
        a14.r(getContainer(), arrayList12, arrayList8, arrayListL, aVar4);
        y.e(arrayList13, 0);
        a14.t(obj12, arrayList12, arrayList8);
        return linkedHashMap6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(A impl, View view, Rect lastInEpicenterRect) {
        kotlin.jvm.internal.l.g(impl, "$impl");
        kotlin.jvm.internal.l.g(lastInEpicenterRect, "$lastInEpicenterRect");
        impl.h(view, lastInEpicenterRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ArrayList transitioningViews) {
        kotlin.jvm.internal.l.g(transitioningViews, "$transitioningViews");
        y.e(transitioningViews, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(c transitionInfo, F.c operation) {
        kotlin.jvm.internal.l.g(transitionInfo, "$transitionInfo");
        kotlin.jvm.internal.l.g(operation, "$operation");
        transitionInfo.a();
        if (q.I0(2)) {
            Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(F.c cVar, F.c cVar2, boolean z10, p145j0.a lastInViews) {
        kotlin.jvm.internal.l.g(lastInViews, "$lastInViews");
        y.a(cVar.getFragment(), cVar2.getFragment(), z10, lastInViews, false);
    }

    private final void Q(List<? extends F.c> operations) {
        i fragment = ((F.c) C3181o.r0(operations)).getFragment();
        for (F.c cVar : operations) {
            cVar.getFragment().f16890e0.f16923c = fragment.f16890e0.f16923c;
            cVar.getFragment().f16890e0.f16924d = fragment.f16890e0.f16924d;
            cVar.getFragment().f16890e0.f16925e = fragment.f16890e0.f16925e;
            cVar.getFragment().f16890e0.f16926f = fragment.f16890e0.f16926f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    @Override // androidx.fragment.app.F
    public void j(List<? extends F.c> operations, boolean isPop) {
        F.c cVar;
        Object next;
        kotlin.jvm.internal.l.g(operations, "operations");
        Iterator<T> it = operations.iterator();
        while (true) {
            cVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            F.c cVar2 = (F.c) next;
            F.c.b.Companion companion = F.c.b.INSTANCE;
            View view = cVar2.getFragment().f16887b0;
            kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
            F.c.b bVarA = companion.a(view);
            F.c.b bVar = F.c.b.VISIBLE;
            if (bVarA == bVar && cVar2.getFinalState() != bVar) {
                break;
            }
        }
        F.c cVar3 = (F.c) next;
        ListIterator<? extends F.c> listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            F.c cVarPrevious = listIterator.previous();
            F.c cVar4 = cVarPrevious;
            F.c.b.Companion companion2 = F.c.b.INSTANCE;
            View view2 = cVar4.getFragment().f16887b0;
            kotlin.jvm.internal.l.f(view2, "operation.fragment.mView");
            F.c.b bVarA2 = companion2.a(view2);
            F.c.b bVar2 = F.c.b.VISIBLE;
            if (bVarA2 != bVar2 && cVar4.getFinalState() == bVar2) {
                cVar = cVarPrevious;
                break;
            }
        }
        F.c cVar5 = cVar;
        if (q.I0(2)) {
            Log.v("FragmentManager", "Executing operations from " + cVar3 + " to " + cVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final List<F.c> listR0 = C3181o.R0(operations);
        Q(operations);
        for (final F.c cVar6 : operations) {
            androidx.core.os.d dVar = new androidx.core.os.d();
            cVar6.l(dVar);
            arrayList.add(new a(cVar6, dVar, isPop));
            androidx.core.os.d dVar2 = new androidx.core.os.d();
            cVar6.l(dVar2);
            boolean z10 = false;
            if (isPop) {
                if (cVar6 == cVar3) {
                    z10 = true;
                }
            } else if (cVar6 == cVar5) {
                z10 = true;
            }
            arrayList2.add(new c(cVar6, dVar2, isPop, z10));
            cVar6.c(new Runnable() { // from class: Q0.a
                @Override // java.lang.Runnable
                public final void run() {
                    C1427f.F(listR0, cVar6, this);
                }
            });
        }
        Map<F.c, Boolean> mapL = L(arrayList2, listR0, isPop, cVar3, cVar5);
        I(arrayList, listR0, mapL.containsValue(Boolean.TRUE), mapL);
        Iterator<F.c> it2 = listR0.iterator();
        while (it2.hasNext()) {
            D(it2.next());
        }
        listR0.clear();
        if (q.I0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + cVar3 + " to " + cVar5);
        }
    }
}
