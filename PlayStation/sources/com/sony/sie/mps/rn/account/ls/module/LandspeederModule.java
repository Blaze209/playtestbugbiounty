package com.sony.sie.mps.rn.account.ls.module;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.sony.sie.mps.rn.account.ls.module.LandspeederModule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;
import p079eb.m;
import p079eb.q;

/* JADX INFO: loaded from: classes2.dex */
public class LandspeederModule extends ReactContextBaseJavaModule {
    private static final String BUNDLE_KEY_DUID = "duid";
    private static final String NAME = "Landspeeder";
    private static final String TAG = "LandspeederModule";
    private final Xa.a mContext;

    class a implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f29990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Boolean f29991c;

        a(ReactApplicationContext reactApplicationContext, Promise promise, Boolean bool) {
            this.f29989a = reactApplicationContext;
            this.f29990b = promise;
            this.f29991c = bool;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.getBoolean("booleanResult", false)) {
                    com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f29989a);
                    this.f29990b.resolve(com.sony.sie.mps.rn.account.ls.module.a.f(Boolean.TRUE));
                } else {
                    if (this.f29991c.booleanValue()) {
                        com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f29989a);
                    }
                    LandspeederModule.setErrorInfoToPromiseReject(result, this.f29990b);
                }
            } catch (Exception e10) {
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f29990b);
            }
        }
    }

    class b implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f29994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f29995c;

        b(ReactApplicationContext reactApplicationContext, Promise promise, m mVar) {
            this.f29993a = reactApplicationContext;
            this.f29994b = promise;
            this.f29995c = mVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.getBoolean("booleanResult", false)) {
                    com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f29993a);
                    this.f29994b.resolve(com.sony.sie.mps.rn.account.ls.module.a.a(result));
                } else {
                    LandspeederModule.handleAccountWasNotFoundError(this.f29993a, this.f29995c, result);
                    LandspeederModule.setErrorInfoToPromiseReject(result, this.f29994b);
                }
            } catch (Exception e10) {
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f29994b);
            }
        }
    }

    class c implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f29998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f29999c;

        c(ReactApplicationContext reactApplicationContext, Promise promise, m mVar) {
            this.f29997a = reactApplicationContext;
            this.f29998b = promise;
            this.f29999c = mVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.getBoolean("booleanResult", false)) {
                    com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f29997a);
                    this.f29998b.resolve(com.sony.sie.mps.rn.account.ls.module.a.g(result));
                } else {
                    LandspeederModule.handleAccountWasNotFoundError(this.f29997a, this.f29999c, result);
                    LandspeederModule.setErrorInfoToPromiseReject(result, this.f29998b);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f29998b);
            }
        }
    }

    class d implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f30001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f30002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f30003c;

        d(ReactApplicationContext reactApplicationContext, Promise promise, m mVar) {
            this.f30001a = reactApplicationContext;
            this.f30002b = promise;
            this.f30003c = mVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.getBoolean("booleanResult", false)) {
                    com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f30001a);
                    this.f30002b.resolve(Double.valueOf(result.getLong("K8h", 0L)));
                } else {
                    LandspeederModule.handleAccountWasNotFoundError(this.f30001a, this.f30003c, result);
                    this.f30002b.resolve(Double.valueOf(0.0d));
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f30002b.resolve(Double.valueOf(0.0d));
            }
        }
    }

    class e implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f30005a;

        e(Promise promise) {
            this.f30005a = promise;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                this.f30005a.resolve(Boolean.valueOf(accountManagerFuture.getResult().getBoolean("booleanResult", false)));
            } catch (Exception e10) {
                e10.printStackTrace();
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f30005a);
            }
        }
    }

    class f implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f30007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f30008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f30009c;

        f(ReactApplicationContext reactApplicationContext, Promise promise, m mVar) {
            this.f30007a = reactApplicationContext;
            this.f30008b = promise;
            this.f30009c = mVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.getBoolean("booleanResult", false)) {
                    com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f30007a);
                    this.f30008b.resolve(com.sony.sie.mps.rn.account.ls.module.a.b(result));
                } else {
                    LandspeederModule.handleAccountWasNotFoundError(this.f30007a, this.f30009c, result);
                    LandspeederModule.setErrorInfoToPromiseReject(result, this.f30008b);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f30008b);
            }
        }
    }

    class g implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f30011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f30012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f30013c;

        g(ReactApplicationContext reactApplicationContext, Promise promise, m mVar) {
            this.f30011a = reactApplicationContext;
            this.f30012b = promise;
            this.f30013c = mVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.getBoolean("booleanResult", false)) {
                    com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f30011a);
                    this.f30012b.resolve(com.sony.sie.mps.rn.account.ls.module.a.a(result));
                } else {
                    LandspeederModule.handleAccountWasNotFoundError(this.f30011a, this.f30013c, result);
                    LandspeederModule.setErrorInfoToPromiseReject(result, this.f30012b);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f30012b);
            }
        }
    }

    class h implements AccountManagerCallback<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f30015a;

        h(Promise promise) {
            this.f30015a = promise;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Boolean> accountManagerFuture) {
            try {
                this.f30015a.resolve(accountManagerFuture.getResult());
            } catch (Exception e10) {
                e10.printStackTrace();
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f30015a);
            }
        }
    }

    class i implements AccountManagerCallback<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f30017a;

        i(Promise promise) {
            this.f30017a = promise;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Boolean> accountManagerFuture) {
            try {
                this.f30017a.resolve(accountManagerFuture.getResult());
            } catch (Exception e10) {
                e10.printStackTrace();
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f30017a);
            }
        }
    }

    class j implements AccountManagerCallback<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f30019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f30020b;

        j(ReactApplicationContext reactApplicationContext, Promise promise) {
            this.f30019a = reactApplicationContext;
            this.f30020b = promise;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Boolean> accountManagerFuture) {
            try {
                if (!accountManagerFuture.getResult().booleanValue()) {
                    throw new RuntimeException();
                }
                com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f30019a);
                this.f30020b.resolve(com.sony.sie.mps.rn.account.ls.module.a.f(Boolean.TRUE));
            } catch (Exception e10) {
                LandspeederModule.setErrorInfoToPromiseReject(e10, this.f30020b);
            }
        }
    }

    public LandspeederModule(ReactApplicationContext reactApplicationContext, Xa.a aVar) {
        super(reactApplicationContext);
        if (aVar == null) {
            throw new IllegalArgumentException("LandspeederClientContext instance is mandatory.");
        }
        this.mContext = aVar;
    }

    private static Bundle createExtraQueryBundle(ReadableMap readableMap, ReadableMap readableMap2) {
        String string;
        String string2;
        Bundle bundle = new Bundle();
        Bundle bundle2 = Arguments.toBundle(readableMap);
        String str = "";
        if (bundle2 == null || bundle2.isEmpty()) {
            string = "";
        } else {
            if (bundle2.containsKey(BUNDLE_KEY_DUID)) {
                string = bundle2.getString(BUNDLE_KEY_DUID);
                bundle2.remove(BUNDLE_KEY_DUID);
            } else {
                string = "";
            }
            bundle.putBundle("3OC", bundle2);
        }
        Bundle bundle3 = Arguments.toBundle(readableMap2);
        if (bundle3 == null || bundle3.isEmpty()) {
            string2 = "";
        } else {
            if (bundle3.containsKey(BUNDLE_KEY_DUID)) {
                string2 = bundle3.getString(BUNDLE_KEY_DUID);
                bundle3.remove(BUNDLE_KEY_DUID);
            } else {
                string2 = "";
            }
            bundle.putBundle("k0m", bundle3);
        }
        if (!TextUtils.isEmpty(string)) {
            str = string;
        } else if (!TextUtils.isEmpty(string2)) {
            str = string2;
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("DRm", str);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    private void disposeSsoClientManager() {
        Wa.b.b();
    }

    private static boolean getBool(ReadableMap readableMap, String str, boolean z10) {
        if (readableMap != null && readableMap.hasKey(str) && !readableMap.isNull(str)) {
            try {
                return readableMap.getBoolean(str);
            } catch (NoSuchKeyException | UnexpectedNativeTypeException unused) {
            }
        }
        return z10;
    }

    private m getSsoClientManager() {
        return Wa.b.c(getReactApplicationContext(), this.mContext);
    }

    private m getSsoClientManagerWithSsoType(String str) {
        return Wa.b.d(getReactApplicationContext(), this.mContext, str);
    }

    private static q getTokenType(String str) {
        if (Objects.equals(str, "refresh_token")) {
            return q.REFRESH_TOKEN;
        }
        if (Objects.equals(str, "sso_token")) {
            return q.SSO_TOKEN;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean handleAccountWasNotFoundError(ReactApplicationContext reactApplicationContext, m mVar, Bundle bundle) {
        if (!bundle.containsKey("Lqz") || bundle.getInt("Lqz") != 4167) {
            return false;
        }
        m.d(reactApplicationContext);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getToken$0(Promise promise, AccountManagerFuture accountManagerFuture) {
        try {
            promise.resolve(((JSONObject) accountManagerFuture.getResult()).toString());
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    private void requestAuth(String str, String str2, String str3, String str4, String str5, ReadableMap readableMap, ReadableMap readableMap2, Boolean bool, Boolean bool2, Boolean bool3, Promise promise) {
        Ya.b bVarA;
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            if (bool.booleanValue() && (bVarA = new com.sony.sie.mps.rn.account.ls.module.b(reactApplicationContext).a()) != null) {
                promise.reject(bVarA.a(), bVarA.getMessage());
                return;
            }
            m ssoClientManager = getSsoClientManager();
            Bundle bundleCreateExtraQueryBundle = createExtraQueryBundle(readableMap, readableMap2);
            try {
                b bVar = new b(reactApplicationContext, promise, ssoClientManager);
                if (bool3.booleanValue()) {
                    ssoClientManager.e(bool.booleanValue() ? getCurrentActivity() : null, str, str2, str3, str4, str5, bundleCreateExtraQueryBundle, bVar, null);
                } else {
                    ssoClientManager.y(bool2.booleanValue(), bool.booleanValue() ? getCurrentActivity() : null, str, str2, str3, str4, str5, bundleCreateExtraQueryBundle, bVar, null);
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                setErrorInfoToPromiseReject(e, promise);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setErrorInfoToPromiseReject(Bundle bundle, Promise promise) {
        Ya.b bVarC = com.sony.sie.mps.rn.account.ls.module.a.c(bundle);
        promise.reject(bVarC.a(), bVarC.getMessage());
    }

    @ReactMethod
    public void authorize(String str, String str2, String str3, String str4, ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            m ssoClientManager = getSsoClientManager();
            Bundle bundleCreateExtraQueryBundle = createExtraQueryBundle(readableMap, readableMap2);
            try {
                ssoClientManager.c(getCurrentActivity(), str, str2, str3, str4, bundleCreateExtraQueryBundle, new f(reactApplicationContext, promise, ssoClientManager), null);
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                setErrorInfoToPromiseReject(e, promise);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @ReactMethod
    public void createAccount(String str, String str2, String str3, String str4, String str5, ReadableMap readableMap, ReadableMap readableMap2, Boolean bool, Promise promise) {
        try {
            Boolean bool2 = Boolean.TRUE;
            requestAuth(str, str2, str3, str4, str5, readableMap, readableMap2, bool, bool2, bool2, promise);
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void deleteToken(String str, String str2, String str3, String str4, String str5, String str6, ReadableMap readableMap, Promise promise) {
        try {
            getReactApplicationContext();
            try {
                getSsoClientManager().g(str, str2, str3, str4, str5, str6, createExtraQueryBundle(null, readableMap), new h(promise), null);
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                setErrorInfoToPromiseReject(e, promise);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @ReactMethod
    public void getAccessToken(String str, String str2, String str3, String str4, String str5, ReadableMap readableMap, Promise promise) {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            m ssoClientManager = getSsoClientManager();
            try {
                ssoClientManager.j(str, str2, str3, str4, str5, createExtraQueryBundle(null, readableMap), new g(reactApplicationContext, promise, ssoClientManager), null);
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                setErrorInfoToPromiseReject(e, promise);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("SSO_VALIDATION_STATE_VALID", 0);
        map.put("SSO_VALIDATION_STATE_ACCOUNT_MISMATCH", 1);
        map.put("SSO_VALIDATION_STATE_ACCOUNT_REMOVED", 2);
        map.put("BI_TYPE_AA_STATE", "LSAAState");
        map.put("BI_TYPE_AA_ACTION", "LSAAAction");
        return map;
    }

    @ReactMethod
    public void getDuid(Promise promise) {
        try {
            String strK = getSsoClientManager().k();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(BUNDLE_KEY_DUID, strK);
            promise.resolve(writableMapCreateMap);
        } catch (Exception e10) {
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void getNpEnv(Promise promise) {
        try {
            String strL = getSsoClientManager().l();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("npEnv", strL);
            promise.resolve(writableMapCreateMap);
        } catch (Exception e10) {
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void getRequiredRuntimePermissions(Promise promise) {
        try {
            Set<String> setM = m.m(getCurrentActivity(), this.mContext.a(), false);
            WritableArray writableArrayCreateArray = Arguments.createArray();
            Iterator<String> it = setM.iterator();
            while (it.hasNext()) {
                writableArrayCreateArray.pushString(it.next());
            }
            promise.resolve(writableArrayCreateArray);
        } catch (Exception e10) {
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void getSsoCookie(Promise promise) {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            m ssoClientManager = getSsoClientManager();
            ssoClientManager.n(new c(reactApplicationContext, promise, ssoClientManager), null);
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void getSsoCookieExpiration(Promise promise) {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            m ssoClientManager = getSsoClientManager();
            ssoClientManager.n(new d(reactApplicationContext, promise, ssoClientManager), null);
        } catch (Exception e10) {
            e10.printStackTrace();
            promise.resolve(Double.valueOf(0.0d));
        }
    }

    @ReactMethod
    public void getToken(String str, String str2, String str3, String str4, String str5, String str6, ReadableMap readableMap, final Promise promise) {
        try {
            getReactApplicationContext();
            getSsoClientManager().r(getTokenType(str), str2, str3, str4, str5, str6, createExtraQueryBundle(null, readableMap), new AccountManagerCallback() { // from class: Ya.c
                @Override // android.accounts.AccountManagerCallback
                public final void run(AccountManagerFuture accountManagerFuture) {
                    LandspeederModule.lambda$getToken$0(promise, accountManagerFuture);
                }
            }, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        Ya.a.INSTANCE.f(getReactApplicationContext());
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        disposeSsoClientManager();
        Ya.a.INSTANCE.e();
    }

    @ReactMethod
    public void isExistToken(String str, String str2, String str3, String str4, String str5, String str6, ReadableMap readableMap, Promise promise) {
        try {
            getReactApplicationContext();
            try {
                getSsoClientManager().t(str, str2, str3, str4, str5, str6, createExtraQueryBundle(null, readableMap), new i(promise), null);
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                setErrorInfoToPromiseReject(e, promise);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @ReactMethod
    public void resetInstance(String str, Promise promise) {
        try {
            if (!"core.mobile.playground".equals(getReactApplicationContext().getPackageName())) {
                promise.resolve("Unsupported function on this app.");
            } else {
                disposeSsoClientManager();
                promise.resolve(getSsoClientManagerWithSsoType(str).p().name());
            }
        } catch (Exception e10) {
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void setFeatureFlag(ReadableMap readableMap, Promise promise) {
        try {
            getSsoClientManager().v(getBool(readableMap, "passkey", false), getBool(readableMap, "dars", false));
            promise.resolve(null);
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void setSsoCookie(String str, Promise promise) {
        try {
            getReactApplicationContext();
            getSsoClientManager().x(str, new e(promise), null);
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void signIn(String str, String str2, String str3, String str4, String str5, ReadableMap readableMap, ReadableMap readableMap2, Boolean bool, Boolean bool2, Promise promise) {
        try {
            requestAuth(str, str2, str3, str4, str5, readableMap, readableMap2, bool, bool2, Boolean.FALSE, promise);
        } catch (Exception e10) {
            e10.printStackTrace();
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void signOut(String str, String str2, Boolean bool, Boolean bool2, Promise promise) {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            m ssoClientManager = getSsoClientManager();
            Boolean bool3 = Boolean.TRUE;
            if (bool3.equals(bool)) {
                com.sony.sie.mps.rn.account.ls.client.a.c().a(reactApplicationContext);
                m.d(reactApplicationContext);
                disposeSsoClientManager();
                promise.resolve(com.sony.sie.mps.rn.account.ls.module.a.f(bool3));
                return;
            }
            Integer numO = ssoClientManager.o();
            if (numO == null || numO.intValue() >= 7) {
                ssoClientManager.A(bool2.booleanValue(), getCurrentActivity(), str, str2, new a(reactApplicationContext, promise, bool2), null);
            } else {
                ssoClientManager.z(getCurrentActivity(), str, str2, new j(reactApplicationContext, promise), null);
            }
        } catch (Exception e10) {
            setErrorInfoToPromiseReject(e10, promise);
        }
    }

    @ReactMethod
    public void startAnalyticsEventDispatch() {
        Ya.a.INSTANCE.h();
    }

    @ReactMethod
    public void validateSsoState(Promise promise) {
        promise.resolve(com.sony.sie.mps.rn.account.ls.module.a.h(com.sony.sie.mps.rn.account.ls.client.a.c().h(getReactApplicationContext())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setErrorInfoToPromiseReject(Exception exc, Promise promise) {
        Ya.b bVarD = com.sony.sie.mps.rn.account.ls.module.a.d(exc);
        promise.reject(bVarD.a(), bVarD.getMessage(), exc);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
