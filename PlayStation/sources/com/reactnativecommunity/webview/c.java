package com.reactnativecommunity.webview;

import android.R;
import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J0;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: RNCWebChromeClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends WebChromeClient implements LifecycleEventListener {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    protected static final FrameLayout.LayoutParams f29741G = new FrameLayout.LayoutParams(-1, -1, 17);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected boolean f29742A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected List<String> f29743B = new ArrayList();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected f.d f29744C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected boolean f29745D = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected boolean f29746E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p331v6.g f29747F = new p331v6.g() { // from class: com.reactnativecommunity.webview.b
        @Override // p331v6.g
        public final boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
            return this.f29740q.d(i10, strArr, iArr);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected f f29748q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected View f29749u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected WebChromeClient.CustomViewCallback f29750v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected PermissionRequest f29751w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected List<String> f29752x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected GeolocationPermissions.Callback f29753y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected String f29754z;

    /* JADX INFO: compiled from: RNCWebChromeClient.java */
    class a extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebView f29755a;

        a(WebView webView) {
            this.f29755a = webView;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("targetUrl", str);
            WebView webView2 = this.f29755a;
            ((f) webView2).g(webView2, new Ja.i(q.a(this.f29755a), writableMapCreateMap));
            return true;
        }
    }

    public c(f fVar) {
        this.f29748q = fVar;
    }

    private p331v6.f b() {
        ComponentCallbacks2 currentActivity = this.f29748q.getThemedReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof p331v6.f) {
            return (p331v6.f) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d(int i10, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        GeolocationPermissions.Callback callback;
        String str;
        this.f29742A = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            String str2 = strArr[i11];
            boolean z11 = iArr[i11] == 0;
            if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = this.f29753y) != null && (str = this.f29754z) != null) {
                if (z11) {
                    callback.invoke(str, true, false);
                } else {
                    callback.invoke(str, false, false);
                }
                this.f29753y = null;
                this.f29754z = null;
            }
            if (str2.equals("android.permission.RECORD_AUDIO")) {
                if (z11 && (list4 = this.f29752x) != null) {
                    list4.add("android.webkit.resource.AUDIO_CAPTURE");
                }
                z10 = true;
            }
            if (str2.equals("android.permission.CAMERA")) {
                if (z11 && (list3 = this.f29752x) != null) {
                    list3.add("android.webkit.resource.VIDEO_CAPTURE");
                }
                z10 = true;
            }
            if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (z11 && (list2 = this.f29752x) != null) {
                    list2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                }
                z10 = true;
            }
        }
        if (z10 && (permissionRequest = this.f29751w) != null && (list = this.f29752x) != null) {
            permissionRequest.grant((String[]) list.toArray(new String[0]));
            this.f29751w = null;
            this.f29752x = null;
        }
        if (this.f29743B.isEmpty()) {
            return true;
        }
        e(this.f29743B);
        return false;
    }

    private synchronized void e(List<String> list) {
        if (this.f29742A) {
            this.f29743B.addAll(list);
            return;
        }
        p331v6.f fVarB = b();
        this.f29742A = true;
        fVarB.l((String[]) list.toArray(new String[0]), 3, this.f29747F);
        this.f29743B.clear();
    }

    protected ViewGroup c() {
        return (ViewGroup) this.f29748q.getThemedReactContext().getCurrentActivity().findViewById(R.id.content);
    }

    public void f(boolean z10) {
        this.f29745D = z10;
    }

    public void g(boolean z10) {
        this.f29746E = z10;
    }

    public void h(f.d dVar) {
        this.f29744C = dVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (p090f6.a.DEBUG) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f29746E) {
            webView2.setWebViewClient(new a(webView));
        }
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (androidx.core.content.b.a(this.f29748q.getThemedReactContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            callback.invoke(str, true, false);
            return;
        }
        this.f29753y = callback;
        this.f29754z = str;
        e(Collections.singletonList("android.permission.ACCESS_FINE_LOCATION"));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        View view = this.f29749u;
        if (view == null || view.getSystemUiVisibility() == 7942) {
            return;
        }
        this.f29749u.setSystemUiVisibility(7942);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        this.f29752x = new ArrayList();
        ArrayList arrayList = new ArrayList();
        String[] resources = permissionRequest.getResources();
        int length = resources.length;
        int i10 = 0;
        while (true) {
            String str = null;
            if (i10 >= length) {
                break;
            }
            String str2 = resources[i10];
            if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                str = "android.permission.RECORD_AUDIO";
            } else if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                str = "android.permission.CAMERA";
            } else if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (this.f29745D) {
                    this.f29752x.add(str2);
                } else {
                    str = "android.webkit.resource.PROTECTED_MEDIA_ID";
                }
            }
            if (str != null) {
                if (androidx.core.content.b.a(this.f29748q.getThemedReactContext(), str) == 0) {
                    this.f29752x.add(str2);
                } else {
                    arrayList.add(str);
                }
            }
            i10++;
        }
        if (arrayList.isEmpty()) {
            permissionRequest.grant((String[]) this.f29752x.toArray(new String[0]));
            this.f29752x = null;
        } else {
            this.f29751w = permissionRequest;
            e(arrayList);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i10) {
        super.onProgressChanged(webView, i10);
        String url = webView.getUrl();
        if (this.f29744C.a()) {
            return;
        }
        int iA = q.a(webView);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", iA);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putString("url", url);
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i10 / 100.0f);
        J0.c(this.f29748q.getThemedReactContext(), iA).c(new Ja.f(iA, writableMapCreateMap));
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return ((RNCWebViewModule) this.f29748q.getThemedReactContext().getNativeModule(RNCWebViewModule.class)).startPhotoPickerIntent(valueCallback, fileChooserParams.getAcceptTypes(), fileChooserParams.getMode() == 1, fileChooserParams.isCaptureEnabled());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }
}
