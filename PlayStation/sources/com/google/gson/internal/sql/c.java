package com.google.gson.internal.sql;

import com.google.gson.f;
import com.google.gson.y;
import com.google.gson.z;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: SqlTimestampTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class c extends y<Timestamp> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final z f29077b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y<Date> f29078a;

    /* JADX INFO: compiled from: SqlTimestampTypeAdapter.java */
    class a implements z {
        a() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(f fVar, com.google.gson.reflect.a<T> aVar) {
            a aVar2 = null;
            if (aVar.getRawType() == Timestamp.class) {
                return new c(fVar.m(Date.class), aVar2);
            }
            return null;
        }
    }

    /* synthetic */ c(y yVar, a aVar) {
        this(yVar);
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(B9.a aVar) {
        Date dateB = this.f29078a.b(aVar);
        if (dateB != null) {
            return new Timestamp(dateB.getTime());
        }
        return null;
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(B9.c cVar, Timestamp timestamp) {
        this.f29078a.d(cVar, timestamp);
    }

    private c(y<Date> yVar) {
        this.f29078a = yVar;
    }
}
