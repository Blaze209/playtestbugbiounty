package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeSource.java */
/* JADX INFO: loaded from: classes2.dex */
class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t f27642c = new t(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f27643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f27644b;

    private t(Long l10, TimeZone timeZone) {
        this.f27643a = l10;
        this.f27644b = timeZone;
    }

    static t c() {
        return f27642c;
    }

    Calendar a() {
        return b(this.f27644b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f27643a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
