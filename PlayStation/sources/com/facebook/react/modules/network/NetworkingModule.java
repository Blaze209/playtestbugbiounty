package com.facebook.react.modules.network;

import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.C;
import ke.D;
import ke.E;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.t;
import ke.v;
import ke.x;
import ke.y;
import ke.z;
import ze.C3376h;
import ze.w;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = "Networking")
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static com.facebook.react.modules.network.c customClientBuilder;
    private final z mClient;
    private final com.facebook.react.modules.network.e mCookieHandler;
    private final com.facebook.react.modules.network.a mCookieJarContainer;
    private final String mDefaultUserAgent;
    private final List<e> mRequestBodyHandlers;
    private final Set<Integer> mRequestIds;
    private final List<f> mResponseHandlers;
    private boolean mShuttingDown;
    private final List<g> mUriHandlers;

    class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f24880a = System.nanoTime();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f24882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f24883d;

        a(String str, ReactApplicationContext reactApplicationContext, int i10) {
            this.f24881b = str;
            this.f24882c = reactApplicationContext;
            this.f24883d = i10;
        }

        @Override // com.facebook.react.modules.network.l
        public void a(long j10, long j11, boolean z10) {
            long jNanoTime = System.nanoTime();
            if ((z10 || NetworkingModule.shouldDispatch(jNanoTime, this.f24880a)) && !this.f24881b.equals("text")) {
                r.c(this.f24882c, this.f24883d, j10, j11);
                this.f24880a = jNanoTime;
            }
        }
    }

    class b implements InterfaceC2913f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f24885q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f24886u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f24887v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f24888w;

        b(int i10, ReactApplicationContext reactApplicationContext, String str, boolean z10) {
            this.f24885q = i10;
            this.f24886u = reactApplicationContext;
            this.f24887v = str;
            this.f24888w = z10;
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e interfaceC2912e, D d10) {
            if (NetworkingModule.this.mShuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.f24885q);
            r.h(this.f24886u, this.f24885q, d10.getCode(), NetworkingModule.translateHeaders(d10.getHeaders()), d10.getRequest().getUrl().getUrl());
            try {
                E body = d10.getBody();
                if ("gzip".equalsIgnoreCase(d10.S("Content-Encoding")) && body != null) {
                    ze.q qVar = new ze.q(body.getBodySource());
                    String strS = d10.S("Content-Type");
                    body = E.D(strS != null ? x.f(strS) : null, -1L, w.d(qVar));
                }
                for (f fVar : NetworkingModule.this.mResponseHandlers) {
                    if (fVar.b(this.f24887v)) {
                        r.a(this.f24886u, this.f24885q, fVar.a(body));
                        r.g(this.f24886u, this.f24885q);
                        return;
                    }
                }
                if (this.f24888w && this.f24887v.equals("text")) {
                    NetworkingModule.this.readWithProgress(this.f24885q, body);
                    r.g(this.f24886u, this.f24885q);
                    return;
                }
                String strI = "";
                if (this.f24887v.equals("text")) {
                    try {
                        strI = body.I();
                    } catch (IOException e10) {
                        if (!d10.getRequest().getMethod().equalsIgnoreCase("HEAD")) {
                            r.f(this.f24886u, this.f24885q, e10.getMessage(), e10);
                        }
                    }
                } else if (this.f24887v.equals(NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                    strI = Base64.encodeToString(body.c(), 2);
                }
                r.b(this.f24886u, this.f24885q, strI);
                r.g(this.f24886u, this.f24885q);
            } catch (IOException e11) {
                r.f(this.f24886u, this.f24885q, e11.getMessage(), e11);
            }
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
            String message;
            if (NetworkingModule.this.mShuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.f24885q);
            if (iOException.getMessage() != null) {
                message = iOException.getMessage();
            } else {
                message = "Error while executing request: " + iOException.getClass().getSimpleName();
            }
            r.f(this.f24886u, this.f24885q, message, iOException);
        }
    }

    class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f24890a = System.nanoTime();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f24891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24892c;

        c(ReactApplicationContext reactApplicationContext, int i10) {
            this.f24891b = reactApplicationContext;
            this.f24892c = i10;
        }

        @Override // com.facebook.react.modules.network.l
        public void a(long j10, long j11, boolean z10) {
            long jNanoTime = System.nanoTime();
            if (z10 || NetworkingModule.shouldDispatch(jNanoTime, this.f24890a)) {
                r.d(this.f24891b, this.f24892c, j10, j11);
                this.f24890a = jNanoTime;
            }
        }
    }

    class d extends GuardedAsyncTask<Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24894a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ReactContext reactContext, int i10) {
            super(reactContext);
            this.f24894a = i10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            p121h6.a.a(NetworkingModule.this.mClient, Integer.valueOf(this.f24894a));
        }
    }

    public interface e {
        boolean a(ReadableMap readableMap);

        C b(ReadableMap readableMap, String str);
    }

    public interface f {
        WritableMap a(E e10);

        boolean b(String str);
    }

    public interface g {
        WritableMap a(Uri uri);

        boolean b(Uri uri, String str);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, z zVar, List<com.facebook.react.modules.network.g> list) {
        super(reactApplicationContext);
        this.mRequestBodyHandlers = new ArrayList();
        this.mUriHandlers = new ArrayList();
        this.mResponseHandlers = new ArrayList();
        if (list != null) {
            z.a aVarC = zVar.C();
            Iterator<com.facebook.react.modules.network.g> it = list.iterator();
            while (it.hasNext()) {
                aVarC.b(it.next().create());
            }
            zVar = aVarC.c();
        }
        this.mClient = zVar;
        this.mCookieHandler = new com.facebook.react.modules.network.e(reactApplicationContext);
        this.mCookieJarContainer = (com.facebook.react.modules.network.a) zVar.getCookieJar();
        this.mShuttingDown = false;
        this.mDefaultUserAgent = str;
        this.mRequestIds = new HashSet();
    }

    private synchronized void addRequest(int i10) {
        this.mRequestIds.add(Integer.valueOf(i10));
    }

    private synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.mRequestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.mRequestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void cancelRequest(int i10) {
        new d(getReactApplicationContext(), i10).execute(new Void[0]);
    }

    private y.a constructMultipartBody(ReadableArray readableArray, String str, int i10) {
        x xVarF;
        y.a aVar = new y.a();
        aVar.d(x.f(str));
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        int size = readableArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            ReadableMap map = readableArray.getMap(i11);
            t tVarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (tVarExtractHeaders == null) {
                r.f(reactApplicationContextIfActiveOrWarn, i10, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strB = tVarExtractHeaders.b(CONTENT_TYPE_HEADER_NAME);
            if (strB != null) {
                xVarF = x.f(strB);
                tVarExtractHeaders = tVarExtractHeaders.n().h(CONTENT_TYPE_HEADER_NAME).e();
            } else {
                xVarF = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING)) {
                aVar.a(tVarExtractHeaders, C.c(xVarF, map.getString(REQUEST_BODY_KEY_STRING)));
            } else if (!map.hasKey("uri")) {
                r.f(reactApplicationContextIfActiveOrWarn, i10, "Unrecognized FormData part.", null);
            } else {
                if (xVarF == null) {
                    r.f(reactApplicationContextIfActiveOrWarn, i10, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string = map.getString("uri");
                InputStream inputStreamH = q.h(getReactApplicationContext(), string);
                if (inputStreamH == null) {
                    r.f(reactApplicationContextIfActiveOrWarn, i10, "Could not retrieve file for uri " + string, null);
                    return null;
                }
                aVar.a(tVarExtractHeaders, q.c(xVarF, inputStreamH));
            }
        }
        return aVar;
    }

    private t extractHeaders(ReadableArray readableArray, ReadableMap readableMap) {
        String str;
        if (readableArray == null) {
            return null;
        }
        t.a aVar = new t.a();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableArray array = readableArray.getArray(i10);
            if (array != null && array.size() == 2) {
                String strA = com.facebook.react.modules.network.f.a(array.getString(0));
                String string = array.getString(1);
                if (strA != null && string != null) {
                    aVar.d(strA, string);
                }
            }
            return null;
        }
        if (aVar.f(USER_AGENT_HEADER_NAME) == null && (str = this.mDefaultUserAgent) != null) {
            aVar.a(USER_AGENT_HEADER_NAME, str);
        }
        if (readableMap == null || !readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
            aVar.h(CONTENT_ENCODING_HEADER_NAME);
        }
        return aVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ D lambda$sendRequestInternal$0(String str, ReactApplicationContext reactApplicationContext, int i10, v.a aVar) {
        D dA = aVar.a(aVar.p());
        return dA.m0().b(new n(dA.getBody(), new a(str, reactApplicationContext, i10))).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readWithProgress(int i10, E e10) throws IOException {
        long jJ0;
        o oVar;
        InputStream inputStreamB;
        byte[] bArr;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        long contentLength = -1;
        try {
            try {
                n nVar = (n) e10;
                jJ0 = nVar.j0();
                try {
                    contentLength = nVar.getContentLength();
                    while (true) {
                        int i11 = inputStreamB.read(bArr);
                        if (i11 == -1) {
                            inputStreamB.close();
                            return;
                        }
                        r.e(reactApplicationContextIfActiveOrWarn, i10, oVar.a(bArr, i11), jJ0, contentLength);
                    }
                } catch (ClassCastException unused) {
                }
            } catch (ClassCastException unused2) {
                jJ0 = -1;
            }
            bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        } catch (Throwable th) {
            inputStreamB.close();
            throw th;
        }
        oVar = new o(e10.getF38232u() == null ? StandardCharsets.UTF_8 : e10.getF38232u().c(StandardCharsets.UTF_8));
        inputStreamB = e10.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeRequest(int i10) {
        this.mRequestIds.remove(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldDispatch(long j10, long j11) {
        return j11 + 100000000 < j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WritableMap translateHeaders(t tVar) {
        Bundle bundle = new Bundle();
        for (int i10 = 0; i10 < tVar.size(); i10++) {
            String strC = tVar.c(i10);
            if (bundle.containsKey(strC)) {
                bundle.putString(strC, bundle.getString(strC) + ", " + tVar.q(i10));
            } else {
                bundle.putString(strC, tVar.q(i10));
            }
        }
        return Arguments.fromBundle(bundle);
    }

    private C wrapRequestBodyWithProgressEmitter(C c10, int i10) {
        if (c10 == null) {
            return null;
        }
        return q.e(c10, new c(getReactApplicationContextIfActiveOrWarn(), i10));
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double d10) {
        int i10 = (int) d10;
        cancelRequest(i10);
        removeRequest(i10);
    }

    public void addRequestBodyHandler(e eVar) {
        this.mRequestBodyHandlers.add(eVar);
    }

    public void addResponseHandler(f fVar) {
        this.mResponseHandlers.add(fVar);
    }

    public void addUriHandler(g gVar) {
        this.mUriHandlers.add(gVar);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) {
        this.mCookieHandler.d(callback);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        this.mCookieJarContainer.c(new ke.w(this.mCookieHandler));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.mShuttingDown = true;
        cancelAllRequests();
        this.mCookieHandler.e();
        this.mCookieJarContainer.b();
        this.mRequestBodyHandlers.clear();
        this.mResponseHandlers.clear();
        this.mUriHandlers.clear();
    }

    public void removeRequestBodyHandler(e eVar) {
        this.mRequestBodyHandlers.remove(eVar);
    }

    public void removeResponseHandler(f fVar) {
        this.mResponseHandlers.remove(fVar);
    }

    public void removeUriHandler(g gVar) {
        this.mUriHandlers.remove(gVar);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String str, String str2, double d10, ReadableArray readableArray, ReadableMap readableMap, String str3, boolean z10, double d11, boolean z11) {
        int i10 = (int) d10;
        try {
            sendRequestInternal(str, str2, i10, readableArray, readableMap, str3, z10, (int) d11, z11);
        } catch (Throwable th) {
            M4.a.n("Networking", "Failed to send url request: " + str2, th);
            r.f(getReactApplicationContextIfActiveOrWarn(), i10, th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0183  */
    public void sendRequestInternal(String str, String str2, final int i10, ReadableArray readableArray, ReadableMap readableMap, final String str3, boolean z10, int i11, boolean z11) {
        e next;
        C cG;
        final ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(str2);
            for (g gVar : this.mUriHandlers) {
                if (gVar.b(uri, str3)) {
                    r.a(reactApplicationContextIfActiveOrWarn, i10, gVar.a(uri));
                    r.g(reactApplicationContextIfActiveOrWarn, i10);
                    return;
                }
            }
            try {
                B.a aVarL = new B.a().l(str2);
                if (i10 != 0) {
                    aVarL.k(Integer.valueOf(i10));
                }
                z.a aVarC = this.mClient.C();
                applyCustomBuilder(aVarC);
                if (!z11) {
                    aVarC.h(ke.n.f38493b);
                }
                if (z10) {
                    aVarC.b(new v() { // from class: com.facebook.react.modules.network.h
                        @Override // ke.v
                        public final D a(v.a aVar) {
                            return this.f24900a.lambda$sendRequestInternal$0(str3, reactApplicationContextIfActiveOrWarn, i10, aVar);
                        }
                    });
                }
                if (i11 != this.mClient.getCallTimeoutMillis()) {
                    aVarC.e(i11, TimeUnit.MILLISECONDS);
                }
                z zVarC = aVarC.c();
                t tVarExtractHeaders = extractHeaders(readableArray, readableMap);
                if (tVarExtractHeaders == null) {
                    r.f(reactApplicationContextIfActiveOrWarn, i10, "Unrecognized headers format", null);
                    return;
                }
                String strB = tVarExtractHeaders.b(CONTENT_TYPE_HEADER_NAME);
                String strB2 = tVarExtractHeaders.b(CONTENT_ENCODING_HEADER_NAME);
                aVarL.f(tVarExtractHeaders);
                if (readableMap == null) {
                    next = null;
                    break;
                }
                Iterator<e> it = this.mRequestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!next.a(readableMap));
                if (readableMap != null) {
                    Locale locale = Locale.ROOT;
                    if (str.toLowerCase(locale).equals("get") || str.toLowerCase(locale).equals("head")) {
                        cG = q.g(str);
                    } else if (next != null) {
                        cG = next.b(readableMap, strB);
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
                        if (strB == null) {
                            r.f(reactApplicationContextIfActiveOrWarn, i10, "Payload is set but no content-type header specified", null);
                            return;
                        }
                        String string = readableMap.getString(REQUEST_BODY_KEY_STRING);
                        x xVarF = x.f(strB);
                        if (q.i(strB2)) {
                            cG = q.d(xVarF, string);
                            if (cG == null) {
                                r.f(reactApplicationContextIfActiveOrWarn, i10, "Failed to gzip request body", null);
                                return;
                            }
                        } else {
                            cG = C.e(xVarF, string.getBytes(xVarF == null ? StandardCharsets.UTF_8 : xVarF.c(StandardCharsets.UTF_8)));
                        }
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_BASE64)) {
                        if (strB == null) {
                            r.f(reactApplicationContextIfActiveOrWarn, i10, "Payload is set but no content-type header specified", null);
                            return;
                        }
                        cG = C.d(x.f(strB), C3376h.e(readableMap.getString(REQUEST_BODY_KEY_BASE64)));
                    } else if (readableMap.hasKey("uri")) {
                        if (strB == null) {
                            r.f(reactApplicationContextIfActiveOrWarn, i10, "Payload is set but no content-type header specified", null);
                            return;
                        }
                        String string2 = readableMap.getString("uri");
                        InputStream inputStreamH = q.h(getReactApplicationContext(), string2);
                        if (inputStreamH == null) {
                            r.f(reactApplicationContextIfActiveOrWarn, i10, "Could not retrieve file for uri " + string2, null);
                            return;
                        }
                        cG = q.c(x.f(strB), inputStreamH);
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                        if (strB == null) {
                            strB = "multipart/form-data";
                        }
                        y.a aVarConstructMultipartBody = constructMultipartBody(readableMap.getArray(REQUEST_BODY_KEY_FORMDATA), strB, i10);
                        if (aVarConstructMultipartBody == null) {
                            return;
                        } else {
                            cG = aVarConstructMultipartBody.c();
                        }
                    } else {
                        cG = q.g(str);
                    }
                } else {
                    cG = q.g(str);
                }
                aVarL.g(str, wrapRequestBodyWithProgressEmitter(cG, i10));
                addRequest(i10);
                zVarC.a(aVarL.b()).D(new b(i10, reactApplicationContextIfActiveOrWarn, str3, z10));
            } catch (Exception e10) {
                r.f(reactApplicationContextIfActiveOrWarn, i10, e10.getMessage(), null);
            }
        } catch (IOException e11) {
            r.f(reactApplicationContextIfActiveOrWarn, i10, e11.getMessage(), e11);
        }
    }

    NetworkingModule(ReactApplicationContext reactApplicationContext, String str, z zVar) {
        this(reactApplicationContext, str, zVar, null);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, null, j.b(reactApplicationContext), null);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, List<com.facebook.react.modules.network.g> list) {
        this(reactApplicationContext, null, j.b(reactApplicationContext), list);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str) {
        this(reactApplicationContext, str, j.b(reactApplicationContext), null);
    }

    private static void applyCustomBuilder(z.a aVar) {
    }

    public static void setCustomClientBuilder(com.facebook.react.modules.network.c cVar) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double d10) {
    }
}
