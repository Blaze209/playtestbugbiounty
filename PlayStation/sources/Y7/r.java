package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class r extends AbstractC1231y {
    public static final Parcelable.Creator<r> CREATOR = new P();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Integer f11251A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final A f11252B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final EnumC1210c f11253C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final C1211d f11254D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1227u f11255q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C1229w f11256u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f11257v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f11258w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Double f11259x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f11260y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C1218k f11261z;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C1227u f11262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C1229w f11263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f11264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f11265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Double f11266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f11267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private C1218k f11268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f11269h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private A f11270i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private EnumC1210c f11271j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private C1211d f11272k;

        public r a() {
            C1227u c1227u = this.f11262a;
            C1229w c1229w = this.f11263b;
            byte[] bArr = this.f11264c;
            List list = this.f11265d;
            Double d10 = this.f11266e;
            List list2 = this.f11267f;
            C1218k c1218k = this.f11268g;
            Integer num = this.f11269h;
            A a10 = this.f11270i;
            EnumC1210c enumC1210c = this.f11271j;
            return new r(c1227u, c1229w, bArr, list, d10, list2, c1218k, num, a10, enumC1210c == null ? null : enumC1210c.toString(), this.f11272k);
        }

        public a b(EnumC1210c enumC1210c) {
            this.f11271j = enumC1210c;
            return this;
        }

        public a c(C1211d c1211d) {
            this.f11272k = c1211d;
            return this;
        }

        public a d(C1218k c1218k) {
            this.f11268g = c1218k;
            return this;
        }

        public a e(byte[] bArr) {
            this.f11264c = (byte[]) C0860j.l(bArr);
            return this;
        }

        public a f(List<C1225s> list) {
            this.f11267f = list;
            return this;
        }

        public a g(List<C1226t> list) {
            this.f11265d = (List) C0860j.l(list);
            return this;
        }

        public a h(C1227u c1227u) {
            this.f11262a = (C1227u) C0860j.l(c1227u);
            return this;
        }

        public a i(Double d10) {
            this.f11266e = d10;
            return this;
        }

        public a j(C1229w c1229w) {
            this.f11263b = (C1229w) C0860j.l(c1229w);
            return this;
        }
    }

    r(C1227u c1227u, C1229w c1229w, byte[] bArr, List list, Double d10, List list2, C1218k c1218k, Integer num, A a10, String str, C1211d c1211d) {
        this.f11255q = (C1227u) C0860j.l(c1227u);
        this.f11256u = (C1229w) C0860j.l(c1229w);
        this.f11257v = (byte[]) C0860j.l(bArr);
        this.f11258w = (List) C0860j.l(list);
        this.f11259x = d10;
        this.f11260y = list2;
        this.f11261z = c1218k;
        this.f11251A = num;
        this.f11252B = a10;
        if (str != null) {
            try {
                this.f11253C = EnumC1210c.b(str);
            } catch (EnumC1210c.a e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            this.f11253C = null;
        }
        this.f11254D = c1211d;
    }

    public A A() {
        return this.f11252B;
    }

    public C1229w B() {
        return this.f11256u;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return C0858h.b(this.f11255q, rVar.f11255q) && C0858h.b(this.f11256u, rVar.f11256u) && Arrays.equals(this.f11257v, rVar.f11257v) && C0858h.b(this.f11259x, rVar.f11259x) && this.f11258w.containsAll(rVar.f11258w) && rVar.f11258w.containsAll(this.f11258w) && (((list = this.f11260y) == null && rVar.f11260y == null) || (list != null && (list2 = rVar.f11260y) != null && list.containsAll(list2) && rVar.f11260y.containsAll(this.f11260y))) && C0858h.b(this.f11261z, rVar.f11261z) && C0858h.b(this.f11251A, rVar.f11251A) && C0858h.b(this.f11252B, rVar.f11252B) && C0858h.b(this.f11253C, rVar.f11253C) && C0858h.b(this.f11254D, rVar.f11254D);
    }

    public int hashCode() {
        return C0858h.c(this.f11255q, this.f11256u, Integer.valueOf(Arrays.hashCode(this.f11257v)), this.f11258w, this.f11259x, this.f11260y, this.f11261z, this.f11251A, this.f11252B, this.f11253C, this.f11254D);
    }

    public String i() {
        EnumC1210c enumC1210c = this.f11253C;
        if (enumC1210c == null) {
            return null;
        }
        return enumC1210c.toString();
    }

    public C1211d p() {
        return this.f11254D;
    }

    public C1218k r() {
        return this.f11261z;
    }

    public byte[] s() {
        return this.f11257v;
    }

    public List<C1225s> t() {
        return this.f11260y;
    }

    public List<C1226t> w() {
        return this.f11258w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 2, y(), i10, false);
        N7.c.q(parcel, 3, B(), i10, false);
        N7.c.f(parcel, 4, s(), false);
        N7.c.w(parcel, 5, w(), false);
        N7.c.i(parcel, 6, z(), false);
        N7.c.w(parcel, 7, t(), false);
        N7.c.q(parcel, 8, r(), i10, false);
        N7.c.m(parcel, 9, x(), false);
        N7.c.q(parcel, 10, A(), i10, false);
        N7.c.s(parcel, 11, i(), false);
        N7.c.q(parcel, 12, p(), i10, false);
        N7.c.b(parcel, iA);
    }

    public Integer x() {
        return this.f11251A;
    }

    public C1227u y() {
        return this.f11255q;
    }

    public Double z() {
        return this.f11259x;
    }
}
