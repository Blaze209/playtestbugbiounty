package B0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: renamed from: B0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CredentialProviderFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\t\u0010\bJ'\u0010\r\u001a\u0004\u0018\u00010\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00068G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010#R.\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00068G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b%\u0010\b\"\u0004\b&\u0010#¨\u0006("}, d2 = {"LB0/o;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LB0/n;", "f", "()LB0/n;", "e", "", "", "classNames", "d", "(Ljava/util/List;Landroid/content/Context;)LB0/n;", "a", "(Landroid/content/Context;)Ljava/util/List;", "", "shouldFallbackToPreU", "b", "(Z)LB0/n;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<set-?>", "Z", "getTestMode", "()Z", "setTestMode", "(Z)V", "testMode", "c", "LB0/n;", "getTestPostUProvider", "setTestPostUProvider", "(LB0/n;)V", "testPostUProvider", "getTestPreUProvider", "setTestPreUProvider", "testPreUProvider", "credentials_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C0674o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean testMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0673n testPostUProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0673n testPreUProvider;

    public C0674o(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
    }

    private final List<String> a(Context context) throws PackageManager.NameNotFoundException {
        String string;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            kotlin.jvm.internal.l.f(serviceInfoArr, "packageInfo.services");
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        return C3181o.P0(arrayList);
    }

    public static /* synthetic */ InterfaceC0673n c(C0674o c0674o, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return c0674o.b(z10);
    }

    private final InterfaceC0673n d(List<String> classNames, Context context) {
        Iterator<String> it = classNames.iterator();
        InterfaceC0673n interfaceC0673n = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName(it.next()).getConstructor(Context.class).newInstance(context);
                kotlin.jvm.internal.l.e(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                InterfaceC0673n interfaceC0673n2 = (InterfaceC0673n) objNewInstance;
                if (!interfaceC0673n2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (interfaceC0673n != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    interfaceC0673n = interfaceC0673n2;
                }
            } catch (Throwable unused) {
            }
        }
        return interfaceC0673n;
    }

    private final InterfaceC0673n e() {
        if (!this.testMode) {
            Q q10 = new Q(this.context);
            if (q10.isAvailableOnDevice()) {
                return q10;
            }
            return null;
        }
        InterfaceC0673n interfaceC0673n = this.testPostUProvider;
        if (interfaceC0673n == null) {
            return null;
        }
        kotlin.jvm.internal.l.d(interfaceC0673n);
        if (interfaceC0673n.isAvailableOnDevice()) {
            return this.testPostUProvider;
        }
        return null;
    }

    private final InterfaceC0673n f() throws PackageManager.NameNotFoundException {
        if (!this.testMode) {
            List<String> listA = a(this.context);
            if (listA.isEmpty()) {
                return null;
            }
            return d(listA, this.context);
        }
        InterfaceC0673n interfaceC0673n = this.testPreUProvider;
        if (interfaceC0673n == null) {
            return null;
        }
        kotlin.jvm.internal.l.d(interfaceC0673n);
        if (interfaceC0673n.isAvailableOnDevice()) {
            return this.testPreUProvider;
        }
        return null;
    }

    public final InterfaceC0673n b(boolean shouldFallbackToPreU) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            InterfaceC0673n interfaceC0673nE = e();
            return (interfaceC0673nE == null && shouldFallbackToPreU) ? f() : interfaceC0673nE;
        }
        if (i10 <= 33) {
            return f();
        }
        return null;
    }
}
