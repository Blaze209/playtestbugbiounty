package com.playstation.psmobilerncontrollerfocus;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.rnlineargradient.LinearGradientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p335va.PSMFocusHighlightStyle;

/* JADX INFO: compiled from: PSMFocusHighlight.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u001b\u0010\u0013\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R*\u0010*\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\nR\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b\u0019\u0010(\"\u0004\b,\u0010\n¨\u0006."}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/d;", "", "<init>", "()V", "Lqc/E;", "g", "a", "", "skip", "k", "(Z)V", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "direction", "l", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;)V", "d", "", "", LinearGradientManager.PROP_COLORS, "i", "([Ljava/lang/Integer;)V", "Lcom/playstation/psmobilerncontrollerfocus/g;", "view", "e", "(Lcom/playstation/psmobilerncontrollerfocus/g;Lcom/playstation/psmobilerncontrollerfocus/e$a;)V", "b", "Lcom/playstation/psmobilerncontrollerfocus/g;", "c", "()Lcom/playstation/psmobilerncontrollerfocus/g;", "setView", "(Lcom/playstation/psmobilerncontrollerfocus/g;)V", "", "Ljava/lang/String;", "lastFocusPath", "Lcom/playstation/psmobilerncontrollerfocus/PSMFocusHighlightView;", "Lcom/playstation/psmobilerncontrollerfocus/PSMFocusHighlightView;", "highlightView", "value", "Z", "getEnabled", "()Z", "j", "enabled", "f", "h", "animated", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static g view;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static String lastFocusPath;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static PSMFocusHighlightView highlightView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static boolean enabled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f29561a = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static boolean animated = true;

    private d() {
    }

    private final void a() {
        g gVar = view;
        if (gVar != null) {
            ViewParent parent = gVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.addView(highlightView);
            }
        }
    }

    public static /* synthetic */ void f(d dVar, g gVar, e.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        dVar.e(gVar, aVar);
    }

    private final void g() {
        PSMFocusHighlightView pSMFocusHighlightView = highlightView;
        if (pSMFocusHighlightView != null) {
            ViewParent parent = pSMFocusHighlightView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(pSMFocusHighlightView);
            }
        }
        highlightView = null;
    }

    private final void k(boolean skip) {
        PSMFocusHighlightView pSMFocusHighlightView = highlightView;
        if (pSMFocusHighlightView != null) {
            pSMFocusHighlightView.a(skip);
        }
    }

    private final void l(e.a direction) {
        g gVar = view;
        if (gVar == null) {
            return;
        }
        PSMFocusHighlightStyle focusHighlightStyle = gVar.getFocusHighlightStyle();
        PSMFocusHighlightView pSMFocusHighlightView = highlightView;
        if (pSMFocusHighlightView != null) {
            pSMFocusHighlightView.b(gVar, focusHighlightStyle, direction);
        }
    }

    public final boolean b() {
        return animated;
    }

    public final g c() {
        return view;
    }

    public final void d() {
        g();
    }

    public final void e(g view2, e.a direction) {
        l.g(view2, "view");
        boolean zC = l.c(lastFocusPath, view2.getFullPath());
        if (!l.c(view, view2)) {
            view = view2;
            lastFocusPath = view2.getFullPath();
        }
        g();
        PSMFocusHighlightStyle focusHighlightStyle = view2.getFocusHighlightStyle();
        boolean hidden = focusHighlightStyle != null ? focusHighlightStyle.getHidden() : false;
        if (!enabled || hidden) {
            return;
        }
        if (highlightView == null) {
            Context context = view2.getContext();
            l.f(context, "getContext(...)");
            highlightView = new PSMFocusHighlightView(context);
        }
        a();
        l(direction);
        k(zC);
    }

    public final void h(boolean z10) {
        animated = z10;
    }

    public final void i(Integer[] colors) {
        l.g(colors, "colors");
        a.INSTANCE.r(colors);
    }

    public final void j(boolean z10) {
        if (enabled != z10) {
            enabled = z10;
            if (!z10) {
                d();
                return;
            }
            g gVar = view;
            if (gVar != null) {
                f(f29561a, gVar, null, 2, null);
            }
        }
    }
}
