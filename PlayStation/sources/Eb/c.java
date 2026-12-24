package Eb;

import Ob.o;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: GenericDuidGenerator.java */
/* JADX INFO: loaded from: classes2.dex */
class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2099b = b('0', 30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2100a;

    /* JADX INFO: compiled from: GenericDuidGenerator.java */
    static final class a implements b.a {
        a() {
        }

        @Override // Eb.b.a
        public b a(Context context) {
            return new c(context);
        }

        @Override // Eb.b.a
        public boolean b(Context context) {
            return true;
        }

        @Override // Eb.b.a
        public String[] c() {
            return null;
        }

        @Override // Eb.b.a
        public boolean d(Context context) {
            return true;
        }
    }

    public c(Context context) {
        this.f2100a = context;
    }

    private static String b(char c10, int i10) {
        if (i10 <= 0) {
            return "";
        }
        char[] cArr = new char[i10];
        Arrays.fill(cArr, c10);
        return new String(cArr);
    }

    private static String c(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (('0' > cCharAt || cCharAt > '9') && (('a' > cCharAt || cCharAt > 'f') && ('A' > cCharAt || cCharAt > 'F'))) {
                o.o("Nsadg", "'%c' was truncated.", Character.valueOf(cCharAt));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    private static String d(String str, int i10) {
        int length = str.length() - i10;
        return str.substring(length, i10 + length);
    }

    @Override // Eb.b
    public String a() {
        String strD = d(f2099b + c(Settings.Secure.getString(this.f2100a.getContentResolver(), "android_id")), 30);
        byte[] bytes = String.format(":%s:%s", String.format("%10s", Build.MANUFACTURER).substring(0, 10), String.format("%10s", Build.MODEL).substring(0, 10)).getBytes(Charset.defaultCharset());
        byte[] bArr = new byte[16];
        Arrays.fill(bArr, (byte) 0);
        String str = String.format("0000%s%s01a8%s%s", "0007", "0008", strD, Ob.c.a(ByteBuffer.allocate(bytes.length + 16).put(bytes).put(bArr).array()));
        o.o("Nsadg", "Generic DUID: %s", str);
        return str;
    }
}
