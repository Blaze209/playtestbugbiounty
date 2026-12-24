package G2;

import android.app.Notification;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f2939c;

    public e(int i10, Notification notification, int i11) {
        this.f2937a = i10;
        this.f2939c = notification;
        this.f2938b = i11;
    }

    public int a() {
        return this.f2938b;
    }

    public Notification b() {
        return this.f2939c;
    }

    public int c() {
        return this.f2937a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f2937a == eVar.f2937a && this.f2938b == eVar.f2938b) {
            return this.f2939c.equals(eVar.f2939c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f2937a * 31) + this.f2938b) * 31) + this.f2939c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f2937a + ", mForegroundServiceType=" + this.f2938b + ", mNotification=" + this.f2939c + '}';
    }
}
