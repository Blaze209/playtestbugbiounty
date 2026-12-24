package T2;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShareFiles.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f8521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<Uri> f8522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f8523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f8525e;

    public g(ReadableArray readableArray, ArrayList<String> arrayList, String str, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(readableArray, arrayList, bool, reactApplicationContext);
        this.f8524d = str;
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private String b(Uri uri) {
        return d.d(this.f8521a, uri, this.f8525e);
    }

    private boolean e(Uri uri) {
        if (uri.getScheme() == null || !uri.getScheme().equals("data")) {
            return false;
        }
        String strSubstring = uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";"));
        String str = this.f8524d;
        if (str == null) {
            this.f8524d = strSubstring;
            return true;
        }
        if (!str.equalsIgnoreCase(strSubstring) && this.f8524d.split("/")[0].equalsIgnoreCase(strSubstring.split("/")[0])) {
            this.f8524d = this.f8524d.split("/")[0].concat("/*");
            return true;
        }
        if (this.f8524d.equalsIgnoreCase(strSubstring)) {
            return true;
        }
        this.f8524d = "*/*";
        return true;
    }

    private boolean g(Uri uri) {
        if ((uri.getScheme() == null || !uri.getScheme().equals("content")) && !"file".equals(uri.getScheme())) {
            return false;
        }
        String strA = a(uri.toString());
        if (strA == null) {
            strA = a(b(uri));
        }
        if (strA == null) {
            strA = "*/*";
        }
        String str = this.f8524d;
        if (str == null) {
            this.f8524d = strA;
            return true;
        }
        if (!str.equalsIgnoreCase(strA) && this.f8524d.split("/")[0].equalsIgnoreCase(strA.split("/")[0])) {
            this.f8524d = this.f8524d.split("/")[0].concat("/*");
            return true;
        }
        if (this.f8524d.equalsIgnoreCase(strA)) {
            return true;
        }
        this.f8524d = "*/*";
        return true;
    }

    public String c() {
        String str = this.f8524d;
        return str == null ? "*/*" : str;
    }

    public ArrayList<Uri> d() {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        ArrayList<Uri> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < this.f8522b.size(); i10++) {
            Uri uri = this.f8522b.get(i10);
            if (e(uri)) {
                String extensionFromMimeType = singleton.getExtensionFromMimeType(uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";")));
                String strSubstring = uri.getSchemeSpecificPart().substring(uri.getSchemeSpecificPart().indexOf(";base64,") + 8);
                String str = this.f8523c.size() >= i10 + 1 ? this.f8523c.get(i10) : System.currentTimeMillis() + "." + extensionFromMimeType;
                try {
                    File file = new File(this.f8525e.booleanValue() ? this.f8521a.getCacheDir() : this.f8521a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                    }
                    File file2 = new File(file, str);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(Base64.decode(strSubstring, 0));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    arrayList.add(d.a(this.f8521a, file2));
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } else if (g(uri) && uri.getPath() != null) {
                if (this.f8523c.size() >= i10 + 1) {
                    arrayList.add(d.a(this.f8521a, new File(uri.getPath(), this.f8523c.get(i10))));
                } else {
                    arrayList.add(d.a(this.f8521a, new File(uri.getPath())));
                }
            }
        }
        return arrayList;
    }

    public boolean f() {
        boolean z10 = true;
        for (Uri uri : this.f8522b) {
            z10 = e(uri) || g(uri);
            if (!z10) {
                break;
            }
        }
        return z10;
    }

    public g(ReadableArray readableArray, ArrayList<String> arrayList, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f8522b = new ArrayList<>();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            if (string != null) {
                this.f8522b.add(Uri.parse(string));
            }
        }
        this.f8523c = arrayList;
        this.f8525e = bool;
        this.f8521a = reactApplicationContext;
    }
}
