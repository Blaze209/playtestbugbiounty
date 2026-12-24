package com.dylanvann.fastimage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.r;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import com.bumptech.glide.request.d;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p056d4.g;

/* JADX INFO: compiled from: FastImageViewWithUrl.java */
/* JADX INFO: loaded from: classes.dex */
class c extends r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f23445A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f23446w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ReadableMap f23447x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f23448y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public g f23449z;

    public c(Context context) {
        super(context);
        this.f23446w = false;
        this.f23447x = null;
        this.f23448y = null;
    }

    private boolean d(String str) {
        return str == null || str.trim().isEmpty();
    }

    public void c(l lVar) {
        if (lVar == null || getTag() == null || !(getTag() instanceof d)) {
            return;
        }
        lVar.clear(this);
    }

    @SuppressLint({"CheckResult"})
    public void e(FastImageViewManager fastImageViewManager, l lVar, Map<String, List<c>> map) {
        if (this.f23446w) {
            ReadableMap readableMap = this.f23447x;
            if ((readableMap == null || !readableMap.hasKey("uri") || d(this.f23447x.getString("uri"))) && this.f23448y == null) {
                c(lVar);
                g gVar = this.f23449z;
                if (gVar != null) {
                    FastImageOkHttpProgressGlideModule.forget(gVar.h());
                }
                setImageDrawable(null);
                return;
            }
            FastImageSource fastImageSourceD = b.d(getContext(), this.f23447x);
            if (fastImageSourceD != null && fastImageSourceD.getUri().toString().length() == 0) {
                RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((D0) getContext()).getJSModule(RCTEventEmitter.class);
                int id2 = getId();
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("message", "Invalid source prop:" + this.f23447x);
                rCTEventEmitter.receiveEvent(id2, "onFastImageError", writableNativeMap);
                c(lVar);
                g gVar2 = this.f23449z;
                if (gVar2 != null) {
                    FastImageOkHttpProgressGlideModule.forget(gVar2.h());
                }
                setImageDrawable(null);
                return;
            }
            g glideUrl = fastImageSourceD == null ? null : fastImageSourceD.getGlideUrl();
            this.f23449z = glideUrl;
            c(lVar);
            String strH = glideUrl == null ? null : glideUrl.h();
            if (glideUrl != null) {
                FastImageOkHttpProgressGlideModule.expect(strH, fastImageViewManager);
                List<c> list = map.get(strH);
                if (list != null && !list.contains(this)) {
                    list.add(this);
                } else if (list == null) {
                    map.put(strH, new ArrayList(Collections.singletonList(this)));
                }
            }
            D0 d10 = (D0) getContext();
            if (fastImageSourceD != null) {
                ((RCTEventEmitter) d10.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onFastImageLoadStart", new WritableNativeMap());
            }
            if (lVar != null) {
                k<Drawable> kVarTransition = lVar.mo43load(fastImageSourceD != null ? fastImageSourceD.getSourceForLoad() : null).apply((com.bumptech.glide.request.a<?>) b.e(d10, fastImageSourceD, this.f23447x, getId()).placeholder(this.f23448y).fallback(this.f23448y)).transition(p134i4.c.j(this.f23445A));
                if (strH != null) {
                    kVarTransition.listener(new FastImageRequestListener(strH));
                }
                kVarTransition.into(this);
            }
        }
    }

    public void f(Drawable drawable) {
        this.f23446w = true;
        this.f23448y = drawable;
    }

    public void g(ReadableMap readableMap) {
        this.f23446w = true;
        this.f23447x = readableMap;
    }
}
