package com.playstation.ssowebview;

import android.webkit.WebView;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebViewUserAgentHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f29673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Locale f29674b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f29675c = null;

    /* JADX INFO: compiled from: WebViewUserAgentHelper.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f29677b;

        public a(String str, String str2) {
            this.f29676a = str;
            this.f29677b = str2;
        }

        public String a() {
            return this.f29676a;
        }

        public String b() {
            return this.f29677b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f29676a.equals(aVar.a()) && this.f29677b.equals(aVar.b());
        }
    }

    public e(WebView webView) {
        this.f29673a = webView;
    }

    private static String a(WebView webView, a aVar, Locale locale) {
        String userAgentString = webView.getSettings().getUserAgentString();
        Locale locale2 = Locale.getDefault();
        return Pattern.compile(String.format(" %s/.*$", aVar.a())).matcher(userAgentString).replaceAll("") + " " + aVar.a() + "/" + aVar.b() + "/" + locale.getLanguage().toLowerCase() + "-" + locale.getCountry().toUpperCase() + "/" + locale2.getLanguage().toLowerCase() + "-" + locale2.getCountry().toUpperCase();
    }

    private void d() {
        a aVar;
        Locale locale;
        WebView webView = this.f29673a;
        if (webView == null || (aVar = this.f29675c) == null || (locale = this.f29674b) == null) {
            return;
        }
        this.f29673a.getSettings().setUserAgentString(a(webView, aVar, locale));
    }

    public void b(String str, String str2) {
        Locale locale = new Locale(str, str2);
        if (locale.equals(this.f29674b)) {
            return;
        }
        this.f29674b = locale;
        d();
    }

    public void c(String str, String str2) {
        a aVar = new a(str, str2);
        if (aVar.equals(this.f29675c)) {
            return;
        }
        this.f29675c = aVar;
        d();
    }
}
