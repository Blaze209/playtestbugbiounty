package p044c8;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f22617a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f22618b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f22619c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f22620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f22621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final E0 f22622f;

    static {
        byte[] bArr = new byte[0];
        f22620d = bArr;
        f22621e = ByteBuffer.wrap(bArr);
        int i10 = E0.f22615a;
        C0 c10 = new C0(bArr, 0, 0, false, null);
        c10.a(0);
        f22622f = c10;
    }
}
