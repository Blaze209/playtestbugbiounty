package Ob;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: compiled from: EnvironmentUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static boolean a(Context context) {
        return ((UserManager) context.getSystemService("user")).getUserRestrictions().getBoolean("no_modify_accounts", false);
    }
}
