package com.facebook.react.uimanager;

import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MatrixMathHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001d\u0010\u000fJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b#\u0010$J/\u0010'\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001b\u0010)J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010+J\u0017\u0010.\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b.\u0010/J\u001f\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u00100\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u00101J\u001f\u00103\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0004H\u0007¢\u0006\u0004\b3\u00101J\u001f\u00104\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0004H\u0007¢\u0006\u0004\b4\u00101J'\u00105\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0007¢\u0006\u0004\b5\u00106J/\u00108\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004H\u0007¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0004H\u0007¢\u0006\u0004\b;\u00101J\u001f\u0010<\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0004H\u0007¢\u0006\u0004\b<\u00101J\u001f\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u00101J\u001f\u0010=\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0004H\u0007¢\u0006\u0004\b=\u00101J\u001f\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u00101¨\u0006>"}, d2 = {"Lcom/facebook/react/uimanager/X;", "", "<init>", "()V", "", "d", "", "o", "(D)Z", "", "out", "a", "b", "Lqc/E;", "p", "([D[D[D)V", Snapshot.TRANSFORM_MATRIX, "Lcom/facebook/react/uimanager/X$a;", "ctx", "k", "([DLcom/facebook/react/uimanager/X$a;)V", "matrix", "m", "([D)D", "n", "([D)[D", "t", "v", "result", "q", "x", "vector", "norm", "y", "([DD)[D", "w", "([D[D)D", "aScale", "bScale", "u", "([D[DDD)[D", "([D[D)[D", "s", "(D)D", "degrees", "l", "r", "([D)V", "perspective", "([DD)V", "factor", "e", "f", "i", "([DDD)V", "z", "j", "([DDDD)V", "radians", "g", "h", "c", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f25276a = new X();

    /* JADX INFO: compiled from: MatrixMathHelper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\f\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0016\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0016\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0016\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/uimanager/X$a;", "", "<init>", "()V", "Lqc/E;", "a", "", "[D", "perspective", "b", "scale", "c", "skew", "d", "translation", "e", "rotationDegrees", "f", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final C0315a f25277f = new C0315a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public double[] perspective = new double[4];

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public double[] scale = new double[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public double[] skew = new double[3];

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public double[] translation = new double[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public double[] rotationDegrees = new double[3];

        /* JADX INFO: renamed from: com.facebook.react.uimanager.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MatrixMathHelper.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/X$a$a;", "", "<init>", "()V", "", "arr", "Lqc/E;", "b", "([D)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        private static final class C0315a {
            public /* synthetic */ C0315a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void b(double[] arr) {
                int length = arr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    arr[i10] = 0.0d;
                }
            }

            private C0315a() {
            }
        }

        public final void a() {
            C0315a c0315a = f25277f;
            c0315a.b(this.perspective);
            c0315a.b(this.scale);
            c0315a.b(this.skew);
            c0315a.b(this.translation);
            c0315a.b(this.rotationDegrees);
        }
    }

    private X() {
    }

    public static final void a(double[] m10, double perspective) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[11] = ((double) (-1)) / perspective;
    }

    public static final void b(double[] m10, double radians) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[5] = Math.cos(radians);
        m10[6] = Math.sin(radians);
        m10[9] = -Math.sin(radians);
        m10[10] = Math.cos(radians);
    }

    public static final void c(double[] m10, double radians) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[0] = Math.cos(radians);
        m10[2] = -Math.sin(radians);
        m10[8] = Math.sin(radians);
        m10[10] = Math.cos(radians);
    }

    public static final void d(double[] m10, double radians) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[0] = Math.cos(radians);
        m10[1] = Math.sin(radians);
        m10[4] = -Math.sin(radians);
        m10[5] = Math.cos(radians);
    }

    public static final void e(double[] m10, double factor) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[0] = factor;
    }

    public static final void f(double[] m10, double factor) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[5] = factor;
    }

    public static final void g(double[] m10, double radians) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[4] = Math.tan(radians);
    }

    public static final void h(double[] m10, double radians) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[1] = Math.tan(radians);
    }

    public static final void i(double[] m10, double x10, double y10) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[12] = x10;
        m10[13] = y10;
    }

    public static final void j(double[] m10, double x10, double y10, double z10) {
        kotlin.jvm.internal.l.g(m10, "m");
        m10[12] = x10;
        m10[13] = y10;
        m10[14] = z10;
    }

    public static final void k(double[] transformMatrix, a ctx) {
        kotlin.jvm.internal.l.g(transformMatrix, "transformMatrix");
        kotlin.jvm.internal.l.g(ctx, "ctx");
        p009a6.a.a(transformMatrix.length == 16);
        double[] dArr = ctx.perspective;
        double[] dArr2 = ctx.scale;
        double[] dArr3 = ctx.skew;
        double[] dArr4 = ctx.translation;
        double[] dArr5 = ctx.rotationDegrees;
        if (f25276a.o(transformMatrix[15])) {
            return;
        }
        double[][] dArr6 = new double[4][];
        for (int i10 = 0; i10 < 4; i10++) {
            dArr6[i10] = new double[4];
        }
        double[] dArr7 = new double[16];
        for (int i11 = 0; i11 < 4; i11++) {
            for (int i12 = 0; i12 < 4; i12++) {
                int i13 = (i11 * 4) + i12;
                double d10 = transformMatrix[i13] / transformMatrix[15];
                dArr6[i11][i12] = d10;
                if (i12 == 3) {
                    d10 = 0.0d;
                }
                dArr7[i13] = d10;
            }
        }
        dArr7[15] = 1.0d;
        X x10 = f25276a;
        if (x10.o(m(dArr7))) {
            return;
        }
        if (x10.o(dArr6[0][3]) && x10.o(dArr6[1][3]) && x10.o(dArr6[2][3])) {
            dArr[2] = 0.0d;
            dArr[1] = 0.0d;
            dArr[0] = 0.0d;
            dArr[3] = 1.0d;
        } else {
            q(new double[]{dArr6[0][3], dArr6[1][3], dArr6[2][3], dArr6[3][3]}, t(n(dArr7)), dArr);
        }
        for (int i14 = 0; i14 < 3; i14++) {
            dArr4[i14] = dArr6[3][i14];
        }
        double[][] dArr8 = new double[3][];
        for (int i15 = 0; i15 < 3; i15++) {
            dArr8[i15] = new double[3];
        }
        for (int i16 = 0; i16 < 3; i16++) {
            double[] dArr9 = dArr8[i16];
            double[] dArr10 = dArr6[i16];
            dArr9[0] = dArr10[0];
            dArr9[1] = dArr10[1];
            dArr9[2] = dArr10[2];
        }
        double dX = x(dArr8[0]);
        dArr2[0] = dX;
        double[] dArrY = y(dArr8[0], dX);
        dArr8[0] = dArrY;
        double dW = w(dArrY, dArr8[1]);
        dArr3[0] = dW;
        double[] dArrU = u(dArr8[1], dArr8[0], 1.0d, -dW);
        dArr8[1] = dArrU;
        double dX2 = x(dArrU);
        dArr2[1] = dX2;
        dArr8[1] = y(dArr8[1], dX2);
        dArr3[0] = dArr3[0] / dArr2[1];
        double dW2 = w(dArr8[0], dArr8[2]);
        dArr3[1] = dW2;
        double[] dArrU2 = u(dArr8[2], dArr8[0], 1.0d, -dW2);
        dArr8[2] = dArrU2;
        double dW3 = w(dArr8[1], dArrU2);
        dArr3[2] = dW3;
        double[] dArrU3 = u(dArr8[2], dArr8[1], 1.0d, -dW3);
        dArr8[2] = dArrU3;
        double dX3 = x(dArrU3);
        dArr2[2] = dX3;
        double[] dArrY2 = y(dArr8[2], dX3);
        dArr8[2] = dArrY2;
        double d11 = dArr3[1];
        double d12 = dArr2[2];
        dArr3[1] = d11 / d12;
        dArr3[2] = dArr3[2] / d12;
        if (w(dArr8[0], v(dArr8[1], dArrY2)) < 0.0d) {
            for (int i17 = 0; i17 < 3; i17++) {
                dArr2[i17] = dArr2[i17] * (-1.0d);
                double[] dArr11 = dArr8[i17];
                dArr11[0] = dArr11[0] * (-1.0d);
                dArr11[1] = dArr11[1] * (-1.0d);
                dArr11[2] = dArr11[2] * (-1.0d);
            }
        }
        double[] dArr12 = dArr8[2];
        dArr5[0] = s((-Math.atan2(dArr12[1], dArr12[2])) * 57.29577951308232d);
        double[] dArr13 = dArr8[2];
        double d13 = -dArr13[0];
        double d14 = dArr13[1];
        double d15 = dArr13[2];
        dArr5[1] = s((-Math.atan2(d13, Math.sqrt((d14 * d14) + (d15 * d15)))) * 57.29577951308232d);
        dArr5[2] = s((-Math.atan2(dArr8[1][0], dArr8[0][0])) * 57.29577951308232d);
    }

    public static final double l(double degrees) {
        return (degrees * 3.141592653589793d) / ((double) 180);
    }

    public static final double m(double[] matrix) {
        kotlin.jvm.internal.l.g(matrix, "matrix");
        double d10 = matrix[0];
        double d11 = matrix[1];
        double d12 = matrix[2];
        double d13 = matrix[3];
        double d14 = matrix[4];
        double d15 = matrix[5];
        double d16 = matrix[6];
        double d17 = matrix[7];
        double d18 = matrix[8];
        double d19 = matrix[9];
        double d20 = matrix[10];
        double d21 = matrix[11];
        double d22 = matrix[12];
        double d23 = matrix[13];
        double d24 = matrix[14];
        double d25 = matrix[15];
        double d26 = d13 * d16;
        double d27 = d12 * d17;
        double d28 = d13 * d15;
        double d29 = d11 * d17;
        double d30 = d12 * d15;
        double d31 = d11 * d16;
        double d32 = d13 * d14;
        double d33 = d17 * d10;
        double d34 = d12 * d14;
        double d35 = d16 * d10;
        double d36 = d11 * d14;
        double d37 = d10 * d15;
        return ((((((((((((((((((((((((d26 * d19) * d22) - ((d27 * d19) * d22)) - ((d28 * d20) * d22)) + ((d29 * d20) * d22)) + ((d30 * d21) * d22)) - ((d31 * d21) * d22)) - ((d26 * d18) * d23)) + ((d27 * d18) * d23)) + ((d32 * d20) * d23)) - ((d33 * d20) * d23)) - ((d34 * d21) * d23)) + ((d35 * d21) * d23)) + ((d28 * d18) * d24)) - ((d29 * d18) * d24)) - ((d32 * d19) * d24)) + ((d33 * d19) * d24)) + ((d36 * d21) * d24)) - ((d21 * d37) * d24)) - ((d30 * d18) * d25)) + ((d31 * d18) * d25)) + ((d34 * d19) * d25)) - ((d35 * d19) * d25)) - ((d36 * d20) * d25)) + (d37 * d20 * d25);
    }

    public static final double[] n(double[] matrix) {
        kotlin.jvm.internal.l.g(matrix, "matrix");
        double dM = m(matrix);
        if (f25276a.o(dM)) {
            return matrix;
        }
        double d10 = matrix[0];
        double d11 = matrix[1];
        double d12 = matrix[2];
        double d13 = matrix[3];
        double d14 = matrix[4];
        double d15 = matrix[5];
        double d16 = matrix[6];
        double d17 = matrix[7];
        double d18 = matrix[8];
        double d19 = matrix[9];
        double d20 = matrix[10];
        double d21 = matrix[11];
        double d22 = matrix[12];
        double d23 = matrix[13];
        double d24 = matrix[14];
        double d25 = matrix[15];
        double d26 = d16 * d21;
        double d27 = d17 * d20;
        double d28 = d17 * d19;
        double d29 = d15 * d21;
        double d30 = d16 * d19;
        double d31 = d15 * d20;
        double d32 = d13 * d20;
        double d33 = d12 * d21;
        double d34 = d13 * d19;
        double d35 = d11 * d21;
        double d36 = d12 * d19;
        double d37 = d11 * d20;
        double d38 = d12 * d17;
        double d39 = d13 * d16;
        double d40 = d13 * d15;
        double d41 = d11 * d17;
        double d42 = d12 * d15;
        double d43 = d11 * d16;
        double d44 = (d27 * d22) - (d26 * d22);
        double d45 = d17 * d18;
        double d46 = d14 * d21;
        double d47 = d16 * d18;
        double d48 = d14 * d20;
        double d49 = (d33 * d22) - (d32 * d22);
        double d50 = d13 * d18;
        double d51 = d10 * d21;
        double d52 = d12 * d18;
        double d53 = d10 * d20;
        double d54 = d13 * d14;
        double d55 = d17 * d10;
        double d56 = d12 * d14;
        double d57 = d16 * d10;
        double d58 = (((d29 * d22) - (d28 * d22)) + (d45 * d23)) - (d46 * d23);
        double d59 = d15 * d18;
        double d60 = d14 * d19;
        double d61 = (((d34 * d22) - (d35 * d22)) - (d50 * d23)) + (d51 * d23);
        double d62 = d11 * d18;
        double d63 = d10 * d19;
        double d64 = d11 * d14;
        double d65 = d10 * d15;
        return new double[]{((((((d26 * d23) - (d27 * d23)) + (d28 * d24)) - (d29 * d24)) - (d30 * d25)) + (d31 * d25)) / dM, ((((((d32 * d23) - (d33 * d23)) - (d34 * d24)) + (d35 * d24)) + (d36 * d25)) - (d37 * d25)) / dM, ((((((d38 * d23) - (d39 * d23)) + (d40 * d24)) - (d41 * d24)) - (d42 * d25)) + (d43 * d25)) / dM, ((((((d39 * d19) - (d38 * d19)) - (d40 * d20)) + (d41 * d20)) + (d42 * d21)) - (d43 * d21)) / dM, ((((d44 - (d45 * d24)) + (d46 * d24)) + (d47 * d25)) - (d48 * d25)) / dM, ((((d49 + (d50 * d24)) - (d51 * d24)) - (d52 * d25)) + (d53 * d25)) / dM, ((((((d39 * d22) - (d38 * d22)) - (d54 * d24)) + (d55 * d24)) + (d56 * d25)) - (d57 * d25)) / dM, ((((((d38 * d18) - (d39 * d18)) + (d54 * d20)) - (d55 * d20)) - (d56 * d21)) + (d57 * d21)) / dM, ((d58 - (d59 * d25)) + (d60 * d25)) / dM, ((d61 + (d62 * d25)) - (d63 * d25)) / dM, ((((((d41 * d22) - (d40 * d22)) + (d54 * d23)) - (d55 * d23)) - (d64 * d25)) + (d25 * d65)) / dM, ((((((d40 * d18) - (d41 * d18)) - (d54 * d19)) + (d55 * d19)) + (d64 * d21)) - (d21 * d65)) / dM, ((((((d30 * d22) - (d31 * d22)) - (d47 * d23)) + (d48 * d23)) + (d59 * d24)) - (d60 * d24)) / dM, ((((((d37 * d22) - (d36 * d22)) + (d52 * d23)) - (d53 * d23)) - (d62 * d24)) + (d63 * d24)) / dM, ((((((d42 * d22) - (d22 * d43)) - (d56 * d23)) + (d23 * d57)) + (d64 * d24)) - (d24 * d65)) / dM, ((((((d43 * d18) - (d42 * d18)) + (d56 * d19)) - (d57 * d19)) - (d64 * d20)) + (d65 * d20)) / dM};
    }

    private final boolean o(double d10) {
        return !Double.isNaN(d10) && Math.abs(d10) < 1.0E-5d;
    }

    public static final void p(double[] out, double[] a10, double[] b10) {
        kotlin.jvm.internal.l.g(out, "out");
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        double d10 = a10[0];
        double d11 = a10[1];
        double d12 = a10[2];
        double d13 = a10[3];
        double d14 = a10[4];
        double d15 = a10[5];
        double d16 = a10[6];
        double d17 = a10[7];
        double d18 = a10[8];
        double d19 = a10[9];
        double d20 = a10[10];
        double d21 = a10[11];
        double d22 = a10[12];
        double d23 = a10[13];
        double d24 = a10[14];
        double d25 = a10[15];
        double d26 = b10[0];
        double d27 = b10[1];
        double d28 = b10[2];
        double d29 = b10[3];
        out[0] = (d26 * d10) + (d27 * d14) + (d28 * d18) + (d29 * d22);
        out[1] = (d26 * d11) + (d27 * d15) + (d28 * d19) + (d29 * d23);
        out[2] = (d26 * d12) + (d27 * d16) + (d28 * d20) + (d29 * d24);
        out[3] = (d26 * d13) + (d27 * d17) + (d28 * d21) + (d29 * d25);
        double d30 = b10[4];
        double d31 = b10[5];
        double d32 = b10[6];
        double d33 = b10[7];
        out[4] = (d30 * d10) + (d31 * d14) + (d32 * d18) + (d33 * d22);
        out[5] = (d30 * d11) + (d31 * d15) + (d32 * d19) + (d33 * d23);
        out[6] = (d30 * d12) + (d31 * d16) + (d32 * d20) + (d33 * d24);
        out[7] = (d30 * d13) + (d31 * d17) + (d32 * d21) + (d33 * d25);
        double d34 = b10[8];
        double d35 = b10[9];
        double d36 = b10[10];
        double d37 = b10[11];
        out[8] = (d34 * d10) + (d35 * d14) + (d36 * d18) + (d37 * d22);
        out[9] = (d34 * d11) + (d35 * d15) + (d36 * d19) + (d37 * d23);
        out[10] = (d34 * d12) + (d35 * d16) + (d36 * d20) + (d37 * d24);
        out[11] = (d34 * d13) + (d35 * d17) + (d36 * d21) + (d37 * d25);
        double d38 = b10[12];
        double d39 = b10[13];
        double d40 = b10[14];
        double d41 = b10[15];
        out[12] = (d10 * d38) + (d14 * d39) + (d18 * d40) + (d22 * d41);
        out[13] = (d11 * d38) + (d15 * d39) + (d19 * d40) + (d23 * d41);
        out[14] = (d12 * d38) + (d16 * d39) + (d20 * d40) + (d24 * d41);
        out[15] = (d38 * d13) + (d39 * d17) + (d40 * d21) + (d41 * d25);
    }

    public static final void q(double[] v10, double[] m10, double[] result) {
        kotlin.jvm.internal.l.g(v10, "v");
        kotlin.jvm.internal.l.g(m10, "m");
        kotlin.jvm.internal.l.g(result, "result");
        double d10 = v10[0];
        double d11 = v10[1];
        double d12 = v10[2];
        double d13 = v10[3];
        result[0] = (m10[0] * d10) + (m10[4] * d11) + (m10[8] * d12) + (m10[12] * d13);
        result[1] = (m10[1] * d10) + (m10[5] * d11) + (m10[9] * d12) + (m10[13] * d13);
        result[2] = (m10[2] * d10) + (m10[6] * d11) + (m10[10] * d12) + (m10[14] * d13);
        result[3] = (d10 * m10[3]) + (d11 * m10[7]) + (d12 * m10[11]) + (d13 * m10[15]);
    }

    public static final void r(double[] matrix) {
        kotlin.jvm.internal.l.g(matrix, "matrix");
        matrix[14] = 0.0d;
        matrix[13] = 0.0d;
        matrix[12] = 0.0d;
        matrix[11] = 0.0d;
        matrix[9] = 0.0d;
        matrix[8] = 0.0d;
        matrix[7] = 0.0d;
        matrix[6] = 0.0d;
        matrix[4] = 0.0d;
        matrix[3] = 0.0d;
        matrix[2] = 0.0d;
        matrix[1] = 0.0d;
        matrix[15] = 1.0d;
        matrix[10] = 1.0d;
        matrix[5] = 1.0d;
        matrix[0] = 1.0d;
    }

    public static final double s(double n10) {
        return Math.round(n10 * 1000.0d) * 0.001d;
    }

    public static final double[] t(double[] m10) {
        kotlin.jvm.internal.l.g(m10, "m");
        return new double[]{m10[0], m10[4], m10[8], m10[12], m10[1], m10[5], m10[9], m10[13], m10[2], m10[6], m10[10], m10[14], m10[3], m10[7], m10[11], m10[15]};
    }

    public static final double[] u(double[] a10, double[] b10, double aScale, double bScale) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        return new double[]{(a10[0] * aScale) + (b10[0] * bScale), (a10[1] * aScale) + (b10[1] * bScale), (aScale * a10[2]) + (bScale * b10[2])};
    }

    public static final double[] v(double[] a10, double[] b10) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        double d10 = a10[1];
        double d11 = b10[2];
        double d12 = a10[2];
        double d13 = b10[1];
        double d14 = b10[0];
        double d15 = a10[0];
        return new double[]{(d10 * d11) - (d12 * d13), (d12 * d14) - (d11 * d15), (d15 * d13) - (d10 * d14)};
    }

    public static final double w(double[] a10, double[] b10) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        return (a10[0] * b10[0]) + (a10[1] * b10[1]) + (a10[2] * b10[2]);
    }

    public static final double x(double[] a10) {
        kotlin.jvm.internal.l.g(a10, "a");
        double d10 = a10[0];
        double d11 = a10[1];
        double d12 = (d10 * d10) + (d11 * d11);
        double d13 = a10[2];
        return Math.sqrt(d12 + (d13 * d13));
    }

    public static final double[] y(double[] vector, double norm) {
        kotlin.jvm.internal.l.g(vector, "vector");
        double d10 = 1;
        if (f25276a.o(norm)) {
            norm = x(vector);
        }
        double d11 = d10 / norm;
        return new double[]{vector[0] * d11, vector[1] * d11, vector[2] * d11};
    }
}
