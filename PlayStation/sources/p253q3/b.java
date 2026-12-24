package p253q3;

import com.RNFetchBlob.f;
import com.RNFetchBlob.g;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import ke.E;
import ke.x;
import ze.C3373e;
import ze.InterfaceC3375g;
import ze.L;
import ze.M;
import ze.w;

/* JADX INFO: compiled from: RNFetchBlobFileResp.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends E {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f44933u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    E f44934v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f44935w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ReactApplicationContext f44937y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    FileOutputStream f44938z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f44936x = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f44932A = false;

    /* JADX INFO: compiled from: RNFetchBlobFileResp.java */
    private class a implements L {
        private void b(String str, long j10, long j11) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("taskId", str);
            writableMapCreateMap.putString("written", String.valueOf(j10));
            writableMapCreateMap.putString("total", String.valueOf(j11));
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) b.this.f44937y.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobProgress", writableMapCreateMap);
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            b.this.f44938z.close();
        }

        @Override // ze.L
        /* JADX INFO: renamed from: h */
        public M getTimeout() {
            return null;
        }

        @Override // ze.L
        public long x1(C3373e c3373e, long j10) {
            float contentLength;
            int i10 = (int) j10;
            try {
                byte[] bArr = new byte[i10];
                long j11 = b.this.f44934v.b().read(bArr, 0, i10);
                b bVar = b.this;
                bVar.f44936x += j11 > 0 ? j11 : 0L;
                if (j11 > 0) {
                    bVar.f44938z.write(bArr, 0, (int) j11);
                } else if (bVar.getContentLength() == -1 && j11 == -1) {
                    b.this.f44932A = true;
                }
                f fVarI = g.i(b.this.f44933u);
                if (b.this.getContentLength() != 0) {
                    if (b.this.getContentLength() != -1) {
                        b bVar2 = b.this;
                        contentLength = bVar2.f44936x / bVar2.getContentLength();
                    } else {
                        contentLength = b.this.f44932A ? 1.0f : 0.0f;
                    }
                    if (fVarI != null && fVarI.a(contentLength)) {
                        if (b.this.getContentLength() != -1) {
                            b bVar3 = b.this;
                            b(bVar3.f44933u, bVar3.f44936x, bVar3.getContentLength());
                        } else {
                            b bVar4 = b.this;
                            if (bVar4.f44932A) {
                                String str = bVar4.f44933u;
                                long j12 = bVar4.f44936x;
                                b(str, j12, j12);
                            } else {
                                b(bVar4.f44933u, 0L, bVar4.getContentLength());
                            }
                        }
                    }
                }
                return j11;
            } catch (Exception unused) {
                return -1L;
            }
        }

        private a() {
        }
    }

    public b(ReactApplicationContext reactApplicationContext, String str, E e10, String str2, boolean z10) throws IOException {
        this.f44937y = reactApplicationContext;
        this.f44933u = str;
        this.f44934v = e10;
        this.f44935w = str2;
        if (str2 != null) {
            boolean z11 = !z10;
            String strReplace = str2.replace("?append=true", "");
            this.f44935w = strReplace;
            File file = new File(strReplace);
            File parentFile = file.getParentFile();
            if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
                if (!file.exists()) {
                    file.createNewFile();
                }
                this.f44938z = new FileOutputStream(new File(strReplace), z11);
            } else {
                throw new IllegalStateException("Couldn't create dir: " + parentFile);
            }
        }
    }

    @Override // ke.E
    /* JADX INFO: renamed from: A */
    public x getF38232u() {
        return this.f44934v.getF38232u();
    }

    public boolean S() {
        return this.f44936x == getContentLength() || (getContentLength() == -1 && this.f44932A);
    }

    @Override // ke.E
    /* JADX INFO: renamed from: t */
    public long getContentLength() {
        return this.f44934v.getContentLength();
    }

    @Override // ke.E
    /* JADX INFO: renamed from: z1 */
    public InterfaceC3375g getBodySource() {
        return w.d(new a());
    }
}
