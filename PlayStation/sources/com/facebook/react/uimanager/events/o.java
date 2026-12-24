package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.SoftAssertions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TouchEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010\u0017J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010%\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0014¢\u0006\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u0010\u000e\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u00106\u001a\u0004\b7\u00108R$\u0010\u000f\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\b9\u00108¨\u0006:"}, d2 = {"Lcom/facebook/react/uimanager/events/o;", "Lcom/facebook/react/uimanager/events/d;", "<init>", "()V", "", "surfaceId", "viewTag", "Lcom/facebook/react/uimanager/events/q;", "touchEventType", "Landroid/view/MotionEvent;", "motionEventToCopy", "", "gestureStartTime", "", "viewX", "viewY", "Lcom/facebook/react/uimanager/events/p;", "touchEventCoalescingKeyHelper", "Lqc/E;", "h", "(IILcom/facebook/react/uimanager/events/q;Landroid/view/MotionEvent;JFFLcom/facebook/react/uimanager/events/p;)V", "", "j", "()Z", "d", "()Landroid/view/MotionEvent;", "e", "()Lcom/facebook/react/uimanager/events/q;", "onDispose", "", "getEventName", "()Ljava/lang/String;", "canCoalesce", "", "getCoalescingKey", "()S", "Lcom/facebook/react/uimanager/events/RCTEventEmitter;", "rctEventEmitter", "dispatch", "(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "dispatchModern", "(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V", "getEventCategory", "()I", "a", "Landroid/view/MotionEvent;", "motionEvent", "b", "Lcom/facebook/react/uimanager/events/q;", "c", "S", "coalescingKey", "value", "F", "f", "()F", "g", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o extends d<o> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f25418g = o.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final p340w0.e<o> f25419h = new p340w0.e<>(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MotionEvent motionEvent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private q touchEventType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private short coalescingKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float viewX;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float viewY;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.events.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TouchEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/facebook/react/uimanager/events/o$a;", "", "<init>", "()V", "", "surfaceId", "viewTag", "Lcom/facebook/react/uimanager/events/q;", "touchEventType", "Landroid/view/MotionEvent;", "motionEventToCopy", "", "gestureStartTime", "", "viewX", "viewY", "Lcom/facebook/react/uimanager/events/p;", "touchEventCoalescingKeyHelper", "Lcom/facebook/react/uimanager/events/o;", "a", "(IILcom/facebook/react/uimanager/events/q;Landroid/view/MotionEvent;JFFLcom/facebook/react/uimanager/events/p;)Lcom/facebook/react/uimanager/events/o;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "TOUCH_EVENTS_POOL_SIZE", "I", "Lw0/e;", "EVENTS_POOL", "Lw0/e;", "UNSET", "J", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o a(int surfaceId, int viewTag, q touchEventType, MotionEvent motionEventToCopy, long gestureStartTime, float viewX, float viewY, p touchEventCoalescingKeyHelper) {
            kotlin.jvm.internal.l.g(touchEventCoalescingKeyHelper, "touchEventCoalescingKeyHelper");
            o oVar = (o) o.f25419h.b();
            if (oVar == null) {
                oVar = new o(null);
            }
            Object objC = p009a6.a.c(motionEventToCopy);
            kotlin.jvm.internal.l.f(objC, "assertNotNull(...)");
            oVar.h(surfaceId, viewTag, touchEventType, (MotionEvent) objC, gestureStartTime, viewX, viewY, touchEventCoalescingKeyHelper);
            return oVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TouchEvent.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25425a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[q.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f25425a = iArr;
        }
    }

    public /* synthetic */ o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(int surfaceId, int viewTag, q touchEventType, MotionEvent motionEventToCopy, long gestureStartTime, float viewX, float viewY, p touchEventCoalescingKeyHelper) {
        super.init(surfaceId, viewTag, motionEventToCopy.getEventTime());
        short sB = 0;
        SoftAssertions.assertCondition(gestureStartTime != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEventToCopy.getAction() & 255;
        if (action == 0) {
            touchEventCoalescingKeyHelper.a(gestureStartTime);
        } else if (action == 1) {
            touchEventCoalescingKeyHelper.e(gestureStartTime);
        } else if (action == 2) {
            sB = touchEventCoalescingKeyHelper.b(gestureStartTime);
        } else if (action == 3) {
            touchEventCoalescingKeyHelper.e(gestureStartTime);
        } else {
            if (action != 5 && action != 6) {
                throw new RuntimeException("Unhandled MotionEvent action: " + action);
            }
            touchEventCoalescingKeyHelper.d(gestureStartTime);
        }
        this.motionEvent = MotionEvent.obtain(motionEventToCopy);
        this.touchEventType = touchEventType;
        this.coalescingKey = sB;
        this.viewX = viewX;
        this.viewY = viewY;
    }

    public static final o i(int i10, int i11, q qVar, MotionEvent motionEvent, long j10, float f10, float f11, p pVar) {
        return INSTANCE.a(i10, i11, qVar, motionEvent, j10, f10, f11, pVar);
    }

    private final boolean j() {
        if (this.motionEvent != null) {
            return true;
        }
        String TAG = f25418g;
        kotlin.jvm.internal.l.f(TAG, "TAG");
        ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        return false;
    }

    @Override // com.facebook.react.uimanager.events.d
    public boolean canCoalesce() {
        q qVar = (q) p009a6.a.c(this.touchEventType);
        int i10 = qVar == null ? -1 : b.f25425a[qVar.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.touchEventType);
    }

    public final MotionEvent d() {
        Object objC = p009a6.a.c(this.motionEvent);
        kotlin.jvm.internal.l.f(objC, "assertNotNull(...)");
        return (MotionEvent) objC;
    }

    @Override // com.facebook.react.uimanager.events.d
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        kotlin.jvm.internal.l.g(rctEventEmitter, "rctEventEmitter");
        if (j()) {
            r.d(rctEventEmitter, this);
        }
    }

    @Override // com.facebook.react.uimanager.events.d
    public void dispatchModern(RCTModernEventEmitter rctEventEmitter) {
        kotlin.jvm.internal.l.g(rctEventEmitter, "rctEventEmitter");
        if (j()) {
            rctEventEmitter.receiveTouches(this);
        }
    }

    public final q e() {
        Object objC = p009a6.a.c(this.touchEventType);
        kotlin.jvm.internal.l.f(objC, "assertNotNull(...)");
        return (q) objC;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getViewX() {
        return this.viewX;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getViewY() {
        return this.viewY;
    }

    @Override // com.facebook.react.uimanager.events.d
    public short getCoalescingKey() {
        return this.coalescingKey;
    }

    @Override // com.facebook.react.uimanager.events.d
    protected int getEventCategory() {
        q qVar = this.touchEventType;
        if (qVar == null) {
            return 2;
        }
        int i10 = b.f25425a[qVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 4;
        }
        throw new p262qc.l();
    }

    @Override // com.facebook.react.uimanager.events.d
    public String getEventName() {
        q.Companion companion = q.INSTANCE;
        Object objC = p009a6.a.c(this.touchEventType);
        kotlin.jvm.internal.l.f(objC, "assertNotNull(...)");
        return companion.a((q) objC);
    }

    @Override // com.facebook.react.uimanager.events.d
    public void onDispose() {
        MotionEvent motionEvent = this.motionEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.motionEvent = null;
        try {
            f25419h.a(this);
        } catch (IllegalStateException e10) {
            String TAG = f25418g;
            kotlin.jvm.internal.l.f(TAG, "TAG");
            ReactSoftExceptionLogger.logSoftException(TAG, e10);
        }
    }

    private o() {
    }
}
