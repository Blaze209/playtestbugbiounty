package com.dylanvann.fastimage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PorterDuff;
import com.bumptech.glide.l;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p056d4.g;
import p058d6.d;

/* JADX INFO: loaded from: classes.dex */
class FastImageViewManager extends SimpleViewManager<c> implements FastImageProgressListener {
    static final String REACT_CLASS = "FastImageView";
    static final String REACT_ON_LOAD_START_EVENT = "onFastImageLoadStart";
    static final String REACT_ON_PROGRESS_EVENT = "onFastImageProgress";
    private static final Map<String, List<c>> VIEWS_FOR_URLS = new WeakHashMap();
    private l requestManager = null;

    FastImageViewManager() {
    }

    private static Activity getActivityFromContext(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof D0)) {
            return null;
        }
        Context baseContext = ((D0) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        if (!(baseContext instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext2 = ((ContextWrapper) baseContext).getBaseContext();
        if (baseContext2 instanceof Activity) {
            return (Activity) baseContext2;
        }
        return null;
    }

    private static boolean isActivityDestroyed(Activity activity) {
        return activity.isDestroyed() || activity.isFinishing();
    }

    private static boolean isValidContextForGlide(Context context) {
        Activity activityFromContext = getActivityFromContext(context);
        if (activityFromContext == null) {
            return false;
        }
        return !isActivityDestroyed(activityFromContext);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return d.a().b(REACT_ON_LOAD_START_EVENT, d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, REACT_ON_LOAD_START_EVENT)).b(REACT_ON_PROGRESS_EVENT, d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, REACT_ON_PROGRESS_EVENT)).b("onFastImageLoad", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onFastImageLoad")).b("onFastImageError", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onFastImageError")).b("onFastImageLoadEnd", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onFastImageLoadEnd")).a();
    }

    @Override // com.dylanvann.fastimage.FastImageProgressListener
    public float getGranularityPercentage() {
        return 0.5f;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.dylanvann.fastimage.FastImageProgressListener
    public void onProgress(String str, long j10, long j11) {
        List<c> list = VIEWS_FOR_URLS.get(str);
        if (list != null) {
            for (c cVar : list) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putInt("loaded", (int) j10);
                writableNativeMap.putInt("total", (int) j11);
                ((RCTEventEmitter) ((D0) cVar.getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(cVar.getId(), REACT_ON_PROGRESS_EVENT, writableNativeMap);
            }
        }
    }

    @F6.a(name = "defaultSource")
    public void setDefaultSource(c cVar, String str) {
        cVar.f(R6.c.d().e(cVar.getContext(), str));
    }

    @F6.a(name = "_fadeDuration")
    public void setFadeDuration(c cVar, int i10) {
        cVar.f23445A = i10;
    }

    @F6.a(name = "resizeMode")
    public void setResizeMode(c cVar, String str) {
        cVar.setScaleType(b.g(str, null, cVar.getId(), (D0) cVar.getContext()));
    }

    @F6.a(name = "source")
    public void setSource(c cVar, ReadableMap readableMap) {
        cVar.g(readableMap);
    }

    @F6.a(customType = "Color", name = "tintColor")
    public void setTintColor(c cVar, Integer num) {
        if (num == null) {
            cVar.clearColorFilter();
        } else {
            cVar.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public c createViewInstance(D0 d10) {
        if (isValidContextForGlide(d10)) {
            this.requestManager = com.bumptech.glide.c.C(d10);
        }
        return new c(d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(c cVar) {
        super.onAfterUpdateTransaction(cVar);
        cVar.e(this, this.requestManager, VIEWS_FOR_URLS);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(c cVar) {
        cVar.c(this.requestManager);
        g gVar = cVar.f23449z;
        if (gVar != null) {
            String string = gVar.toString();
            FastImageOkHttpProgressGlideModule.forget(string);
            Map<String, List<c>> map = VIEWS_FOR_URLS;
            List<c> list = map.get(string);
            if (list != null) {
                list.remove(cVar);
                if (list.size() == 0) {
                    map.remove(string);
                }
            }
        }
        super.onDropViewInstance(cVar);
    }
}
