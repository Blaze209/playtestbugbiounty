package com.mrousavy.camera.react;

import com.facebook.react.bridge.WritableMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Events.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/mrousavy/camera/react/g;", "Lcom/facebook/react/uimanager/events/d;", "", "surfaceId", "viewId", "Lcom/facebook/react/bridge/WritableMap;", "data", "<init>", "(IILcom/facebook/react/bridge/WritableMap;)V", "", "getEventName", "()Ljava/lang/String;", "getEventData", "()Lcom/facebook/react/bridge/WritableMap;", "a", "Lcom/facebook/react/bridge/WritableMap;", "b", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends com.facebook.react.uimanager.events.d<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final WritableMap data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i10, int i11, WritableMap data) {
        super(i10, i11);
        kotlin.jvm.internal.l.g(data, "data");
        this.data = data;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData, reason: from getter */
    protected WritableMap getData() {
        return this.data;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topCameraPreviewOrientationChanged";
    }
}
