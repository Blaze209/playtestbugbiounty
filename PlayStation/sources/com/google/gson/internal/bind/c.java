package com.google.gson.internal.bind;

import com.google.gson.s;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c<T extends Date> extends y<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f28932c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f28933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DateFormat> f28934b;

    /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
    class a implements z {
        a() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            a aVar2 = null;
            if (aVar.getRawType() != Date.class) {
                return null;
            }
            int i10 = 2;
            return new c(b.f28935b, i10, i10, aVar2);
        }

        public String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    }

    /* synthetic */ c(b bVar, int i10, int i11, a aVar) {
        this(bVar, i10, i11);
    }

    private Date e(B9.a aVar) throws IOException {
        String strU1 = aVar.u1();
        synchronized (this.f28934b) {
            try {
                for (DateFormat dateFormat : this.f28934b) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            Date date = dateFormat.parse(strU1);
                            dateFormat.setTimeZone(timeZone);
                            return date;
                        } catch (Throwable th) {
                            dateFormat.setTimeZone(timeZone);
                            throw th;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    return p394z9.a.c(strU1, new ParsePosition(0));
                } catch (ParseException e10) {
                    throw new s("Failed parsing '" + strU1 + "' as Date; at path " + aVar.e0(), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T b(B9.a aVar) throws IOException {
        if (aVar.J1() == B9.b.NULL) {
            aVar.n1();
            return null;
        }
        return (T) this.f28933a.a(e(aVar));
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(B9.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.v0();
            return;
        }
        DateFormat dateFormat = this.f28934b.get(0);
        synchronized (this.f28934b) {
            str = dateFormat.format(date);
        }
        cVar.L1(str);
    }

    public String toString() {
        DateFormat dateFormat = this.f28934b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private c(b<T> bVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f28934b = arrayList;
        Objects.requireNonNull(bVar);
        this.f28933a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (p379y9.e.c()) {
            arrayList.add(p379y9.k.c(i10, i11));
        }
    }

    /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
    public static abstract class b<T extends Date> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b<Date> f28935b = new a(Date.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f28936a;

        protected b(Class<T> cls) {
            this.f28936a = cls;
        }

        protected abstract T a(Date date);

        /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
        class a extends b<Date> {
            a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.c.b
            protected Date a(Date date) {
                return date;
            }
        }
    }
}
