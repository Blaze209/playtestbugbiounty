package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldNamingPolicy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements com.google.gson.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ c[] f28876A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f28877q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f28878u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final c f28879v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final c f28880w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c f28881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final c f28882y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final c f28883z;

    /* JADX INFO: compiled from: FieldNamingPolicy.java */
    final enum a extends c {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.d
        public String b(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f28877q = aVar;
        c cVar = new c("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.c.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String b(Field field) {
                return c.e(field.getName());
            }
        };
        f28878u = cVar;
        c cVar2 = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.c.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String b(Field field) {
                return c.e(c.d(field.getName(), ' '));
            }
        };
        f28879v = cVar2;
        c cVar3 = new c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.c.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String b(Field field) {
                return c.d(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f28880w = cVar3;
        c cVar4 = new c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.google.gson.c.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String b(Field field) {
                return c.d(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f28881x = cVar4;
        c cVar5 = new c("LOWER_CASE_WITH_DASHES", 5) { // from class: com.google.gson.c.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String b(Field field) {
                return c.d(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f28882y = cVar5;
        c cVar6 = new c("LOWER_CASE_WITH_DOTS", 6) { // from class: com.google.gson.c.g
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String b(Field field) {
                return c.d(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f28883z = cVar6;
        f28876A = new c[]{aVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
    }

    private c(String str, int i10) {
        super(str, i10);
    }

    static String d(String str, char c10) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c10);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    static String e(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i10 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i10) + upperCase + str.substring(i10 + 1);
            }
        }
        return str;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f28876A.clone();
    }

    /* synthetic */ c(String str, int i10, a aVar) {
        this(str, i10);
    }
}
