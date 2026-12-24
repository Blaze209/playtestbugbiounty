package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: CustomTabColorSchemeParams.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f14982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f14983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f14984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f14985d;

    /* JADX INFO: compiled from: CustomTabColorSchemeParams.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f14986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f14987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f14988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f14989d;

        public b a() {
            return new b(this.f14986a, this.f14987b, this.f14988c, this.f14989d);
        }

        public a b(int i10) {
            this.f14987b = Integer.valueOf(i10);
            return this;
        }

        public a c(int i10) {
            this.f14986a = Integer.valueOf(i10 | (-16777216));
            return this;
        }
    }

    b(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f14982a = num;
        this.f14983b = num2;
        this.f14984c = num3;
        this.f14985d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f14982a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f14983b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f14984c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f14985d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
