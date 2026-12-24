package androidx.media3.ui;

import T8.A;
import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: SpannedToHtmlConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f20050a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f20052b;

        private b(String str, Map<String, String> map) {
            this.f20051a = str;
            this.f20052b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator<c> f20053e = new Comparator() { // from class: androidx.media3.ui.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d.c.e((d.c) obj, (d.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator<c> f20054f = new Comparator() { // from class: androidx.media3.ui.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d.c.f((d.c) obj, (d.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20058d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f20056b, cVar.f20056b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f20057c.compareTo(cVar2.f20057c);
            return iCompareTo != 0 ? iCompareTo : cVar.f20058d.compareTo(cVar2.f20058d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int f(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f20055a, cVar.f20055a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f20057c.compareTo(cVar.f20057c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f20058d.compareTo(cVar.f20058d);
        }

        private c(int i10, int i11, String str, String str2) {
            this.f20055a = i10;
            this.f20056b = i11;
            this.f20057c = str;
            this.f20058d = str2;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    private static final class C0248d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f20059a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<c> f20060b = new ArrayList();
    }

    public static b a(CharSequence charSequence, float f10) {
        if (charSequence == null) {
            return new b("", A.k());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(b(charSequence), A.k());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(androidx.media3.ui.b.a("bg_" + iIntValue), S.K("background-color:%s;", androidx.media3.ui.b.b(iIntValue)));
        }
        SparseArray<C0248d> sparseArrayC = c(spanned, f10);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i11 = 0;
        while (i10 < sparseArrayC.size()) {
            int iKeyAt = sparseArrayC.keyAt(i10);
            sb2.append(b(spanned.subSequence(i11, iKeyAt)));
            C0248d c0248d = sparseArrayC.get(iKeyAt);
            Collections.sort(c0248d.f20060b, c.f20054f);
            Iterator it2 = c0248d.f20060b.iterator();
            while (it2.hasNext()) {
                sb2.append(((c) it2.next()).f20058d);
            }
            Collections.sort(c0248d.f20059a, c.f20053e);
            Iterator it3 = c0248d.f20059a.iterator();
            while (it3.hasNext()) {
                sb2.append(((c) it3.next()).f20057c);
            }
            i10++;
            i11 = iKeyAt;
        }
        sb2.append(b(spanned.subSequence(i11, spanned.length())));
        return new b(sb2.toString(), map);
    }

    private static String b(CharSequence charSequence) {
        return f20050a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    private static SparseArray<C0248d> c(Spanned spanned, float f10) {
        SparseArray<C0248d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strE = e(obj, f10);
            String strD = d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strE != null) {
                C1774a.f(strD);
                c cVar = new c(spanStart, spanEnd, strE, strD);
                f(sparseArray, spanStart).f20059a.add(cVar);
                f(sparseArray, spanEnd).f20060b.add(cVar);
            }
        }
        return sparseArray;
    }

    private static String d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof p021b1.f) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof p021b1.j)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof p021b1.h) {
                return "<rt>" + b(((p021b1.h) obj).f21792a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    private static String e(Object obj, float f10) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return S.K("<span style='color:%s;'>", androidx.media3.ui.b.b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return S.K("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof p021b1.f) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return S.K("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f10));
        }
        if (obj instanceof RelativeSizeSpan) {
            return S.K("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return S.K("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof p021b1.h)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof p021b1.j)) {
                return null;
            }
            p021b1.j jVar = (p021b1.j) obj;
            return S.K("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", h(jVar.f21797a, jVar.f21798b), g(jVar.f21799c));
        }
        int i10 = ((p021b1.h) obj).f21793b;
        if (i10 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i10 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i10 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static C0248d f(SparseArray<C0248d> sparseArray, int i10) {
        C0248d c0248d = sparseArray.get(i10);
        if (c0248d != null) {
            return c0248d;
        }
        C0248d c0248d2 = new C0248d();
        sparseArray.put(i10, c0248d2);
        return c0248d2;
    }

    private static String g(int i10) {
        return i10 != 2 ? "over right" : "under left";
    }

    private static String h(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            sb2.append("filled ");
        } else if (i11 == 2) {
            sb2.append("open ");
        }
        if (i10 == 0) {
            sb2.append("none");
        } else if (i10 == 1) {
            sb2.append("circle");
        } else if (i10 == 2) {
            sb2.append("dot");
        } else if (i10 != 3) {
            sb2.append("unset");
        } else {
            sb2.append("sesame");
        }
        return sb2.toString();
    }
}
