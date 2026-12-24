package com.google.gson.internal.sql;

import com.google.gson.z;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: SqlTypesSupport.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f29079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.bind.c.b<? extends Date> f29080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.internal.bind.c.b<? extends Date> f29081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f29082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f29083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z f29084f;

    /* JADX INFO: compiled from: SqlTypesSupport.java */
    class a extends com.google.gson.internal.bind.c.b<java.sql.Date> {
        a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.sql.Date a(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    /* JADX INFO: compiled from: SqlTypesSupport.java */
    class b extends com.google.gson.internal.bind.c.b<Timestamp> {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timestamp a(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f29079a = z10;
        if (z10) {
            f29080b = new a(java.sql.Date.class);
            f29081c = new b(Timestamp.class);
            f29082d = com.google.gson.internal.sql.a.f29073b;
            f29083e = com.google.gson.internal.sql.b.f29075b;
            f29084f = c.f29077b;
            return;
        }
        f29080b = null;
        f29081c = null;
        f29082d = null;
        f29083e = null;
        f29084f = null;
    }
}
