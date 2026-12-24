package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f29087q;

    public p(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f29087q = bool;
    }

    private static boolean z(p pVar) {
        Object obj = pVar.f29087q;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean A() {
        return this.f29087q instanceof Number;
    }

    public boolean B() {
        return this.f29087q instanceof String;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f29087q == null) {
            return pVar.f29087q == null;
        }
        if (z(this) && z(pVar)) {
            if ((this.f29087q instanceof BigInteger) || (pVar.f29087q instanceof BigInteger)) {
                return r().equals(pVar.r());
            }
            return w().longValue() == pVar.w().longValue();
        }
        Object obj2 = this.f29087q;
        if (obj2 instanceof Number) {
            Object obj3 = pVar.f29087q;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return q().compareTo(pVar.q()) == 0;
                }
                double dT = t();
                double dT2 = pVar.t();
                if (dT != dT2) {
                    return Double.isNaN(dT) && Double.isNaN(dT2);
                }
                return true;
            }
        }
        return obj2.equals(pVar.f29087q);
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f29087q == null) {
            return 31;
        }
        if (z(this)) {
            jDoubleToLongBits = w().longValue();
        } else {
            Object obj = this.f29087q;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(w().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public BigDecimal q() {
        Object obj = this.f29087q;
        return obj instanceof BigDecimal ? (BigDecimal) obj : p379y9.i.b(x());
    }

    public BigInteger r() {
        Object obj = this.f29087q;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return z(this) ? BigInteger.valueOf(w().longValue()) : p379y9.i.c(x());
    }

    public boolean s() {
        return y() ? ((Boolean) this.f29087q).booleanValue() : Boolean.parseBoolean(x());
    }

    public double t() {
        return A() ? w().doubleValue() : Double.parseDouble(x());
    }

    public int u() {
        return A() ? w().intValue() : Integer.parseInt(x());
    }

    public long v() {
        return A() ? w().longValue() : Long.parseLong(x());
    }

    public Number w() {
        Object obj = this.f29087q;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new p379y9.g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String x() {
        Object obj = this.f29087q;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (A()) {
            return w().toString();
        }
        if (y()) {
            return ((Boolean) this.f29087q).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f29087q.getClass());
    }

    public boolean y() {
        return this.f29087q instanceof Boolean;
    }

    public p(Number number) {
        Objects.requireNonNull(number);
        this.f29087q = number;
    }

    public p(String str) {
        Objects.requireNonNull(str);
        this.f29087q = str;
    }
}
