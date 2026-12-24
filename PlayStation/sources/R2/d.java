package R2;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;
import je.q;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f7666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeUnit f7668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f7669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f7670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f7672g;

    public enum a {
        SET,
        SET_AND_ALLOW_WHILE_IDLE,
        SET_EXACT,
        SET_EXACT_AND_ALLOW_WHILE_IDLE,
        SET_ALARM_CLOCK
    }

    public d(Bundle bundle) {
        this.f7667b = -1;
        this.f7668c = null;
        this.f7669d = Boolean.FALSE;
        a aVar = a.SET_EXACT;
        this.f7670e = aVar;
        this.f7671f = null;
        this.f7672g = null;
        this.f7666a = bundle;
        if (bundle.containsKey("repeatFrequency")) {
            int iA = q.a(this.f7666a.get("repeatFrequency"));
            this.f7672g = Long.valueOf(q.d(this.f7666a.get("timestamp")));
            if (iA == 0) {
                this.f7667b = 1;
                this.f7668c = TimeUnit.HOURS;
                this.f7671f = "HOURLY";
            } else if (iA == 1) {
                this.f7667b = 1;
                this.f7668c = TimeUnit.DAYS;
                this.f7671f = "DAILY";
            } else if (iA == 2) {
                this.f7667b = 7;
                this.f7668c = TimeUnit.DAYS;
                this.f7671f = "WEEKLY";
            }
        }
        if (!this.f7666a.containsKey("alarmManager")) {
            if (this.f7666a.containsKey("allowWhileIdle")) {
                this.f7669d = Boolean.TRUE;
                this.f7670e = a.SET_EXACT_AND_ALLOW_WHILE_IDLE;
                return;
            }
            return;
        }
        this.f7669d = Boolean.TRUE;
        Bundle bundle2 = this.f7666a.getBundle("alarmManager");
        Object obj = bundle2.get("type");
        int iA2 = obj != null ? q.a(obj) : 2;
        if (bundle2.containsKey("allowWhileIdle") && bundle2.getBoolean("allowWhileIdle")) {
            iA2 = 3;
        }
        if (iA2 == 0) {
            this.f7670e = a.SET;
            return;
        }
        if (iA2 == 1) {
            this.f7670e = a.SET_AND_ALLOW_WHILE_IDLE;
            return;
        }
        if (iA2 == 3) {
            this.f7670e = a.SET_EXACT_AND_ALLOW_WHILE_IDLE;
        } else if (iA2 != 4) {
            this.f7670e = aVar;
        } else {
            this.f7670e = a.SET_ALARM_CLOCK;
        }
    }

    public void a() {
        long j10;
        if (this.f7671f == null) {
            return;
        }
        long jLongValue = this.f7672g.longValue();
        String str = this.f7671f;
        str.getClass();
        switch (str) {
            case "WEEKLY":
                j10 = 604800000;
                break;
            case "DAILY":
                j10 = 86400000;
                break;
            case "HOURLY":
                j10 = 3600000;
                break;
            default:
                j10 = 0;
                break;
        }
        while (jLongValue < System.currentTimeMillis()) {
            jLongValue += j10;
        }
        this.f7672g = Long.valueOf(jLongValue);
    }
}
