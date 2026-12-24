package com.google.gson.internal.sql;

import com.google.gson.f;
import com.google.gson.s;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: SqlDateTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends y<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final z f29073b = new C0348a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f29074a;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SqlDateTypeAdapter.java */
    class C0348a implements z {
        C0348a() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(f fVar, com.google.gson.reflect.a<T> aVar) {
            C0348a c0348a = null;
            if (aVar.getRawType() == Date.class) {
                return new a(c0348a);
            }
            return null;
        }
    }

    /* synthetic */ a(C0348a c0348a) {
        this();
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(B9.a aVar) throws IOException {
        Date date;
        if (aVar.J1() == B9.b.NULL) {
            aVar.n1();
            return null;
        }
        String strU1 = aVar.u1();
        synchronized (this) {
            TimeZone timeZone = this.f29074a.getTimeZone();
            try {
                try {
                    date = new Date(this.f29074a.parse(strU1).getTime());
                    this.f29074a.setTimeZone(timeZone);
                } catch (ParseException e10) {
                    throw new s("Failed parsing '" + strU1 + "' as SQL Date; at path " + aVar.e0(), e10);
                }
            } catch (Throwable th) {
                this.f29074a.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(B9.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.v0();
            return;
        }
        synchronized (this) {
            str = this.f29074a.format((java.util.Date) date);
        }
        cVar.L1(str);
    }

    private a() {
        this.f29074a = new SimpleDateFormat("MMM d, yyyy");
    }
}
