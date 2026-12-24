package p141ib;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p079eb.e;
import p079eb.f;
import p079eb.h;
import p079eb.i;
import p079eb.o;
import p079eb.p;
import p156jb.d;
import p291sb.c;

/* JADX INFO: compiled from: AccountManagerDelegateFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: compiled from: AccountManagerDelegateFactory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37062a;

        static {
            int[] iArr = new int[p.values().length];
            f37062a = iArr;
            try {
                iArr[p.WEB_BROWSER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37062a[p.INAPP_WEBVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37062a[p.SSO_SERVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static List<e> b(Context context, List<o> list) {
        c cVar = new c(context);
        ArrayList arrayList = new ArrayList(list.size());
        for (o oVar : list) {
            int i10 = a.f37062a[oVar.d().ordinal()];
            if (i10 == 1) {
                arrayList.add(new d(context, oVar, cVar));
            } else if (i10 == 2) {
                arrayList.add(new p216nb.d(context, oVar, cVar));
            } else if (i10 == 3) {
                arrayList.add(new p186lb.c(context, oVar));
            }
        }
        return arrayList;
    }

    public static Set<String> c(Context context, List<o> list, boolean z10) {
        HashSet hashSet = new HashSet();
        d(context, hashSet);
        List<e> listB = b(context, list);
        if (z10) {
            Iterator<e> it = listB.iterator();
            while (it.hasNext()) {
                e(context, hashSet, it.next());
            }
        } else {
            for (e eVar : listB) {
                try {
                    if (eVar.c(context)) {
                        e(context, hashSet, eVar);
                        break;
                    }
                    continue;
                } catch (e unused) {
                    e(context, hashSet, eVar);
                } catch (i unused2) {
                }
            }
        }
        return hashSet;
    }

    private static Set<String> d(Context context, Set<String> set) {
        set.addAll(Eb.a.a(context));
        return set;
    }

    private static Set<String> e(Context context, Set<String> set, e eVar) {
        String[] strArrF;
        if (eVar != null && (strArrF = eVar.f(context)) != null) {
            set.addAll(Arrays.asList(strArrF));
        }
        return set;
    }

    private static void f(Context context, Set<String> set) throws f {
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (androidx.core.content.f.b(context, str) != 0) {
                hashSet.add(str);
            }
        }
        if (hashSet.size() > 0) {
            throw new f(hashSet);
        }
    }

    public p141ib.a a(Context context, i iVar, List<o> list) throws h, f {
        if (list != null) {
            HashSet hashSet = new HashSet();
            d(context, hashSet);
            List<e> listB = b(context, list);
            for (int i10 = 0; i10 < listB.size(); i10++) {
                e eVar = listB.get(i10);
                try {
                    if (eVar.c(context)) {
                        HashSet hashSet2 = new HashSet(hashSet);
                        e(context, hashSet2, eVar);
                        f(context, hashSet2);
                        return eVar.a(context, listB, i10, iVar);
                    }
                    continue;
                } catch (i unused) {
                }
            }
        }
        throw new h();
    }
}
