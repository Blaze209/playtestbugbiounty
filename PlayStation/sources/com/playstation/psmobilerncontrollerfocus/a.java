package com.playstation.psmobilerncontrollerfocus;

import android.graphics.Color;
import com.rnlineargradient.LinearGradientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PSMColors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/a;", "", "a", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Integer[] f29546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Integer[] f29547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Integer[] f29548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Integer[] f29549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Integer[][] f29550f;

    /* JADX INFO: renamed from: com.playstation.psmobilerncontrollerfocus.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PSMColors.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\tR(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\tR.\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001eR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001e¨\u0006*"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/a$a;", "", "<init>", "()V", "", "", LinearGradientManager.PROP_COLORS, "Lqc/E;", "r", "([Ljava/lang/Integer;)V", "m", "()I", "PSMFocusMin", "j", "PSMFocusLow", "l", "PSMFocusMid", "i", "PSMFocusHigh", "k", "PSMFocusMax", "n", "()[[Ljava/lang/Integer;", "strokeColors", "h", "()[Ljava/lang/Integer;", "fillGradientColors", "d", "appearGradientColors", "cachedAppearGradientColors", "[Ljava/lang/Integer;", "e", "o", "cachedFillGradientColors", "f", "p", "cachedStrokeColors", "[[Ljava/lang/Integer;", "g", "q", "([[Ljava/lang/Integer;)V", "defaultColors", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Integer[] d() {
            return new Integer[]{Integer.valueOf(m()), Integer.valueOf(m()), Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(k())};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Integer[] h() {
            return new Integer[]{Integer.valueOf(m()), Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(j()), Integer.valueOf(m())};
        }

        private final int i() {
            return a.f29547c[3].intValue();
        }

        private final int j() {
            return a.f29547c[1].intValue();
        }

        private final int k() {
            return a.f29547c[4].intValue();
        }

        private final int l() {
            return a.f29547c[2].intValue();
        }

        private final int m() {
            return a.f29547c[0].intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Integer[][] n() {
            return new Integer[][]{new Integer[]{Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(k()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(j())}, new Integer[]{Integer.valueOf(k()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(k())}, new Integer[]{Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(k()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(i())}, new Integer[]{Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(i()), Integer.valueOf(l())}, new Integer[]{Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(k()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(j())}, new Integer[]{Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(k()), Integer.valueOf(l())}, new Integer[]{Integer.valueOf(j()), Integer.valueOf(l()), Integer.valueOf(i()), Integer.valueOf(k()), Integer.valueOf(i()), Integer.valueOf(l()), Integer.valueOf(j())}};
        }

        public final Integer[] e() {
            return a.f29548d;
        }

        public final Integer[] f() {
            return a.f29549e;
        }

        public final Integer[][] g() {
            return a.f29550f;
        }

        public final void o(Integer[] numArr) {
            l.g(numArr, "<set-?>");
            a.f29548d = numArr;
        }

        public final void p(Integer[] numArr) {
            l.g(numArr, "<set-?>");
            a.f29549e = numArr;
        }

        public final void q(Integer[][] numArr) {
            l.g(numArr, "<set-?>");
            a.f29550f = numArr;
        }

        public final void r(Integer[] colors) {
            l.g(colors, "colors");
            a.f29547c = colors;
            o(d());
            p(h());
            q(n());
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        Integer[] numArr = {Integer.valueOf(Color.argb(0, 0, 0, 0)), Integer.valueOf(Color.argb(1, 31, 38, 52)), Integer.valueOf(Color.argb(50, 60, 59, 62)), Integer.valueOf(Color.argb(64, 155, 127, 94)), Integer.valueOf(Color.argb(255, 255, 255, 255))};
        f29546b = numArr;
        f29547c = numArr;
        f29548d = companion.d();
        f29549e = companion.h();
        f29550f = companion.n();
    }
}
