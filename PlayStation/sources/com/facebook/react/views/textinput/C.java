package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: ReactTextInputSelectionEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class C extends com.facebook.react.uimanager.events.d<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25988b;

    public C(int i10, int i11, int i12, int i13) {
        super(i10, i11);
        this.f25987a = i12;
        this.f25988b = i13;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("end", this.f25988b);
        writableMapCreateMap2.putInt("start", this.f25987a);
        writableMapCreateMap.putMap("selection", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topSelectionChange";
    }
}
