package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RNCWebViewModuleImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements ActivityEventListener {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static final d f29830z = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactApplicationContext f29831q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DownloadManager.Request f29832u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueCallback<Uri> f29833v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueCallback<Uri[]> f29834w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private File f29835x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private File f29836y;

    /* JADX INFO: compiled from: RNCWebViewModuleImpl.java */
    class a implements p331v6.g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f29837q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f29838u;

        a(String str, String str2) {
            this.f29837q = str;
            this.f29838u = str2;
        }

        @Override // p331v6.g
        public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
            if (i10 != 1) {
                return false;
            }
            if (iArr.length <= 0 || iArr[0] != 0) {
                Toast.makeText(n.this.f29831q, this.f29838u, 1).show();
            } else if (n.this.f29832u != null) {
                n.this.h(this.f29837q);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: RNCWebViewModuleImpl.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f29840a;

        static {
            int[] iArr = new int[c.values().length];
            f29840a = iArr;
            try {
                iArr[c.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29840a[c.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: RNCWebViewModuleImpl.java */
    private enum c {
        DEFAULT("*/*"),
        IMAGE("image"),
        VIDEO("video");


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f29845q;

        c(String str) {
            this.f29845q = str;
        }
    }

    /* JADX INFO: compiled from: RNCWebViewModuleImpl.java */
    protected static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f29846a = 1.0d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HashMap<Double, AtomicReference<a>> f29847b = new HashMap<>();

        /* JADX INFO: compiled from: RNCWebViewModuleImpl.java */
        protected enum a {
            UNDECIDED,
            SHOULD_OVERRIDE,
            DO_NOT_OVERRIDE
        }

        protected d() {
        }

        public synchronized AtomicReference<a> a(Double d10) {
            return this.f29847b.get(d10);
        }

        public synchronized p340w0.c<Double, AtomicReference<a>> b() {
            double d10;
            AtomicReference<a> atomicReference;
            d10 = this.f29846a;
            this.f29846a = 1.0d + d10;
            atomicReference = new AtomicReference<>(a.UNDECIDED);
            this.f29847b.put(Double.valueOf(d10), atomicReference);
            return new p340w0.c<>(Double.valueOf(d10), atomicReference);
        }

        public synchronized void c(Double d10) {
            this.f29847b.remove(d10);
        }
    }

    public n(ReactApplicationContext reactApplicationContext) {
        this.f29831q = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    private Boolean c(String str) {
        if (str.matches("\\.\\w+")) {
            str = m(str.replace(".", ""));
        }
        return Boolean.valueOf(str.isEmpty() || str.toLowerCase().contains(c.IMAGE.f29845q));
    }

    private Boolean d(String[] strArr) {
        String[] strArrI = i(strArr);
        return Boolean.valueOf(g(strArrI, c.DEFAULT.f29845q).booleanValue() || g(strArrI, c.IMAGE.f29845q).booleanValue());
    }

    private Boolean e(String str) {
        if (str.matches("\\.\\w+")) {
            str = m(str.replace(".", ""));
        }
        return Boolean.valueOf(str.isEmpty() || str.toLowerCase().contains(c.VIDEO.f29845q));
    }

    private Boolean f(String[] strArr) {
        String[] strArrI = i(strArr);
        return Boolean.valueOf(g(strArrI, c.DEFAULT.f29845q).booleanValue() || g(strArrI, c.VIDEO.f29845q).booleanValue());
    }

    private Boolean g(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private String[] i(String[] strArr) {
        if (w(strArr).booleanValue()) {
            return new String[]{c.DEFAULT.f29845q};
        }
        String[] strArr2 = new String[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str = strArr[i10];
            if (str.matches("\\.\\w+")) {
                String strM = m(str.replace(".", ""));
                if (strM != null) {
                    strArr2[i10] = strM;
                } else {
                    strArr2[i10] = str;
                }
            } else {
                strArr2[i10] = str;
            }
        }
        return strArr2;
    }

    private Intent k(String str) {
        String strM = str.isEmpty() ? c.DEFAULT.f29845q : str;
        if (str.matches("\\.\\w+")) {
            strM = m(str.replace(".", ""));
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(strM);
        return intent;
    }

    private Intent l(String[] strArr, boolean z10) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(c.DEFAULT.f29845q);
        intent.putExtra("android.intent.extra.MIME_TYPES", i(strArr));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z10);
        return intent;
    }

    private String m(String str) {
        if (str != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        }
        return null;
    }

    private p331v6.f o() {
        ComponentCallbacks2 currentActivity = this.f29831q.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof p331v6.f) {
            return (p331v6.f) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    private p331v6.g s(String str, String str2) {
        return new a(str, str2);
    }

    private Boolean w(String[] strArr) {
        String str;
        boolean z10 = true;
        if (strArr.length != 0 && (strArr.length != 1 || (str = strArr[0]) == null || str.length() != 0)) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public boolean A(String[] strArr, boolean z10, ValueCallback<Uri[]> valueCallback, boolean z11) {
        Intent intentR;
        this.f29834w = valueCallback;
        Activity currentActivity = this.f29831q.getCurrentActivity();
        ArrayList arrayList = new ArrayList();
        Intent intentP = null;
        if (!v()) {
            if (d(strArr).booleanValue() && (intentP = p()) != null) {
                arrayList.add(intentP);
            }
            if (f(strArr).booleanValue() && (intentR = r()) != null) {
                arrayList.add(intentR);
            }
        }
        Intent intent = new Intent("android.intent.action.CHOOSER");
        if (!z11) {
            intent.putExtra("android.intent.extra.INTENT", l(strArr, z10));
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            intentP = intent;
        }
        if (intentP == null) {
            Log.w("RNCWebViewModule", "there is no Camera permission");
        } else if (intentP.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentP, 1);
        } else {
            Log.w("RNCWebViewModule", "there is no Activity to handle this Intent");
        }
        return true;
    }

    public void h(String str) {
        try {
            ((DownloadManager) this.f29831q.getSystemService("download")).enqueue(this.f29832u);
            Toast.makeText(this.f29831q, str, 1).show();
        } catch (IllegalArgumentException | SecurityException e10) {
            Log.w("RNCWebViewModule", "Unsupported URI, aborting download", e10);
        }
    }

    public File j(c cVar) {
        String str;
        String str2;
        int i10 = b.f29840a[cVar.ordinal()];
        if (i10 == 1) {
            String str3 = Environment.DIRECTORY_PICTURES;
            str = "image-";
            str2 = ".jpg";
        } else if (i10 != 2) {
            str = "";
            str2 = "";
        } else {
            String str4 = Environment.DIRECTORY_MOVIES;
            str = "video-";
            str2 = ".mp4";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(String.valueOf(System.currentTimeMillis()));
        sb2.append(str2);
        return File.createTempFile(str, str2, this.f29831q.getExternalFilesDir(null));
    }

    public Uri n(File file) {
        String packageName = this.f29831q.getPackageName();
        return androidx.core.content.c.h(this.f29831q, packageName + ".fileprovider", file);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        if (this.f29834w == null && this.f29833v == null) {
            return;
        }
        File file = this.f29835x;
        boolean z10 = false;
        boolean z11 = file != null && file.length() > 0;
        File file2 = this.f29836y;
        if (file2 != null && file2.length() > 0) {
            z10 = true;
        }
        if (i10 != 1) {
            if (i10 == 3) {
                if (i11 != -1) {
                    this.f29833v.onReceiveValue(null);
                } else if (z11) {
                    this.f29833v.onReceiveValue(n(this.f29835x));
                } else if (z10) {
                    this.f29833v.onReceiveValue(n(this.f29836y));
                } else {
                    this.f29833v.onReceiveValue(intent.getData());
                }
            }
        } else if (i11 != -1) {
            ValueCallback<Uri[]> valueCallback = this.f29834w;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } else if (z11) {
            this.f29834w.onReceiveValue(new Uri[]{n(this.f29835x)});
        } else if (z10) {
            this.f29834w.onReceiveValue(new Uri[]{n(this.f29836y)});
        } else {
            this.f29834w.onReceiveValue(q(intent, i11));
        }
        File file3 = this.f29835x;
        if (file3 != null && !z11) {
            file3.delete();
        }
        File file4 = this.f29836y;
        if (file4 != null && !z10) {
            file4.delete();
        }
        this.f29834w = null;
        this.f29833v = null;
        this.f29835x = null;
        this.f29836y = null;
    }

    public Intent p() {
        Intent intent;
        Throwable e10;
        try {
            File fileJ = j(c.IMAGE);
            this.f29835x = fileJ;
            Uri uriN = n(fileJ);
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
            try {
                intent.putExtra("output", uriN);
            } catch (IOException e11) {
                e10 = e11;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
            } catch (IllegalArgumentException e12) {
                e10 = e12;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
            }
        } catch (IOException | IllegalArgumentException e13) {
            intent = null;
            e10 = e13;
        }
        return intent;
    }

    public Uri[] q(Intent intent, int i10) {
        if (intent == null) {
            return null;
        }
        if (intent.getClipData() == null) {
            if (intent.getData() == null || i10 != -1) {
                return null;
            }
            return WebChromeClient.FileChooserParams.parseResult(i10, intent);
        }
        int itemCount = intent.getClipData().getItemCount();
        Uri[] uriArr = new Uri[itemCount];
        for (int i11 = 0; i11 < itemCount; i11++) {
            uriArr[i11] = intent.getClipData().getItemAt(i11).getUri();
        }
        return uriArr;
    }

    public Intent r() {
        Intent intent;
        Throwable e10;
        try {
            File fileJ = j(c.VIDEO);
            this.f29836y = fileJ;
            Uri uriN = n(fileJ);
            intent = new Intent("android.media.action.VIDEO_CAPTURE");
            try {
                intent.putExtra("output", uriN);
            } catch (IOException e11) {
                e10 = e11;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
            } catch (IllegalArgumentException e12) {
                e10 = e12;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
            }
        } catch (IOException | IllegalArgumentException e13) {
            intent = null;
            e10 = e13;
        }
        return intent;
    }

    public boolean t(String str, String str2) {
        Activity currentActivity = this.f29831q.getCurrentActivity();
        if (Build.VERSION.SDK_INT > 28) {
            return true;
        }
        boolean z10 = androidx.core.content.b.a(currentActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (!z10) {
            o().l(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1, s(str, str2));
        }
        return z10;
    }

    public boolean u() {
        return true;
    }

    protected boolean v() {
        Activity currentActivity = this.f29831q.getCurrentActivity();
        try {
            return Arrays.asList(currentActivity.getPackageManager().getPackageInfo(currentActivity.getApplicationContext().getPackageName(), 4096).requestedPermissions).contains("android.permission.CAMERA") && androidx.core.content.b.a(currentActivity, "android.permission.CAMERA") != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public void x(DownloadManager.Request request) {
        this.f29832u = request;
    }

    public void y(boolean z10, double d10) {
        AtomicReference<d.a> atomicReferenceA = f29830z.a(Double.valueOf(d10));
        if (atomicReferenceA != null) {
            synchronized (atomicReferenceA) {
                try {
                    atomicReferenceA.set(z10 ? d.a.DO_NOT_OVERRIDE : d.a.SHOULD_OVERRIDE);
                    atomicReferenceA.notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void z(String str, ValueCallback<Uri> valueCallback) {
        Intent intentR;
        Intent intentP;
        this.f29833v = valueCallback;
        Activity currentActivity = this.f29831q.getCurrentActivity();
        Intent intentCreateChooser = Intent.createChooser(k(str), "");
        ArrayList arrayList = new ArrayList();
        if (c(str).booleanValue() && (intentP = p()) != null) {
            arrayList.add(intentP);
        }
        if (e(str).booleanValue() && (intentR = r()) != null) {
            arrayList.add(intentR);
        }
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        if (intentCreateChooser.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentCreateChooser, 3);
        } else {
            Log.w("RNCWebViewModule", "there is no Activity to handle this Intent");
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
