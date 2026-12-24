package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final m<?, ?> f23275k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p007a4.b f23276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f23277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p239p4.g f23278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c.a f23279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<com.bumptech.glide.request.g<Object>> f23280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, m<?, ?>> f23281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Z3.k f23282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f23283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f23284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.request.h f23285j;

    public e(Context context, p007a4.b bVar, j jVar, p239p4.g gVar, c.a aVar, Map<Class<?>, m<?, ?>> map, List<com.bumptech.glide.request.g<Object>> list, Z3.k kVar, f fVar, int i10) {
        super(context.getApplicationContext());
        this.f23276a = bVar;
        this.f23277b = jVar;
        this.f23278c = gVar;
        this.f23279d = aVar;
        this.f23280e = list;
        this.f23281f = map;
        this.f23282g = kVar;
        this.f23283h = fVar;
        this.f23284i = i10;
    }

    public <X> p239p4.k<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f23278c.a(imageView, cls);
    }

    public p007a4.b b() {
        return this.f23276a;
    }

    public List<com.bumptech.glide.request.g<Object>> c() {
        return this.f23280e;
    }

    public synchronized com.bumptech.glide.request.h d() {
        try {
            if (this.f23285j == null) {
                this.f23285j = this.f23279d.b().lock();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23285j;
    }

    public <T> m<?, T> e(Class<T> cls) {
        m<?, T> mVar = (m) this.f23281f.get(cls);
        if (mVar == null) {
            for (Map.Entry<Class<?>, m<?, ?>> entry : this.f23281f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    mVar = (m) entry.getValue();
                }
            }
        }
        return mVar == null ? (m<?, T>) f23275k : mVar;
    }

    public Z3.k f() {
        return this.f23282g;
    }

    public f g() {
        return this.f23283h;
    }

    public int h() {
        return this.f23284i;
    }

    public j i() {
        return this.f23277b;
    }
}
