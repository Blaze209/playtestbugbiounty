package D;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: AspectRatioUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f1442a = new Rational(4, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Rational f1443b = new Rational(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rational f1444c = new Rational(16, 9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Rational f1445d = new Rational(9, 16);

    /* JADX INFO: renamed from: D.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AspectRatioUtil.java */
    public static final class C0023a implements Comparator<Rational> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Rational f1446q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final RectF f1447u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final Rational f1448v;

        public C0023a(Rational rational, Rational rational2) {
            this.f1446q = rational;
            this.f1448v = rational2 == null ? new Rational(4, 3) : rational2;
            this.f1447u = d(rational);
        }

        private float b(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        private float c(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        private RectF d(Rational rational) {
            if (rational.floatValue() == this.f1448v.floatValue()) {
                return new RectF(0.0f, 0.0f, this.f1448v.getNumerator(), this.f1448v.getDenominator());
            }
            return rational.floatValue() > this.f1448v.floatValue() ? new RectF(0.0f, 0.0f, this.f1448v.getNumerator(), (rational.getDenominator() * this.f1448v.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f1448v.getDenominator()) / rational.getDenominator(), this.f1448v.getDenominator());
        }

        private boolean e(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFD = d(rational);
            RectF rectFD2 = d(rational2);
            boolean zE = e(rectFD, this.f1447u);
            boolean zE2 = e(rectFD2, this.f1447u);
            if (zE && zE2) {
                return (int) Math.signum(b(rectFD) - b(rectFD2));
            }
            if (zE) {
                return -1;
            }
            if (zE2) {
                return 1;
            }
            return -((int) Math.signum(c(rectFD, this.f1447u) - c(rectFD2, this.f1447u)));
        }
    }

    public static boolean a(Size size, Rational rational) {
        return b(size, rational, K.d.f4506c);
    }

    public static boolean b(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (K.d.c(size) >= K.d.c(size2)) {
            return c(size, rational);
        }
        return false;
    }

    private static boolean c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return d(Math.max(0, height + (-16)), width, rational) || d(Math.max(0, width + (-16)), height, rational2);
        }
        if (i10 == 0) {
            return d(height, width, rational);
        }
        if (height % 16 == 0) {
            return d(width, height, rational2);
        }
        return false;
    }

    private static boolean d(int i10, int i11, Rational rational) {
        p340w0.f.a(i11 % 16 == 0);
        double numerator = ((double) (i10 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + (-16))) && numerator < ((double) (i11 + 16));
    }
}
