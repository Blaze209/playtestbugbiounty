package com.google.mlkit.nl.languageid.bundled.internal;

import K9.b;
import M7.C0860j;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes2.dex */
public class ThickLanguageIdentifier implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f29108c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29110b;

    ThickLanguageIdentifier(Context context, I9.b bVar) {
        this.f29109a = context;
    }

    public static synchronized void c() {
        if (f29108c) {
            return;
        }
        try {
            System.loadLibrary("language_id_l2c_jni");
            f29108c = true;
        } catch (UnsatisfiedLinkError e10) {
            throw new C9.a("Couldn't load language identification library.", 13, e10);
        }
    }

    private native void nativeDestroy(long j10);

    private native IdentifiedLanguage[] nativeIdentifyPossibleLanguages(long j10, byte[] bArr, float f10);

    private native long nativeInitFromBuffer(MappedByteBuffer mappedByteBuffer, long j10);

    @Override // K9.b
    public final List a(String str, float f10) {
        C0860j.o(this.f29110b != 0);
        IdentifiedLanguage[] identifiedLanguageArrNativeIdentifyPossibleLanguages = nativeIdentifyPossibleLanguages(this.f29110b, str.getBytes(StandardCharsets.UTF_8), f10);
        ArrayList arrayList = new ArrayList();
        for (IdentifiedLanguage identifiedLanguage : identifiedLanguageArrNativeIdentifyPossibleLanguages) {
            arrayList.add(new IdentifiedLanguage(identifiedLanguage.b(), identifiedLanguage.a()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // K9.b
    public final void b() throws C9.a {
        C0860j.o(this.f29110b == 0);
        c();
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = this.f29109a.getAssets().openFd("tflite_langid.tflite.jpg");
            try {
                FileChannel channel = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel();
                try {
                    long jNativeInitFromBuffer = nativeInitFromBuffer(channel.map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength()), assetFileDescriptorOpenFd.getDeclaredLength());
                    this.f29110b = jNativeInitFromBuffer;
                    if (jNativeInitFromBuffer == 0) {
                        throw new C9.a("Couldn't load language identification model", 13);
                    }
                    channel.close();
                    assetFileDescriptorOpenFd.close();
                    return;
                } catch (Throwable th) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
            if (assetFileDescriptorOpenFd != null) {
                assetFileDescriptorOpenFd.close();
            }
            throw th3;
        } catch (IOException e10) {
            throw new C9.a("Couldn't open language identification model file", 13, e10);
        }
    }

    @Override // K9.b
    public final void release() {
        long j10 = this.f29110b;
        if (j10 == 0) {
            return;
        }
        nativeDestroy(j10);
        this.f29110b = 0L;
    }
}
