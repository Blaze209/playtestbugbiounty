package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: GlideExperiments.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, Object> f23286a;

    /* JADX INFO: compiled from: GlideExperiments.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, Object> f23287a = new HashMap();

        a() {
        }

        f b() {
            return new f(this);
        }
    }

    f(a aVar) {
        this.f23286a = Collections.unmodifiableMap(new HashMap(aVar.f23287a));
    }

    public boolean a(Class<Object> cls) {
        return this.f23286a.containsKey(cls);
    }
}
