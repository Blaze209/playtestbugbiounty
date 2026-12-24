package je;

import app.notifee.core.interfaces.MethodCallResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class n implements com.google.common.util.concurrent.j<List<v>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodCallResult f37757a;

    public n(MethodCallResult methodCallResult) {
        this.f37757a = methodCallResult;
    }

    @Override // com.google.common.util.concurrent.j
    public void a(Throwable th) {
        this.f37757a.onComplete(new Exception(th), null);
    }

    @Override // com.google.common.util.concurrent.j
    public void onSuccess(List<v> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<v> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f37767a);
        }
        this.f37757a.onComplete(null, arrayList);
    }
}
