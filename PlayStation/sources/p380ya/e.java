package p380ya;

import android.net.Uri;
import android.webkit.WebView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.d;
import com.facebook.react.views.scroll.k;
import io.branch.rnbranch.RNBranchModule;

/* JADX INFO: compiled from: WebViewEventFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static d a(WebView webView, String str) {
        return new b("backNoContentHistory", webView, str, null);
    }

    public static d b(WebView webView, String str) {
        return new b("contentTitleChange", webView, str, null);
    }

    public static d c(WebView webView, Uri uri) {
        WritableMap writableMapJ = j(uri);
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (writableMapJ.hasKey("code")) {
            writableMapCreateMap.putInt("code", Integer.parseInt(writableMapJ.getString("code")));
        }
        writableMapCreateMap.putMap(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, writableMapJ);
        return new b("customSchemeClose", webView, uri.toString(), writableMapCreateMap);
    }

    public static d d(WebView webView, Uri uri, int i10) {
        WritableMap writableMapJ = j(uri);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, writableMapJ);
        writableMapCreateMap.putInt("code", i10);
        return new b("customSchemeError", webView, uri.toString(), writableMapCreateMap);
    }

    public static d e(WebView webView, Uri uri) {
        WritableMap writableMapJ = j(uri);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, writableMapJ);
        return new b("customSchemeSignedOut", webView, uri.toString(), writableMapCreateMap);
    }

    public static d f(WebView webView, int i10, int i11, int i12, int i13) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("x", i10);
        writableMapCreateMap.putInt("y", i11);
        writableMapCreateMap.putInt("oldX", i12);
        writableMapCreateMap.putInt("oldY", i13);
        return new b(k.d(k.SCROLL), webView, null, writableMapCreateMap);
    }

    public static d g(WebView webView, String str, int i10, String str2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("code", i10);
        writableMapCreateMap.putString("description", str2);
        return new b("topLoadingError", webView, str, writableMapCreateMap);
    }

    public static d h(WebView webView, String str) {
        return new b("topLoadingFinish", webView, str, null);
    }

    public static d i(WebView webView, String str) {
        return new b("topLoadingStart", webView, str, null);
    }

    public static WritableMap j(Uri uri) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (uri != null) {
            for (String str : uri.getQueryParameterNames()) {
                if (str != null) {
                    writableMapCreateMap.putString(str, uri.getQueryParameter(str));
                }
            }
        }
        return writableMapCreateMap;
    }
}
