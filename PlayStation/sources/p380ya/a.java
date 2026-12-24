package p380ya;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.d;
import p380ya.a;

/* JADX INFO: compiled from: BaseEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T extends a> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WritableMap f50055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50056b;

    public a(String str, int i10, ReadableMap readableMap) {
        super(i10);
        WritableMap writableMapCreateMap = Arguments.createMap();
        this.f50055a = writableMapCreateMap;
        this.f50056b = str;
        if (readableMap != null) {
            writableMapCreateMap.merge(readableMap);
        }
    }

    @Override // com.facebook.react.uimanager.events.d
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), this.f50055a);
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    public WritableMap getData() {
        return this.f50055a;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return this.f50056b;
    }
}
