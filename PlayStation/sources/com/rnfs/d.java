package com.rnfs;

/* JADX INFO: compiled from: IORejectionException.java */
/* JADX INFO: loaded from: classes2.dex */
class d extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f29898q;

    public d(String str, String str2) {
        super(str2);
        this.f29898q = str;
    }

    public String a() {
        return this.f29898q;
    }
}
