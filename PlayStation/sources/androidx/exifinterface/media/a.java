package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static SimpleDateFormat f16667U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static SimpleDateFormat f16668V;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final e[] f16672Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final e[] f16673a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final e[] f16674b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final e[] f16675c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final e[] f16676d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final e f16677e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final e[] f16678f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final e[] f16679g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final e[] f16680h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final e[] f16681i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final e[][] f16682j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final e[] f16683k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final HashMap<Integer, e>[] f16684l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashMap<String, e>[] f16685m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final HashSet<String> f16686n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f16687o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final Charset f16688p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final byte[] f16689q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final byte[] f16690r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Pattern f16691s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f16692t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f16693u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Pattern f16695v0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f16701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f16702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, d>[] f16705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f16706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f16707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f16713n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f16717r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16718s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16719t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f16694v = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List<Integer> f16696w = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<Integer> f16697x = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f16698y = {8, 8, 8};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f16699z = {4};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f16647A = {8};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final byte[] f16648B = {-1, -40, -1};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final byte[] f16649C = {102, 116, 121, 112};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final byte[] f16650D = {109, 105, 102, 49};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final byte[] f16651E = {104, 101, 105, 99};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final byte[] f16652F = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final byte[] f16653G = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final byte[] f16654H = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final byte[] f16655I = {101, 88, 73, 102};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final byte[] f16656J = {73, 72, 68, 82};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final byte[] f16657K = {73, 69, 78, 68};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final byte[] f16658L = {82, 73, 70, 70};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final byte[] f16659M = {87, 69, 66, 80};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final byte[] f16660N = {69, 88, 73, 70};

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final byte[] f16661O = {-99, 1, 42};

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final byte[] f16662P = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final byte[] f16663Q = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final byte[] f16664R = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final byte[] f16665S = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final byte[] f16666T = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    static final String[] f16669W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    static final int[] f16670X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    static final byte[] f16671Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final OutputStream f16729q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private ByteOrder f16730u;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f16729q = outputStream;
            this.f16730u = byteOrder;
        }

        public void A(long j10) throws IOException {
            if (j10 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            p((int) j10);
        }

        public void D(int i10) throws IOException {
            if (i10 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            t((short) i10);
        }

        public void b(ByteOrder byteOrder) {
            this.f16730u = byteOrder;
        }

        public void c(int i10) throws IOException {
            this.f16729q.write(i10);
        }

        public void p(int i10) throws IOException {
            ByteOrder byteOrder = this.f16730u;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f16729q.write(i10 & 255);
                this.f16729q.write((i10 >>> 8) & 255);
                this.f16729q.write((i10 >>> 16) & 255);
                this.f16729q.write((i10 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f16729q.write((i10 >>> 24) & 255);
                this.f16729q.write((i10 >>> 16) & 255);
                this.f16729q.write((i10 >>> 8) & 255);
                this.f16729q.write(i10 & 255);
            }
        }

        public void t(short s10) throws IOException {
            ByteOrder byteOrder = this.f16730u;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f16729q.write(s10 & 255);
                this.f16729q.write((s10 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f16729q.write((s10 >>> 8) & 255);
                this.f16729q.write(s10 & 255);
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f16729q.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f16729q.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f16733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f16734d;

        d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f16688p0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f16670X[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f16670X[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f16670X[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f16739a);
                byteBufferWrap.putInt((int) fVar.f16740b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f16688p0);
            return new d(2, bytes.length, bytes);
        }

        public static d f(long j10, ByteOrder byteOrder) {
            return g(new long[]{j10}, byteOrder);
        }

        public static d g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f16670X[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d h(f fVar, ByteOrder byteOrder) {
            return i(new f[]{fVar}, byteOrder);
        }

        public static d i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f16670X[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f16739a);
                byteBufferWrap.putInt((int) fVar.f16740b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        public static d j(int i10, ByteOrder byteOrder) {
            return k(new int[]{i10}, byteOrder);
        }

        public static d k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f16670X[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objO;
            if (fVarArr.length == 1) {
                return fVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objO instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objO;
            while (i10 < fVarArr.length) {
                sb2.append(fVarArr[i10].f16739a);
                sb2.append('/');
                sb2.append(fVarArr[i10].f16740b);
                i10++;
                if (i10 != fVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:162:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:49), block:B:17:0x0030 */
        Object o(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b10;
            byte b11;
            int length = 0;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f16734d);
                    try {
                        bVar.t(byteOrder);
                        switch (this.f16731a) {
                            case 1:
                            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                                byte[] bArr = this.f16734d;
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, a.f16688p0);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return str2;
                            case 2:
                            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                                if (this.f16732b >= a.f16671Y.length) {
                                    int i10 = 0;
                                    while (true) {
                                        byte[] bArr2 = a.f16671Y;
                                        if (i10 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (this.f16734d[i10] == bArr2[i10]) {
                                            i10++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (length < this.f16732b && (b11 = this.f16734d[length]) != 0) {
                                    if (b11 >= 32) {
                                        sb2.append((char) b11);
                                    } else {
                                        sb2.append('?');
                                    }
                                    length++;
                                }
                                String string = sb2.toString();
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.f16732b];
                                while (length < this.f16732b) {
                                    iArr[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f16732b];
                                while (length < this.f16732b) {
                                    jArr[length] = bVar.p();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return jArr;
                            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                                f[] fVarArr = new f[this.f16732b];
                                while (length < this.f16732b) {
                                    fVarArr[length] = new f(bVar.p(), bVar.p());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                }
                                return fVarArr;
                            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                                int[] iArr2 = new int[this.f16732b];
                                while (length < this.f16732b) {
                                    iArr2[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f16732b];
                                while (length < this.f16732b) {
                                    iArr3[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                }
                                return iArr3;
                            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                                f[] fVarArr2 = new f[this.f16732b];
                                while (length < this.f16732b) {
                                    fVarArr2[length] = new f(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                }
                                return fVarArr2;
                            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                                double[] dArr = new double[this.f16732b];
                                while (length < this.f16732b) {
                                    dArr[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                }
                                return dArr;
                            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                                double[] dArr2 = new double[this.f16732b];
                                while (length < this.f16732b) {
                                    dArr2[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                }
                                return dArr2;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e21) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
                                }
                                return null;
                        }
                    } catch (IOException e22) {
                        e = e22;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e23) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e24) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e24);
                        }
                    }
                    throw th;
                }
            } catch (IOException e25) {
                e = e25;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public int p() {
            return a.f16670X[this.f16731a] * this.f16732b;
        }

        public String toString() {
            return "(" + a.f16669W[this.f16731a] + ", data length:" + this.f16734d.length + ")";
        }

        d(int i10, int i11, long j10, byte[] bArr) {
            this.f16731a = i10;
            this.f16732b = i11;
            this.f16733c = j10;
            this.f16734d = bArr;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f16739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16740b;

        f(double d10) {
            this((long) (d10 * 10000.0d), 10000L);
        }

        public double a() {
            return this.f16739a / this.f16740b;
        }

        public String toString() {
            return this.f16739a + "/" + this.f16740b;
        }

        f(long j10, long j11) {
            if (j11 == 0) {
                this.f16739a = 0L;
                this.f16740b = 1L;
            } else {
                this.f16739a = j10;
                this.f16740b = j11;
            }
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        f16672Z = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f16673a0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f16674b0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f16675c0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f16676d0 = eVarArr5;
        f16677e0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f16678f0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f16679g0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f16680h0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f16681i0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f16682j0 = eVarArr10;
        f16683k0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f16684l0 = new HashMap[eVarArr10.length];
        f16685m0 = new HashMap[eVarArr10.length];
        f16686n0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f16687o0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f16688p0 = charsetForName;
        f16689q0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f16690r0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f16667U = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f16668V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr11 = f16682j0;
            if (i10 >= eVarArr11.length) {
                HashMap<Integer, Integer> map = f16687o0;
                e[] eVarArr12 = f16683k0;
                map.put(Integer.valueOf(eVarArr12[0].f16735a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f16735a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f16735a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f16735a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f16735a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f16735a), 8);
                f16691s0 = Pattern.compile(".*[1-9].*");
                f16692t0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f16693u0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f16695v0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f16684l0[i10] = new HashMap<>();
            f16685m0[i10] = new HashMap<>();
            for (e eVar : eVarArr11[i10]) {
                f16684l0[i10].put(Integer.valueOf(eVar.f16735a), eVar);
                f16685m0[i10].put(eVar.f16736b, eVar);
            }
            i10++;
        }
    }

    public a(File file) throws Throwable {
        e[][] eVarArr = f16682j0;
        this.f16705f = new HashMap[eVarArr.length];
        this.f16706g = new HashSet(eVarArr.length);
        this.f16707h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        B(file.getAbsolutePath());
    }

    private void A(b bVar, HashMap map) throws IOException {
        byte[] bArr;
        d dVar = (d) map.get("StripOffsets");
        d dVar2 = (d) map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrC = androidx.exifinterface.media.b.c(dVar.o(this.f16707h));
        long[] jArrC2 = androidx.exifinterface.media.b.c(dVar2.o(this.f16707h));
        if (jArrC == null || jArrC.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrC2 == null || jArrC2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrC.length != jArrC2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j10 = 0;
        for (long j11 : jArrC2) {
            j10 += j11;
        }
        int i10 = (int) j10;
        byte[] bArr2 = new byte[i10];
        this.f16710k = true;
        this.f16709j = true;
        this.f16708i = true;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < jArrC.length) {
            int i14 = (int) jArrC[i11];
            int i15 = (int) jArrC2[i11];
            if (i11 < jArrC.length - 1) {
                bArr = bArr2;
                if (i14 + i15 != jArrC[i11 + 1]) {
                    this.f16710k = false;
                }
            } else {
                bArr = bArr2;
            }
            int i16 = i14 - i12;
            if (i16 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.A(i16);
                int i17 = i12 + i16;
                byte[] bArr3 = new byte[i15];
                try {
                    bVar.readFully(bArr3);
                    i12 = i17 + i15;
                    byte[] bArr4 = bArr;
                    System.arraycopy(bArr3, 0, bArr4, i13, i15);
                    i13 += i15;
                    i11++;
                    bArr2 = bArr4;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i15 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i16 + " bytes.");
                return;
            }
        }
        this.f16713n = bArr2;
        if (this.f16710k) {
            this.f16711l = (int) jArrC[0];
            this.f16712m = i10;
        }
    }

    private void B(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f16702c = null;
        this.f16700a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (K(fileInputStream2.getFD())) {
                    this.f16701b = fileInputStream2.getFD();
                } else {
                    this.f16701b = null;
                }
                P(fileInputStream2);
                androidx.exifinterface.media.b.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                androidx.exifinterface.media.b.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean C(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f16689q0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr3 = f16689q0;
            if (i10 >= bArr3.length) {
                return true;
            }
            if (bArr2[i10] != bArr3[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean E(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.readFully(bArr2);
                    if (!Arrays.equals(bArr2, f16649C)) {
                        bVar2.close();
                        return false;
                    }
                    if (length == 1) {
                        length = bVar2.readLong();
                        j10 = 16;
                        if (length < 16) {
                            bVar2.close();
                            return false;
                        }
                    } else {
                        j10 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j11 = length - j10;
                    if (j11 < 8) {
                        bVar2.close();
                        return false;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z10 = false;
                    boolean z11 = false;
                    for (long j12 = 0; j12 < j11 / 4; j12++) {
                        try {
                            bVar2.readFully(bArr3);
                            if (j12 != 1) {
                                if (Arrays.equals(bArr3, f16650D)) {
                                    z10 = true;
                                } else if (Arrays.equals(bArr3, f16651E)) {
                                    z11 = true;
                                }
                                if (z10 && z11) {
                                    bVar2.close();
                                    return true;
                                }
                            }
                        } catch (EOFException unused) {
                            bVar2.close();
                            return false;
                        }
                    }
                    bVar2.close();
                } catch (Exception e10) {
                    e = e10;
                    bVar = bVar2;
                    if (f16694v) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean F(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f16648B;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean G(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderS = S(bVar2);
                this.f16707h = byteOrderS;
                bVar2.t(byteOrderS);
                short s10 = bVar2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean H(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f16654H;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean I(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean J(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderS = S(bVar2);
                this.f16707h = byteOrderS;
                bVar2.t(byteOrderS);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean K(FileDescriptor fileDescriptor) {
        try {
            androidx.exifinterface.media.b.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f16694v) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    private boolean L(HashMap map) {
        d dVar;
        int iM;
        d dVar2 = (d) map.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.o(this.f16707h);
            int[] iArr2 = f16698y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f16703d == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((iM = dVar.m(this.f16707h)) == 1 && Arrays.equals(iArr, f16647A)) || (iM == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f16694v) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private static boolean M(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14;
    }

    private boolean N(HashMap map) {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m(this.f16707h) <= 512 && dVar2.m(this.f16707h) <= 512;
    }

    private boolean O(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f16658L;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = f16659M;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f16658L.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0004, B:6:0x0009, B:13:0x001e, B:15:0x0022, B:16:0x0030, B:18:0x0038, B:20:0x0041, B:31:0x0061, B:21:0x0045, B:23:0x004b, B:26:0x0052, B:29:0x005a, B:30:0x005e, B:32:0x006b, B:34:0x0075, B:37:0x007d, B:40:0x0085, B:43:0x008d, B:47:0x009b, B:49:0x009f), top: B:60:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    private void P(InputStream inputStream) {
        boolean z10;
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i10 = 0; i10 < f16682j0.length; i10++) {
            try {
                try {
                    this.f16705f[i10] = new HashMap<>();
                } catch (Throwable th) {
                    a();
                    if (f16694v) {
                        R();
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                z10 = f16694v;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z10) {
                    return;
                }
            } catch (UnsupportedOperationException e11) {
                e = e11;
                z10 = f16694v;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z10) {
                    return;
                }
            }
        }
        if (!this.f16704e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f16703d = n(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (h0(this.f16703d)) {
            g gVar = new g(inputStream);
            if (this.f16704e) {
                u(gVar);
            } else {
                int i11 = this.f16703d;
                if (i11 == 12) {
                    k(gVar);
                } else if (i11 == 7) {
                    o(gVar);
                } else if (i11 == 10) {
                    t(gVar);
                } else {
                    r(gVar);
                }
            }
            gVar.D(this.f16715p);
            g0(gVar);
        } else {
            b bVar = new b(inputStream);
            int i12 = this.f16703d;
            if (i12 == 4) {
                l(bVar, 0, 0);
            } else if (i12 == 13) {
                p(bVar);
            } else if (i12 == 9) {
                q(bVar);
            } else if (i12 == 14) {
                x(bVar);
            }
        }
        a();
        if (!f16694v) {
            return;
        }
        R();
    }

    private void Q(b bVar) throws IOException {
        ByteOrder byteOrderS = S(bVar);
        this.f16707h = byteOrderS;
        bVar.t(byteOrderS);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f16703d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.A(i12);
        }
    }

    private void R() {
        for (int i10 = 0; i10 < this.f16705f.length; i10++) {
            Log.d("ExifInterface", "The size of tag group[" + i10 + "]: " + this.f16705f[i10].size());
            for (Map.Entry<String, d> entry : this.f16705f[i10].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.n(this.f16707h) + "'");
            }
        }
    }

    private ByteOrder S(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            if (f16694v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            if (f16694v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    private void T(byte[] bArr, int i10) throws IOException {
        g gVar = new g(bArr);
        Q(gVar);
        U(gVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0282  */
    /* JADX WARN: Code duplicated, block: B:102:0x0299  */
    /* JADX WARN: Code duplicated, block: B:105:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:112:0x0307  */
    /* JADX WARN: Code duplicated, block: B:121:0x0335  */
    /* JADX WARN: Code duplicated, block: B:145:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:47:0x012f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0137  */
    /* JADX WARN: Code duplicated, block: B:51:0x013d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0156  */
    /* JADX WARN: Code duplicated, block: B:56:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:82:0x0208  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0212  */
    /* JADX WARN: Code duplicated, block: B:86:0x0219  */
    /* JADX WARN: Code duplicated, block: B:89:0x0235  */
    /* JADX WARN: Code duplicated, block: B:99:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0282, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x0299, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x013d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01cf, please report this as an issue */
    private void U(g gVar, int i10) throws IOException {
        e eVar;
        long j10;
        boolean z10;
        long j11;
        int i11;
        e eVar2;
        Integer num;
        long j12;
        int unsignedShort;
        long jP;
        String str;
        int i12;
        this.f16706g.add(Integer.valueOf(gVar.c()));
        short s10 = gVar.readShort();
        if (f16694v) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s10));
        }
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (s11 < s10) {
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i13 = gVar.readInt();
            long jC = ((long) gVar.c()) + 4;
            e eVar3 = f16684l0[i10].get(Integer.valueOf(unsignedShort2));
            boolean z11 = f16694v;
            if (z11) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), eVar3 != null ? eVar3.f16736b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13)));
            }
            if (eVar3 != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f16670X;
                    if (unsignedShort3 < iArr.length) {
                        if (eVar3.a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = eVar3.f16737c;
                            }
                            eVar = eVar3;
                            j10 = ((long) iArr[unsignedShort3]) * ((long) i13);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z11) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i13);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z11) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f16669W[unsignedShort3] + ") is unexpected for tag: " + eVar3.f16736b);
                        }
                    }
                    if (z10) {
                        if (j10 > 4) {
                            i12 = gVar.readInt();
                            if (z11) {
                                Log.d("ExifInterface", "seek to data offset: " + i12);
                            }
                            if (this.f16703d == 7) {
                                eVar2 = eVar;
                                j11 = jC;
                                if ("MakerNote".equals(eVar2.f16736b)) {
                                    this.f16716q = i12;
                                } else if (i10 != 6 && "ThumbnailImage".equals(eVar2.f16736b)) {
                                    this.f16717r = i12;
                                    this.f16718s = i13;
                                    d dVarJ = d.j(6, this.f16707h);
                                    d dVarF = d.f(this.f16717r, this.f16707h);
                                    i11 = i13;
                                    d dVarF2 = d.f(this.f16718s, this.f16707h);
                                    this.f16705f[4].put("Compression", dVarJ);
                                    this.f16705f[4].put("JPEGInterchangeFormat", dVarF);
                                    this.f16705f[4].put("JPEGInterchangeFormatLength", dVarF2);
                                }
                                i11 = i13;
                            } else {
                                j11 = jC;
                                i11 = i13;
                                eVar2 = eVar;
                            }
                            gVar.D(i12);
                        } else {
                            j11 = jC;
                            i11 = i13;
                            eVar2 = eVar;
                        }
                        num = f16687o0.get(Integer.valueOf(unsignedShort2));
                        if (z11) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    jP = gVar.p();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    jP = -1;
                                }
                                if (z11) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jP), eVar2.f16736b));
                                }
                                if (jP > 0 || (gVar.b() != -1 && jP >= gVar.b())) {
                                    if (z11) {
                                        str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                        if (gVar.b() != -1) {
                                            str = str + " (total length: " + gVar.b() + ")";
                                        }
                                        Log.d("ExifInterface", str);
                                    }
                                } else if (!this.f16706g.contains(Integer.valueOf((int) jP))) {
                                    gVar.D(jP);
                                    U(gVar, num.intValue());
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jP + ")");
                                }
                                gVar.D(j11);
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            jP = unsignedShort;
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jP), eVar2.f16736b));
                            }
                            if (jP > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                    if (gVar.b() != -1) {
                                        str = str + " (total length: " + gVar.b() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                if (gVar.b() != -1) {
                                    str = str + " (total length: " + gVar.b() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.D(j11);
                        } else {
                            j12 = j11;
                            int iC = gVar.c() + this.f16715p;
                            byte[] bArr = new byte[(int) j10];
                            gVar.readFully(bArr);
                            d dVar = new d(unsignedShort3, i11, iC, bArr);
                            this.f16705f[i10].put(eVar2.f16736b, dVar);
                            if ("DNGVersion".equals(eVar2.f16736b)) {
                                this.f16703d = 3;
                            }
                            if (((!"Make".equals(eVar2.f16736b) || "Model".equals(eVar2.f16736b)) && dVar.n(this.f16707h).contains("PENTAX")) || ("Compression".equals(eVar2.f16736b) && dVar.m(this.f16707h) == 65535)) {
                                this.f16703d = 8;
                            }
                            if (gVar.c() != j12) {
                                gVar.D(j12);
                            }
                        }
                    } else {
                        gVar.D(jC);
                    }
                    s11 = (short) (s11 + 1);
                    s10 = s10;
                }
                eVar = eVar3;
                if (z11) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j10 = 0;
                z10 = false;
                if (z10) {
                    gVar.D(jC);
                } else {
                    if (j10 > 4) {
                        i12 = gVar.readInt();
                        if (z11) {
                            Log.d("ExifInterface", "seek to data offset: " + i12);
                        }
                        if (this.f16703d == 7) {
                            eVar2 = eVar;
                            j11 = jC;
                            if ("MakerNote".equals(eVar2.f16736b)) {
                                this.f16716q = i12;
                            } else if (i10 != 6) {
                            }
                            i11 = i13;
                        } else {
                            j11 = jC;
                            i11 = i13;
                            eVar2 = eVar;
                        }
                        gVar.D(i12);
                    } else {
                        j11 = jC;
                        i11 = i13;
                        eVar2 = eVar;
                    }
                    num = f16687o0.get(Integer.valueOf(unsignedShort2));
                    if (z11) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                jP = gVar.p();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jP), eVar2.f16736b));
                            }
                            if (jP > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                    if (gVar.b() != -1) {
                                        str = str + " (total length: " + gVar.b() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                if (gVar.b() != -1) {
                                    str = str + " (total length: " + gVar.b() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.D(j11);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        jP = unsignedShort;
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jP), eVar2.f16736b));
                        }
                        if (jP > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                if (gVar.b() != -1) {
                                    str = str + " (total length: " + gVar.b() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jP;
                            if (gVar.b() != -1) {
                                str = str + " (total length: " + gVar.b() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.D(j11);
                    } else {
                        j12 = j11;
                        int iC2 = gVar.c() + this.f16715p;
                        byte[] bArr2 = new byte[(int) j10];
                        gVar.readFully(bArr2);
                        d dVar2 = new d(unsignedShort3, i11, iC2, bArr2);
                        this.f16705f[i10].put(eVar2.f16736b, dVar2);
                        if ("DNGVersion".equals(eVar2.f16736b)) {
                            this.f16703d = 3;
                        }
                        if (!"Make".equals(eVar2.f16736b)) {
                        }
                        this.f16703d = 8;
                        if (gVar.c() != j12) {
                            gVar.D(j12);
                        }
                    }
                }
                s11 = (short) (s11 + 1);
                s10 = s10;
            } else if (z11) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            eVar = eVar3;
            j10 = 0;
            z10 = false;
            if (z10) {
                gVar.D(jC);
            } else {
                if (j10 > 4) {
                    i12 = gVar.readInt();
                    if (z11) {
                        Log.d("ExifInterface", "seek to data offset: " + i12);
                    }
                    if (this.f16703d == 7) {
                        eVar2 = eVar;
                        j11 = jC;
                        if ("MakerNote".equals(eVar2.f16736b)) {
                            this.f16716q = i12;
                        } else if (i10 != 6) {
                        }
                        i11 = i13;
                    } else {
                        j11 = jC;
                        i11 = i13;
                        eVar2 = eVar;
                    }
                    gVar.D(i12);
                } else {
                    j11 = jC;
                    i11 = i13;
                    eVar2 = eVar;
                }
                num = f16687o0.get(Integer.valueOf(unsignedShort2));
                if (z11) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            jP = gVar.p();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jP), eVar2.f16736b));
                        }
                        if (jP > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jP;
                                if (gVar.b() != -1) {
                                    str = str + " (total length: " + gVar.b() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jP;
                            if (gVar.b() != -1) {
                                str = str + " (total length: " + gVar.b() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.D(j11);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    jP = unsignedShort;
                    if (z11) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jP), eVar2.f16736b));
                    }
                    if (jP > 0) {
                        if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jP;
                            if (gVar.b() != -1) {
                                str = str + " (total length: " + gVar.b() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                    } else if (z11) {
                        str = "Skip jump into the IFD since its offset is invalid: " + jP;
                        if (gVar.b() != -1) {
                            str = str + " (total length: " + gVar.b() + ")";
                        }
                        Log.d("ExifInterface", str);
                    }
                    gVar.D(j11);
                } else {
                    j12 = j11;
                    int iC3 = gVar.c() + this.f16715p;
                    byte[] bArr3 = new byte[(int) j10];
                    gVar.readFully(bArr3);
                    d dVar3 = new d(unsignedShort3, i11, iC3, bArr3);
                    this.f16705f[i10].put(eVar2.f16736b, dVar3);
                    if ("DNGVersion".equals(eVar2.f16736b)) {
                        this.f16703d = 3;
                    }
                    if (!"Make".equals(eVar2.f16736b)) {
                    }
                    this.f16703d = 8;
                    if (gVar.c() != j12) {
                        gVar.D(j12);
                    }
                }
            }
            s11 = (short) (s11 + 1);
            s10 = s10;
        }
        int i14 = gVar.readInt();
        boolean z12 = f16694v;
        if (z12) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j13 = i14;
        if (j13 <= 0) {
            if (z12) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (this.f16706g.contains(Integer.valueOf(i14))) {
            if (z12) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        gVar.D(j13);
        if (this.f16705f[4].isEmpty()) {
            U(gVar, 4);
        } else if (this.f16705f[5].isEmpty()) {
            U(gVar, 5);
        }
    }

    private void V(String str) {
        for (int i10 = 0; i10 < f16682j0.length; i10++) {
            this.f16705f[i10].remove(str);
        }
    }

    private void W(int i10, String str, String str2) {
        if (this.f16705f[i10].isEmpty() || this.f16705f[i10].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f16705f[i10];
        map.put(str2, map.get(str));
        this.f16705f[i10].remove(str);
    }

    private void X(g gVar, int i10) throws Throwable {
        d dVar = this.f16705f[i10].get("ImageLength");
        d dVar2 = this.f16705f[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f16705f[i10].get("JPEGInterchangeFormat");
            d dVar4 = this.f16705f[i10].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM = dVar3.m(this.f16707h);
            int iM2 = dVar3.m(this.f16707h);
            gVar.D(iM);
            byte[] bArr = new byte[iM2];
            gVar.readFully(bArr);
            l(new b(bArr), iM, i10);
        }
    }

    private void Z(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f16694v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.c(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.c(-40);
        d dVarRemove = (g("Xmp") == null || !this.f16720u) ? null : this.f16705f[0].remove("Xmp");
        cVar.c(-1);
        cVar.c(-31);
        l0(cVar);
        if (dVarRemove != null) {
            this.f16705f[0].put("Xmp", dVarRemove);
        }
        byte[] bArr = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b10 = bVar.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.c(-1);
                cVar.c(b10);
                androidx.exifinterface.media.b.d(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.c(-1);
                cVar.c(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.D(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr, 0, Math.min(i10, 4096));
                    if (i11 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i11);
                    i10 -= i11;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int i12 = unsignedShort2 - 2;
                if (i12 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i12 >= 6) {
                    bVar.readFully(bArr2);
                    if (Arrays.equals(bArr2, f16689q0)) {
                        bVar.A(unsignedShort2 - 8);
                    }
                }
                cVar.c(-1);
                cVar.c(b10);
                cVar.D(unsignedShort2);
                if (i12 >= 6) {
                    i12 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i12 > 0) {
                    int i13 = bVar.read(bArr, 0, Math.min(i12, 4096));
                    if (i13 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i13);
                    i12 -= i13;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void a() {
        String strG = g("DateTimeOriginal");
        if (strG != null && g("DateTime") == null) {
            this.f16705f[0].put("DateTime", d.e(strG));
        }
        if (g("ImageWidth") == null) {
            this.f16705f[0].put("ImageWidth", d.f(0L, this.f16707h));
        }
        if (g("ImageLength") == null) {
            this.f16705f[0].put("ImageLength", d.f(0L, this.f16707h));
        }
        if (g("Orientation") == null) {
            this.f16705f[0].put("Orientation", d.f(0L, this.f16707h));
        }
        if (g("LightSource") == null) {
            this.f16705f[1].put("LightSource", d.f(0L, this.f16707h));
        }
    }

    private void a0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (f16694v) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = f16654H;
        androidx.exifinterface.media.b.e(bVar, cVar, bArr.length);
        int i10 = this.f16715p;
        if (i10 == 0) {
            int i11 = bVar.readInt();
            cVar.p(i11);
            androidx.exifinterface.media.b.e(bVar, cVar, i11 + 8);
        } else {
            androidx.exifinterface.media.b.e(bVar, cVar, (i10 - bArr.length) - 8);
            bVar.A(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                l0(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.f16729q).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.p((int) crc32.getValue());
                androidx.exifinterface.media.b.b(byteArrayOutputStream2);
                androidx.exifinterface.media.b.d(bVar, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                androidx.exifinterface.media.b.b(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String b(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        return j10 + "/1," + j11 + "/1," + Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    private void b0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i10;
        int i11;
        int i12;
        boolean z10;
        if (f16694v) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = f16658L;
        androidx.exifinterface.media.b.e(bVar, cVar, bArr.length);
        byte[] bArr2 = f16659M;
        bVar.A(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i13 = this.f16715p;
                    if (i13 != 0) {
                        androidx.exifinterface.media.b.e(bVar, cVar2, (i13 - ((bArr.length + 4) + bArr2.length)) - 8);
                        bVar.A(4);
                        int i14 = bVar.readInt();
                        if (i14 % 2 != 0) {
                            i14++;
                        }
                        bVar.A(i14);
                        l0(cVar2);
                    } else {
                        byte[] bArr3 = new byte[4];
                        bVar.readFully(bArr3);
                        byte[] bArr4 = f16662P;
                        boolean z11 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i15 = bVar.readInt();
                            byte[] bArr5 = new byte[i15 % 2 == 1 ? i15 + 1 : i15];
                            bVar.readFully(bArr5);
                            byte b10 = (byte) (8 | bArr5[0]);
                            bArr5[0] = b10;
                            boolean z12 = ((b10 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.p(i15);
                            cVar2.write(bArr5);
                            if (z12) {
                                d(bVar, cVar2, f16665S, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        bVar.readFully(bArr6);
                                        z10 = !Arrays.equals(bArr6, f16666T);
                                    } catch (EOFException unused) {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        break;
                                    } else {
                                        e(bVar, cVar2, bArr6);
                                    }
                                }
                                l0(cVar2);
                            } else {
                                d(bVar, cVar2, f16664R, f16663Q);
                                l0(cVar2);
                            }
                        } else {
                            byte[] bArr7 = f16664R;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, f16663Q)) {
                                int i16 = bVar.readInt();
                                int i17 = i16 % 2 == 1 ? i16 + 1 : i16;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    bVar.readFully(bArr9);
                                    if (!Arrays.equals(f16661O, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    int i18 = bVar.readInt();
                                    i12 = (i18 << 2) >> 18;
                                    i17 -= 10;
                                    i10 = (i18 << 18) >> 18;
                                    i11 = i18;
                                    z11 = false;
                                } else if (!Arrays.equals(bArr3, f16663Q)) {
                                    i10 = 0;
                                    z11 = false;
                                    i11 = 0;
                                    i12 = 0;
                                } else {
                                    if (bVar.readByte() != 47) {
                                        throw new IOException("Error checking VP8L signature");
                                    }
                                    i11 = bVar.readInt();
                                    i10 = (i11 & 16383) + 1;
                                    i12 = ((i11 & 268419072) >>> 14) + 1;
                                    if ((i11 & 268435456) == 0) {
                                        z11 = false;
                                    }
                                    i17 -= 5;
                                }
                                cVar2.write(bArr4);
                                cVar2.p(10);
                                byte[] bArr10 = new byte[10];
                                if (z11) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i19 = i10 - 1;
                                int i20 = i12 - 1;
                                bArr10[4] = (byte) i19;
                                bArr10[5] = (byte) (i19 >> 8);
                                bArr10[6] = (byte) (i19 >> 16);
                                bArr10[7] = (byte) i20;
                                bArr10[8] = (byte) (i20 >> 8);
                                bArr10[9] = (byte) (i20 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.p(i16);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(f16661O);
                                    cVar2.p(i11);
                                } else if (Arrays.equals(bArr3, f16663Q)) {
                                    cVar2.write(47);
                                    cVar2.p(i11);
                                }
                                androidx.exifinterface.media.b.e(bVar, cVar2, i17);
                                l0(cVar2);
                            }
                        }
                    }
                    androidx.exifinterface.media.b.d(bVar, cVar2);
                    int size = byteArrayOutputStream2.size();
                    byte[] bArr11 = f16659M;
                    cVar.p(size + bArr11.length);
                    cVar.write(bArr11);
                    byteArrayOutputStream2.writeTo(cVar);
                    androidx.exifinterface.media.b.b(byteArrayOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    androidx.exifinterface.media.b.b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static double c(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = d10 + (d11 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private void d(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            bVar.readFully(bArr3);
            e(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void e(b bVar, c cVar, byte[] bArr) throws IOException {
        int i10 = bVar.readInt();
        cVar.write(bArr);
        cVar.p(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        androidx.exifinterface.media.b.e(bVar, cVar, i10);
    }

    private void g0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f16705f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.f16714o = 6;
            z(bVar, map);
            return;
        }
        int iM = dVar.m(this.f16707h);
        this.f16714o = iM;
        if (iM != 1) {
            if (iM == 6) {
                z(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (L(map)) {
            A(bVar, map);
        }
    }

    private static boolean h0(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    private void i0(int i10, int i11) throws Throwable {
        if (this.f16705f[i10].isEmpty() || this.f16705f[i11].isEmpty()) {
            if (f16694v) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = this.f16705f[i10].get("ImageLength");
        d dVar2 = this.f16705f[i10].get("ImageWidth");
        d dVar3 = this.f16705f[i11].get("ImageLength");
        d dVar4 = this.f16705f[i11].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (f16694v) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (f16694v) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM = dVar.m(this.f16707h);
        int iM2 = dVar2.m(this.f16707h);
        int iM3 = dVar3.m(this.f16707h);
        int iM4 = dVar4.m(this.f16707h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f16705f;
        HashMap<String, d> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    private d j(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f16694v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f16682j0.length; i10++) {
            d dVar = this.f16705f[i10].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    private void j0(g gVar, int i10) throws Throwable {
        d dVarJ;
        d dVarJ2;
        d dVar = this.f16705f[i10].get("DefaultCropSize");
        d dVar2 = this.f16705f[i10].get("SensorTopBorder");
        d dVar3 = this.f16705f[i10].get("SensorLeftBorder");
        d dVar4 = this.f16705f[i10].get("SensorBottomBorder");
        d dVar5 = this.f16705f[i10].get("SensorRightBorder");
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                X(gVar, i10);
                return;
            }
            int iM = dVar2.m(this.f16707h);
            int iM2 = dVar4.m(this.f16707h);
            int iM3 = dVar5.m(this.f16707h);
            int iM4 = dVar3.m(this.f16707h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            d dVarJ3 = d.j(iM2 - iM, this.f16707h);
            d dVarJ4 = d.j(iM3 - iM4, this.f16707h);
            this.f16705f[i10].put("ImageLength", dVarJ3);
            this.f16705f[i10].put("ImageWidth", dVarJ4);
            return;
        }
        if (dVar.f16731a == 5) {
            f[] fVarArr = (f[]) dVar.o(this.f16707h);
            if (fVarArr == null || fVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                return;
            }
            dVarJ = d.h(fVarArr[0], this.f16707h);
            dVarJ2 = d.h(fVarArr[1], this.f16707h);
        } else {
            int[] iArr = (int[]) dVar.o(this.f16707h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarJ = d.j(iArr[0], this.f16707h);
            dVarJ2 = d.j(iArr[1], this.f16707h);
        }
        this.f16705f[i10].put("ImageWidth", dVarJ);
        this.f16705f[i10].put("ImageLength", dVarJ2);
    }

    private void k(g gVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                androidx.exifinterface.media.b.C0220b.a(mediaMetadataRetriever, new C0219a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f16705f[0].put("ImageWidth", d.j(Integer.parseInt(strExtractMetadata), this.f16707h));
                }
                if (strExtractMetadata2 != null) {
                    this.f16705f[0].put("ImageLength", d.j(Integer.parseInt(strExtractMetadata2), this.f16707h));
                }
                if (strExtractMetadata3 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata3);
                    if (i11 == 90) {
                        i10 = 6;
                    } else if (i11 != 180) {
                        i10 = i11 != 270 ? 1 : 8;
                    } else {
                        i10 = 3;
                    }
                    this.f16705f[0].put("Orientation", d.j(i10, this.f16707h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.D(i12);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, f16689q0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    gVar.readFully(bArr2);
                    this.f16715p = i14;
                    T(bArr2, 0);
                }
                if (f16694v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    private void k0() throws Throwable {
        i0(0, 5);
        i0(0, 4);
        i0(5, 4);
        d dVar = this.f16705f[1].get("PixelXDimension");
        d dVar2 = this.f16705f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f16705f[0].put("ImageWidth", dVar);
            this.f16705f[0].put("ImageLength", dVar2);
        }
        if (this.f16705f[4].isEmpty() && N(this.f16705f[5])) {
            HashMap<String, d>[] mapArr = this.f16705f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!N(this.f16705f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        W(0, "ThumbnailOrientation", "Orientation");
        W(0, "ThumbnailImageLength", "ImageLength");
        W(0, "ThumbnailImageWidth", "ImageWidth");
        W(5, "ThumbnailOrientation", "Orientation");
        W(5, "ThumbnailImageLength", "ImageLength");
        W(5, "ThumbnailImageWidth", "ImageWidth");
        W(4, "Orientation", "ThumbnailOrientation");
        W(4, "ImageLength", "ThumbnailImageLength");
        W(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0170 A[LOOP:0: B:10:0x0037->B:59:0x0170, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177 A[SYNTHETIC] */
    private void l(b bVar, int i10, int i11) throws Throwable {
        if (f16694v) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + bVar);
        }
        bVar.t(ByteOrder.BIG_ENDIAN);
        byte b10 = bVar.readByte();
        byte b11 = -1;
        if (b10 != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(b10 & 255));
        }
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(b10 & 255));
        }
        int i12 = 2;
        while (true) {
            byte b12 = bVar.readByte();
            if (b12 != b11) {
                throw new IOException("Invalid marker:" + Integer.toHexString(b12 & 255));
            }
            byte b13 = bVar.readByte();
            boolean z10 = f16694v;
            if (z10) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(b13 & 255));
            }
            if (b13 == -39 || b13 == -38) {
                bVar.t(this.f16707h);
                return;
            }
            int unsignedShort = bVar.readUnsignedShort();
            int i13 = unsignedShort - 2;
            int i14 = i12 + 4;
            if (z10) {
                Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(b13 & 255) + " (length: " + unsignedShort + ")");
            }
            String str = "Invalid length";
            if (i13 < 0) {
                throw new IOException("Invalid length");
            }
            if (b13 != -31) {
                if (b13 != -2) {
                    switch (b13) {
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                        default:
                            switch (b13) {
                                case -59:
                                case -58:
                                case -57:
                                    break;
                                default:
                                    switch (b13) {
                                        case -55:
                                        case -54:
                                        case -53:
                                            break;
                                        default:
                                            switch (b13) {
                                                case -51:
                                                case -50:
                                                case -49:
                                                    break;
                                                default:
                                                    str = "Invalid length";
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    bVar.A(1);
                    this.f16705f[i11].put(i11 != 4 ? "ImageLength" : "ThumbnailImageLength", d.f(bVar.readUnsignedShort(), this.f16707h));
                    this.f16705f[i11].put(i11 != 4 ? "ImageWidth" : "ThumbnailImageWidth", d.f(bVar.readUnsignedShort(), this.f16707h));
                    i13 = unsignedShort - 7;
                    str = "Invalid length";
                } else {
                    byte[] bArr = new byte[i13];
                    bVar.readFully(bArr);
                    if (g("UserComment") == null) {
                        this.f16705f[1].put("UserComment", d.e(new String(bArr, f16688p0)));
                    }
                    str = "Invalid length";
                }
                if (i13 >= 0) {
                    throw new IOException(str);
                }
                bVar.A(i13);
                i12 = i14 + i13;
                b11 = -1;
            } else {
                byte[] bArr2 = new byte[i13];
                bVar.readFully(bArr2);
                int i15 = i14 + i13;
                byte[] bArr3 = f16689q0;
                if (androidx.exifinterface.media.b.f(bArr2, bArr3)) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i13);
                    this.f16715p = i10 + i14 + bArr3.length;
                    T(bArrCopyOfRange, i11);
                    g0(new b(bArrCopyOfRange));
                } else {
                    byte[] bArr4 = f16690r0;
                    if (androidx.exifinterface.media.b.f(bArr2, bArr4)) {
                        int length = i14 + bArr4.length;
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i13);
                        if (g("Xmp") == null) {
                            this.f16705f[0].put("Xmp", new d(1, bArrCopyOfRange2.length, length, bArrCopyOfRange2));
                            this.f16720u = true;
                        }
                    }
                    i14 = i15;
                }
                i14 = i15;
            }
            i13 = 0;
            if (i13 >= 0) {
                throw new IOException(str);
            }
            bVar.A(i13);
            i12 = i14 + i13;
            b11 = -1;
        }
    }

    private int l0(c cVar) throws IOException {
        e[][] eVarArr = f16682j0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f16683k0) {
            V(eVar.f16736b);
        }
        if (this.f16708i) {
            if (this.f16709j) {
                V("StripOffsets");
                V("StripByteCounts");
            } else {
                V("JPEGInterchangeFormat");
                V("JPEGInterchangeFormatLength");
            }
        }
        for (int i10 = 0; i10 < f16682j0.length; i10++) {
            for (Object obj : this.f16705f[i10].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f16705f[i10].remove(entry.getKey());
                }
            }
        }
        if (!this.f16705f[1].isEmpty()) {
            this.f16705f[0].put(f16683k0[1].f16736b, d.f(0L, this.f16707h));
        }
        if (!this.f16705f[2].isEmpty()) {
            this.f16705f[0].put(f16683k0[2].f16736b, d.f(0L, this.f16707h));
        }
        if (!this.f16705f[3].isEmpty()) {
            this.f16705f[1].put(f16683k0[3].f16736b, d.f(0L, this.f16707h));
        }
        if (this.f16708i) {
            if (this.f16709j) {
                this.f16705f[4].put("StripOffsets", d.j(0, this.f16707h));
                this.f16705f[4].put("StripByteCounts", d.j(this.f16712m, this.f16707h));
            } else {
                this.f16705f[4].put("JPEGInterchangeFormat", d.f(0L, this.f16707h));
                this.f16705f[4].put("JPEGInterchangeFormatLength", d.f(this.f16712m, this.f16707h));
            }
        }
        for (int i11 = 0; i11 < f16682j0.length; i11++) {
            Iterator<Map.Entry<String, d>> it = this.f16705f[i11].entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iP = it.next().getValue().p();
                if (iP > 4) {
                    i12 += iP;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < f16682j0.length; i13++) {
            if (!this.f16705f[i13].isEmpty()) {
                iArr[i13] = size;
                size += (this.f16705f[i13].size() * 12) + 6 + iArr2[i13];
            }
        }
        if (this.f16708i) {
            if (this.f16709j) {
                this.f16705f[4].put("StripOffsets", d.j(size, this.f16707h));
            } else {
                this.f16705f[4].put("JPEGInterchangeFormat", d.f(size, this.f16707h));
            }
            this.f16711l = size;
            size += this.f16712m;
        }
        if (this.f16703d == 4) {
            size += 8;
        }
        if (f16694v) {
            for (int i14 = 0; i14 < f16682j0.length; i14++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i14), Integer.valueOf(iArr[i14]), Integer.valueOf(this.f16705f[i14].size()), Integer.valueOf(iArr2[i14]), Integer.valueOf(size)));
            }
        }
        if (!this.f16705f[1].isEmpty()) {
            this.f16705f[0].put(f16683k0[1].f16736b, d.f(iArr[1], this.f16707h));
        }
        if (!this.f16705f[2].isEmpty()) {
            this.f16705f[0].put(f16683k0[2].f16736b, d.f(iArr[2], this.f16707h));
        }
        if (!this.f16705f[3].isEmpty()) {
            this.f16705f[1].put(f16683k0[3].f16736b, d.f(iArr[3], this.f16707h));
        }
        int i15 = this.f16703d;
        if (i15 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.D(size);
            cVar.write(f16689q0);
        } else if (i15 == 13) {
            cVar.p(size);
            cVar.write(f16655I);
        } else if (i15 == 14) {
            cVar.write(f16660N);
            cVar.p(size);
        }
        cVar.t(this.f16707h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.b(this.f16707h);
        cVar.D(42);
        cVar.A(8L);
        for (int i16 = 0; i16 < f16682j0.length; i16++) {
            if (!this.f16705f[i16].isEmpty()) {
                cVar.D(this.f16705f[i16].size());
                int size2 = iArr[i16] + 2 + (this.f16705f[i16].size() * 12) + 4;
                for (Map.Entry<String, d> entry2 : this.f16705f[i16].entrySet()) {
                    int i17 = f16685m0[i16].get(entry2.getKey()).f16735a;
                    d value = entry2.getValue();
                    int iP2 = value.p();
                    cVar.D(i17);
                    cVar.D(value.f16731a);
                    cVar.p(value.f16732b);
                    if (iP2 > 4) {
                        cVar.A(size2);
                        size2 += iP2;
                    } else {
                        cVar.write(value.f16734d);
                        if (iP2 < 4) {
                            while (iP2 < 4) {
                                cVar.c(0);
                                iP2++;
                            }
                        }
                    }
                }
                if (i16 != 0 || this.f16705f[4].isEmpty()) {
                    cVar.A(0L);
                } else {
                    cVar.A(iArr[4]);
                }
                Iterator<Map.Entry<String, d>> it2 = this.f16705f[i16].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f16734d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f16708i) {
            cVar.write(w());
        }
        if (this.f16703d == 14 && size % 2 == 1) {
            cVar.c(0);
        }
        cVar.b(ByteOrder.BIG_ENDIAN);
        return size;
    }

    private int n(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (F(bArr)) {
            return 4;
        }
        if (I(bArr)) {
            return 9;
        }
        if (E(bArr)) {
            return 12;
        }
        if (G(bArr)) {
            return 7;
        }
        if (J(bArr)) {
            return 10;
        }
        if (H(bArr)) {
            return 13;
        }
        return O(bArr) ? 14 : 0;
    }

    private void o(g gVar) throws Throwable {
        int i10;
        int i11;
        r(gVar);
        d dVar = this.f16705f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f16734d);
            gVar2.t(this.f16707h);
            byte[] bArr = f16652F;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.D(0L);
            byte[] bArr3 = f16653G;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.D(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.D(12L);
            }
            U(gVar2, 6);
            d dVar2 = this.f16705f[7].get("PreviewImageStart");
            d dVar3 = this.f16705f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f16705f[5].put("JPEGInterchangeFormat", dVar2);
                this.f16705f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f16705f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.o(this.f16707h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarJ = d.j(i14, this.f16707h);
                d dVarJ2 = d.j(i15, this.f16707h);
                this.f16705f[0].put("ImageWidth", dVarJ);
                this.f16705f[0].put("ImageLength", dVarJ2);
            }
        }
    }

    private void p(b bVar) throws Throwable {
        if (f16694v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.t(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f16654H;
        bVar.A(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, f16656J)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f16657K)) {
                    return;
                }
                if (Arrays.equals(bArr2, f16655I)) {
                    byte[] bArr3 = new byte[i10];
                    bVar.readFully(bArr3);
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f16715p = i11;
                        T(bArr3, 0);
                        k0();
                        g0(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.A(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void q(b bVar) throws Throwable {
        boolean z10 = f16694v;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.A(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.A(i10 - bVar.c());
        bVar.readFully(bArr4);
        l(new b(bArr4), i10, 5);
        bVar.A(i12 - bVar.c());
        bVar.t(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i13);
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f16677e0.f16735a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                d dVarJ = d.j(s10, this.f16707h);
                d dVarJ2 = d.j(s11, this.f16707h);
                this.f16705f[0].put("ImageLength", dVarJ);
                this.f16705f[0].put("ImageWidth", dVarJ2);
                if (f16694v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.A(unsignedShort2);
        }
    }

    private void r(g gVar) throws Throwable {
        d dVar;
        Q(gVar);
        U(gVar, 0);
        j0(gVar, 0);
        j0(gVar, 5);
        j0(gVar, 4);
        k0();
        if (this.f16703d != 8 || (dVar = this.f16705f[1].get("MakerNote")) == null) {
            return;
        }
        g gVar2 = new g(dVar.f16734d);
        gVar2.t(this.f16707h);
        gVar2.A(6);
        U(gVar2, 9);
        d dVar2 = this.f16705f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f16705f[1].put("ColorSpace", dVar2);
        }
    }

    private void t(g gVar) throws Throwable {
        if (f16694v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        r(gVar);
        d dVar = this.f16705f[0].get("JpgFromRaw");
        if (dVar != null) {
            l(new b(dVar.f16734d), (int) dVar.f16733c, 5);
        }
        d dVar2 = this.f16705f[0].get("ISO");
        d dVar3 = this.f16705f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f16705f[1].put("PhotographicSensitivity", dVar2);
    }

    private void u(g gVar) throws IOException {
        byte[] bArr = f16689q0;
        gVar.A(bArr.length);
        byte[] bArr2 = new byte[gVar.available()];
        gVar.readFully(bArr2);
        this.f16715p = bArr.length;
        T(bArr2, 0);
    }

    private void x(b bVar) throws Throwable {
        if (f16694v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.t(ByteOrder.LITTLE_ENDIAN);
        bVar.A(f16658L.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f16659M;
        bVar.A(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f16660N, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    bVar.readFully(bArr3);
                    this.f16715p = i12;
                    T(bArr3, 0);
                    g0(new b(bArr3));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.A(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> y(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairY = y(strArrSplit[0]);
            if (((Integer) pairY.first).intValue() == 2) {
                return pairY;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairY2 = y(strArrSplit[i10]);
                int iIntValue = (((Integer) pairY2.first).equals(pairY.first) || ((Integer) pairY2.second).equals(pairY.first)) ? ((Integer) pairY.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairY.second).intValue() == -1 || !(((Integer) pairY2.first).equals(pairY.second) || ((Integer) pairY2.second).equals(pairY.second))) ? -1 : ((Integer) pairY.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairY;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > 65535) {
                        return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void z(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM = dVar.m(this.f16707h);
        int iM2 = dVar2.m(this.f16707h);
        if (this.f16703d == 7) {
            iM += this.f16716q;
        }
        if (iM > 0 && iM2 > 0) {
            this.f16708i = true;
            if (this.f16700a == null && this.f16702c == null && this.f16701b == null) {
                byte[] bArr = new byte[iM2];
                bVar.A(iM);
                bVar.readFully(bArr);
                this.f16713n = bArr;
            }
            this.f16711l = iM;
            this.f16712m = iM2;
        }
        if (f16694v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iM2);
        }
    }

    public boolean D() {
        int i10 = i("Orientation", 1);
        return i10 == 2 || i10 == 7 || i10 == 4 || i10 == 5;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x0101, Exception -> 0x0104, TryCatch #20 {Exception -> 0x0104, all -> 0x0101, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x0106), top: B:120:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0106 A[Catch: all -> 0x0101, Exception -> 0x0104, TryCatch #20 {Exception -> 0x0104, all -> 0x0101, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x0106), top: B:120:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    public void Y() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream2;
        Exception e10;
        FileOutputStream fileOutputStream4;
        if (!M(this.f16703d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.f16701b == null && this.f16700a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f16708i && this.f16709j && !this.f16710k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        this.f16719t = true;
        this.f16713n = v();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f16700a != null) {
                fileInputStream = new FileInputStream(this.f16700a);
            } else {
                androidx.exifinterface.media.b.a.c(this.f16701b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f16701b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    androidx.exifinterface.media.b.d(fileInputStream, fileOutputStream);
                    androidx.exifinterface.media.b.b(fileInputStream);
                    androidx.exifinterface.media.b.b(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.f16700a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.f16700a);
                                    } else {
                                        androidx.exifinterface.media.b.a.c(this.f16701b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.f16701b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i10 = this.f16703d;
                                                if (i10 == 4) {
                                                    Z(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 13) {
                                                    a0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 14) {
                                                    b0(bufferedInputStream, bufferedOutputStream);
                                                }
                                                androidx.exifinterface.media.b.b(bufferedInputStream);
                                                androidx.exifinterface.media.b.b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f16713n = null;
                                            } catch (Exception e11) {
                                                exc = e11;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.f16700a == null) {
                                                            androidx.exifinterface.media.b.a.c(this.f16701b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream4 = new FileOutputStream(this.f16701b);
                                                        } else {
                                                            fileOutputStream4 = new FileOutputStream(this.f16700a);
                                                        }
                                                        fileOutputStream3 = fileOutputStream4;
                                                        androidx.exifinterface.media.b.d(fileInputStream2, fileOutputStream3);
                                                        androidx.exifinterface.media.b.b(fileInputStream2);
                                                        androidx.exifinterface.media.b.b(fileOutputStream3);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e12) {
                                                        e10 = e12;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e10);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            inputStream = fileInputStream2;
                                                            androidx.exifinterface.media.b.b(inputStream);
                                                            androidx.exifinterface.media.b.b(fileOutputStream3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream = fileInputStream2;
                                                        androidx.exifinterface.media.b.b(inputStream);
                                                        androidx.exifinterface.media.b.b(fileOutputStream3);
                                                        throw th;
                                                    }
                                                } catch (Exception e13) {
                                                    fileInputStream2 = inputStream;
                                                    e10 = e13;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    androidx.exifinterface.media.b.b(inputStream);
                                                    androidx.exifinterface.media.b.b(fileOutputStream3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e14) {
                                            inputStream = fileInputStream3;
                                            exc = e14;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = bufferedInputStream;
                                            androidx.exifinterface.media.b.b(inputStream);
                                            androidx.exifinterface.media.b.b(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        inputStream = fileInputStream3;
                                        exc = e15;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    fileOutputStream2 = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream3 = fileOutputStream2;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.f16700a == null) {
                                        androidx.exifinterface.media.b.a.c(this.f16701b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream4 = new FileOutputStream(this.f16701b);
                                    } else {
                                        fileOutputStream4 = new FileOutputStream(this.f16700a);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                    androidx.exifinterface.media.b.d(fileInputStream2, fileOutputStream3);
                                    androidx.exifinterface.media.b.b(fileInputStream2);
                                    androidx.exifinterface.media.b.b(fileOutputStream3);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                androidx.exifinterface.media.b.b(inputStream);
                                androidx.exifinterface.media.b.b(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e18) {
                    e = e18;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th7) {
                        th = th7;
                        androidx.exifinterface.media.b.b(inputStream);
                        androidx.exifinterface.media.b.b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = fileInputStream;
                    androidx.exifinterface.media.b.b(inputStream);
                    androidx.exifinterface.media.b.b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
            } catch (Throwable th9) {
                th = th9;
                fileOutputStream = null;
            }
        } catch (Exception e20) {
            e = e20;
            fileOutputStream = null;
        } catch (Throwable th10) {
            th = th10;
            fileOutputStream = null;
        }
    }

    public void c0(double d10) {
        String str = d10 >= 0.0d ? "0" : "1";
        d0("GPSAltitude", new f(Math.abs(d10)).toString());
        d0("GPSAltitudeRef", str);
    }

    public void d0(String str, String str2) {
        e eVar;
        int i10;
        int i11;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = f16693u0.matcher(strReplaceAll).find();
            boolean zFind2 = f16695v0.matcher(strReplaceAll).find();
            if (str2.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            if (f16694v) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str3 = "PhotographicSensitivity";
        }
        int i12 = 2;
        int i13 = 1;
        if (strReplaceAll != null && f16686n0.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f16692t0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new f(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i14 = 0;
        int i15 = 0;
        while (i15 < f16682j0.length) {
            if ((i15 != 4 || this.f16708i) && (eVar = f16685m0[i15].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairY = y(strReplaceAll);
                    int i16 = -1;
                    if (eVar.f16737c == ((Integer) pairY.first).intValue() || eVar.f16737c == ((Integer) pairY.second).intValue()) {
                        i10 = eVar.f16737c;
                    } else {
                        int i17 = eVar.f16738d;
                        if (i17 == -1 || !(i17 == ((Integer) pairY.first).intValue() || eVar.f16738d == ((Integer) pairY.second).intValue())) {
                            int i18 = eVar.f16737c;
                            if (i18 == i13 || i18 == 7 || i18 == i12) {
                                i10 = i18;
                            } else if (f16694v) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Given tag (");
                                sb2.append(str3);
                                sb2.append(") value didn't match with one of expected formats: ");
                                String[] strArr = f16669W;
                                sb2.append(strArr[eVar.f16737c]);
                                sb2.append(eVar.f16738d == -1 ? "" : ", " + strArr[eVar.f16738d]);
                                sb2.append(" (guess: ");
                                sb2.append(strArr[((Integer) pairY.first).intValue()]);
                                sb2.append(((Integer) pairY.second).intValue() != -1 ? ", " + strArr[((Integer) pairY.second).intValue()] : "");
                                sb2.append(")");
                                Log.d("ExifInterface", sb2.toString());
                            }
                        } else {
                            i10 = eVar.f16738d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            i11 = i13;
                            this.f16705f[i15].put(str3, d.a(strReplaceAll));
                            break;
                        case 2:
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            i11 = i13;
                            this.f16705f[i15].put(str3, d.e(strReplaceAll));
                            break;
                        case 3:
                            i11 = i13;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i19 = 0; i19 < strArrSplit.length; i19++) {
                                iArr[i19] = Integer.parseInt(strArrSplit[i19]);
                            }
                            this.f16705f[i15].put(str3, d.k(iArr, this.f16707h));
                            break;
                        case 4:
                            i11 = i13;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i20 = 0; i20 < strArrSplit2.length; i20++) {
                                jArr[i20] = Long.parseLong(strArrSplit2[i20]);
                            }
                            this.f16705f[i15].put(str3, d.g(jArr, this.f16707h));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            int i21 = 0;
                            while (i21 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i21].split("/", i16);
                                fVarArr[i21] = new f((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                i21++;
                                i16 = -1;
                            }
                            i11 = 1;
                            this.f16705f[i15].put(str3, d.i(fVarArr, this.f16707h));
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                        default:
                            if (f16694v) {
                                Log.d("ExifInterface", "Data format isn't one of expected formats: " + i10);
                            }
                            break;
                        case 9:
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i22 = 0; i22 < strArrSplit5.length; i22++) {
                                iArr2[i22] = Integer.parseInt(strArrSplit5[i22]);
                            }
                            this.f16705f[i15].put(str3, d.c(iArr2, this.f16707h));
                            i11 = 1;
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            f[] fVarArr2 = new f[strArrSplit6.length];
                            int i23 = i14;
                            while (i23 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i23].split("/", -1);
                                fVarArr2[i23] = new f((long) Double.parseDouble(strArrSplit7[i14]), (long) Double.parseDouble(strArrSplit7[i13]));
                                i23++;
                                strArrSplit6 = strArrSplit6;
                                i14 = 0;
                                i13 = 1;
                            }
                            this.f16705f[i15].put(str3, d.d(fVarArr2, this.f16707h));
                            i11 = 1;
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i24 = i14; i24 < strArrSplit8.length; i24++) {
                                dArr[i24] = Double.parseDouble(strArrSplit8[i24]);
                            }
                            this.f16705f[i15].put(str3, d.b(dArr, this.f16707h));
                            break;
                    }
                } else {
                    this.f16705f[i15].remove(str3);
                }
                i11 = i13;
            } else {
                i11 = i13;
            }
            i15++;
            i13 = i11;
            i12 = 2;
            i14 = 0;
        }
    }

    public void e0(Location location) {
        if (location == null) {
            return;
        }
        d0("GPSProcessingMethod", location.getProvider());
        f0(location.getLatitude(), location.getLongitude());
        c0(location.getAltitude());
        d0("GPSSpeedRef", "K");
        d0("GPSSpeed", new f((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = f16667U.format(new Date(location.getTime())).split("\\s+", -1);
        d0("GPSDateStamp", strArrSplit[0]);
        d0("GPSTimeStamp", strArrSplit[1]);
    }

    public double f(double d10) {
        double dH = h("GPSAltitude", -1.0d);
        int i10 = i("GPSAltitudeRef", -1);
        if (dH < 0.0d || i10 < 0) {
            return d10;
        }
        return dH * ((double) (i10 != 1 ? 1 : -1));
    }

    public void f0(double d10, double d11) {
        if (d10 < -90.0d || d10 > 90.0d || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
        }
        if (d11 < -180.0d || d11 > 180.0d || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        d0("GPSLatitudeRef", d10 >= 0.0d ? "N" : "S");
        d0("GPSLatitude", b(Math.abs(d10)));
        d0("GPSLongitudeRef", d11 >= 0.0d ? "E" : "W");
        d0("GPSLongitude", b(Math.abs(d11)));
    }

    public String g(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarJ = j(str);
        if (dVarJ != null) {
            if (!f16686n0.contains(str)) {
                return dVarJ.n(this.f16707h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = dVarJ.f16731a;
                if (i10 != 5 && i10 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + dVarJ.f16731a);
                    return null;
                }
                f[] fVarArr = (f[]) dVarJ.o(this.f16707h);
                if (fVarArr == null || fVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                    return null;
                }
                f fVar = fVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (fVar.f16739a / fVar.f16740b));
                f fVar2 = fVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (fVar2.f16739a / fVar2.f16740b));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f16739a / fVar3.f16740b)));
            }
            try {
                return Double.toString(dVarJ.l(this.f16707h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public double h(String str, double d10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarJ = j(str);
        if (dVarJ == null) {
            return d10;
        }
        try {
            return dVarJ.l(this.f16707h);
        } catch (NumberFormatException unused) {
            return d10;
        }
    }

    public int i(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarJ = j(str);
        if (dVarJ == null) {
            return i10;
        }
        try {
            return dVarJ.m(this.f16707h);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public double[] m() {
        String strG = g("GPSLatitude");
        String strG2 = g("GPSLatitudeRef");
        String strG3 = g("GPSLongitude");
        String strG4 = g("GPSLongitudeRef");
        if (strG == null || strG2 == null || strG3 == null || strG4 == null) {
            return null;
        }
        try {
            return new double[]{c(strG, strG2), c(strG3, strG4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strG, strG2, strG3, strG4));
            return null;
        }
    }

    public int s() {
        switch (i("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 270;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 90;
            default:
                return 0;
        }
    }

    public byte[] v() {
        int i10 = this.f16714o;
        if (i10 == 6 || i10 == 7) {
            return w();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    public byte[] w() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e10;
        InputStream inputStream = null;
        if (!this.f16708i) {
            return null;
        }
        byte[] bArr = this.f16713n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f16702c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                        androidx.exifinterface.media.b.b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception e11) {
                    e10 = e11;
                    fileDescriptor = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    androidx.exifinterface.media.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        androidx.exifinterface.media.b.a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    androidx.exifinterface.media.b.b(inputStream);
                    if (fileDescriptor != null) {
                        androidx.exifinterface.media.b.a(fileDescriptor);
                    }
                    throw th;
                }
            } else if (this.f16700a != null) {
                fileInputStream = new FileInputStream(this.f16700a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorB = androidx.exifinterface.media.b.a.b(this.f16701b);
                try {
                    androidx.exifinterface.media.b.a.c(fileDescriptorB, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorB;
                    fileInputStream = new FileInputStream(fileDescriptorB);
                } catch (Exception e12) {
                    e10 = e12;
                    fileDescriptor = fileDescriptorB;
                    fileInputStream = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    androidx.exifinterface.media.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        androidx.exifinterface.media.b.a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = fileDescriptorB;
                    androidx.exifinterface.media.b.b(inputStream);
                    if (fileDescriptor != null) {
                        androidx.exifinterface.media.b.a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                try {
                    b bVar = new b(fileInputStream);
                    bVar.A(this.f16711l + this.f16715p);
                    byte[] bArr2 = new byte[this.f16712m];
                    bVar.readFully(bArr2);
                    this.f16713n = bArr2;
                    androidx.exifinterface.media.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        androidx.exifinterface.media.b.a(fileDescriptor);
                    }
                    return bArr2;
                } catch (Exception e13) {
                    e10 = e13;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    androidx.exifinterface.media.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        androidx.exifinterface.media.b.a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = fileInputStream;
                androidx.exifinterface.media.b.b(inputStream);
                if (fileDescriptor != null) {
                    androidx.exifinterface.media.b.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e14) {
            fileInputStream = null;
            e10 = e14;
            fileDescriptor = null;
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor = null;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected final DataInputStream f16724q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        protected int f16725u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private ByteOrder f16726v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private byte[] f16727w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f16728x;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f16728x = bArr.length;
        }

        public void A(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f16724q.skip(i12);
                if (iSkip <= 0) {
                    if (this.f16727w == null) {
                        this.f16727w = new byte[8192];
                    }
                    iSkip = this.f16724q.read(this.f16727w, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f16725u += i11;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f16724q.available();
        }

        public int b() {
            return this.f16728x;
        }

        public int c() {
            return this.f16725u;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        public long p() {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f16725u++;
            return this.f16724q.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f16725u++;
            return this.f16724q.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f16725u++;
            int i10 = this.f16724q.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f16725u += 2;
            return this.f16724q.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f16725u += i11;
            this.f16724q.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f16725u += 4;
            int i10 = this.f16724q.read();
            int i11 = this.f16724q.read();
            int i12 = this.f16724q.read();
            int i13 = this.f16724q.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16726v;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f16726v);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f16725u += 8;
            int i10 = this.f16724q.read();
            int i11 = this.f16724q.read();
            int i12 = this.f16724q.read();
            int i13 = this.f16724q.read();
            int i14 = this.f16724q.read();
            int i15 = this.f16724q.read();
            int i16 = this.f16724q.read();
            int i17 = this.f16724q.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16726v;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f16726v);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f16725u += 2;
            int i10 = this.f16724q.read();
            int i11 = this.f16724q.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16726v;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f16726v);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f16725u += 2;
            return this.f16724q.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f16725u++;
            return this.f16724q.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f16725u += 2;
            int i10 = this.f16724q.read();
            int i11 = this.f16724q.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16726v;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f16726v);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public void t(ByteOrder byteOrder) {
            this.f16726v = byteOrder;
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f16724q.read(bArr, i10, i11);
            this.f16725u += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f16725u += bArr.length;
            this.f16724q.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f16724q = dataInputStream;
            dataInputStream.mark(0);
            this.f16725u = 0;
            this.f16726v = byteOrder;
            this.f16728x = inputStream instanceof b ? ((b) inputStream).b() : -1;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class g extends b {
        g(byte[] bArr) {
            super(bArr);
            this.f16724q.mark(Integer.MAX_VALUE);
        }

        public void D(long j10) throws IOException {
            int i10 = this.f16725u;
            if (i10 > j10) {
                this.f16725u = 0;
                this.f16724q.reset();
            } else {
                j10 -= (long) i10;
            }
            A((int) j10);
        }

        g(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f16724q.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f16736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f16738d;

        e(String str, int i10, int i11) {
            this.f16736b = str;
            this.f16735a = i10;
            this.f16737c = i11;
            this.f16738d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f16737c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f16738d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        e(String str, int i10, int i11, int i12) {
            this.f16736b = str;
            this.f16735a = i10;
            this.f16737c = i11;
            this.f16738d = i12;
        }
    }

    public a(String str) throws Throwable {
        e[][] eVarArr = f16682j0;
        this.f16705f = new HashMap[eVarArr.length];
        this.f16706g = new HashSet(eVarArr.length);
        this.f16707h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            B(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public a(InputStream inputStream, int i10) {
        e[][] eVarArr = f16682j0;
        this.f16705f = new HashMap[eVarArr.length];
        this.f16706g = new HashSet(eVarArr.length);
        this.f16707h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f16700a = null;
            if (i10 == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f16689q0.length);
                if (!C(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f16704e = true;
                this.f16702c = null;
                this.f16701b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f16702c = (AssetManager.AssetInputStream) inputStream;
                this.f16701b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (K(fileInputStream.getFD())) {
                    this.f16702c = null;
                    this.f16701b = fileInputStream.getFD();
                } else {
                    this.f16702c = null;
                    this.f16701b = null;
                }
            } else {
                this.f16702c = null;
                this.f16701b = null;
            }
            P(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* JADX INFO: renamed from: androidx.exifinterface.media.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExifInterface.java */
    class C0219a extends MediaDataSource {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f16721q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ g f16722u;

        C0219a(g gVar) {
            this.f16722u = gVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f16721q;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f16722u.available())) {
                        return -1;
                    }
                    this.f16722u.D(j10);
                    this.f16721q = j10;
                }
                if (i11 > this.f16722u.available()) {
                    i11 = this.f16722u.available();
                }
                int i12 = this.f16722u.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f16721q += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f16721q = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
