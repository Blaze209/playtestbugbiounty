package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: ReactTextInputKeyPressEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class q extends com.facebook.react.uimanager.events.d<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26071a;

    @Deprecated
    q(int i10, String str) {
        this(-1, i10, str);
    }

    @Override // com.facebook.react.uimanager.events.d
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("key", this.f26071a);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topKeyPress";
    }

    q(int i10, int i11, String str) {
        super(i10, i11);
        this.f26071a = str;
    }
}
