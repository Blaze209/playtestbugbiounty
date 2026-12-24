package Ea;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.DragEvent;
import android.view.View;
import app.notifee.core.event.BlockStateEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.view.g;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: PsMobileRnDragAndDropView.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2085q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2086u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2087v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList<Object> f2088w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f2089x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2090y;

    /* JADX INFO: compiled from: PsMobileRnDragAndDropView.java */
    public class a extends View.DragShadowBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f2091a;

        public a(View view) {
            super(view);
            this.f2091a = 1.1f;
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            float f10 = this.f2091a;
            canvas.scale(f10, f10);
            getView().draw(canvas);
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point point, Point point2) {
            super.onProvideShadowMetrics(point, point2);
            int width = (int) (getView().getWidth() * this.f2091a);
            int height = (int) (getView().getHeight() * this.f2091a);
            point.set(width, height);
            point2.set(width / 2, height / 2);
        }
    }

    public c(Context context) {
        super(context);
    }

    private boolean f(ArrayList<Object> arrayList) {
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            if (this.f2088w.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private void j(Float f10, Float f11) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", Ea.a.a(f10.floatValue()));
        writableMapCreateMap.putDouble("y", Ea.a.a(f11.floatValue()));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("dragLocation", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", getId());
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onDragEnteredBounds", writableMapCreateMap2);
    }

    private void k() {
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onDragExitedBounds", Arguments.createMap());
    }

    private void l() {
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onDropFailed", Arguments.createMap());
    }

    private void m(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("contentJSON", str);
        writableMapCreateMap.putInt("target", getId());
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onDropReceived", writableMapCreateMap);
    }

    public void h() {
        if (this.f2086u) {
            setAlpha(1.0f);
        }
    }

    public void n() {
        if (this.f2086u) {
            setAlpha(0.0f);
        }
    }

    public void o() {
        if (this.f2086u) {
            n();
            this.f2085q = true;
            startDragAndDrop(ClipData.newPlainText("contentJSON", this.f2089x), new a(this), this.f2088w, 0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        switch (dragEvent.getAction()) {
            case 1:
                return f((ArrayList) dragEvent.getLocalState());
            case 2:
                if (this.f2090y) {
                    j(Float.valueOf(dragEvent.getX()), Float.valueOf(dragEvent.getY()));
                    this.f2090y = false;
                }
                return true;
            case 3:
                if (this.f2087v) {
                    return false;
                }
                m(dragEvent.getClipData().getItemAt(0).getText().toString());
                h();
                return true;
            case 4:
                this.f2090y = false;
                if (this.f2085q) {
                    this.f2085q = false;
                    h();
                }
                if (!dragEvent.getResult()) {
                    l();
                }
                return false;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                this.f2090y = true;
                return true;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                this.f2090y = false;
                k();
                return true;
            default:
                return false;
        }
    }

    public void setContentJSON(String str) {
        this.f2089x = str;
    }

    public void setContentTypes(ReadableArray readableArray) {
        this.f2088w = readableArray != null ? readableArray.toArrayList() : null;
    }

    public void setDraggable(boolean z10) {
        this.f2086u = z10;
    }

    public void setDropDisabled(boolean z10) {
        this.f2087v = z10;
    }
}
