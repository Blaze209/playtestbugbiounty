package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: JSTouchDispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class Q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f25241e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25237a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f25238b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25239c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f25240d = Long.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.facebook.react.uimanager.events.p f25242f = new com.facebook.react.uimanager.events.p();

    public Q(ViewGroup viewGroup) {
        this.f25241e = viewGroup;
    }

    private void a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f25237a == -1) {
            M4.a.J("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        p009a6.a.b(!this.f25239c, "Expected to not have already sent a cancel for this gesture");
        EventDispatcher eventDispatcher2 = (EventDispatcher) p009a6.a.c(eventDispatcher);
        int iF = J0.f(this.f25241e);
        int i10 = this.f25237a;
        com.facebook.react.uimanager.events.q qVar = com.facebook.react.uimanager.events.q.CANCEL;
        long j10 = this.f25240d;
        float[] fArr = this.f25238b;
        eventDispatcher2.c(com.facebook.react.uimanager.events.o.i(iF, i10, qVar, motionEvent, j10, fArr[0], fArr[1], this.f25242f));
    }

    private int b(MotionEvent motionEvent) {
        return E0.c(motionEvent.getX(), motionEvent.getY(), this.f25241e, this.f25238b, null);
    }

    private void d(int i10, int i11, ReactContext reactContext) {
        UIManager uIManagerG;
        if (!p211n6.b.g() || reactContext == null || (uIManagerG = J0.g(reactContext, 2)) == null) {
            return;
        }
        uIManagerG.markActiveTouchForTag(i10, i11);
    }

    private void g(int i10, int i11, ReactContext reactContext) {
        UIManager uIManagerG;
        if (!p211n6.b.g() || reactContext == null || (uIManagerG = J0.g(reactContext, 2)) == null) {
            return;
        }
        uIManagerG.sweepActiveTouchForTag(i10, i11);
    }

    public void c(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.f25237a != -1) {
                M4.a.m("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.f25239c = false;
            this.f25240d = motionEvent.getEventTime();
            this.f25237a = b(motionEvent);
            d(J0.f(this.f25241e), this.f25237a, reactContext);
            int iF = J0.f(this.f25241e);
            int i10 = this.f25237a;
            com.facebook.react.uimanager.events.q qVar = com.facebook.react.uimanager.events.q.START;
            long j10 = this.f25240d;
            float[] fArr = this.f25238b;
            eventDispatcher.c(com.facebook.react.uimanager.events.o.i(iF, i10, qVar, motionEvent, j10, fArr[0], fArr[1], this.f25242f));
            return;
        }
        if (this.f25239c) {
            return;
        }
        if (this.f25237a == -1) {
            M4.a.m("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            b(motionEvent);
            int iF2 = J0.f(this.f25241e);
            int i11 = this.f25237a;
            com.facebook.react.uimanager.events.q qVar2 = com.facebook.react.uimanager.events.q.END;
            long j11 = this.f25240d;
            float[] fArr2 = this.f25238b;
            eventDispatcher.c(com.facebook.react.uimanager.events.o.i(iF2, i11, qVar2, motionEvent, j11, fArr2[0], fArr2[1], this.f25242f));
            g(iF2, this.f25237a, reactContext);
            this.f25237a = -1;
            this.f25240d = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            b(motionEvent);
            int iF3 = J0.f(this.f25241e);
            int i12 = this.f25237a;
            com.facebook.react.uimanager.events.q qVar3 = com.facebook.react.uimanager.events.q.MOVE;
            long j12 = this.f25240d;
            float[] fArr3 = this.f25238b;
            eventDispatcher.c(com.facebook.react.uimanager.events.o.i(iF3, i12, qVar3, motionEvent, j12, fArr3[0], fArr3[1], this.f25242f));
            return;
        }
        if (action == 5) {
            int iF4 = J0.f(this.f25241e);
            int i13 = this.f25237a;
            com.facebook.react.uimanager.events.q qVar4 = com.facebook.react.uimanager.events.q.START;
            long j13 = this.f25240d;
            float[] fArr4 = this.f25238b;
            eventDispatcher.c(com.facebook.react.uimanager.events.o.i(iF4, i13, qVar4, motionEvent, j13, fArr4[0], fArr4[1], this.f25242f));
            return;
        }
        if (action == 6) {
            int iF5 = J0.f(this.f25241e);
            int i14 = this.f25237a;
            com.facebook.react.uimanager.events.q qVar5 = com.facebook.react.uimanager.events.q.END;
            long j14 = this.f25240d;
            float[] fArr5 = this.f25238b;
            eventDispatcher.c(com.facebook.react.uimanager.events.o.i(iF5, i14, qVar5, motionEvent, j14, fArr5[0], fArr5[1], this.f25242f));
            return;
        }
        if (action == 3) {
            if (this.f25242f.c(motionEvent.getDownTime())) {
                a(motionEvent, eventDispatcher);
            } else {
                M4.a.m("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
            }
            g(J0.f(this.f25241e), this.f25237a, reactContext);
            this.f25237a = -1;
            this.f25240d = Long.MIN_VALUE;
            return;
        }
        M4.a.J("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + this.f25237a);
    }

    public void e(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        this.f25239c = false;
    }

    public void f(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f25239c) {
            return;
        }
        a(motionEvent, eventDispatcher);
        this.f25239c = true;
        this.f25237a = -1;
    }
}
