package Z5;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JfifUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"LZ5/f;", "", "<init>", "()V", "", "orientation", "a", "(I)I", "Ljava/io/InputStream;", "inputStream", "b", "(Ljava/io/InputStream;)I", "markerToFind", "", "e", "(Ljava/io/InputStream;I)Z", "marker", "c", "(I)Z", "d", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f12772a = new f();

    private f() {
    }

    public static final int a(int orientation) {
        return h.a(orientation);
    }

    public static final int b(InputStream inputStream) {
        l.g(inputStream, "inputStream");
        try {
            int iD = f12772a.d(inputStream);
            if (iD == 0) {
                return 0;
            }
            return h.d(inputStream, iD);
        } catch (IOException unused) {
            return 0;
        }
    }

    private final boolean c(int marker) {
        switch (marker) {
            case 192:
            case 193:
            case 194:
            case 195:
            case 197:
            case 198:
            case 199:
            case 201:
            case 202:
            case 203:
            case 205:
            case 206:
            case 207:
                return true;
            case 196:
            case 200:
            case 204:
            default:
                return false;
        }
    }

    private final int d(InputStream inputStream) throws IOException {
        if (e(inputStream, 225)) {
            int iA = g.a(inputStream, 2, false);
            if (iA - 2 > 6) {
                int iA2 = g.a(inputStream, 4, false);
                int iA3 = g.a(inputStream, 2, false);
                int i10 = iA - 8;
                if (iA2 == 1165519206 && iA3 == 0) {
                    return i10;
                }
            }
        }
        return 0;
    }

    public static final boolean e(InputStream inputStream, int markerToFind) throws IOException {
        l.g(inputStream, "inputStream");
        while (g.a(inputStream, 1, false) == 255) {
            int iA = 255;
            while (iA == 255) {
                iA = g.a(inputStream, 1, false);
            }
            if ((markerToFind == 192 && f12772a.c(iA)) || iA == markerToFind) {
                return true;
            }
            if (iA != 1 && iA != 216) {
                if (iA == 217 || iA == 218) {
                    break;
                }
                inputStream.skip(g.a(inputStream, 2, false) - 2);
            }
        }
        return false;
    }
}
