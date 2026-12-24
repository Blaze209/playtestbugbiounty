package com.reactnativecommunity.picker;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;

/* JADX INFO: compiled from: PickerItemSelectEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends com.facebook.react.uimanager.events.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29718a;

    public d(int i10, int i11) {
        super(i10);
        this.f29718a = i11;
    }

    private WritableMap b() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("position", this.f29718a);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), b());
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topSelect";
    }
}
