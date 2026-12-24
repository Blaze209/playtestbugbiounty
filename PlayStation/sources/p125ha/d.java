package p125ha;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: TextInputGifImageEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends com.facebook.react.uimanager.events.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36673a;

    d(int i10, int i11, String str) {
        super(i10, i11);
        this.f36673a = str;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", this.f36673a);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "gifImageChangeEvent";
    }
}
