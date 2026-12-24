package Hb;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: NpRawEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Gb.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3561b;

    public a(byte[] bArr) {
        this.f3561b = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // Gb.c
    public InputStream a() {
        return new ByteArrayInputStream(this.f3561b);
    }

    @Override // Gb.c
    public void d(OutputStream outputStream) throws IOException {
        outputStream.write(this.f3561b);
        outputStream.flush();
    }
}
