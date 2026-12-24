package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactContentSizeChangedEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1994b extends com.facebook.react.uimanager.events.d<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f26015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f26016b;

    public C1994b(int i10, int i11, float f10, float f11) {
        super(i10, i11);
        this.f26015a = f10;
        this.f26016b = f11;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble(Snapshot.WIDTH, this.f26015a);
        writableMapCreateMap2.putDouble(Snapshot.HEIGHT, this.f26016b);
        writableMapCreateMap.putMap("contentSize", writableMapCreateMap2);
        writableMapCreateMap.putInt("target", getViewTag());
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topContentSizeChange";
    }
}
