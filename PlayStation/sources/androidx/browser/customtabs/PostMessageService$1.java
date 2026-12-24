package androidx.browser.customtabs;

import android.os.Bundle;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;

/* JADX INFO: loaded from: classes.dex */
class PostMessageService$1 extends IPostMessageService.Stub {
    @Override // android.support.customtabs.IPostMessageService
    public void M1(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        iCustomTabsCallback.c4(bundle);
    }

    @Override // android.support.customtabs.IPostMessageService
    public void m2(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
        iCustomTabsCallback.R3(str, bundle);
    }
}
