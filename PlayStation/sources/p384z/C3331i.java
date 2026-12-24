package p384z;

import A.AbstractC0633p;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;
import p354x.X;

/* JADX INFO: renamed from: z.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_TakePictureRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class C3331i extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f50324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X.e f50325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X.f f50326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final X.g f50327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X.g f50328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f50329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Matrix f50330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f50331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f50332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f50333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f50334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<AbstractC0633p> f50335n;

    C3331i(Executor executor, X.e eVar, X.f fVar, X.g gVar, X.g gVar2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List<AbstractC0633p> list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.f50324c = executor;
        this.f50326e = fVar;
        this.f50327f = gVar;
        this.f50328g = gVar2;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f50329h = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f50330i = matrix;
        this.f50331j = i10;
        this.f50332k = i11;
        this.f50333l = i12;
        this.f50334m = z10;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.f50335n = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        if (this.f50324c.equals(l0Var.g())) {
            l0Var.j();
            X.f fVar = this.f50326e;
            if (fVar != null ? fVar.equals(l0Var.l()) : l0Var.l() == null) {
                X.g gVar = this.f50327f;
                if (gVar != null ? gVar.equals(l0Var.m()) : l0Var.m() == null) {
                    X.g gVar2 = this.f50328g;
                    if (gVar2 != null ? gVar2.equals(l0Var.o()) : l0Var.o() == null) {
                        if (this.f50329h.equals(l0Var.i()) && this.f50330i.equals(l0Var.p()) && this.f50331j == l0Var.n() && this.f50332k == l0Var.k() && this.f50333l == l0Var.h() && this.f50334m == l0Var.t() && this.f50335n.equals(l0Var.q())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p384z.l0
    Executor g() {
        return this.f50324c;
    }

    @Override // p384z.l0
    int h() {
        return this.f50333l;
    }

    public int hashCode() {
        int iHashCode = (((this.f50324c.hashCode() ^ 1000003) * 1000003) ^ 0) * 1000003;
        X.f fVar = this.f50326e;
        int iHashCode2 = (iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        X.g gVar = this.f50327f;
        int iHashCode3 = (iHashCode2 ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003;
        X.g gVar2 = this.f50328g;
        return ((((((((((((((iHashCode3 ^ (gVar2 != null ? gVar2.hashCode() : 0)) * 1000003) ^ this.f50329h.hashCode()) * 1000003) ^ this.f50330i.hashCode()) * 1000003) ^ this.f50331j) * 1000003) ^ this.f50332k) * 1000003) ^ this.f50333l) * 1000003) ^ (this.f50334m ? 1231 : 1237)) * 1000003) ^ this.f50335n.hashCode();
    }

    @Override // p384z.l0
    public Rect i() {
        return this.f50329h;
    }

    @Override // p384z.l0
    public X.e j() {
        return this.f50325d;
    }

    @Override // p384z.l0
    public int k() {
        return this.f50332k;
    }

    @Override // p384z.l0
    public X.f l() {
        return this.f50326e;
    }

    @Override // p384z.l0
    public X.g m() {
        return this.f50327f;
    }

    @Override // p384z.l0
    public int n() {
        return this.f50331j;
    }

    @Override // p384z.l0
    public X.g o() {
        return this.f50328g;
    }

    @Override // p384z.l0
    Matrix p() {
        return this.f50330i;
    }

    @Override // p384z.l0
    List<AbstractC0633p> q() {
        return this.f50335n;
    }

    @Override // p384z.l0
    boolean t() {
        return this.f50334m;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f50324c + ", inMemoryCallback=" + this.f50325d + ", onDiskCallback=" + this.f50326e + ", outputFileOptions=" + this.f50327f + ", secondaryOutputFileOptions=" + this.f50328g + ", cropRect=" + this.f50329h + ", sensorToBufferTransform=" + this.f50330i + ", rotationDegrees=" + this.f50331j + ", jpegQuality=" + this.f50332k + ", captureMode=" + this.f50333l + ", simultaneousCapture=" + this.f50334m + ", sessionConfigCameraCaptureCallbacks=" + this.f50335n + "}";
    }
}
