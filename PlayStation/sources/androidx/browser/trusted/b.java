package androidx.browser.trusted;

import android.app.Notification;
import android.os.Bundle;

/* JADX INFO: compiled from: TrustedWebActivityServiceConnection.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: TrustedWebActivityServiceConnection.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15025b;

        a(String str, int i10) {
            this.f15024a = str;
            this.f15025b = i10;
        }

        public static a a(Bundle bundle) {
            b.a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            b.a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            return new a(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
        }
    }

    /* JADX INFO: renamed from: androidx.browser.trusted.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TrustedWebActivityServiceConnection.java */
    static class C0190b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15026a;

        C0190b(String str) {
            this.f15026a = str;
        }

        public static C0190b a(Bundle bundle) {
            b.a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new C0190b(bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    /* JADX INFO: compiled from: TrustedWebActivityServiceConnection.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Notification f15029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f15030d;

        c(String str, int i10, Notification notification, String str2) {
            this.f15027a = str;
            this.f15028b = i10;
            this.f15029c = notification;
            this.f15030d = str2;
        }

        public static c a(Bundle bundle) {
            b.a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            b.a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            b.a(bundle, "android.support.customtabs.trusted.NOTIFICATION");
            b.a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new c(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    static void a(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        throw new IllegalArgumentException("Bundle must contain " + str);
    }
}
