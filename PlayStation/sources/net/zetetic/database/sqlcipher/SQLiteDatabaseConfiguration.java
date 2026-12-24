package net.zetetic.database.sqlcipher;

import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteDatabaseConfiguration {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f41221j = Pattern.compile("[\\w\\.\\-]+@[\\w\\.\\-]+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f41223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Locale f41226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f41228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SQLiteDatabaseHook f41229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<SQLiteCustomFunction> f41230i;

    public SQLiteDatabaseConfiguration(String str, int i10) {
        this(str, i10, null, null);
    }

    private static String b(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf >= 0) {
            str = (String) str.subSequence(0, iIndexOf);
        }
        return str.indexOf(64) == -1 ? str : f41221j.matcher(str).replaceAll("XX@YY");
    }

    public boolean a() {
        return this.f41222a.equalsIgnoreCase(":memory:");
    }

    public void c(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("other must not be null.");
        }
        if (!this.f41222a.equals(sQLiteDatabaseConfiguration.f41222a)) {
            throw new IllegalArgumentException("other configuration must refer to the same database.");
        }
        this.f41224c = sQLiteDatabaseConfiguration.f41224c;
        this.f41225d = sQLiteDatabaseConfiguration.f41225d;
        this.f41226e = sQLiteDatabaseConfiguration.f41226e;
        this.f41227f = sQLiteDatabaseConfiguration.f41227f;
        this.f41228g = sQLiteDatabaseConfiguration.f41228g;
        this.f41229h = sQLiteDatabaseConfiguration.f41229h;
        this.f41230i.clear();
        this.f41230i.addAll(sQLiteDatabaseConfiguration.f41230i);
    }

    public SQLiteDatabaseConfiguration(String str, int i10, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this.f41230i = new ArrayList<>();
        if (str == null) {
            throw new IllegalArgumentException("path must not be null.");
        }
        this.f41222a = str;
        this.f41223b = b(str);
        this.f41224c = i10;
        this.f41228g = bArr;
        this.f41229h = sQLiteDatabaseHook;
        this.f41225d = 25;
        this.f41226e = Locale.getDefault();
    }

    public SQLiteDatabaseConfiguration(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.f41230i = new ArrayList<>();
        if (sQLiteDatabaseConfiguration != null) {
            this.f41222a = sQLiteDatabaseConfiguration.f41222a;
            this.f41223b = sQLiteDatabaseConfiguration.f41223b;
            c(sQLiteDatabaseConfiguration);
            return;
        }
        throw new IllegalArgumentException("other must not be null.");
    }
}
