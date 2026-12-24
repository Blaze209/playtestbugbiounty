package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: ReactTextInputSubmitEditingEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class E extends com.facebook.react.uimanager.events.d<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25994a;

    public E(int i10, int i11, String str) {
        super(i10, i11);
        this.f25994a = str;
    }

    @Override // com.facebook.react.uimanager.events.d
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("target", getViewTag());
        writableMapCreateMap.putString("text", this.f25994a);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topSubmitEditing";
    }
}
