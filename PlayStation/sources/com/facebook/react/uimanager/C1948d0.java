package com.facebook.react.uimanager;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: renamed from: com.facebook.react.uimanager.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnLayoutEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1948d0 extends com.facebook.react.uimanager.events.d<C1948d0> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p340w0.e<C1948d0> f25328e = new p340w0.e<>(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25332d;

    private C1948d0() {
    }

    @Deprecated
    public static C1948d0 c(int i10, int i11, int i12, int i13, int i14) {
        return d(-1, i10, i11, i12, i13, i14);
    }

    public static C1948d0 d(int i10, int i11, int i12, int i13, int i14, int i15) {
        C1948d0 c1948d0B = f25328e.b();
        if (c1948d0B == null) {
            c1948d0B = new C1948d0();
        }
        c1948d0B.b(i10, i11, i12, i13, i14, i15);
        return c1948d0B;
    }

    protected void b(int i10, int i11, int i12, int i13, int i14, int i15) {
        super.init(i10, i11);
        this.f25329a = i12;
        this.f25330b = i13;
        this.f25331c = i14;
        this.f25332d = i15;
    }

    @Override // com.facebook.react.uimanager.events.d
    /* JADX INFO: renamed from: getEventData */
    protected WritableMap getData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", C1950e0.f(this.f25329a));
        writableMapCreateMap.putDouble("y", C1950e0.f(this.f25330b));
        writableMapCreateMap.putDouble(Snapshot.WIDTH, C1950e0.f(this.f25331c));
        writableMapCreateMap.putDouble(Snapshot.HEIGHT, C1950e0.f(this.f25332d));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("layout", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", getViewTag());
        return writableMapCreateMap2;
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        return "topLayout";
    }

    @Override // com.facebook.react.uimanager.events.d
    public void onDispose() {
        f25328e.a(this);
    }
}
