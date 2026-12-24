package p030ba;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: SNIHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Constructor<?> f22068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f22069b;

    static {
        try {
            d();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static Object a(String str) {
        return C1760u.l(f22068a, str);
    }

    private static List<Object> b(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(a(str));
        }
        return arrayList;
    }

    public static int c() {
        try {
            try {
                return Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt(null);
            } catch (Exception unused) {
                return 0;
            }
        } catch (Exception unused2) {
            return Integer.parseInt((String) Class.forName("android.os.Build$VERSION").getField("SDK").get(null));
        }
    }

    private static void d() {
        f22068a = C1760u.e("javax.net.ssl.SNIHostName", new Class[]{String.class});
        f22069b = C1760u.f("javax.net.ssl.SSLParameters", "setServerNames", new Class[]{List.class});
    }

    static void e(Socket socket, String[] strArr) {
        if ((socket instanceof SSLSocket) && strArr != null) {
            int iC = c();
            if (iC <= 0 || iC >= 24) {
                SSLParameters sSLParameters = ((SSLSocket) socket).getSSLParameters();
                if (sSLParameters == null) {
                    return;
                }
                f(sSLParameters, strArr);
                return;
            }
            try {
                socket.getClass().getMethod("setHostname", String.class).invoke(socket, strArr[0]);
            } catch (Exception e10) {
                System.err.println("SNI configuration failed: " + e10.getMessage());
            }
        }
    }

    private static void f(SSLParameters sSLParameters, String[] strArr) {
        C1760u.g(f22069b, sSLParameters, b(strArr));
    }
}
