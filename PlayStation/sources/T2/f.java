package T2;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: ShareFile.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f8515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f8517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f8519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f8520f;

    public f(String str, String str2, String str3, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(str, str3, bool, reactApplicationContext);
        this.f8518d = str2;
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private String b(Uri uri) {
        return d.d(this.f8515a, uri, this.f8520f);
    }

    private boolean e() {
        if (this.f8517c.getScheme() == null || !this.f8517c.getScheme().equals("data")) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        for (char c10 : this.f8517c.toString().substring(5).toCharArray()) {
            if (c10 == ';') {
                break;
            }
            sb2.append(c10);
        }
        this.f8518d = sb2.toString();
        return true;
    }

    private boolean g() {
        if (this.f8517c.getScheme() == null || !(this.f8517c.getScheme().equals("content") || this.f8517c.getScheme().equals("file"))) {
            return false;
        }
        if (this.f8518d != null) {
            return true;
        }
        String strA = a(this.f8517c.toString());
        this.f8518d = strA;
        if (strA == null) {
            String strB = b(this.f8517c);
            if (strB == null) {
                return false;
            }
            this.f8518d = a(strB);
        }
        if (this.f8518d == null) {
            this.f8518d = "*/*";
        }
        return true;
    }

    public String c() {
        String str = this.f8518d;
        return str == null ? "*/*" : str;
    }

    public Uri d() {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(c());
        if (e()) {
            String strSubstring = this.f8517c.toString().substring(this.f8518d.length() + 13);
            String str = this.f8519e;
            if (str == null) {
                str = System.nanoTime() + "";
            }
            try {
                File file = new File(this.f8520f.booleanValue() ? this.f8515a.getCacheDir() : this.f8515a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                if (!file.exists() && !file.mkdirs()) {
                    throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                }
                File file2 = new File(file, str + "." + extensionFromMimeType);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(Base64.decode(strSubstring, 0));
                fileOutputStream.flush();
                fileOutputStream.close();
                return d.a(this.f8515a, file2);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } else if (g()) {
            Uri uri = Uri.parse(this.f8516b);
            if (uri.getPath() == null) {
                return null;
            }
            return d.a(this.f8515a, new File(uri.getPath()));
        }
        return null;
    }

    public boolean f() {
        return e() || g();
    }

    public f(String str, String str2, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f8516b = str;
        this.f8517c = Uri.parse(str);
        this.f8519e = str2;
        this.f8520f = bool;
        this.f8515a = reactApplicationContext;
    }
}
