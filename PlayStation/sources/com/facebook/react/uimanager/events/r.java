package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C1950e0;

/* JADX INFO: compiled from: TouchesHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: compiled from: TouchesHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25435a;

        static {
            int[] iArr = new int[q.values().length];
            f25435a = iArr;
            try {
                iArr[q.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25435a[q.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25435a[q.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25435a[q.CANCEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static WritableMap[] a(o oVar) {
        MotionEvent motionEventD = oVar.d();
        WritableMap[] writableMapArr = new WritableMap[motionEventD.getPointerCount()];
        float x10 = motionEventD.getX() - oVar.getViewX();
        float y10 = motionEventD.getY() - oVar.getViewY();
        for (int i10 = 0; i10 < motionEventD.getPointerCount(); i10++) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("pageX", C1950e0.f(motionEventD.getX(i10)));
            writableMapCreateMap.putDouble("pageY", C1950e0.f(motionEventD.getY(i10)));
            float x11 = motionEventD.getX(i10) - x10;
            float y11 = motionEventD.getY(i10) - y10;
            writableMapCreateMap.putDouble("locationX", C1950e0.f(x11));
            writableMapCreateMap.putDouble("locationY", C1950e0.f(y11));
            writableMapCreateMap.putInt("targetSurface", oVar.getSurfaceId());
            writableMapCreateMap.putInt("target", oVar.getViewTag());
            writableMapCreateMap.putDouble("timestamp", oVar.getTimestampMs());
            writableMapCreateMap.putDouble("identifier", motionEventD.getPointerId(i10));
            writableMapArr[i10] = writableMapCreateMap;
        }
        return writableMapArr;
    }

    private static WritableArray b(boolean z10, WritableMap... writableMapArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (WritableMap writableMapCopy : writableMapArr) {
            if (writableMapCopy != null) {
                if (z10) {
                    writableMapCopy = writableMapCopy.copy();
                }
                writableArrayCreateArray.pushMap(writableMapCopy);
            }
        }
        return writableArrayCreateArray;
    }

    static void c(RCTModernEventEmitter rCTModernEventEmitter, o oVar) {
        WritableMap[] writableMapArr;
        WritableMap[] writableMapArr2;
        X6.a.c(0L, "TouchesHelper.sentTouchEventModern(" + oVar.getEventName() + ")");
        try {
            q qVarE = oVar.e();
            MotionEvent motionEventD = oVar.d();
            if (motionEventD == null) {
                ReactSoftExceptionLogger.logSoftException("TouchesHelper", new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
                X6.a.i(0L);
                return;
            }
            WritableMap[] writableMapArrA = a(oVar);
            int i10 = a.f25435a[qVarE.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    int actionIndex = motionEventD.getActionIndex();
                    WritableMap writableMap = writableMapArrA[actionIndex];
                    writableMapArrA[actionIndex] = null;
                    writableMapArr2 = new WritableMap[]{writableMap};
                } else if (i10 == 3) {
                    writableMapArr2 = new WritableMap[writableMapArrA.length];
                    for (int i11 = 0; i11 < writableMapArrA.length; i11++) {
                        writableMapArr2[i11] = writableMapArrA[i11].copy();
                    }
                } else if (i10 != 4) {
                    writableMapArr = writableMapArrA;
                    writableMapArrA = null;
                } else {
                    writableMapArr = new WritableMap[0];
                }
                writableMapArrA = writableMapArr2;
                writableMapArr = writableMapArrA;
            } else {
                writableMapArr = writableMapArrA;
                writableMapArrA = new WritableMap[]{writableMapArrA[motionEventD.getActionIndex()].copy()};
            }
            if (writableMapArrA != null) {
                for (WritableMap writableMap2 : writableMapArrA) {
                    WritableMap writableMapCopy = writableMap2.copy();
                    WritableArray writableArrayB = b(true, writableMapArrA);
                    WritableArray writableArrayB2 = b(true, writableMapArr);
                    writableMapCopy.putArray("changedTouches", writableArrayB);
                    writableMapCopy.putArray("touches", writableArrayB2);
                    rCTModernEventEmitter.receiveEvent(oVar.getSurfaceId(), oVar.getViewTag(), oVar.getEventName(), oVar.canCoalesce(), 0, writableMapCopy, oVar.getEventCategory());
                }
            }
            X6.a.i(0L);
        } catch (Throwable th) {
            X6.a.i(0L);
            throw th;
        }
    }

    static void d(RCTEventEmitter rCTEventEmitter, o oVar) {
        q qVarE = oVar.e();
        WritableArray writableArrayB = b(false, a(oVar));
        MotionEvent motionEventD = oVar.d();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (qVarE == q.MOVE || qVarE == q.CANCEL) {
            for (int i10 = 0; i10 < motionEventD.getPointerCount(); i10++) {
                writableArrayCreateArray.pushInt(i10);
            }
        } else {
            if (qVarE != q.START && qVarE != q.END) {
                throw new RuntimeException("Unknown touch type: " + qVarE);
            }
            writableArrayCreateArray.pushInt(motionEventD.getActionIndex());
        }
        rCTEventEmitter.receiveTouches(q.d(qVarE), writableArrayB, writableArrayCreateArray);
    }
}
