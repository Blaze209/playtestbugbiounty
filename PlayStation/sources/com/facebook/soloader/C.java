package com.facebook.soloader;

/* JADX INFO: compiled from: SoLoaderULError.java */
/* JADX INFO: loaded from: classes2.dex */
public class C extends UnsatisfiedLinkError {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f26105q;

    public C(String str, String str2) {
        super(str2);
        this.f26105q = str;
    }

    public String a() {
        return this.f26105q;
    }
}
