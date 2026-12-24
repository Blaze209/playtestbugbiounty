package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: ReactTextChangedEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends com.facebook.react.uimanager.events.d<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26069b;

    public m(int i10, int i11, String str, int i12) {
        super(i10, i11);
        this.f26068a = str;
        this.f26069b = i12;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", this.f26068a);
        writableMapCreateMap.putInt("eventCount", this.f26069b);
        writableMapCreateMap.putInt("target", getViewTag());
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topChange";
    }
}
