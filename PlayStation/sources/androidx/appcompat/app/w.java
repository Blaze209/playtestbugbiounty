package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static w f13925d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f13927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13928c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f13929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f13930b;

        a() {
        }
    }

    w(Context context, LocationManager locationManager) {
        this.f13926a = context;
        this.f13927b = locationManager;
    }

    static w a(Context context) {
        if (f13925d == null) {
            Context applicationContext = context.getApplicationContext();
            f13925d = new w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f13925d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.f.b(this.f13926a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.f.b(this.f13926a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f13927b.isProviderEnabled(str)) {
                return this.f13927b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f13928c.f13930b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f13928c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        v vVarB = v.b();
        vVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        vVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = vVarB.f13924c == 1;
        long j11 = vVarB.f13923b;
        long j12 = vVarB.f13922a;
        vVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = vVarB.f13923b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis <= j12) {
                j13 = jCurrentTimeMillis > j11 ? j12 : j11;
            }
            j10 = j13 + 60000;
        }
        aVar.f13929a = z10;
        aVar.f13930b = j10;
    }

    boolean d() {
        a aVar = this.f13928c;
        if (e()) {
            return aVar.f13929a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f13929a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
