package Gb;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: NpHttpEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3432a = null;

    public abstract InputStream a();

    public String b() {
        return this.f3432a;
    }

    public void c(String str) {
        this.f3432a = str;
    }

    public abstract void d(OutputStream outputStream);
}
