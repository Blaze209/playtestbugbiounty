package p092f8;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p093f9.d;

/* JADX INFO: renamed from: f8.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2286s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f33535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f33536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f33537c;

    C2286s(Map map, Map map2, d dVar) {
        this.f33535a = map;
        this.f33536b = map2;
        this.f33537c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C2269p(byteArrayOutputStream, this.f33535a, this.f33536b, this.f33537c).i(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
