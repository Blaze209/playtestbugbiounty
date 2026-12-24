package Ea;

import android.content.Context;
import android.view.DragEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.view.g;

/* JADX INFO: compiled from: PsMobileRnDropZoneDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2093q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2094u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2095v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f2096w;

    public d(Context context) {
        super(context);
    }

    public void f() {
        ReactContext reactContext = (ReactContext) getContext();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("inTopZone", this.f2093q);
        writableMapCreateMap.putBoolean("inBottomZone", this.f2094u);
        ((RCTEventEmitter) reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onDropZoneStatusChanged", writableMapCreateMap);
    }

    @Override // android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        int action = dragEvent.getAction();
        if (action == 1) {
            return true;
        }
        if (action != 2) {
            if (action == 4 && (this.f2093q || this.f2094u)) {
                this.f2093q = false;
                this.f2094u = false;
                f();
            }
            return false;
        }
        int height = getHeight();
        float y10 = dragEvent.getY();
        boolean z10 = y10 < ((float) height) * this.f2095v;
        boolean z11 = ((double) y10) > ((double) height) * (1.0d - ((double) this.f2096w));
        if (z10 != this.f2093q || z11 != this.f2094u) {
            this.f2093q = z10;
            this.f2094u = z11;
            f();
        }
        return false;
    }

    public void setBottomOffset(float f10) {
        this.f2096w = f10;
    }

    public void setTopOffset(float f10) {
        this.f2095v = f10;
    }
}
