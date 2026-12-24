package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TaskStackBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Iterable<Intent> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList<Intent> f16109q = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Context f16110u;

    /* JADX INFO: compiled from: TaskStackBuilder.java */
    public interface a {
        Intent n();
    }

    private x(Context context) {
        this.f16110u = context;
    }

    public static x m(Context context) {
        return new x(context);
    }

    public x b(Intent intent) {
        this.f16109q.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x c(Activity activity) {
        Intent intentN = activity instanceof a ? ((a) activity).n() : null;
        if (intentN == null) {
            intentN = k.a(activity);
        }
        if (intentN != null) {
            ComponentName component = intentN.getComponent();
            if (component == null) {
                component = intentN.resolveActivity(this.f16110u.getPackageManager());
            }
            f(component);
            b(intentN);
        }
        return this;
    }

    public x f(ComponentName componentName) {
        int size = this.f16109q.size();
        try {
            Intent intentB = k.b(this.f16110u, componentName);
            while (intentB != null) {
                this.f16109q.add(size, intentB);
                intentB = k.b(this.f16110u, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f16109q.iterator();
    }

    public void n() {
        o(null);
    }

    public void o(Bundle bundle) {
        if (this.f16109q.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f16109q.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.b.n(this.f16110u, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f16110u.startActivity(intent);
    }
}
