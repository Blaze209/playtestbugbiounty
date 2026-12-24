package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: Api33Impl.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    static <T> T a(Bundle bundle, String str, Class<T> cls) {
        return (T) bundle.getParcelable(str, cls);
    }
}
