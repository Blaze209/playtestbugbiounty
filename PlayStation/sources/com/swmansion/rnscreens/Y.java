package com.swmansion.rnscreens;

import com.facebook.react.bridge.ReactContext;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import p064dc.PaddingBundle;

/* JADX INFO: compiled from: ScreenStackHeaderConfigShadowNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\"\u0010\u001c\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/swmansion/rnscreens/Y;", "Lcom/facebook/react/uimanager/T;", "Lcom/facebook/react/bridge/ReactContext;", "context", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "", "data", "Lqc/E;", "setLocalData", "(Ljava/lang/Object;)V", "a", "Lcom/facebook/react/bridge/ReactContext;", "", "b", "F", "getPaddingStart", "()F", "setPaddingStart", "(F)V", "paddingStart", "c", "getPaddingEnd", "setPaddingEnd", "paddingEnd", "d", "getHeight", "setHeight", Snapshot.HEIGHT, "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Y extends com.facebook.react.uimanager.T {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ReactContext context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float paddingStart;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float paddingEnd;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float height;

    public Y(ReactContext context) {
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public void setLocalData(Object data) {
        if (!(data instanceof PaddingBundle)) {
            super.setLocalData(data);
            return;
        }
        PaddingBundle paddingBundle = (PaddingBundle) data;
        this.paddingStart = paddingBundle.getPaddingStart();
        this.paddingEnd = paddingBundle.getPaddingEnd();
        this.height = paddingBundle.getHeight();
        setPadding(4, this.paddingStart);
        setPadding(5, this.paddingEnd);
        setPosition(1, -this.height);
    }
}
