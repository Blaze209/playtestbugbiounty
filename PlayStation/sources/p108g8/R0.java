package p108g8;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p093f9.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f34416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f34417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f34418c;

    R0(Map map, Map map2, d dVar) {
        this.f34416a = map;
        this.f34417b = map2;
        this.f34418c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new O0(byteArrayOutputStream, this.f34416a, this.f34417b, this.f34418c).i(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
