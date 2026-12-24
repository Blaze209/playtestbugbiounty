package p253q3;

import com.RNFetchBlob.f;
import com.RNFetchBlob.g;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.nio.charset.Charset;
import ke.E;
import ke.x;
import ze.C3373e;
import ze.InterfaceC3375g;
import ze.L;
import ze.M;
import ze.w;

/* JADX INFO: compiled from: RNFetchBlobDefaultResp.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends E {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f44925u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ReactApplicationContext f44926v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    E f44927w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f44928x;

    public a(ReactApplicationContext reactApplicationContext, String str, E e10, boolean z10) {
        this.f44926v = reactApplicationContext;
        this.f44925u = str;
        this.f44927w = e10;
        this.f44928x = z10;
    }

    @Override // ke.E
    /* JADX INFO: renamed from: A */
    public x getF38232u() {
        return this.f44927w.getF38232u();
    }

    @Override // ke.E
    /* JADX INFO: renamed from: t */
    public long getContentLength() {
        return this.f44927w.getContentLength();
    }

    @Override // ke.E
    /* JADX INFO: renamed from: z1 */
    public InterfaceC3375g getBodySource() {
        return w.d(new C0496a(this.f44927w.getBodySource()));
    }

    /* JADX INFO: renamed from: q3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNFetchBlobDefaultResp.java */
    private class C0496a implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        InterfaceC3375g f44929q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        long f44930u = 0;

        C0496a(InterfaceC3375g interfaceC3375g) {
            this.f44929q = interfaceC3375g;
        }

        @Override // ze.L
        /* JADX INFO: renamed from: h */
        public M getTimeout() {
            return null;
        }

        @Override // ze.L
        public long x1(C3373e c3373e, long j10) {
            long jX1 = this.f44929q.x1(c3373e, j10);
            this.f44930u += jX1 > 0 ? jX1 : 0L;
            f fVarI = g.i(a.this.f44925u);
            long contentLength = a.this.getContentLength();
            if (fVarI != null && contentLength != 0 && fVarI.a(this.f44930u / a.this.getContentLength())) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("taskId", a.this.f44925u);
                writableMapCreateMap.putString("written", String.valueOf(this.f44930u));
                writableMapCreateMap.putString("total", String.valueOf(a.this.getContentLength()));
                if (a.this.f44928x) {
                    writableMapCreateMap.putString("chunk", c3373e.E0(Charset.defaultCharset()));
                } else {
                    writableMapCreateMap.putString("chunk", "");
                }
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) a.this.f44926v.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobProgress", writableMapCreateMap);
            }
            return jX1;
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
