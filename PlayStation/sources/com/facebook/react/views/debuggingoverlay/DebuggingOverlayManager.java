package com.facebook.react.views.debuggingoverlay;

import N6.C0936m;
import N6.InterfaceC0938n;
import P6.b;
import P6.c;
import android.graphics.RectF;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.T0;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;
import p271r6.a;

/* JADX INFO: compiled from: DebuggingOverlayManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@a(name = DebuggingOverlayManager.REACT_CLASS)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LP6/b;", "LN6/n;", "<init>", "()V", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "view", "", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "Lqc/E;", "receiveCommand", "(LP6/b;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "highlightTraceUpdates", "(LP6/b;Lcom/facebook/react/bridge/ReadableArray;)V", "highlightElements", "clearElementsHighlights", "(LP6/b;)V", "Lcom/facebook/react/uimanager/D0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)LP6/b;", "getName", "()Ljava/lang/String;", "delegate", "Lcom/facebook/react/uimanager/T0;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebuggingOverlayManager extends SimpleViewManager<b> implements InterfaceC0938n<b> {
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final T0<b> delegate = new C0936m(this);

    @Override // com.facebook.react.uimanager.ViewManager
    public T0<b> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // N6.InterfaceC0938n
    public void clearElementsHighlights(b view) {
        l.g(view, "view");
        view.b();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public b createViewInstance(D0 context) {
        l.g(context, "context");
        return new b(context);
    }

    @Override // N6.InterfaceC0938n
    public void highlightElements(b view, ReadableArray args) throws Exception {
        ReadableArray array;
        l.g(view, "view");
        if (args == null || (array = args.getArray(0)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = array.size();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = array.getMap(i10);
            if (map != null) {
                try {
                    float f10 = (float) map.getDouble("x");
                    float f11 = (float) map.getDouble("y");
                    float f12 = (float) (((double) f10) + map.getDouble(Snapshot.WIDTH));
                    float f13 = (float) (((double) f11) + map.getDouble(Snapshot.HEIGHT));
                    C1950e0 c1950e0 = C1950e0.f25333a;
                    arrayList.add(new RectF(c1950e0.b(f10), c1950e0.b(f11), c1950e0.b(f12), c1950e0.b(f13)));
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchKeyException) && !(e10 instanceof UnexpectedNativeTypeException)) {
                        throw e10;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    E e11 = E.f45250a;
                    z10 = false;
                }
            }
        }
        if (z10) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    @Override // N6.InterfaceC0938n
    public void highlightTraceUpdates(b view, ReadableArray args) throws Exception {
        l.g(view, "view");
        if (args != null) {
            boolean z10 = false;
            ReadableArray array = args.getArray(0);
            if (array == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = array.size();
            int i10 = 0;
            boolean z11 = true;
            while (true) {
                if (i10 >= size) {
                    z10 = z11;
                    break;
                }
                ReadableMap map = array.getMap(i10);
                if (map != null) {
                    ReadableMap map2 = map.getMap("rectangle");
                    if (map2 == null) {
                        ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                        break;
                    }
                    int i11 = map.getInt("id");
                    int i12 = map.getInt("color");
                    try {
                        float f10 = (float) map2.getDouble("x");
                        float f11 = (float) map2.getDouble("y");
                        float f12 = (float) (((double) f10) + map2.getDouble(Snapshot.WIDTH));
                        float f13 = (float) (((double) f11) + map2.getDouble(Snapshot.HEIGHT));
                        C1950e0 c1950e0 = C1950e0.f25333a;
                        arrayList.add(new c(i11, new RectF(c1950e0.b(f10), c1950e0.b(f11), c1950e0.b(f12), c1950e0.b(f13)), i12));
                    } catch (Exception e10) {
                        if (!(e10 instanceof NoSuchKeyException) && !(e10 instanceof UnexpectedNativeTypeException)) {
                            throw e10;
                        }
                        ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                        E e11 = E.f45250a;
                        z11 = false;
                    }
                }
                i10++;
                z10 = false;
            }
            if (z10) {
                view.setTraceUpdates(arrayList);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(b view, String commandId, ReadableArray args) throws Exception {
        l.g(view, "view");
        l.g(commandId, "commandId");
        int iHashCode = commandId.hashCode();
        if (iHashCode != -1942063165) {
            if (iHashCode != 1326903961) {
                if (iHashCode == 1385348555 && commandId.equals("highlightElements")) {
                    highlightElements(view, args);
                    return;
                }
            } else if (commandId.equals("highlightTraceUpdates")) {
                highlightTraceUpdates(view, args);
                return;
            }
        } else if (commandId.equals("clearElementsHighlights")) {
            clearElementsHighlights(view);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Received unexpected command in DebuggingOverlayManager"));
    }
}
