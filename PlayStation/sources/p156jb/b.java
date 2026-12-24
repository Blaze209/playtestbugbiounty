package p156jb;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import p079eb.d;
import p141ib.c;

/* JADX INFO: compiled from: BrowserDelegateActivityClassResolver.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<Class<? extends Activity>> f37689c;

    static {
        ArrayList arrayList = new ArrayList();
        f37689c = arrayList;
        arrayList.add(p079eb.c.class);
        arrayList.add(d.class);
    }

    public b(p291sb.c cVar) {
        super(cVar, f37689c);
    }
}
