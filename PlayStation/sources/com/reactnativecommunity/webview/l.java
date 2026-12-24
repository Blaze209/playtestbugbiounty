package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.uimanager.D0;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RNCWebViewManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 W2\u00020\u0001:\u0001jB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b#\u0010!J\u001f\u0010%\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b%\u0010\u0016J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\u000eJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\u000eJ\u001b\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020)\u0018\u00010(¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b2\u0010!J\u001d\u00104\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b6\u0010\u0016J\u001f\u00108\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b8\u0010!J\u001d\u0010:\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\b:\u00105J\u001d\u0010;\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\b;\u00105J\u001f\u0010=\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b=\u0010!J\u001f\u0010>\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b>\u0010!J\u001d\u0010?\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\b?\u00105J\u001d\u0010@\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\b@\u00105J\u001f\u0010A\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bA\u0010!J\u001d\u0010B\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bB\u00105J\u001d\u0010C\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bC\u00105J\u001d\u0010D\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bD\u00105J\u001d\u0010E\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bE\u00105J\u001d\u0010F\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bF\u00105J\u001d\u0010G\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bG\u00105J\u001d\u0010H\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\bH\u00105J\u001d\u0010J\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u0002¢\u0006\u0004\bJ\u00105J\u001d\u0010K\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bK\u00105J\u001d\u0010L\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bL\u00105J\u001f\u0010N\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bN\u0010!J\u001f\u0010P\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bP\u0010!J\u001d\u0010Q\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bQ\u00105J\u0017\u0010R\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bR\u0010SJ\u001d\u0010T\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\bT\u00105J\u001d\u0010U\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bU\u00105J\u0017\u0010V\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bV\u0010SJ\u001d\u0010W\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bW\u00105J\u001d\u0010X\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020)¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\bZ\u00105J\u001f\u0010[\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010-¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\b]\u00105J\u001f\u0010_\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b_\u0010!J\u001d\u0010a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\u0002¢\u0006\u0004\ba\u00105J\u001d\u0010b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bb\u00105J\u001d\u0010c\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bc\u00105J\u001d\u0010d\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\bd\u00105J\u001d\u0010e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0002¢\u0006\u0004\be\u00105J\u001d\u0010f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020)¢\u0006\u0004\bf\u0010YJ\u001d\u0010g\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\bg\u00105J\u001d\u0010h\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\bh\u00105J\u001d\u0010i\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\bi\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010dR\u0014\u0010m\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010oR\u0016\u0010q\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010dR\u0016\u0010r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010dR\u0018\u0010t\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010lR\u0018\u0010u\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010lR\u0016\u0010v\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010dR\u0018\u0010x\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010lR\u0018\u0010{\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010lR\u0014\u0010|\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010lR\u0014\u0010}\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010lR\u0014\u0010~\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010lR\u0014\u0010\u007f\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010lR\u0015\u0010\u0080\u0001\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bK\u0010lR\u0015\u0010\u0081\u0001\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u0010lR\u001d\u0010\u0084\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bL\u0010?\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001d\u0010\u0086\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bZ\u0010?\u001a\u0006\b\u0085\u0001\u0010\u0083\u0001R\u001d\u0010\u0088\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bN\u0010?\u001a\u0006\b\u0087\u0001\u0010\u0083\u0001R\u001d\u0010\u008a\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\b#\u0010?\u001a\u0006\b\u0089\u0001\u0010\u0083\u0001R\u001d\u0010\u008c\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\b%\u0010?\u001a\u0006\b\u008b\u0001\u0010\u0083\u0001R\u001d\u0010\u008e\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\b:\u0010?\u001a\u0006\b\u008d\u0001\u0010\u0083\u0001R\u001d\u0010\u0090\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bP\u0010?\u001a\u0006\b\u008f\u0001\u0010\u0083\u0001R\u001d\u0010\u0092\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bQ\u0010?\u001a\u0006\b\u0091\u0001\u0010\u0083\u0001R\u001d\u0010\u0094\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bR\u0010?\u001a\u0006\b\u0093\u0001\u0010\u0083\u0001R\u001d\u0010\u0096\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bT\u0010?\u001a\u0006\b\u0095\u0001\u0010\u0083\u0001R\u001d\u0010\u0098\u0001\u001a\u00020)8\u0006X\u0086D¢\u0006\u000e\n\u0004\bU\u0010?\u001a\u0006\b\u0097\u0001\u0010\u0083\u0001¨\u0006\u0099\u0001"}, d2 = {"Lcom/reactnativecommunity/webview/l;", "", "", "newArch", "<init>", "(Z)V", "Lcom/reactnativecommunity/webview/f;", "webView", "Lqc/E;", "j0", "(Lcom/reactnativecommunity/webview/f;)V", "Lcom/reactnativecommunity/webview/q;", "viewWrapper", "h0", "(Lcom/reactnativecommunity/webview/q;)V", "", "h", "()Ljava/lang/String;", "i", "Lcom/facebook/react/bridge/ReadableMap;", "source", "j", "(Lcom/reactnativecommunity/webview/q;Lcom/facebook/react/bridge/ReadableMap;)V", "Lcom/facebook/react/uimanager/D0;", "context", "c", "(Lcom/facebook/react/uimanager/D0;)Lcom/reactnativecommunity/webview/f;", "d", "(Lcom/facebook/react/uimanager/D0;)Lcom/reactnativecommunity/webview/q;", "e", "(Lcom/facebook/react/uimanager/D0;Lcom/reactnativecommunity/webview/f;)Lcom/reactnativecommunity/webview/q;", "userAgent", "g0", "(Lcom/reactnativecommunity/webview/q;Ljava/lang/String;)V", "applicationName", "u", "credential", "v", "l", "m", "", "", "g", "()Ljava/util/Map;", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "n", "(Lcom/reactnativecommunity/webview/q;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "mixedContentMode", "S", "allow", "q", "(Lcom/reactnativecommunity/webview/q;Z)V", "d0", "value", "Q", "enabled", "w", "E", "injectedJavaScript", "F", "G", "I", "H", "J", "K", "c0", "b0", "P", "N", "D", "L", "allowFileAccess", "o", "p", "r", "layerTypeString", "t", "cacheModeString", "x", "y", "z", "(Ljava/lang/String;)V", "A", "B", "M", "C", "R", "(Lcom/reactnativecommunity/webview/q;I)V", "s", "O", "(Lcom/reactnativecommunity/webview/q;Lcom/facebook/react/bridge/ReadableArray;)V", "T", "overScrollModeString", "U", "disabled", "W", "X", "Y", "Z", "a0", "e0", "f0", "i0", "V", "a", "b", "Ljava/lang/String;", "TAG", "Lcom/reactnativecommunity/webview/i;", "Lcom/reactnativecommunity/webview/i;", "mWebViewConfig", "mAllowsFullscreenVideo", "mAllowsProtectedMedia", "f", "mDownloadingMessage", "mLackPermissionToDownloadMessage", "mHasOnOpenWindowEvent", "Lcom/facebook/react/bridge/ReadableMap;", "mPendingSource", "mUserAgent", "k", "mUserAgentWithApplicationName", "HTML_ENCODING", "HTML_MIME_TYPE", "HTTP_METHOD_POST", "BLANK_URL", "DEFAULT_DOWNLOADING_MESSAGE", "DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE", "getCOMMAND_GO_BACK", "()I", "COMMAND_GO_BACK", "getCOMMAND_GO_FORWARD", "COMMAND_GO_FORWARD", "getCOMMAND_RELOAD", "COMMAND_RELOAD", "getCOMMAND_STOP_LOADING", "COMMAND_STOP_LOADING", "getCOMMAND_POST_MESSAGE", "COMMAND_POST_MESSAGE", "getCOMMAND_INJECT_JAVASCRIPT", "COMMAND_INJECT_JAVASCRIPT", "getCOMMAND_LOAD_URL", "COMMAND_LOAD_URL", "getCOMMAND_FOCUS", "COMMAND_FOCUS", "getCOMMAND_CLEAR_FORM_DATA", "COMMAND_CLEAR_FORM_DATA", "getCOMMAND_CLEAR_CACHE", "COMMAND_CLEAR_CACHE", "getCOMMAND_CLEAR_HISTORY", "COMMAND_CLEAR_HISTORY", "react-native-webview_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_CLEAR_CACHE;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_CLEAR_HISTORY;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean newArch;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private i mWebViewConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mAllowsFullscreenVideo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mAllowsProtectedMedia;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mDownloadingMessage;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mLackPermissionToDownloadMessage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean mHasOnOpenWindowEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ReadableMap mPendingSource;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private String mUserAgent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mUserAgentWithApplicationName;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final String HTML_ENCODING;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final String HTML_MIME_TYPE;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final String HTTP_METHOD_POST;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String BLANK_URL;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String DEFAULT_DOWNLOADING_MESSAGE;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_GO_BACK;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_GO_FORWARD;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_RELOAD;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_STOP_LOADING;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_POST_MESSAGE;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_INJECT_JAVASCRIPT;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_LOAD_URL;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_FOCUS;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final int COMMAND_CLEAR_FORM_DATA;

    /* JADX INFO: compiled from: RNCWebViewManagerImpl.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/reactnativecommunity/webview/l$b", "Lcom/reactnativecommunity/webview/c;", "Landroid/graphics/Bitmap;", "getDefaultVideoPoster", "()Landroid/graphics/Bitmap;", "react-native-webview_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends com.reactnativecommunity.webview.c {
        b(f fVar) {
            super(fVar);
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }
    }

    /* JADX INFO: compiled from: RNCWebViewManagerImpl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/reactnativecommunity/webview/l$c", "Lcom/reactnativecommunity/webview/c;", "Landroid/graphics/Bitmap;", "getDefaultVideoPoster", "()Landroid/graphics/Bitmap;", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "Lqc/E;", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "react-native-webview_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends com.reactnativecommunity.webview.c {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        final /* synthetic */ Activity f29827H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        final /* synthetic */ int f29828I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f fVar, Activity activity, int i10) {
            super(fVar);
            this.f29827H = activity;
            this.f29828I = i10;
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (this.f29749u == null) {
                return;
            }
            ViewGroup viewGroupC = c();
            if (viewGroupC.getRootView() != this.f29748q.getRootView()) {
                this.f29748q.getRootView().setVisibility(0);
            } else {
                this.f29748q.setVisibility(0);
            }
            this.f29827H.getWindow().clearFlags(512);
            viewGroupC.removeView(this.f29749u);
            this.f29750v.onCustomViewHidden();
            this.f29749u = null;
            this.f29750v = null;
            this.f29827H.setRequestedOrientation(this.f29828I);
            this.f29748q.getThemedReactContext().removeLifecycleEventListener(this);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(callback, "callback");
            if (this.f29749u != null) {
                callback.onCustomViewHidden();
                return;
            }
            this.f29749u = view;
            this.f29750v = callback;
            this.f29827H.setRequestedOrientation(-1);
            this.f29749u.setSystemUiVisibility(7942);
            this.f29827H.getWindow().setFlags(512, 512);
            this.f29749u.setBackgroundColor(-16777216);
            ViewGroup viewGroupC = c();
            viewGroupC.addView(this.f29749u, com.reactnativecommunity.webview.c.f29741G);
            if (viewGroupC.getRootView() != this.f29748q.getRootView()) {
                this.f29748q.getRootView().setVisibility(8);
            } else {
                this.f29748q.setVisibility(8);
            }
            this.f29748q.getThemedReactContext().addLifecycleEventListener(this);
        }
    }

    public l() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(f fVar, l lVar, String str, String str2, String str3, String str4, long j10) {
        RNCWebViewModule rNCWebViewModule = (RNCWebViewModule) fVar.getReactApplicationContext().getNativeModule(RNCWebViewModule.class);
        if (rNCWebViewModule == null) {
            return;
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            String strA = r.a(str, str3, str4);
            kotlin.jvm.internal.l.d(strA);
            String strC = m.a().c(strA, "_");
            String str5 = "Downloading " + strC;
            try {
                URL url = new URL(str);
                request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
            } catch (MalformedURLException e10) {
                Log.w(lVar.TAG, "Error getting cookie for DownloadManager", e10);
            }
            request.addRequestHeader("User-Agent", str2);
            request.setTitle(strC);
            request.setDescription(str5);
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strC);
            rNCWebViewModule.setDownloadRequest(request);
            if (rNCWebViewModule.grantFileDownloaderPermissions(lVar.h(), lVar.i())) {
                rNCWebViewModule.downloadFile(lVar.h());
            }
        } catch (IllegalArgumentException e11) {
            Log.w(lVar.TAG, "Unsupported URI, aborting download", e11);
        }
    }

    private final String h() {
        String str = this.mDownloadingMessage;
        return str == null ? this.DEFAULT_DOWNLOADING_MESSAGE : str;
    }

    private final void h0(q viewWrapper) {
        f webView = viewWrapper.getWebView();
        if (this.mUserAgent != null) {
            webView.getSettings().setUserAgentString(this.mUserAgent);
        } else if (this.mUserAgentWithApplicationName != null) {
            webView.getSettings().setUserAgentString(this.mUserAgentWithApplicationName);
        } else {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    private final String i() {
        String str = this.mLackPermissionToDownloadMessage;
        return str == null ? this.DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE : str;
    }

    private final void j(q viewWrapper, ReadableMap source) {
        byte[] bytes;
        f webView = viewWrapper.getWebView();
        if (source != null) {
            if (source.hasKey("html")) {
                String string = source.getString("html");
                String string2 = source.hasKey("baseUrl") ? source.getString("baseUrl") : "";
                kotlin.jvm.internal.l.d(string);
                webView.loadDataWithBaseURL(string2, string, this.HTML_MIME_TYPE, this.HTML_ENCODING, null);
                return;
            }
            if (source.hasKey("uri")) {
                String string3 = source.getString("uri");
                String url = webView.getUrl();
                if (url == null || !kotlin.jvm.internal.l.c(url, string3)) {
                    if (source.hasKey("method") && Zd.l.t(source.getString("method"), this.HTTP_METHOD_POST, true)) {
                        if (source.hasKey("body")) {
                            String string4 = source.getString("body");
                            try {
                                kotlin.jvm.internal.l.d(string4);
                                Charset charsetForName = Charset.forName("UTF-8");
                                kotlin.jvm.internal.l.f(charsetForName, "forName(...)");
                                bytes = string4.getBytes(charsetForName);
                                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                            } catch (UnsupportedEncodingException unused) {
                                kotlin.jvm.internal.l.d(string4);
                                bytes = string4.getBytes(Zd.d.UTF_8);
                                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                            }
                        } else {
                            bytes = null;
                        }
                        if (bytes == null) {
                            bytes = new byte[0];
                        }
                        kotlin.jvm.internal.l.d(string3);
                        webView.postUrl(string3, bytes);
                        return;
                    }
                    HashMap map = new HashMap();
                    if (source.hasKey("headers")) {
                        if (this.newArch) {
                            ReadableArray array = source.getArray("headers");
                            kotlin.jvm.internal.l.d(array);
                            Iterator<Object> it = array.toArrayList().iterator();
                            kotlin.jvm.internal.l.f(it, "iterator(...)");
                            while (it.hasNext()) {
                                Object next = it.next();
                                kotlin.jvm.internal.l.e(next, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                                HashMap map2 = (HashMap) next;
                                String str = (String) map2.get("name");
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = (String) map2.get("value");
                                if (str2 == null) {
                                    str2 = "";
                                }
                                Locale ENGLISH = Locale.ENGLISH;
                                kotlin.jvm.internal.l.f(ENGLISH, "ENGLISH");
                                String lowerCase = str.toLowerCase(ENGLISH);
                                kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                                if (kotlin.jvm.internal.l.c("user-agent", lowerCase)) {
                                    webView.getSettings().setUserAgentString(str2);
                                } else {
                                    map.put(str, str2);
                                }
                            }
                        } else {
                            ReadableMap map3 = source.getMap("headers");
                            kotlin.jvm.internal.l.d(map3);
                            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map3.keySetIterator();
                            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                                Locale ENGLISH2 = Locale.ENGLISH;
                                kotlin.jvm.internal.l.f(ENGLISH2, "ENGLISH");
                                String lowerCase2 = strNextKey.toLowerCase(ENGLISH2);
                                kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
                                if (kotlin.jvm.internal.l.c("user-agent", lowerCase2)) {
                                    webView.getSettings().setUserAgentString(map3.getString(strNextKey));
                                } else {
                                    map.put(strNextKey, map3.getString(strNextKey));
                                }
                            }
                        }
                    }
                    kotlin.jvm.internal.l.d(string3);
                    webView.loadUrl(string3, map);
                    return;
                }
                return;
            }
        }
        webView.loadUrl(this.BLANK_URL);
    }

    private final void j0(f webView) {
        Activity currentActivity = webView.getThemedReactContext().getCurrentActivity();
        if (this.mAllowsFullscreenVideo && currentActivity != null) {
            c cVar = new c(webView, currentActivity, currentActivity.getRequestedOrientation());
            cVar.f(this.mAllowsProtectedMedia);
            cVar.g(this.mHasOnOpenWindowEvent);
            webView.setWebChromeClient(cVar);
            return;
        }
        com.reactnativecommunity.webview.c cVar2 = (com.reactnativecommunity.webview.c) webView.getWebChromeClient();
        if (cVar2 != null) {
            cVar2.onHideCustomView();
        }
        b bVar = new b(webView);
        bVar.f(this.mAllowsProtectedMedia);
        bVar.g(this.mHasOnOpenWindowEvent);
        webView.setWebChromeClient(bVar);
    }

    public final void A(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        if (Build.VERSION.SDK_INT > 28) {
            if (E2.f.a("FORCE_DARK")) {
                E2.d.b(webView.getSettings(), enabled ? 2 : 0);
            }
            if (enabled && E2.f.a("FORCE_DARK_STRATEGY")) {
                E2.d.c(webView.getSettings(), 2);
            }
        }
    }

    public final void B(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setGeolocationEnabled(value);
    }

    public final void C(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        this.mHasOnOpenWindowEvent = value;
        j0(webView);
    }

    public final void D(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHasScrollEvent(value);
    }

    public final void E(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        if (enabled) {
            CookieManager.getInstance().removeAllCookies(null);
            webView.getSettings().setCacheMode(2);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    public final void F(q viewWrapper, String injectedJavaScript) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f29768q = injectedJavaScript;
    }

    public final void G(q viewWrapper, String value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f29769u = value;
    }

    public final void H(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f29773y = value;
    }

    public final void I(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f29772x = value;
    }

    public final void J(q viewWrapper, String value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setInjectedJavaScriptObject(value);
    }

    public final void K(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptCanOpenWindowsAutomatically(value);
    }

    public final void L(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptEnabled(enabled);
    }

    public final void M(String value) {
        this.mLackPermissionToDownloadMessage = value;
    }

    public final void N(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMediaPlaybackRequiresUserGesture(value);
    }

    public final void O(q viewWrapper, ReadableArray value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        if (value == null) {
            webView.setMenuCustomItems(null);
            return;
        }
        ArrayList<Object> arrayList = value.toArrayList();
        kotlin.jvm.internal.l.e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
        webView.setMenuCustomItems(arrayList);
    }

    public final void P(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setMessagingEnabled(value);
    }

    public final void Q(q viewWrapper, String value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f29757A = value;
    }

    public final void R(q viewWrapper, int value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMinimumFontSize(value);
    }

    public final void S(q viewWrapper, String mixedContentMode) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        if (mixedContentMode == null || kotlin.jvm.internal.l.c("never", mixedContentMode)) {
            webView.getSettings().setMixedContentMode(1);
        } else if (kotlin.jvm.internal.l.c("always", mixedContentMode)) {
            webView.getSettings().setMixedContentMode(0);
        } else if (kotlin.jvm.internal.l.c("compatibility", mixedContentMode)) {
            webView.getSettings().setMixedContentMode(2);
        }
    }

    public final void T(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f29763G = value;
    }

    public final void U(q viewWrapper, String overScrollModeString) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        int i10 = 0;
        if (overScrollModeString != null) {
            int iHashCode = overScrollModeString.hashCode();
            if (iHashCode == -1414557169) {
                overScrollModeString.equals("always");
            } else if (iHashCode != 104712844) {
                if (iHashCode == 951530617 && overScrollModeString.equals("content")) {
                    i10 = 1;
                }
            } else if (overScrollModeString.equals("never")) {
                i10 = 2;
            }
        }
        webView.setOverScrollMode(i10);
    }

    public final void V(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        if (E2.f.a("PAYMENT_REQUEST")) {
            E2.d.d(webView.getSettings(), enabled);
        }
    }

    public final void W(q viewWrapper, boolean disabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSaveFormData(!disabled);
    }

    public final void X(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        webView.getSettings().setLoadWithOverviewMode(value);
        webView.getSettings().setUseWideViewPort(value);
    }

    public final void Y(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setBuiltInZoomControls(value);
    }

    public final void Z(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDisplayZoomControls(value);
    }

    public final void a0(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSupportMultipleWindows(value);
    }

    public final void b0(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHorizontalScrollBarEnabled(value);
    }

    public final f c(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new f(context);
    }

    public final void c0(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setVerticalScrollBarEnabled(value);
    }

    public final q d(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        return e(context, c(context));
    }

    public final void d0(q viewWrapper, ReadableMap source) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        this.mPendingSource = source;
    }

    public final q e(D0 context, final f webView) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(webView, "webView");
        j0(webView);
        context.addLifecycleEventListener(webView);
        this.mWebViewConfig.a(webView);
        WebSettings settings = webView.getSettings();
        kotlin.jvm.internal.l.f(settings, "getSettings(...)");
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (p090f6.a.DEBUG) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        webView.setDownloadListener(new DownloadListener() { // from class: com.reactnativecommunity.webview.k
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                l.f(webView, this, str, str2, str3, str4, j10);
            }
        });
        return new q(context, webView);
    }

    public final void e0(q viewWrapper, int value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setTextZoom(value);
    }

    public final void f0(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        CookieManager.getInstance().setAcceptThirdPartyCookies(viewWrapper.getWebView(), enabled);
    }

    public final Map<String, Integer> g() {
        return p058d6.d.a().b("goBack", Integer.valueOf(this.COMMAND_GO_BACK)).b("goForward", Integer.valueOf(this.COMMAND_GO_FORWARD)).b("reload", Integer.valueOf(this.COMMAND_RELOAD)).b("stopLoading", Integer.valueOf(this.COMMAND_STOP_LOADING)).b("postMessage", Integer.valueOf(this.COMMAND_POST_MESSAGE)).b("injectJavaScript", Integer.valueOf(this.COMMAND_INJECT_JAVASCRIPT)).b("loadUrl", Integer.valueOf(this.COMMAND_LOAD_URL)).b("requestFocus", Integer.valueOf(this.COMMAND_FOCUS)).b("clearFormData", Integer.valueOf(this.COMMAND_CLEAR_FORM_DATA)).b("clearCache", Integer.valueOf(this.COMMAND_CLEAR_CACHE)).b("clearHistory", Integer.valueOf(this.COMMAND_CLEAR_HISTORY)).a();
    }

    public final void g0(q viewWrapper, String userAgent) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        this.mUserAgent = userAgent;
        h0(viewWrapper);
    }

    public final void i0(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        WebView.setWebContentsDebuggingEnabled(enabled);
    }

    public final void l(q viewWrapper) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        ReadableMap readableMap = this.mPendingSource;
        if (readableMap != null) {
            j(viewWrapper, readableMap);
        }
        this.mPendingSource = null;
    }

    public final void m(q viewWrapper) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        webView.getThemedReactContext().removeLifecycleEventListener(webView);
        webView.c();
        webView.f29766J = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void n(q viewWrapper, String commandId, ReadableArray args) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        kotlin.jvm.internal.l.g(commandId, "commandId");
        kotlin.jvm.internal.l.g(args, "args");
        f webView = viewWrapper.getWebView();
        switch (commandId.hashCode()) {
            case -1241591313:
                if (commandId.equals("goBack")) {
                    webView.goBack();
                    return;
                }
                return;
            case -948122918:
                if (commandId.equals("stopLoading")) {
                    webView.stopLoading();
                    return;
                }
                return;
            case -934641255:
                if (commandId.equals("reload")) {
                    webView.reload();
                    return;
                }
                return;
            case -759238347:
                if (commandId.equals("clearCache")) {
                    webView.clearCache(args.getBoolean(0));
                    return;
                }
                return;
            case -318289731:
                if (commandId.equals("goForward")) {
                    webView.goForward();
                    return;
                }
                return;
            case -265032709:
                if (commandId.equals("clearFormData")) {
                    webView.clearFormData();
                    return;
                }
                return;
            case 336631465:
                if (commandId.equals("loadUrl")) {
                    String string = args.getString(0);
                    if (string == null) {
                        throw new RuntimeException("Arguments for loading an url are null!");
                    }
                    webView.f29764H.b(false);
                    webView.loadUrl(string);
                    return;
                }
                return;
            case 903120263:
                if (commandId.equals("clearHistory")) {
                    webView.clearHistory();
                    return;
                }
                return;
            case 1280029577:
                if (commandId.equals("requestFocus")) {
                    webView.requestFocus();
                    return;
                }
                return;
            case 1490029383:
                if (commandId.equals("postMessage")) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", args.getString(0));
                        webView.h("(function () {var event;var data = " + jSONObject + ";try {event = new MessageEvent('message', data);} catch (e) {event = document.createEvent('MessageEvent');event.initMessageEvent('message', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();");
                        return;
                    } catch (JSONException e10) {
                        throw new RuntimeException(e10);
                    }
                }
                return;
            case 2104576510:
                if (commandId.equals("injectJavaScript")) {
                    webView.h(args.getString(0));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void o(q viewWrapper, boolean allowFileAccess) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccess(allowFileAccess);
    }

    public final void p(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccessFromFileURLs(value);
    }

    public final void q(q viewWrapper, boolean allow) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowUniversalAccessFromFileURLs(allow);
    }

    public final void r(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        this.mAllowsFullscreenVideo = value;
        j0(webView);
    }

    public final void s(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        this.mAllowsProtectedMedia = enabled;
        WebChromeClient webChromeClient = webView.getWebChromeClient();
        if (webChromeClient == null || !(webChromeClient instanceof com.reactnativecommunity.webview.c)) {
            return;
        }
        ((com.reactnativecommunity.webview.c) webChromeClient).f(enabled);
    }

    public final void t(q viewWrapper, String layerTypeString) {
        int i10;
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        f webView = viewWrapper.getWebView();
        if (kotlin.jvm.internal.l.c(layerTypeString, "hardware")) {
            i10 = 2;
        } else {
            i10 = kotlin.jvm.internal.l.c(layerTypeString, "software") ? 1 : 0;
        }
        webView.setLayerType(i10, null);
    }

    public final void u(q viewWrapper, String applicationName) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        if (applicationName != null) {
            this.mUserAgentWithApplicationName = WebSettings.getDefaultUserAgent(viewWrapper.getWebView().getContext()) + " " + applicationName;
        } else {
            this.mUserAgentWithApplicationName = null;
        }
        h0(viewWrapper);
    }

    public final void v(q viewWrapper, ReadableMap credential) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setBasicAuthCredential((credential != null && credential.hasKey("username") && credential.hasKey("password")) ? new a(credential.getString("username"), credential.getString("password")) : null);
    }

    public final void w(q viewWrapper, boolean enabled) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setCacheMode(enabled ? -1 : 2);
    }

    public final void x(q viewWrapper, String cacheModeString) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        WebSettings settings = viewWrapper.getWebView().getSettings();
        int i10 = -1;
        if (cacheModeString != null) {
            switch (cacheModeString.hashCode()) {
                case -2059164003:
                    if (cacheModeString.equals("LOAD_NO_CACHE")) {
                        i10 = 2;
                    }
                    break;
                case -1215135800:
                    cacheModeString.equals("LOAD_DEFAULT");
                    break;
                case -873877826:
                    if (cacheModeString.equals("LOAD_CACHE_ELSE_NETWORK")) {
                        i10 = 1;
                    }
                    break;
                case 1548620642:
                    if (cacheModeString.equals("LOAD_CACHE_ONLY")) {
                        i10 = 3;
                    }
                    break;
            }
        }
        settings.setCacheMode(i10);
    }

    public final void y(q viewWrapper, boolean value) {
        kotlin.jvm.internal.l.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDomStorageEnabled(value);
    }

    public final void z(String value) {
        this.mDownloadingMessage = value;
    }

    public l(boolean z10) {
        this.newArch = z10;
        this.TAG = "RNCWebViewManagerImpl";
        this.mWebViewConfig = new i() { // from class: com.reactnativecommunity.webview.j
            @Override // com.reactnativecommunity.webview.i
            public final void a(WebView webView) {
                l.k(webView);
            }
        };
        this.HTML_ENCODING = "UTF-8";
        this.HTML_MIME_TYPE = "text/html";
        this.HTTP_METHOD_POST = "POST";
        this.BLANK_URL = "about:blank";
        this.DEFAULT_DOWNLOADING_MESSAGE = "Downloading";
        this.DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files.";
        this.COMMAND_GO_BACK = 1;
        this.COMMAND_GO_FORWARD = 2;
        this.COMMAND_RELOAD = 3;
        this.COMMAND_STOP_LOADING = 4;
        this.COMMAND_POST_MESSAGE = 5;
        this.COMMAND_INJECT_JAVASCRIPT = 6;
        this.COMMAND_LOAD_URL = 7;
        this.COMMAND_FOCUS = 8;
        this.COMMAND_CLEAR_FORM_DATA = 1000;
        this.COMMAND_CLEAR_CACHE = 1001;
        this.COMMAND_CLEAR_HISTORY = 1002;
    }

    public /* synthetic */ l(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(WebView webView) {
    }
}
