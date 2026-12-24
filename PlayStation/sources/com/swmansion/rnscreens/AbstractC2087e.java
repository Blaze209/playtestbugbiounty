package com.swmansion.rnscreens;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.UIManagerModule;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import p064dc.PaddingBundle;

/* JADX INFO: renamed from: com.swmansion.rnscreens.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FabricEnabledHeaderConfigViewGroup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\rR\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/swmansion/rnscreens/e;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", Snapshot.WIDTH, Snapshot.HEIGHT, "paddingStart", "paddingEnd", "Lqc/E;", "b", "(IIII)V", "Lcom/facebook/react/uimanager/C0;", "wrapper", "setStateWrapper", "(Lcom/facebook/react/uimanager/C0;)V", "a", "q", "I", "lastPaddingStart", "u", "lastPaddingEnd", "v", "lastHeight", "w", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC2087e extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int lastPaddingStart;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int lastPaddingEnd;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int lastHeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2087e(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
    }

    private final void b(int width, int height, int paddingStart, int paddingEnd) {
        if (Math.abs(this.lastPaddingStart - paddingStart) >= 0.9d || Math.abs(this.lastPaddingEnd - paddingEnd) >= 0.9d || Math.abs(this.lastHeight - height) >= 0.9d) {
            this.lastPaddingStart = paddingStart;
            this.lastPaddingEnd = paddingEnd;
            this.lastHeight = height;
            Context context = getContext();
            ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
            UIManagerModule uIManagerModule = reactContext != null ? (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class) : null;
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), new PaddingBundle(height, paddingStart, paddingEnd));
            }
        }
    }

    public final void a(int width, int height, int paddingStart, int paddingEnd) {
        b(width, height, paddingStart, paddingEnd);
    }

    public final void setStateWrapper(C0 wrapper) {
    }
}
