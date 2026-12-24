package Z5;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.B;
import p262qc.n;
import p277rc.C3175i;
import p277rc.G;

/* JADX INFO: compiled from: WebpUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"LZ5/i;", "", "<init>", "()V", "Ljava/io/InputStream;", "stream", "Lqc/n;", "", "f", "(Ljava/io/InputStream;)Lqc/n;", "g", "h", "i", "", "what", "", "with", "", "a", "([BLjava/lang/String;)Z", "header", "c", "([B)Ljava/lang/String;", "d", "(Ljava/io/InputStream;)I", "b", "j", "e", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f12779a = new i();

    private i() {
    }

    private final boolean a(byte[] what, String with) {
        if (what.length != with.length()) {
            return false;
        }
        Iterable iterableF = C3175i.F(what);
        if (!(iterableF instanceof Collection) || !((Collection) iterableF).isEmpty()) {
            Iterator it = iterableF.iterator();
            while (it.hasNext()) {
                int iC = ((G) it).c();
                if (((byte) with.charAt(iC)) != what[iC]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final int b(InputStream stream) {
        l.g(stream, "stream");
        i iVar = f12779a;
        return (iVar.e(stream) << 8) | iVar.e(stream);
    }

    private final String c(byte[] header) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : header) {
            sb2.append((char) (B.d(b10) & 65535));
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    private final int d(InputStream stream) {
        int iE = e(stream);
        int iE2 = e(stream);
        return (e(stream) << 24) | (e(stream) << 16) | (iE2 << 8) | iE;
    }

    private final int e(InputStream inputStream) {
        return inputStream.read() & 255;
    }

    public static final n<Integer, Integer> f(InputStream stream) {
        l.g(stream, "stream");
        byte[] bArr = new byte[4];
        try {
            try {
                try {
                    stream.read(bArr);
                    i iVar = f12779a;
                    if (!iVar.a(bArr, "RIFF")) {
                        try {
                            stream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        return null;
                    }
                    iVar.d(stream);
                    stream.read(bArr);
                    if (!iVar.a(bArr, "WEBP")) {
                        try {
                            stream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        return null;
                    }
                    stream.read(bArr);
                    String strC = iVar.c(bArr);
                    int iHashCode = strC.hashCode();
                    if (iHashCode != 2640674) {
                        if (iHashCode != 2640718) {
                            if (iHashCode == 2640730 && strC.equals("VP8X")) {
                                n<Integer, Integer> nVarI = iVar.i(stream);
                                try {
                                    stream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                                return nVarI;
                            }
                        } else if (strC.equals("VP8L")) {
                            n<Integer, Integer> nVarH = iVar.h(stream);
                            try {
                                stream.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                            return nVarH;
                        }
                    } else if (strC.equals("VP8 ")) {
                        n<Integer, Integer> nVarG = iVar.g(stream);
                        try {
                            stream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                        return nVarG;
                    }
                    stream.close();
                    return null;
                } catch (IOException e15) {
                    e15.printStackTrace();
                    stream.close();
                }
            } catch (Throwable th) {
                try {
                    stream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e17) {
            e17.printStackTrace();
        }
    }

    private final n<Integer, Integer> g(InputStream stream) throws IOException {
        stream.skip(7L);
        int iE = e(stream);
        int iE2 = e(stream);
        int iE3 = e(stream);
        if (iE == 157 && iE2 == 1 && iE3 == 42) {
            return new n<>(Integer.valueOf(b(stream)), Integer.valueOf(b(stream)));
        }
        return null;
    }

    private final n<Integer, Integer> h(InputStream stream) throws IOException {
        d(stream);
        if (e(stream) != 47) {
            return null;
        }
        int i10 = stream.read() & 255;
        int i11 = stream.read();
        return new n<>(Integer.valueOf((i10 | ((i11 & 63) << 8)) + 1), Integer.valueOf((((stream.read() & 15) << 10) | ((stream.read() & 255) << 2) | ((i11 & 192) >> 6)) + 1));
    }

    private final n<Integer, Integer> i(InputStream stream) throws IOException {
        stream.skip(8L);
        return new n<>(Integer.valueOf(j(stream) + 1), Integer.valueOf(j(stream) + 1));
    }

    private final int j(InputStream stream) {
        return (e(stream) << 16) | (e(stream) << 8) | e(stream);
    }
}
