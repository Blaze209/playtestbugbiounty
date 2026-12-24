package Hb;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: NpStringEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends Gb.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3562b;

    public b(String str) {
        this(str, null, null);
    }

    @Override // Gb.c
    public InputStream a() {
        return new ByteArrayInputStream(this.f3562b);
    }

    @Override // Gb.c
    public void d(OutputStream outputStream) throws IOException {
        outputStream.write(this.f3562b);
        outputStream.flush();
    }

    public b(String str, String str2, String str3) {
        str2 = str2 == null ? "text/plain" : str2;
        str3 = str3 == null ? "ISO-8859-1" : str3;
        this.f3562b = str.getBytes(str3);
        c(str2 + "; charset=" + str3);
    }
}
