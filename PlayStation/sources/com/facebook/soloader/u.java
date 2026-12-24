package com.facebook.soloader;

/* JADX INFO: compiled from: NativeLoaderToSoLoaderDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class u implements U6.b {
    @Override // U6.b
    public boolean a(String str, int i10) {
        return SoLoader.u(str, (i10 & 1) != 0 ? 16 : 0);
    }
}
