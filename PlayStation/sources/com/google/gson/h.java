package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: JsonArray.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends k implements Iterable<k> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList<k> f28925q = new ArrayList<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof h) && ((h) obj).f28925q.equals(this.f28925q));
    }

    public int hashCode() {
        return this.f28925q.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<k> iterator() {
        return this.f28925q.iterator();
    }

    public void q(k kVar) {
        if (kVar == null) {
            kVar = m.f29085q;
        }
        this.f28925q.add(kVar);
    }
}
