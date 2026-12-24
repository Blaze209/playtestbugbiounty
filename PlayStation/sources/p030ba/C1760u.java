package p030ba;

import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URI;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ba.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Misc.java */
/* JADX INFO: loaded from: classes2.dex */
class C1760u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SecureRandom f22283a = new SecureRandom();

    public static String a(URI uri) {
        String host = uri.getHost();
        if (host != null) {
            return host;
        }
        String strB = b(uri.getRawAuthority());
        return strB != null ? strB : c(uri.toString());
    }

    static String b(String str) {
        Matcher matcher;
        if (str == null || (matcher = Pattern.compile("^(.*@)?([^:]+)(:\\d+)?$").matcher(str)) == null || !matcher.matches()) {
            return null;
        }
        return matcher.group(2);
    }

    static String c(String str) {
        Matcher matcher;
        if (str == null || (matcher = Pattern.compile("^\\w+://([^@/]*@)?([^:/]+)(:\\d+)?(/.*)?$").matcher(str)) == null || !matcher.matches()) {
            return null;
        }
        return matcher.group(2);
    }

    public static byte[] d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static Constructor<?> e(String str, Class<?>[] clsArr) {
        try {
            return Class.forName(str).getConstructor(clsArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Method f(String str, String str2, Class<?>[] clsArr) {
        try {
            return Class.forName(str).getMethod(str2, clsArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object g(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String h(Collection<?> collection, String str) {
        StringBuilder sb2 = new StringBuilder();
        i(sb2, collection, str);
        return sb2.toString();
    }

    private static void i(StringBuilder sb2, Collection<?> collection, String str) {
        boolean z10 = true;
        for (Object obj : collection) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(str);
            }
            sb2.append(obj.toString());
        }
    }

    public static int j(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i10 < i11) {
                i10 = i11;
            }
        }
        return i10;
    }

    public static int k(int[] iArr) {
        int i10 = Integer.MAX_VALUE;
        for (int i11 : iArr) {
            if (i11 < i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    public static Object l(Constructor<?> constructor, Object... objArr) {
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] m(int i10) {
        return n(new byte[i10]);
    }

    public static byte[] n(byte[] bArr) {
        f22283a.nextBytes(bArr);
        return bArr;
    }

    public static String o(InputStream inputStream, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read();
            if (i10 != -1) {
                if (i10 == 10) {
                    break;
                }
                if (i10 != 13) {
                    byteArrayOutputStream.write(i10);
                } else {
                    int i11 = inputStream.read();
                    if (i11 == -1) {
                        byteArrayOutputStream.write(i10);
                        break;
                    }
                    if (i11 == 10) {
                        break;
                    }
                    byteArrayOutputStream.write(i10);
                    byteArrayOutputStream.write(i11);
                }
            } else {
                if (byteArrayOutputStream.size() != 0) {
                    break;
                }
                return null;
            }
        }
        return byteArrayOutputStream.toString(str);
    }

    public static String p(int i10) {
        if (i10 == 0) {
            return "CONTINUATION";
        }
        if (i10 == 1) {
            return "TEXT";
        }
        if (i10 == 2) {
            return "BINARY";
        }
        switch (i10) {
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return "CLOSE";
            case 9:
                return "PING";
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return "PONG";
            default:
                if (1 > i10 || i10 > 7) {
                    return (8 > i10 || i10 > 15) ? String.format("0x%X", Integer.valueOf(i10)) : String.format("CONTROL(0x%X)", Integer.valueOf(i10));
                }
                return String.format("DATA(0x%X)", Integer.valueOf(i10));
        }
    }

    public static String q(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return r(bArr, 0, bArr.length);
    }

    public static String r(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, i10, i11, "UTF-8");
        } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
