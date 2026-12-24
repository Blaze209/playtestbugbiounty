package com.facebook.imagepipeline.nativecode;

/* JADX INFO: compiled from: NativeJpegTranscoderSoLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f23776a;

    public static synchronized void a() {
        if (!f23776a) {
            U6.a.d("native-imagetranscoder");
            f23776a = true;
        }
    }
}
