package Ca;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.bugsnag.android.internal.ImmutableConfigKt;

/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PackageInfo f1345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1348e;

    public b(Context context) {
        this.f1344a = context;
    }

    private void a() {
        if (this.f1346c == null || this.f1347d == null || this.f1348e == null) {
            return;
        }
        this.f1344a = null;
        this.f1345b = null;
    }

    private PackageInfo g() {
        PackageInfo packageInfo = this.f1345b;
        if (packageInfo != null) {
            return packageInfo;
        }
        try {
            this.f1345b = this.f1344a.getPackageManager().getPackageInfo(e(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return this.f1345b;
    }

    public String b() {
        String str = this.f1348e;
        if (str != null) {
            return str;
        }
        PackageInfo packageInfoG = g();
        if (packageInfoG != null) {
            String str2 = packageInfoG.versionName;
            if (str2 == null) {
                str2 = "";
            }
            this.f1348e = str2;
        }
        a();
        return this.f1348e;
    }

    public String c() {
        return ImmutableConfigKt.RELEASE_STAGE_PRODUCTION;
    }

    public String d() {
        String str = this.f1347d;
        if (str != null) {
            return str;
        }
        PackageInfo packageInfoG = g();
        if (packageInfoG != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f1347d = String.valueOf(packageInfoG.getLongVersionCode());
            } else {
                this.f1347d = String.valueOf(packageInfoG.versionCode);
            }
        }
        a();
        return this.f1347d;
    }

    public String e() {
        String str = this.f1346c;
        if (str != null) {
            return str;
        }
        this.f1346c = this.f1344a.getPackageName();
        a();
        return this.f1346c;
    }

    public String f() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            PackageInfo packageInfo = this.f1344a.getPackageManager().getPackageInfo(this.f1344a.getPackageName(), 4096);
            int i10 = 0;
            while (true) {
                String[] strArr = packageInfo.requestedPermissions;
                if (i10 >= strArr.length) {
                    break;
                }
                if ((packageInfo.requestedPermissionsFlags[i10] & 2) != 0) {
                    stringBuffer.append(strArr[i10]);
                    stringBuffer.append(",");
                }
                i10++;
            }
        } catch (Exception unused) {
        }
        return stringBuffer.toString();
    }

    public Boolean h() {
        return Boolean.FALSE;
    }
}
