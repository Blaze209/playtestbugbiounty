package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: ReactTextInputEndEditingEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class o extends com.facebook.react.uimanager.events.d<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26070a;

    public o(int i10, int i11, String str) {
        super(i10, i11);
        this.f26070a = str;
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
        writableMapCreateMap.putString("text", this.f26070a);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topEndEditing";
    }
}
