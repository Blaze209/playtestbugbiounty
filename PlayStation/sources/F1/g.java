package F1;

import android.opengl.GLES20;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p037c1.C1785l;
import p037c1.C1786m;

/* JADX INFO: compiled from: ProjectionRenderer.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f2185j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f2186k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f2187l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f2188m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f2189n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f2192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1785l f2193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2198i;

    /* JADX INFO: compiled from: ProjectionRenderer.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f2200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f2201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2202d;

        public a(e.b bVar) {
            this.f2199a = bVar.a();
            this.f2200b = C1786m.e(bVar.f2183c);
            this.f2201c = C1786m.e(bVar.f2184d);
            int i10 = bVar.f2182b;
            if (i10 == 1) {
                this.f2202d = 5;
            } else if (i10 != 2) {
                this.f2202d = 4;
            } else {
                this.f2202d = 6;
            }
        }
    }

    g() {
    }

    public static boolean c(e eVar) {
        e.a aVar = eVar.f2176a;
        e.a aVar2 = eVar.f2177b;
        return aVar.b() == 1 && aVar.a(0).f2181a == 0 && aVar2.b() == 1 && aVar2.a(0).f2181a == 0;
    }

    public void a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        a aVar = z10 ? this.f2192c : this.f2191b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f2190a;
        if (i11 == 1) {
            fArr2 = z10 ? f2187l : f2186k;
        } else if (i11 == 2) {
            fArr2 = z10 ? f2189n : f2188m;
        } else {
            fArr2 = f2185j;
        }
        GLES20.glUniformMatrix3fv(this.f2195f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f2194e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f2198i, 0);
        try {
            C1786m.b();
        } catch (C1786m.a e10) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f2196g, 3, 5126, false, 12, (Buffer) aVar.f2200b);
        try {
            C1786m.b();
        } catch (C1786m.a e11) {
            Log.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f2197h, 2, 5126, false, 8, (Buffer) aVar.f2201c);
        try {
            C1786m.b();
        } catch (C1786m.a e12) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f2202d, 0, aVar.f2199a);
        try {
            C1786m.b();
        } catch (C1786m.a e13) {
            Log.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void b() {
        try {
            C1785l c1785l = new C1785l("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f2193d = c1785l;
            this.f2194e = c1785l.j("uMvpMatrix");
            this.f2195f = this.f2193d.j("uTexMatrix");
            this.f2196g = this.f2193d.e("aPosition");
            this.f2197h = this.f2193d.e("aTexCoords");
            this.f2198i = this.f2193d.j("uTexture");
        } catch (C1786m.a e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void d(e eVar) {
        if (c(eVar)) {
            this.f2190a = eVar.f2178c;
            a aVar = new a(eVar.f2176a.a(0));
            this.f2191b = aVar;
            if (!eVar.f2179d) {
                aVar = new a(eVar.f2177b.a(0));
            }
            this.f2192c = aVar;
        }
    }
}
