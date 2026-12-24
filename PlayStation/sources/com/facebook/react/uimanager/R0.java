package com.facebook.react.uimanager;

import java.util.Comparator;

/* JADX INFO: compiled from: ViewAtIndex.java */
/* JADX INFO: loaded from: classes2.dex */
public class R0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Comparator<R0> f25243c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25245b;

    /* JADX INFO: compiled from: ViewAtIndex.java */
    class a implements Comparator<R0> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(R0 r10, R0 r11) {
            return r10.f25245b - r11.f25245b;
        }
    }

    public R0(int i10, int i11) {
        this.f25244a = i10;
        this.f25245b = i11;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        R0 r10 = (R0) obj;
        return this.f25245b == r10.f25245b && this.f25244a == r10.f25244a;
    }

    public String toString() {
        return "[" + this.f25244a + ", " + this.f25245b + "]";
    }
}
