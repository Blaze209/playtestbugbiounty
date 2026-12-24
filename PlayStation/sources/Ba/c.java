package Ba;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: PsEventWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f1066a = new a();

    /* JADX INFO: compiled from: PsEventWebAppHandler.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Pattern> f1067a;

        a() {
            ArrayList arrayList = new ArrayList();
            this.f1067a = arrayList;
            arrayList.add(Pattern.compile("^social\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^my\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^compete\\.([^/?#.]+\\.)*playstation\\.com$"));
        }

        @Override // Ba.e
        public boolean a(Uri uri) {
            if (uri == null || !"https".equals(uri.getScheme())) {
                return false;
            }
            String authority = uri.getAuthority();
            if (TextUtils.isEmpty(authority)) {
                return false;
            }
            Iterator<Pattern> it = this.f1067a.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(authority).matches()) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // Ba.g
    protected boolean b(WebView webView, Uri uri) {
        return false;
    }

    @Override // Ba.g
    protected final boolean c(Uri uri) {
        return f1066a.a(uri);
    }
}
