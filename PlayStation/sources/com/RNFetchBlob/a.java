package com.RNFetchBlob;

import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import ke.C;
import ke.x;
import ze.InterfaceC3374f;

/* JADX INFO: compiled from: RNFetchBlobBody.java */
/* JADX INFO: loaded from: classes.dex */
class a extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f22870b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ReadableArray f22872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f22874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g.e f22875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f22876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f22877i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f22871c = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f22878j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f22879k = Boolean.FALSE;

    /* JADX INFO: renamed from: com.RNFetchBlob.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNFetchBlobBody.java */
    static /* synthetic */ class C0285a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22880a;

        static {
            int[] iArr = new int[g.e.values().length];
            f22880a = iArr;
            try {
                iArr[g.e.SingleFile.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22880a[g.e.AsIs.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22880a[g.e.Others.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobBody.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f22882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f22883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f22884d;

        b(ReadableMap readableMap) {
            if (readableMap.hasKey("name")) {
                this.f22881a = readableMap.getString("name");
            }
            if (readableMap.hasKey("filename")) {
                this.f22882b = readableMap.getString("filename");
            }
            if (readableMap.hasKey("type")) {
                this.f22883c = readableMap.getString("type");
            } else {
                this.f22883c = this.f22882b == null ? "text/plain" : "application/octet-stream";
            }
            if (readableMap.hasKey("data")) {
                this.f22884d = readableMap.getString("data");
            }
        }
    }

    a(String str) {
        this.f22873e = str;
    }

    private ArrayList<b> l() throws IOException {
        int length;
        long length2;
        ArrayList<b> arrayList = new ArrayList<>();
        ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
        long jAvailable = 0;
        for (int i10 = 0; i10 < this.f22872d.size(); i10++) {
            b bVar = new b(this.f22872d.getMap(i10));
            arrayList.add(bVar);
            String str = bVar.f22884d;
            if (str == null) {
                h.a("RNFetchBlob multipart request builder has found a field without `data` property, the field `" + bVar.f22881a + "` will be removed implicitly.");
            } else {
                if (bVar.f22882b == null) {
                    length = str.getBytes().length;
                } else if (str.startsWith("RNFetchBlob-file://")) {
                    String strW = d.w(str.substring(19));
                    if (d.q(strW)) {
                        try {
                            length = reactApplicationContext.getAssets().open(strW.replace("bundle-assets://", "")).available();
                        } catch (IOException e10) {
                            h.a(e10.getLocalizedMessage());
                        }
                    } else {
                        length2 = new File(d.w(strW)).length();
                    }
                    jAvailable += length2;
                } else if (str.startsWith("RNFetchBlob-content://")) {
                    String strSubstring = str.substring(22);
                    InputStream inputStreamOpenInputStream = null;
                    try {
                        try {
                            inputStreamOpenInputStream = reactApplicationContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
                            jAvailable += (long) inputStreamOpenInputStream.available();
                        } catch (Throwable th) {
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception e11) {
                        h.a("Failed to estimate form data length from content URI:" + strSubstring + ", " + e11.getLocalizedMessage());
                        if (inputStreamOpenInputStream != null) {
                        }
                    }
                    inputStreamOpenInputStream.close();
                } else {
                    length = Base64.decode(str, 0).length;
                }
                length2 = length;
                jAvailable += length2;
            }
        }
        this.f22871c = jAvailable;
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x014a A[PHI: r10
      0x014a: PHI (r10v5 java.io.InputStream) = (r10v4 java.io.InputStream), (r10v6 java.io.InputStream) binds: [B:33:0x016f, B:27:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    private File m() throws IOException {
        String str = "RNFetchBlob-" + this.f22873e;
        File fileCreateTempFile = File.createTempFile("rnfb-form-tmp", "", RNFetchBlob.RCTContext.getCacheDir());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        ArrayList<b> arrayListL = l();
        ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
        Iterator<b> it = arrayListL.iterator();
        while (it.hasNext()) {
            b next = it.next();
            String str2 = next.f22884d;
            String str3 = next.f22881a;
            if (str3 != null && str2 != null) {
                String str4 = "--" + str + "\r\n";
                Iterator<b> it2 = it;
                if (next.f22882b != null) {
                    fileOutputStream.write(((str4 + "Content-Disposition: form-data; name=\"" + str3 + "\"; filename=\"" + next.f22882b + "\"\r\n") + "Content-Type: " + next.f22883c + "\r\n\r\n").getBytes());
                    if (str2.startsWith("RNFetchBlob-file://")) {
                        String strW = d.w(str2.substring(19));
                        if (d.q(strW)) {
                            try {
                                p(reactApplicationContext.getAssets().open(strW.replace("bundle-assets://", "")), fileOutputStream);
                            } catch (IOException e10) {
                                h.a("Failed to create form data asset :" + strW + ", " + e10.getLocalizedMessage());
                            }
                        } else {
                            File file = new File(d.w(strW));
                            if (file.exists()) {
                                p(new FileInputStream(file), fileOutputStream);
                            } else {
                                h.a("Failed to create form data from path :" + strW + ", file not exists.");
                            }
                        }
                    } else if (str2.startsWith("RNFetchBlob-content://")) {
                        String strSubstring = str2.substring(22);
                        InputStream inputStreamOpenInputStream = null;
                        try {
                            try {
                                inputStreamOpenInputStream = reactApplicationContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
                                p(inputStreamOpenInputStream, fileOutputStream);
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            } catch (Exception e11) {
                                h.a("Failed to create form data from content URI:" + strSubstring + ", " + e11.getLocalizedMessage());
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            }
                        } catch (Throwable th) {
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                            }
                            throw th;
                        }
                    } else {
                        fileOutputStream.write(Base64.decode(str2, 0));
                    }
                } else {
                    fileOutputStream.write(((str4 + "Content-Disposition: form-data; name=\"" + str3 + "\"\r\n") + "Content-Type: " + next.f22883c + "\r\n\r\n").getBytes());
                    fileOutputStream.write(next.f22884d.getBytes());
                }
                fileOutputStream.write("\r\n".getBytes());
                it = it2;
            }
        }
        fileOutputStream.write(("--" + str + "--\r\n").getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
        return fileCreateTempFile;
    }

    private void n(long j10) {
        f fVarJ = g.j(this.f22873e);
        if (fVarJ != null) {
            long j11 = this.f22871c;
            if (j11 == 0 || !fVarJ.a(j10 / j11)) {
                return;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("taskId", this.f22873e);
            writableMapCreateMap.putString("written", String.valueOf(j10));
            writableMapCreateMap.putString("total", String.valueOf(this.f22871c));
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) RNFetchBlob.RCTContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobProgress-upload", writableMapCreateMap);
        }
    }

    private InputStream o() throws Exception {
        if (!this.f22874f.startsWith("RNFetchBlob-file://")) {
            if (!this.f22874f.startsWith("RNFetchBlob-content://")) {
                try {
                    return new ByteArrayInputStream(Base64.decode(this.f22874f, 0));
                } catch (Exception e10) {
                    throw new Exception("error when getting request stream: " + e10.getLocalizedMessage());
                }
            }
            String strSubstring = this.f22874f.substring(22);
            try {
                return RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
            } catch (Exception e11) {
                throw new Exception("error when getting request stream for content URI: " + strSubstring, e11);
            }
        }
        String strW = d.w(this.f22874f.substring(19));
        if (d.q(strW)) {
            try {
                return RNFetchBlob.RCTContext.getAssets().open(strW.replace("bundle-assets://", ""));
            } catch (Exception e12) {
                throw new Exception("error when getting request stream from asset : " + e12.getLocalizedMessage());
            }
        }
        File file = new File(d.w(strW));
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            return new FileInputStream(file);
        } catch (Exception e13) {
            throw new Exception("error when getting request stream: " + e13.getLocalizedMessage());
        }
    }

    private void p(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[10240];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                inputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i10);
        }
    }

    private void q(InputStream inputStream, InterfaceC3374f interfaceC3374f) throws IOException {
        byte[] bArr = new byte[10240];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr, 0, 10240);
            if (i10 <= 0) {
                inputStream.close();
                return;
            } else {
                interfaceC3374f.j(bArr, 0, i10);
                j10 += (long) i10;
                n(j10);
            }
        }
    }

    @Override // ke.C
    public long a() {
        if (this.f22879k.booleanValue()) {
            return -1L;
        }
        return this.f22871c;
    }

    @Override // ke.C
    /* JADX INFO: renamed from: b */
    public x getContentType() {
        return this.f22876h;
    }

    @Override // ke.C
    public void i(InterfaceC3374f interfaceC3374f) {
        try {
            q(this.f22870b, interfaceC3374f);
        } catch (Exception e10) {
            h.a(e10.getLocalizedMessage());
            e10.printStackTrace();
        }
    }

    a j(boolean z10) {
        this.f22879k = Boolean.valueOf(z10);
        return this;
    }

    boolean k() {
        try {
            File file = this.f22877i;
            if (file == null || !file.exists()) {
                return true;
            }
            this.f22877i.delete();
            return true;
        } catch (Exception e10) {
            h.a(e10.getLocalizedMessage());
            return false;
        }
    }

    a r(ReadableArray readableArray) {
        this.f22872d = readableArray;
        try {
            this.f22877i = m();
            this.f22870b = new FileInputStream(this.f22877i);
            this.f22871c = this.f22877i.length();
        } catch (Exception e10) {
            e10.printStackTrace();
            h.a("RNFetchBlob failed to create request multipart body :" + e10.getLocalizedMessage());
        }
        return this;
    }

    a s(String str) {
        this.f22874f = str;
        if (str == null) {
            this.f22874f = "";
            this.f22875g = g.e.AsIs;
        }
        try {
            int i10 = C0285a.f22880a[this.f22875g.ordinal()];
            if (i10 == 1) {
                InputStream inputStreamO = o();
                this.f22870b = inputStreamO;
                this.f22871c = inputStreamO.available();
            } else if (i10 == 2) {
                this.f22871c = this.f22874f.getBytes().length;
                this.f22870b = new ByteArrayInputStream(this.f22874f.getBytes());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            h.a("RNFetchBlob failed to create single content request body :" + e10.getLocalizedMessage() + "\r\n");
        }
        return this;
    }

    a t(x xVar) {
        this.f22876h = xVar;
        return this;
    }

    a u(g.e eVar) {
        this.f22875g = eVar;
        return this;
    }
}
