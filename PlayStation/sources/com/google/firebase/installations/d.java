package com.google.firebase.installations;

import Y8.k;

/* JADX INFO: compiled from: FirebaseInstallationsException.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f28638q;

    /* JADX INFO: compiled from: FirebaseInstallationsException.java */
    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public d(a aVar) {
        this.f28638q = aVar;
    }

    public d(String str, a aVar) {
        super(str);
        this.f28638q = aVar;
    }
}
