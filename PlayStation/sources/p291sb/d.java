package p291sb;

import java.util.Locale;
import java.util.regex.Pattern;
import p111gb.a;

/* JADX INFO: compiled from: NpenvConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f46230b = Pattern.compile("[A-Za-z0-9\\-_~]+");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f46231c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f46232a = "e1-np";

    private d() {
    }

    public static d a() {
        return f46231c;
    }

    private static boolean b(String str) {
        for (String str2 : a.f35325a) {
            if (str2.equals(str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(String str) {
        if (str == null) {
            return false;
        }
        return f46230b.matcher(str).matches();
    }

    public String c() {
        return this.f46232a;
    }

    public boolean e(String str) {
        if (!d(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (!b(lowerCase)) {
            return false;
        }
        this.f46232a = lowerCase;
        return true;
    }
}
