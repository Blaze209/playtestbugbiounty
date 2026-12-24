package p020b0;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: b0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EncodedData.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1719i extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    ByteBuffer d();

    long f1();

    MediaCodec.BufferInfo k0();

    long size();

    boolean w0();
}
