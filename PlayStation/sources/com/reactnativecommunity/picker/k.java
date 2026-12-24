package com.reactnativecommunity.picker;

/* JADX INFO: compiled from: ReactPickerLocalData.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29735a;

    public k(int i10) {
        this.f29735a = i10;
    }

    public int a() {
        return this.f29735a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f29735a == ((k) obj).f29735a;
    }

    public int hashCode() {
        return this.f29735a + 31;
    }

    public String toString() {
        return "RectPickerLocalData{height=" + this.f29735a + '}';
    }
}
