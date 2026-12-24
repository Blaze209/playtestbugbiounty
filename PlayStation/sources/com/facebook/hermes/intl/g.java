package com.facebook.hermes.intl;

import java.util.Arrays;

/* JADX INFO: compiled from: OptionHelpers.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: compiled from: OptionHelpers.java */
    public enum a {
        BOOLEAN,
        STRING
    }

    public static Object a(String str, Object obj, Object obj2, Object obj3, Object obj4) throws p390z5.e {
        if (p390z5.d.n(obj)) {
            return obj4;
        }
        if (!p390z5.d.k(obj)) {
            throw new p390z5.e(str + " value is invalid.");
        }
        double dF = p390z5.d.f(obj);
        if (!Double.isNaN(dF) && dF <= p390z5.d.f(obj3) && dF >= p390z5.d.f(obj2)) {
            return obj;
        }
        throw new p390z5.e(str + " value is invalid.");
    }

    public static Object b(Object obj, String str, Object obj2, Object obj3, Object obj4) {
        return a(str, p390z5.d.a(obj, str), obj2, obj3, obj4);
    }

    public static Object c(Object obj, String str, a aVar, Object obj2, Object obj3) throws p390z5.e {
        Object objA = p390z5.d.a(obj, str);
        if (p390z5.d.n(objA)) {
            return obj3;
        }
        if (p390z5.d.j(objA)) {
            objA = "";
        }
        if (aVar == a.BOOLEAN && !p390z5.d.i(objA)) {
            throw new p390z5.e("Boolean option expected but not found");
        }
        if (aVar == a.STRING && !p390z5.d.m(objA)) {
            throw new p390z5.e("String option expected but not found");
        }
        if (p390z5.d.n(obj2) || Arrays.asList((Object[]) obj2).contains(objA)) {
            return objA;
        }
        throw new p390z5.e("String option expected but not found");
    }

    public static <T extends Enum<T>> T d(Class<T> cls, Object obj) {
        try {
            if (p390z5.d.n(obj)) {
                return (T) Enum.valueOf(cls, "UNDEFINED");
            }
            if (p390z5.d.j(obj)) {
                return null;
            }
            String strH = p390z5.d.h(obj);
            if (strH.equals("2-digit")) {
                return (T) Enum.valueOf(cls, "DIGIT2");
            }
            for (T t10 : cls.getEnumConstants()) {
                if (t10.name().compareToIgnoreCase(strH) == 0) {
                    return t10;
                }
            }
            return null;
        } catch (IllegalArgumentException unused) {
        }
    }
}
