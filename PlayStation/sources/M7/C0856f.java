package M7;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: M7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0856f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0854d f5947b = new C0854d("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0856f f5948c = new C0856f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f5949a = new ConcurrentHashMap();

    protected C0856f() {
    }

    public static C0856f a() {
        return f5948c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    @Deprecated
    public String b(String str) throws Throwable {
        ?? r10;
        InputStream resourceAsStream;
        C0860j.g(str, "Please provide a valid libraryName");
        if (this.f5949a.containsKey(str)) {
            return (String) this.f5949a.get(str);
        }
        Properties properties = new Properties();
        ?? r11 = 0;
        r11 = 0;
        r11 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = C0856f.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        String property = properties.getProperty("version", null);
                        f5947b.e("LibraryVersion", str + " version is " + property);
                        r11 = property;
                    } else {
                        f5947b.f("LibraryVersion", "Failed to get app version for libraryName: " + str);
                    }
                } catch (IOException e10) {
                    e = e10;
                    r10 = r11;
                    inputStream = resourceAsStream;
                    f5947b.d("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
                    ?? r12 = r10;
                    resourceAsStream = inputStream;
                    r11 = r12;
                } catch (Throwable th) {
                    th = th;
                    r11 = resourceAsStream;
                    if (r11 != 0) {
                        T7.i.a(r11);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
            r10 = 0;
        }
        if (resourceAsStream != null) {
            T7.i.a(resourceAsStream);
        }
        if (r11 == 0) {
            f5947b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r11 = "UNKNOWN";
        }
        this.f5949a.put(str, r11);
        return r11;
    }
}
