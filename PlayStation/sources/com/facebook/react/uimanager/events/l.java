package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.E0;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PointerEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends d<l> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f25379g = "l";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final p340w0.e<l> f25380h = new p340w0.e<>(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MotionEvent f25381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f25383c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<WritableMap> f25384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f25385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d.b f25386f;

    /* JADX INFO: compiled from: PointerEvent.java */
    class a implements d.b {
        a() {
        }

        @Override // com.facebook.react.uimanager.events.d.b
        public boolean a(int i10, String str) {
            if (!str.equals(l.this.f25382b)) {
                return false;
            }
            if (!m.f(str)) {
                return l.this.getViewTag() == i10;
            }
            Iterator<E0.b> it = l.this.f25385e.e().iterator();
            while (it.hasNext()) {
                if (it.next().b() == i10) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: PointerEvent.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f25388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f25389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f25391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<Integer, float[]> f25392e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<Integer, List<E0.b>> f25393f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Map<Integer, float[]> f25394g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Map<Integer, float[]> f25395h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Set<Integer> f25396i;

        public b(int i10, int i11, int i12, int i13, Map<Integer, float[]> map, Map<Integer, List<E0.b>> map2, Map<Integer, float[]> map3, Map<Integer, float[]> map4, Set<Integer> set) {
            this.f25388a = i10;
            this.f25389b = i11;
            this.f25390c = i12;
            this.f25391d = i13;
            this.f25392e = map;
            this.f25393f = map2;
            this.f25394g = map3;
            this.f25395h = map4;
            this.f25396i = new HashSet(set);
        }

        public int b() {
            return this.f25389b;
        }

        public final Map<Integer, float[]> c() {
            return this.f25394g;
        }

        public final Map<Integer, List<E0.b>> d() {
            return this.f25393f;
        }

        public final List<E0.b> e() {
            return this.f25393f.get(Integer.valueOf(this.f25389b));
        }

        public Set<Integer> f() {
            return this.f25396i;
        }

        public int g() {
            return this.f25390c;
        }

        public final Map<Integer, float[]> h() {
            return this.f25392e;
        }

        public int i() {
            return this.f25388a;
        }

        public final Map<Integer, float[]> j() {
            return this.f25395h;
        }

        public int k() {
            return this.f25391d;
        }

        public boolean l(int i10) {
            return this.f25396i.contains(Integer.valueOf(i10));
        }
    }

    private l() {
    }

    private void d(WritableMap writableMap, int i10) {
        writableMap.putBoolean("ctrlKey", (i10 & 4096) != 0);
        writableMap.putBoolean("shiftKey", (i10 & 1) != 0);
        writableMap.putBoolean("altKey", (i10 & 2) != 0);
        writableMap.putBoolean("metaKey", (i10 & 65536) != 0);
    }

    private List<WritableMap> e() {
        int actionIndex = this.f25381a.getActionIndex();
        String str = this.f25382b;
        str.hashCode();
        switch (str) {
            case "topPointerEnter":
            case "topPointerLeave":
            case "topPointerDown":
            case "topPointerOver":
            case "topPointerUp":
            case "topClick":
            case "topPointerOut":
                return Arrays.asList(f(actionIndex));
            case "topPointerMove":
            case "topPointerCancel":
                return g();
            default:
                return null;
        }
    }

    private WritableMap f(int i10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int pointerId = this.f25381a.getPointerId(i10);
        writableMapCreateMap.putDouble("pointerId", pointerId);
        String strE = m.e(this.f25381a.getToolType(i10));
        writableMapCreateMap.putString("pointerType", strE);
        writableMapCreateMap.putBoolean("isPrimary", !i() && (this.f25385e.l(pointerId) || pointerId == this.f25385e.f25388a));
        float[] fArr = this.f25385e.c().get(Integer.valueOf(pointerId));
        double dF = C1950e0.f(fArr[0]);
        double dF2 = C1950e0.f(fArr[1]);
        writableMapCreateMap.putDouble("clientX", dF);
        writableMapCreateMap.putDouble("clientY", dF2);
        float[] fArr2 = this.f25385e.j().get(Integer.valueOf(pointerId));
        double dF3 = C1950e0.f(fArr2[0]);
        double dF4 = C1950e0.f(fArr2[1]);
        writableMapCreateMap.putDouble("screenX", dF3);
        writableMapCreateMap.putDouble("screenY", dF4);
        writableMapCreateMap.putDouble("x", dF);
        writableMapCreateMap.putDouble("y", dF2);
        writableMapCreateMap.putDouble("pageX", dF);
        writableMapCreateMap.putDouble("pageY", dF2);
        float[] fArr3 = this.f25385e.h().get(Integer.valueOf(pointerId));
        writableMapCreateMap.putDouble("offsetX", C1950e0.f(fArr3[0]));
        writableMapCreateMap.putDouble("offsetY", C1950e0.f(fArr3[1]));
        writableMapCreateMap.putInt("target", getViewTag());
        writableMapCreateMap.putDouble("timestamp", getTimestampMs());
        writableMapCreateMap.putInt("detail", 0);
        writableMapCreateMap.putDouble("tiltX", 0.0d);
        writableMapCreateMap.putDouble("tiltY", 0.0d);
        writableMapCreateMap.putInt("twist", 0);
        if (strE.equals("mouse") || i()) {
            writableMapCreateMap.putDouble(Snapshot.WIDTH, 1.0d);
            writableMapCreateMap.putDouble(Snapshot.HEIGHT, 1.0d);
        } else {
            double dF5 = C1950e0.f(this.f25381a.getTouchMajor(i10));
            writableMapCreateMap.putDouble(Snapshot.WIDTH, dF5);
            writableMapCreateMap.putDouble(Snapshot.HEIGHT, dF5);
        }
        int buttonState = this.f25381a.getButtonState();
        writableMapCreateMap.putInt("button", m.a(strE, this.f25385e.g(), buttonState));
        writableMapCreateMap.putInt("buttons", m.b(this.f25382b, strE, buttonState));
        writableMapCreateMap.putDouble("pressure", i() ? 0.0d : m.d(writableMapCreateMap.getInt("buttons"), this.f25382b));
        writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
        d(writableMapCreateMap, this.f25381a.getMetaState());
        return writableMapCreateMap;
    }

    private List<WritableMap> g() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f25381a.getPointerCount(); i10++) {
            arrayList.add(f(i10));
        }
        return arrayList;
    }

    private void h(String str, int i10, b bVar, MotionEvent motionEvent, short s10) {
        super.init(bVar.k(), i10, motionEvent.getEventTime());
        this.f25382b = str;
        this.f25381a = MotionEvent.obtain(motionEvent);
        this.f25383c = s10;
        this.f25385e = bVar;
    }

    private boolean i() {
        return this.f25382b.equals("topClick");
    }

    public static l j(String str, int i10, b bVar, MotionEvent motionEvent) {
        l lVarB = f25380h.b();
        if (lVarB == null) {
            lVarB = new l();
        }
        lVarB.h(str, i10, bVar, (MotionEvent) p009a6.a.c(motionEvent), (short) 0);
        return lVarB;
    }

    public static l k(String str, int i10, b bVar, MotionEvent motionEvent, short s10) {
        l lVarB = f25380h.b();
        if (lVarB == null) {
            lVarB = new l();
        }
        lVarB.h(str, i10, bVar, (MotionEvent) p009a6.a.c(motionEvent), s10);
        return lVarB;
    }

    @Override // com.facebook.react.uimanager.events.d
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        if (this.f25381a == null) {
            ReactSoftExceptionLogger.logSoftException(f25379g, new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvehas been recycled"));
            return;
        }
        if (this.f25384d == null) {
            this.f25384d = e();
        }
        List<WritableMap> list = this.f25384d;
        if (list == null) {
            return;
        }
        boolean z10 = list.size() > 1;
        for (WritableMap writableMapCopy : this.f25384d) {
            if (z10) {
                writableMapCopy = writableMapCopy.copy();
            }
            rCTEventEmitter.receiveEvent(getViewTag(), this.f25382b, writableMapCopy);
        }
    }

    @Override // com.facebook.react.uimanager.events.d
    public void dispatchModern(RCTModernEventEmitter rCTModernEventEmitter) {
        if (this.f25381a == null) {
            ReactSoftExceptionLogger.logSoftException(f25379g, new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvehas been recycled"));
            return;
        }
        if (this.f25384d == null) {
            this.f25384d = e();
        }
        List<WritableMap> list = this.f25384d;
        if (list == null) {
            return;
        }
        boolean z10 = list.size() > 1;
        for (WritableMap writableMapCopy : this.f25384d) {
            if (z10) {
                writableMapCopy = writableMapCopy.copy();
            }
            WritableMap writableMap = writableMapCopy;
            int surfaceId = getSurfaceId();
            int viewTag = getViewTag();
            String str = this.f25382b;
            short s10 = this.f25383c;
            rCTModernEventEmitter.receiveEvent(surfaceId, viewTag, str, s10 != -1, s10, writableMap, m.c(str));
        }
    }

    @Override // com.facebook.react.uimanager.events.d
    public short getCoalescingKey() {
        return this.f25383c;
    }

    @Override // com.facebook.react.uimanager.events.d
    public d.b getEventAnimationDriverMatchSpec() {
        if (this.f25386f == null) {
            this.f25386f = new a();
        }
        return this.f25386f;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return this.f25382b;
    }

    @Override // com.facebook.react.uimanager.events.d
    public void onDispose() {
        this.f25384d = null;
        MotionEvent motionEvent = this.f25381a;
        this.f25381a = null;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        try {
            f25380h.a(this);
        } catch (IllegalStateException e10) {
            ReactSoftExceptionLogger.logSoftException(f25379g, e10);
        }
    }
}
