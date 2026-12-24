package com.google.gson.internal.sql;

import com.google.gson.f;
import com.google.gson.s;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: SqlTimeTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends y<Time> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final z f29075b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f29076a;

    /* JADX INFO: compiled from: SqlTimeTypeAdapter.java */
    class a implements z {
        a() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(f fVar, com.google.gson.reflect.a<T> aVar) {
            a aVar2 = null;
            if (aVar.getRawType() == Time.class) {
                return new b(aVar2);
            }
            return null;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(B9.a aVar) throws IOException {
        Time time;
        if (aVar.J1() == B9.b.NULL) {
            aVar.n1();
            return null;
        }
        String strU1 = aVar.u1();
        synchronized (this) {
            TimeZone timeZone = this.f29076a.getTimeZone();
            try {
                try {
                    time = new Time(this.f29076a.parse(strU1).getTime());
                    this.f29076a.setTimeZone(timeZone);
                } catch (ParseException e10) {
                    throw new s("Failed parsing '" + strU1 + "' as SQL Time; at path " + aVar.e0(), e10);
                }
            } catch (Throwable th) {
                this.f29076a.setTimeZone(timeZone);
                throw th;
            }
        }
        return time;
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(B9.c cVar, Time time) throws IOException {
        String str;
        if (time == null) {
            cVar.v0();
            return;
        }
        synchronized (this) {
            str = this.f29076a.format((Date) time);
        }
        cVar.L1(str);
    }

    private b() {
        this.f29076a = new SimpleDateFormat("hh:mm:ss a");
    }
}
