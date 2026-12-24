package com.facebook.react.views.scroll;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReactHorizontalScrollContainerLegacyView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/views/scroll/d;", "Lcom/facebook/react/views/view/g;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "removeClippedSubviews", "Lqc/E;", "setRemoveClippedSubviews", "(Z)V", "changed", "", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "q", "Z", "isRTL", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isRTL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        this.isRTL = com.facebook.react.modules.i18nmanager.a.INSTANCE.a().i(context);
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (this.isRTL) {
            setLeft(0);
            setTop(top);
            setRight(right - left);
            setBottom(bottom);
        }
    }

    @Override // com.facebook.react.views.view.g
    public void setRemoveClippedSubviews(boolean removeClippedSubviews) {
        if (this.isRTL) {
            super.setRemoveClippedSubviews(false);
        } else {
            super.setRemoveClippedSubviews(removeClippedSubviews);
        }
    }
}
