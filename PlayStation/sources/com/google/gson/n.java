package com.google.gson;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p379y9.h<String, k> f29086q = new p379y9.h<>(false);

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof n) && ((n) obj).f29086q.equals(this.f29086q));
    }

    public int hashCode() {
        return this.f29086q.hashCode();
    }

    public void q(String str, k kVar) {
        p379y9.h<String, k> hVar = this.f29086q;
        if (kVar == null) {
            kVar = m.f29085q;
        }
        hVar.put(str, kVar);
    }

    public Set<Map.Entry<String, k>> r() {
        return this.f29086q.entrySet();
    }
}
