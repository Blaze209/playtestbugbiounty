package com.swmansion.rnscreens;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.swmansion.rnscreens.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentBackPressOverrider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\f\u0010\u0013\"\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/swmansion/rnscreens/h;", "", "Landroidx/fragment/app/i;", "fragment", "La/F;", "onBackPressedCallback", "<init>", "(Landroidx/fragment/app/i;La/F;)V", "Lqc/E;", "b", "()V", "c", "a", "Landroidx/fragment/app/i;", "La/F;", "", "Z", "isCallbackAdded", "d", "()Z", "(Z)V", "overrideBackAction", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2090h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.fragment.app.i fragment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p002a.F onBackPressedCallback;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isCallbackAdded;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean overrideBackAction;

    public C2090h(androidx.fragment.app.i fragment, p002a.F onBackPressedCallback) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        kotlin.jvm.internal.l.g(onBackPressedCallback, "onBackPressedCallback");
        this.fragment = fragment;
        this.onBackPressedCallback = onBackPressedCallback;
        this.overrideBackAction = true;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getOverrideBackAction() {
        return this.overrideBackAction;
    }

    public final void b() {
        p002a.G onBackPressedDispatcher;
        if (this.isCallbackAdded || !this.overrideBackAction) {
            return;
        }
        androidx.fragment.app.j jVarY = this.fragment.y();
        if (jVarY != null && (onBackPressedDispatcher = jVarY.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.h(this.fragment, this.onBackPressedCallback);
        }
        this.isCallbackAdded = true;
    }

    public final void c() {
        if (this.isCallbackAdded) {
            this.onBackPressedCallback.h();
            this.isCallbackAdded = false;
        }
    }

    public final void d(boolean z10) {
        this.overrideBackAction = z10;
    }
}
