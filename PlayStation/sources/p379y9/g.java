package p379y9;

import java.math.BigDecimal;

/* JADX INFO: compiled from: LazilyParsedNumber.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends Number {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f50016q;

    public g(String str) {
        this.f50016q = str;
    }

    private BigDecimal a() {
        return i.b(this.f50016q);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f50016q);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f50016q.equals(((g) obj).f50016q);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f50016q);
    }

    public int hashCode() {
        return this.f50016q.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f50016q);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f50016q);
            }
        } catch (NumberFormatException unused2) {
            return a().intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f50016q);
        } catch (NumberFormatException unused) {
            return a().longValue();
        }
    }

    public String toString() {
        return this.f50016q;
    }
}
