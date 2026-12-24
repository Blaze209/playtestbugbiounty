package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p194m4.q;
import p194m4.r;
import p194m4.t;

/* JADX INFO: compiled from: RequestManager.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements ComponentCallbacks2, p194m4.m {
    private static final com.bumptech.glide.request.h DECODE_TYPE_BITMAP = com.bumptech.glide.request.h.decodeTypeOf(Bitmap.class).lock();
    private static final com.bumptech.glide.request.h DECODE_TYPE_GIF = com.bumptech.glide.request.h.decodeTypeOf(p164k4.c.class).lock();
    private static final com.bumptech.glide.request.h DOWNLOAD_ONLY_OPTIONS = com.bumptech.glide.request.h.diskCacheStrategyOf(Z3.j.f12591c).priority(h.LOW).skipMemoryCache(true);
    private final Runnable addSelfToLifecycle;
    private final p194m4.c connectivityMonitor;
    protected final Context context;
    private final CopyOnWriteArrayList<com.bumptech.glide.request.g<Object>> defaultRequestListeners;
    protected final com.bumptech.glide.c glide;
    final p194m4.l lifecycle;
    private boolean pauseAllRequestsOnTrimMemoryModerate;
    private com.bumptech.glide.request.h requestOptions;
    private final r requestTracker;
    private final t targetTracker;
    private final q treeNode;

    /* JADX INFO: compiled from: RequestManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            lVar.lifecycle.b(lVar);
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private class c implements m4.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f23315a;

        c(r rVar) {
            this.f23315a = rVar;
        }

        @Override // m4.c.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (l.this) {
                    this.f23315a.f();
                }
            }
        }
    }

    public l(com.bumptech.glide.c cVar, p194m4.l lVar, q qVar, Context context) {
        this(cVar, lVar, qVar, new r(), cVar.i(), context);
    }

    private void untrackOrDelegate(p239p4.j<?> jVar) {
        boolean zUntrack = untrack(jVar);
        com.bumptech.glide.request.d dVarB = jVar.b();
        if (zUntrack || this.glide.v(jVar) || dVarB == null) {
            return;
        }
        jVar.e(null);
        dVarB.clear();
    }

    private synchronized void updateRequestOptions(com.bumptech.glide.request.h hVar) {
        this.requestOptions = this.requestOptions.apply(hVar);
    }

    public l addDefaultRequestListener(com.bumptech.glide.request.g<Object> gVar) {
        this.defaultRequestListeners.add(gVar);
        return this;
    }

    public synchronized l applyDefaultRequestOptions(com.bumptech.glide.request.h hVar) {
        updateRequestOptions(hVar);
        return this;
    }

    public <ResourceType> k<ResourceType> as(Class<ResourceType> cls) {
        return new k<>(this.glide, this, cls, this.context);
    }

    public k<Bitmap> asBitmap() {
        return as(Bitmap.class).apply((com.bumptech.glide.request.a<?>) DECODE_TYPE_BITMAP);
    }

    public k<Drawable> asDrawable() {
        return as(Drawable.class);
    }

    public k<File> asFile() {
        return as(File.class).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.h.skipMemoryCacheOf(true));
    }

    public k<p164k4.c> asGif() {
        return as(p164k4.c.class).apply((com.bumptech.glide.request.a<?>) DECODE_TYPE_GIF);
    }

    public void clear(View view) {
        clear(new b(view));
    }

    public k<File> download(Object obj) {
        return downloadOnly().mo34load(obj);
    }

    public k<File> downloadOnly() {
        return as(File.class).apply((com.bumptech.glide.request.a<?>) DOWNLOAD_ONLY_OPTIONS);
    }

    List<com.bumptech.glide.request.g<Object>> getDefaultRequestListeners() {
        return this.defaultRequestListeners;
    }

    synchronized com.bumptech.glide.request.h getDefaultRequestOptions() {
        return this.requestOptions;
    }

    <T> m<?, T> getDefaultTransitionOptions(Class<T> cls) {
        return this.glide.k().e(cls);
    }

    public synchronized boolean isPaused() {
        return this.requestTracker.c();
    }

    @Override // p194m4.m
    public synchronized void onDestroy() {
        try {
            this.targetTracker.onDestroy();
            Iterator<p239p4.j<?>> it = this.targetTracker.d().iterator();
            while (it.hasNext()) {
                clear(it.next());
            }
            this.targetTracker.a();
            this.requestTracker.b();
            this.lifecycle.a(this);
            this.lifecycle.a(this.connectivityMonitor);
            p284s4.k.v(this.addSelfToLifecycle);
            this.glide.z(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p194m4.m
    public synchronized void onStart() {
        resumeRequests();
        this.targetTracker.onStart();
    }

    @Override // p194m4.m
    public synchronized void onStop() {
        pauseRequests();
        this.targetTracker.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.pauseAllRequestsOnTrimMemoryModerate) {
            pauseAllRequestsRecursive();
        }
    }

    public synchronized void pauseAllRequests() {
        this.requestTracker.d();
    }

    public synchronized void pauseAllRequestsRecursive() {
        pauseAllRequests();
        Iterator<l> it = this.treeNode.a().iterator();
        while (it.hasNext()) {
            it.next().pauseAllRequests();
        }
    }

    public synchronized void pauseRequests() {
        this.requestTracker.e();
    }

    public synchronized void pauseRequestsRecursive() {
        pauseRequests();
        Iterator<l> it = this.treeNode.a().iterator();
        while (it.hasNext()) {
            it.next().pauseRequests();
        }
    }

    public synchronized void resumeRequests() {
        this.requestTracker.g();
    }

    public synchronized void resumeRequestsRecursive() {
        p284s4.k.b();
        resumeRequests();
        Iterator<l> it = this.treeNode.a().iterator();
        while (it.hasNext()) {
            it.next().resumeRequests();
        }
    }

    public synchronized l setDefaultRequestOptions(com.bumptech.glide.request.h hVar) {
        setRequestOptions(hVar);
        return this;
    }

    public void setPauseAllRequestsOnTrimMemoryModerate(boolean z10) {
        this.pauseAllRequestsOnTrimMemoryModerate = z10;
    }

    protected synchronized void setRequestOptions(com.bumptech.glide.request.h hVar) {
        this.requestOptions = hVar.mo28clone().autoClone();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.requestTracker + ", treeNode=" + this.treeNode + "}";
    }

    synchronized void track(p239p4.j<?> jVar, com.bumptech.glide.request.d dVar) {
        this.targetTracker.k(jVar);
        this.requestTracker.h(dVar);
    }

    synchronized boolean untrack(p239p4.j<?> jVar) {
        com.bumptech.glide.request.d dVarB = jVar.b();
        if (dVarB == null) {
            return true;
        }
        if (!this.requestTracker.a(dVarB)) {
            return false;
        }
        this.targetTracker.l(jVar);
        jVar.e(null);
        return true;
    }

    public void clear(p239p4.j<?> jVar) {
        if (jVar == null) {
            return;
        }
        untrackOrDelegate(jVar);
    }

    l(com.bumptech.glide.c cVar, p194m4.l lVar, q qVar, r rVar, p194m4.d dVar, Context context) {
        this.targetTracker = new t();
        a aVar = new a();
        this.addSelfToLifecycle = aVar;
        this.glide = cVar;
        this.lifecycle = lVar;
        this.treeNode = qVar;
        this.requestTracker = rVar;
        this.context = context;
        p194m4.c cVarA = dVar.a(context.getApplicationContext(), new c(rVar));
        this.connectivityMonitor = cVarA;
        if (p284s4.k.q()) {
            p284s4.k.u(aVar);
        } else {
            lVar.b(this);
        }
        lVar.b(cVarA);
        this.defaultRequestListeners = new CopyOnWriteArrayList<>(cVar.k().c());
        setRequestOptions(cVar.k().d());
        cVar.u(this);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo38load(Bitmap bitmap) {
        return asDrawable().mo29load(bitmap);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo39load(Drawable drawable) {
        return asDrawable().mo30load(drawable);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo44load(String str) {
        return asDrawable().mo35load(str);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo40load(Uri uri) {
        return asDrawable().mo31load(uri);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo41load(File file) {
        return asDrawable().mo32load(file);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo42load(Integer num) {
        return asDrawable().mo33load(num);
    }

    @Override // 
    @Deprecated
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo45load(URL url) {
        return asDrawable().mo36load(url);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo46load(byte[] bArr) {
        return asDrawable().mo37load(bArr);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<Drawable> mo43load(Object obj) {
        return asDrawable().mo34load(obj);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private static class b extends p239p4.d<View, Object> {
        b(View view) {
            super(view);
        }

        @Override // p239p4.j
        public void g(Drawable drawable) {
        }

        @Override // p239p4.d
        protected void l(Drawable drawable) {
        }

        @Override // p239p4.j
        public void h(Object obj, p254q4.d<? super Object> dVar) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
