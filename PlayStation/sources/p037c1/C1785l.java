package p037c1;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: c1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlProgram.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1785l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f22489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f22490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, a> f22491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, b> f22492e;

    /* JADX INFO: renamed from: c1.l$a */
    /* JADX INFO: compiled from: GlProgram.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22494b;

        private a(String str, int i10) {
            this.f22493a = str;
            this.f22494b = i10;
        }

        public static a a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C1785l.h(bArr));
            return new a(str, C1785l.f(i10, str));
        }
    }

    /* JADX INFO: renamed from: c1.l$b */
    /* JADX INFO: compiled from: GlProgram.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f22498d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f22499e = new int[4];

        private b(String str, int i10, int i11) {
            this.f22495a = str;
            this.f22496b = i10;
            this.f22497c = i11;
        }

        public static b a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C1785l.h(bArr));
            return new b(str, C1785l.i(i10, str), iArr2[0]);
        }
    }

    public C1785l(String str, String str2) throws C1786m.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f22488a = iGlCreateProgram;
        C1786m.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        C1786m.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f22491d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f22489b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            a aVarA = a.a(this.f22488a, i10);
            this.f22489b[i10] = aVarA;
            this.f22491d.put(aVarA.f22493a, aVarA);
        }
        this.f22492e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f22488a, 35718, iArr3, 0);
        this.f22490c = new b[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            b bVarA = b.a(this.f22488a, i11);
            this.f22490c[i11] = bVarA;
            this.f22492e.put(bVarA.f22495a, bVarA);
        }
        C1786m.b();
    }

    private static void d(int i10, int i11, String str) throws C1786m.a {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        C1786m.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        C1786m.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int g(String str) {
        return f(this.f22488a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public int e(String str) throws C1786m.a {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        C1786m.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f22488a, str);
    }
}
