package p123h8;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p093f9.d;

/* JADX INFO: renamed from: h8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2736o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f36329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f36330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f36331c;

    C2736o(Map map, Map map2, d dVar) {
        this.f36329a = map;
        this.f36330b = map2;
        this.f36331c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C2715l(byteArrayOutputStream, this.f36329a, this.f36330b, this.f36331c).i(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
