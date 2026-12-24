package je;

import android.os.Bundle;
import app.notifee.core.interfaces.MethodCallResult;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class m implements com.google.common.util.concurrent.j<List<v>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f37755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodCallResult f37756b;

    public m(List list, MethodCallResult methodCallResult) {
        this.f37755a = list;
        this.f37756b = methodCallResult;
    }

    @Override // com.google.common.util.concurrent.j
    public void a(Throwable th) {
        this.f37756b.onComplete(new Exception(th), this.f37755a);
    }

    @Override // com.google.common.util.concurrent.j
    public void onSuccess(List<v> list) {
        for (v vVar : list) {
            Bundle bundle = new Bundle();
            bundle.putBundle("notification", q.b(vVar.f37768b));
            bundle.putBundle("trigger", q.b(vVar.f37769c));
            this.f37755a.add(bundle);
        }
        this.f37756b.onComplete(null, this.f37755a);
    }
}
