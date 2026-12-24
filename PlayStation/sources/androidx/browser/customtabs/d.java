package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: CustomTabsIntent.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f14990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f14991b;

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class a {
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class c {
        static void a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static final class C0189d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<Bundle> f14994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ActivityOptions f14995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<Bundle> f14996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SparseArray<Bundle> f14997f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f14998g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f15001j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f14992a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.browser.customtabs.b.a f14993b = new androidx.browser.customtabs.b.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f14999h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f15000i = true;

        private void c() {
            String strA = b.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundleExtra = this.f14992a.hasExtra("com.android.browser.headers") ? this.f14992a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strA);
            this.f14992a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void e(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f14992a.putExtras(bundle);
        }

        private void f() {
            if (this.f14995d == null) {
                this.f14995d = a.a();
            }
            c.a(this.f14995d, this.f15001j);
        }

        public d a() {
            if (!this.f14992a.hasExtra("android.support.customtabs.extra.SESSION")) {
                e(null, null);
            }
            ArrayList<Bundle> arrayList = this.f14994c;
            if (arrayList != null) {
                this.f14992a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f14996e;
            if (arrayList2 != null) {
                this.f14992a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f14992a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f15000i);
            this.f14992a.putExtras(this.f14993b.a().a());
            Bundle bundle = this.f14998g;
            if (bundle != null) {
                this.f14992a.putExtras(bundle);
            }
            if (this.f14997f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f14997f);
                this.f14992a.putExtras(bundle2);
            }
            this.f14992a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f14999h);
            int i10 = Build.VERSION.SDK_INT;
            c();
            if (i10 >= 34) {
                f();
            }
            ActivityOptions activityOptions = this.f14995d;
            return new d(this.f14992a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        @Deprecated
        public C0189d b() {
            this.f14992a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            return this;
        }

        @Deprecated
        public C0189d d(int i10) {
            this.f14993b.b(i10);
            return this;
        }

        public C0189d g(boolean z10) {
            this.f14992a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z10 ? 1 : 0);
            return this;
        }

        @Deprecated
        public C0189d h(int i10) {
            this.f14993b.c(i10);
            return this;
        }
    }

    d(Intent intent, Bundle bundle) {
        this.f14990a = intent;
        this.f14991b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f14990a.setData(uri);
        androidx.core.content.b.o(context, this.f14990a, this.f14991b);
    }
}
