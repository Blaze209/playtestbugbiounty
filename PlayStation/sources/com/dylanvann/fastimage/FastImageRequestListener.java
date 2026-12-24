package com.dylanvann.fastimage;

import Z3.q;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.g;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import p239p4.f;
import p239p4.j;

/* JADX INFO: loaded from: classes.dex */
public class FastImageRequestListener implements g<Drawable> {
    static final String REACT_ON_ERROR_EVENT = "onFastImageError";
    static final String REACT_ON_LOAD_END_EVENT = "onFastImageLoadEnd";
    static final String REACT_ON_LOAD_EVENT = "onFastImageLoad";
    private final String key;

    FastImageRequestListener(String str) {
        this.key = str;
    }

    private static WritableMap mapFromResourceAndDataSource(Drawable drawable, X3.a aVar) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        boolean z10 = aVar != X3.a.REMOTE;
        writableNativeMap.putInt(Snapshot.WIDTH, drawable.getIntrinsicWidth());
        writableNativeMap.putInt(Snapshot.HEIGHT, drawable.getIntrinsicHeight());
        writableNativeMap.putBoolean("isFromCache", z10);
        return writableNativeMap;
    }

    @Override // com.bumptech.glide.request.g
    public boolean onLoadFailed(q qVar, Object obj, j<Drawable> jVar, boolean z10) {
        FastImageOkHttpProgressGlideModule.forget(this.key);
        if (!(jVar instanceof f)) {
            return false;
        }
        c cVar = (c) ((f) jVar).l();
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((D0) cVar.getContext()).getJSModule(RCTEventEmitter.class);
        int id2 = cVar.getId();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("errorMessage", "onLoadFailed: " + qVar.getMessage());
        rCTEventEmitter.receiveEvent(id2, REACT_ON_ERROR_EVENT, writableNativeMap);
        rCTEventEmitter.receiveEvent(id2, REACT_ON_LOAD_END_EVENT, new WritableNativeMap());
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public boolean onResourceReady(Drawable drawable, Object obj, j<Drawable> jVar, X3.a aVar, boolean z10) {
        if (!(jVar instanceof f)) {
            return false;
        }
        c cVar = (c) ((f) jVar).l();
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((D0) cVar.getContext()).getJSModule(RCTEventEmitter.class);
        int id2 = cVar.getId();
        rCTEventEmitter.receiveEvent(id2, REACT_ON_LOAD_EVENT, mapFromResourceAndDataSource(drawable, aVar));
        rCTEventEmitter.receiveEvent(id2, REACT_ON_LOAD_END_EVENT, new WritableNativeMap());
        return false;
    }
}
