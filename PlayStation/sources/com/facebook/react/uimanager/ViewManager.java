package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.InterfaceC1975r0;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewManager<T extends View, C extends InterfaceC1975r0> extends BaseJavaModule {
    private static final String NAME = "ViewManager";
    private HashMap<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mRecyclableViews = null;
    }

    private Stack<T> getRecyclableViewStack(int i10, boolean z10) {
        HashMap<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map == null) {
            return null;
        }
        if (z10 && !map.containsKey(Integer.valueOf(i10))) {
            this.mRecyclableViews.put(Integer.valueOf(i10), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i10));
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public T createView(int i10, D0 d10, C1979t0 c1979t0, C0 c10, E6.a aVar) {
        T t10 = (T) createViewInstance(i10, d10, c1979t0, c10);
        if (t10 instanceof E6.d) {
            ((E6.d) t10).setOnInterceptTouchEventListener(aVar);
        }
        return t10;
    }

    protected T createViewInstance(int i10, D0 d10, C1979t0 c1979t0, C0 c10) {
        Object objUpdateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(d10.c(), true);
        T t10 = (recyclableViewStack == null || recyclableViewStack.empty()) ? (T) createViewInstance(d10) : (T) recycleView(d10, recyclableViewStack.pop());
        t10.setId(i10);
        addEventEmitters(d10, t10);
        if (c1979t0 != null) {
            updateProperties(t10, c1979t0);
        }
        if (c10 != null && (objUpdateState = updateState(t10, c1979t0, c10)) != null) {
            updateExtraData(t10, objUpdateState);
        }
        return t10;
    }

    protected abstract T createViewInstance(D0 d10);

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    protected T0<T> getDelegate() {
        return null;
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        return U0.e(getClass(), getShadowNodeClass());
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, float[] fArr) {
        return 0L;
    }

    public void onDropViewInstance(T t10) {
        View viewPrepareToRecycleView;
        Context context = t10.getContext();
        if (context == null) {
            M4.a.m(NAME, "onDropViewInstance: view [" + t10.getId() + "] has a null context");
            return;
        }
        if (context instanceof D0) {
            D0 d10 = (D0) context;
            Stack<T> recyclableViewStack = getRecyclableViewStack(d10.c(), false);
            if (recyclableViewStack == null || (viewPrepareToRecycleView = prepareToRecycleView(d10, t10)) == null) {
                return;
            }
            recyclableViewStack.push(viewPrepareToRecycleView);
            return;
        }
        M4.a.m(NAME, "onDropViewInstance: view [" + t10.getId() + "] has a context that is not a ThemedReactContext: " + context);
    }

    public void onSurfaceStopped(int i10) {
        HashMap<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map != null) {
            map.remove(Integer.valueOf(i10));
        }
    }

    protected abstract T prepareToRecycleView(D0 d10, T t10);

    @Deprecated
    public void receiveCommand(T t10, int i10, ReadableArray readableArray) {
    }

    protected void setupViewRecycling() {
        if (p211n6.b.m()) {
            this.mRecyclableViews = new HashMap<>();
        }
    }

    void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap<>();
        }
    }

    public abstract void updateExtraData(T t10, Object obj);

    public void updateProperties(T t10, C1979t0 c1979t0) {
        T0<T> delegate = getDelegate();
        if (delegate != null) {
            U0.h(delegate, t10, c1979t0);
        } else {
            U0.g(this, t10, c1979t0);
        }
        onAfterUpdateTransaction(t10);
    }

    public Object updateState(T t10, C1979t0 c1979t0, C0 c10) {
        return null;
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }

    public long measure(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, com.facebook.react.common.mapbuffer.a aVar3, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, float[] fArr) {
        return 0L;
    }

    public void receiveCommand(T t10, String str, ReadableArray readableArray) {
        T0<T> delegate = getDelegate();
        if (delegate != null) {
            delegate.a(t10, str, readableArray);
        }
    }

    public ViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mRecyclableViews = null;
    }

    protected void onAfterUpdateTransaction(T t10) {
    }

    protected void addEventEmitters(D0 d10, T t10) {
    }

    protected T recycleView(D0 d10, T t10) {
        return t10;
    }

    public void setPadding(T t10, int i10, int i11, int i12, int i13) {
    }
}
