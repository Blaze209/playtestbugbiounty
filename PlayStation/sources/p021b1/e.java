package p021b1;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: CustomSpanBundler.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21785a = S.L0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21786b = S.L0(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f21787c = S.L0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f21788d = S.L0(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21789e = S.L0(4);

    public static ArrayList<Bundle> a(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (h hVar : (h[]) spanned.getSpans(0, spanned.length(), h.class)) {
            arrayList.add(b(spanned, hVar, 1, hVar.b()));
        }
        for (j jVar : (j[]) spanned.getSpans(0, spanned.length(), j.class)) {
            arrayList.add(b(spanned, jVar, 2, jVar.b()));
        }
        for (f fVar : (f[]) spanned.getSpans(0, spanned.length(), f.class)) {
            arrayList.add(b(spanned, fVar, 3, null));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f21785a, spanned.getSpanStart(obj));
        bundle2.putInt(f21786b, spanned.getSpanEnd(obj));
        bundle2.putInt(f21787c, spanned.getSpanFlags(obj));
        bundle2.putInt(f21788d, i10);
        if (bundle != null) {
            bundle2.putBundle(f21789e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i10 = bundle.getInt(f21785a);
        int i11 = bundle.getInt(f21786b);
        int i12 = bundle.getInt(f21787c);
        int i13 = bundle.getInt(f21788d, -1);
        Bundle bundle2 = bundle.getBundle(f21789e);
        if (i13 == 1) {
            spannable.setSpan(h.a((Bundle) C1774a.f(bundle2)), i10, i11, i12);
        } else if (i13 == 2) {
            spannable.setSpan(j.a((Bundle) C1774a.f(bundle2)), i10, i11, i12);
        } else {
            if (i13 != 3) {
                return;
            }
            spannable.setSpan(new f(), i10, i11, i12);
        }
    }
}
