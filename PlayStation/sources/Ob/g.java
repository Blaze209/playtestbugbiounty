package Ob;

import android.content.Context;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: ExpirationTimeValidator.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f6678f = "ExpirationTimeValidator";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f6679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f6682d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6683e = 0;

    public g(Context context, String str, String str2) {
        try {
            this.f6680b = context.getPackageName() + ".USER_AGENT";
            this.f6681c = str2;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd-HH:mm:ss z", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            this.f6679a = simpleDateFormat.parse(str);
        } catch (ParseException e10) {
            o.j(f6678f, "Invalid expirationDate format: " + str);
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long b(Gb.g gVar) throws Gb.a {
        o.o(f6678f, "responseCode=%d", Integer.valueOf(gVar.i()));
        long jG = gVar.g("Date", -1L);
        if (jG >= 0) {
            return Long.valueOf(jG);
        }
        throw new Gb.a("No Date header found.");
    }

    public long c() {
        Gb.b bVarP = null;
        try {
            Ib.b bVar = new Ib.b(this.f6681c);
            bVarP = Gb.b.p(this.f6680b);
            bVarP.s(30000);
            long jLongValue = ((Long) bVarP.k(bVar, new Gb.h() { // from class: Ob.f
                @Override // Gb.h
                public final Object a(Gb.g gVar) {
                    return g.b(gVar);
                }
            })).longValue();
            bVarP.j();
            return jLongValue;
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    public boolean d() {
        if (this.f6682d == null) {
            this.f6682d = Long.valueOf(c());
            this.f6683e = System.currentTimeMillis();
            String str = f6678f;
            o.o(str, "Server date=%s", new Date(this.f6682d.longValue()));
            o.o(str, "Local date=%s", new Date(this.f6683e));
        }
        Date date = new Date(this.f6682d.longValue() + (System.currentTimeMillis() - this.f6683e));
        if (date.before(this.f6679a)) {
            return true;
        }
        o.j(f6678f, String.format("Expired: exp=\"%s\" cur=\"%s\"", this.f6679a, date));
        return false;
    }
}
