package io.branch.rnbranch;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.C2955d;
import p187lc.C2958g;
import p187lc.E;
import p187lc.M;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = "RNBranch")
public class RNBranchModule extends ReactContextBaseJavaModule {
    private static final long AGING_HASH_TTL = 3600000;
    public static final String GENERIC_ERROR = "RNBranch::Error";
    private static final String IDENT_FIELD_NAME = "ident";
    private static final String INIT_SESSION_ERROR = "INIT_SESSION_ERROR";
    private static final String INIT_SESSION_START = "INIT_SESSION_START";
    private static final String INIT_SESSION_SUCCESS = "INIT_SESSION_SUCCESS";
    public static final String NAME = "RNBranch";
    public static final String NATIVE_INIT_SESSION_FINISHED_EVENT = "io.branch.rnbranch.RNBranchModule.onInitSessionFinished";
    public static final String NATIVE_INIT_SESSION_FINISHED_EVENT_BRANCH_UNIVERSAL_OBJECT = "branch_universal_object";
    public static final String NATIVE_INIT_SESSION_FINISHED_EVENT_ERROR = "error";
    public static final String NATIVE_INIT_SESSION_FINISHED_EVENT_LINK_PROPERTIES = "link_properties";
    public static final String NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS = "params";
    public static final String NATIVE_INIT_SESSION_FINISHED_EVENT_URI = "uri";
    public static final String NATIVE_INIT_SESSION_STARTED_EVENT = "io.branch.rnbranch.RNBranchModule.onInitSessionStarted";
    public static final String NATIVE_INIT_SESSION_STARTED_EVENT_URI = "uri";
    private static final String PLUGIN_NAME = "ReactNative";
    public static final String REACT_CLASS = "RNBranch";
    private static final String RN_INIT_SESSION_ERROR_EVENT = "RNBranch.initSessionError";
    private static final String RN_INIT_SESSION_START_EVENT = "RNBranch.initSessionStart";
    private static final String RN_INIT_SESSION_SUCCESS_EVENT = "RNBranch.initSessionSuccess";
    private static final String STANDARD_EVENT_ACHIEVE_LEVEL = "STANDARD_EVENT_ACHIEVE_LEVEL";
    private static final String STANDARD_EVENT_ADD_PAYMENT_INFO = "STANDARD_EVENT_ADD_PAYMENT_INFO";
    private static final String STANDARD_EVENT_ADD_TO_CART = "STANDARD_EVENT_ADD_TO_CART";
    private static final String STANDARD_EVENT_ADD_TO_WISHLIST = "STANDARD_EVENT_ADD_TO_WISHLIST";
    private static final String STANDARD_EVENT_CLICK_AD = "STANDARD_EVENT_CLICK_AD";
    private static final String STANDARD_EVENT_COMPLETE_REGISTRATION = "STANDARD_EVENT_COMPLETE_REGISTRATION";
    private static final String STANDARD_EVENT_COMPLETE_TUTORIAL = "STANDARD_EVENT_COMPLETE_TUTORIAL";
    private static final String STANDARD_EVENT_INITIATE_PURCHASE = "STANDARD_EVENT_INITIATE_PURCHASE";
    private static final String STANDARD_EVENT_INVITE = "STANDARD_EVENT_INVITE";
    private static final String STANDARD_EVENT_LOGIN = "STANDARD_EVENT_LOGIN";
    private static final String STANDARD_EVENT_PURCHASE = "STANDARD_EVENT_PURCHASE";
    private static final String STANDARD_EVENT_RATE = "STANDARD_EVENT_RATE";
    private static final String STANDARD_EVENT_RESERVE = "STANDARD_EVENT_RESERVE";
    private static final String STANDARD_EVENT_SEARCH = "STANDARD_EVENT_SEARCH";
    private static final String STANDARD_EVENT_SHARE = "STANDARD_EVENT_SHARE";
    private static final String STANDARD_EVENT_START_TRIAL = "STANDARD_EVENT_START_TRIAL";
    private static final String STANDARD_EVENT_SUBSCRIBE = "STANDARD_EVENT_SUBSCRIBE";
    private static final String STANDARD_EVENT_UNLOCK_ACHIEVEMENT = "STANDARD_EVENT_UNLOCK_ACHIEVEMENT";
    private static final String STANDARD_EVENT_VIEW_AD = "STANDARD_EVENT_VIEW_AD";
    private static final String STANDARD_EVENT_VIEW_CART = "STANDARD_EVENT_VIEW_CART";
    private static final String STANDARD_EVENT_VIEW_ITEM = "STANDARD_EVENT_VIEW_ITEM";
    private static final String STANDARD_EVENT_VIEW_ITEMS = "STANDARD_EVENT_VIEW_ITEMS";
    public static final String UNIVERSAL_OBJECT_NOT_FOUND_ERROR_CODE = "RNBranch::Error::BUONotFound";
    private static C2955d.g initListener = null;
    private static JSONObject initSessionResult = null;
    private static Activity mActivity = null;
    private static boolean mInitialized = false;
    private static volatile boolean mNewIntent = true;
    private static JSONObject mRequestMetadata = new JSONObject();
    private static C2955d.f referralInitListener = null;
    private BroadcastReceiver mInitSessionFinishedEventReceiver;
    private BroadcastReceiver mInitSessionStartedEventReceiver;
    private io.branch.rnbranch.a<String, p157jc.a> mUniversalObjectMap;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37288a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            f37288a = iArr;
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37288a[ReadableType.Null.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37288a[ReadableType.Boolean.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37288a[ReadableType.Number.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37288a[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37288a[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    class b implements C2955d.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Activity f37289a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f37290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Uri f37291c;

        b(boolean z10, Uri uri) {
            this.f37290b = z10;
            this.f37291c = uri;
        }

        private void c(JSONObject jSONObject, Uri uri, p157jc.a aVar, p232oc.g gVar, C2958g c2958g) {
            Intent intent = new Intent(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT);
            if (jSONObject != null) {
                intent.putExtra(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, jSONObject.toString());
            }
            if (aVar != null) {
                intent.putExtra(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_BRANCH_UNIVERSAL_OBJECT, aVar);
            }
            if (gVar != null) {
                intent.putExtra(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_LINK_PROPERTIES, gVar);
            }
            if (this.f37290b && uri != null) {
                intent.putExtra("uri", uri.toString());
            }
            if (c2958g != null) {
                intent.putExtra("error", c2958g.b());
            }
            X0.a.b(this.f37289a).d(intent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public C2955d.f d(Activity activity) {
            this.f37289a = activity;
            return this;
        }

        @Override // p187lc.C2955d.f
        public void a(JSONObject jSONObject, C2958g c2958g) {
            Uri uri;
            Log.d("RNBranch", "onInitFinished referringParams " + jSONObject);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = jSONObject;
            Log.d("RNBranch", "onInitFinished");
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put(RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, jSONObject2);
                jSONObject3.put("error", c2958g != null ? c2958g.b() : JSONObject.NULL);
                jSONObject3.put("uri", (!this.f37290b || (uri = this.f37291c) == null) ? JSONObject.NULL : uri.toString());
            } catch (JSONException e10) {
                Log.e("RNBranch", e10.getMessage());
            }
            RNBranchModule.initSessionResult = jSONObject3;
            p157jc.a aVarX = p157jc.a.x();
            p232oc.g gVarT = p232oc.g.t();
            RNBranchModule.b();
            c(jSONObject2, this.f37291c, aVarX, gVarT, c2958g);
        }
    }

    class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RNBranchModule f37292a;

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BroadcastReceiver b(RNBranchModule rNBranchModule) {
            this.f37292a = rNBranchModule;
            return this;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.f37292a.sendRNEvent((!RNBranchModule.initSessionResult.has("error") || RNBranchModule.initSessionResult.isNull("error")) ? RNBranchModule.RN_INIT_SESSION_SUCCESS_EVENT : RNBranchModule.RN_INIT_SESSION_ERROR_EVENT, RNBranchModule.convertJsonToMap(RNBranchModule.initSessionResult));
        }
    }

    class d extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RNBranchModule f37294a;

        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BroadcastReceiver b(RNBranchModule rNBranchModule) {
            this.f37294a = rNBranchModule;
            return this;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri uri = (Uri) intent.getParcelableExtra("uri");
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            if (uri != null) {
                writableNativeMap.putString("uri", uri.toString());
            } else {
                writableNativeMap.putNull("uri");
            }
            this.f37294a.sendRNEvent(RNBranchModule.RN_INIT_SESSION_START_EVENT, writableNativeMap);
        }
    }

    class e implements E.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f37296a;

        e(Promise promise) {
            this.f37296a = promise;
        }

        @Override // lc.E.a
        public void a(JSONObject jSONObject, C2958g c2958g) {
            if (c2958g == null) {
                this.f37296a.resolve(RNBranchModule.convertJsonToMap(jSONObject));
            } else {
                this.f37296a.reject(RNBranchModule.GENERIC_ERROR, c2958g.b());
            }
        }
    }

    class f implements C2955d.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f37298a;

        f(Promise promise) {
            this.f37298a = promise;
        }

        @Override // p187lc.C2955d.f
        public void a(JSONObject jSONObject, C2958g c2958g) {
            if (c2958g != null) {
                this.f37298a.reject("RNBranch::Error::setIdentityAsync failed", c2958g.b());
            } else {
                this.f37298a.resolve(RNBranchModule.convertJsonToMap(jSONObject));
            }
        }
    }

    class h implements C2955d.InterfaceC0449d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f37309a;

        h(Promise promise) {
            this.f37309a = promise;
        }

        @Override // p187lc.C2955d.InterfaceC0449d
        public void a(String str, C2958g c2958g) {
            Log.d("RNBranch", "onLinkCreate " + str);
            if (c2958g == null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("url", str);
                this.f37309a.resolve(writableNativeMap);
            } else if (c2958g.a() == -105) {
                this.f37309a.reject("RNBranch::Error::DuplicateResourceError", c2958g.b());
            } else {
                this.f37309a.reject(RNBranchModule.GENERIC_ERROR, c2958g.b());
            }
        }
    }

    class i implements mc.a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f37311a;

        i(Promise promise) {
            this.f37311a = promise;
        }

        @Override // mc.a.c
        public void g0(byte[] bArr) {
            this.f37311a.resolve(Base64.encodeToString(bArr, 0));
        }

        @Override // mc.a.c
        public void onFailure(Exception exc) {
            Log.d("Failed to get QR Code", exc.getMessage());
            this.f37311a.reject("Failed to get QR Code", exc.getMessage());
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f37314q = 100;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final int f37315u = 300;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f37316v = 1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f37317w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        WritableMap f37318x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Handler f37319y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        ReactApplicationContext f37320z;

        j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable b(ReactApplicationContext reactApplicationContext, Handler handler, String str, WritableMap writableMap) {
            this.f37319y = handler;
            this.f37317w = str;
            this.f37320z = reactApplicationContext;
            this.f37318x = writableMap;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d("RNBranch", "Catalyst instance poller try " + Integer.toString(this.f37316v));
                if (this.f37320z.hasActiveCatalystInstance()) {
                    Log.d("RNBranch", "Catalyst instance active");
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f37320z.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(this.f37317w, this.f37318x);
                } else {
                    int i10 = this.f37316v + 1;
                    this.f37316v = i10;
                    if (i10 <= 300) {
                        this.f37319y.postDelayed(this, 100L);
                    } else {
                        Log.e("RNBranch", "Could not get Catalyst instance");
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public RNBranchModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mInitSessionFinishedEventReceiver = null;
        this.mInitSessionStartedEventReceiver = null;
        this.mUniversalObjectMap = new io.branch.rnbranch.a<>(AGING_HASH_TTL);
        listenForInitSessionEventsToReactNative(reactApplicationContext);
    }

    static /* bridge */ /* synthetic */ C2955d.g b() {
        return null;
    }

    private static JSONArray convertArrayToJson(ReadableArray readableArray) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            int i11 = a.f37288a[readableArray.getType(i10).ordinal()];
            if (i11 == 1) {
                jSONArray.put(readableArray.getString(i10));
            } else if (i11 == 3) {
                jSONArray.put(readableArray.getBoolean(i10));
            } else if (i11 == 4) {
                jSONArray.put(readableArray.getDouble(i10));
            } else if (i11 == 5) {
                jSONArray.put(convertMapToJson(readableArray.getMap(i10)));
            } else if (i11 == 6) {
                jSONArray.put(convertArrayToJson(readableArray.getArray(i10)));
            }
        }
        return jSONArray;
    }

    private static WritableArray convertJsonToArray(JSONArray jSONArray) throws JSONException {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object obj = jSONArray.get(i10);
            if (obj instanceof JSONObject) {
                writableNativeArray.pushMap(convertJsonToMap((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                writableNativeArray.pushArray(convertJsonToArray((JSONArray) obj));
            } else if (obj instanceof Boolean) {
                writableNativeArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                writableNativeArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Double) {
                writableNativeArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof String) {
                writableNativeArray.pushString((String) obj);
            } else {
                writableNativeArray.pushString(obj.toString());
            }
        }
        return writableNativeArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WritableMap convertJsonToMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    writableNativeMap.putMap(next, convertJsonToMap((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    writableNativeMap.putArray(next, convertJsonToArray((JSONArray) obj));
                } else if (obj instanceof Boolean) {
                    writableNativeMap.putBoolean(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    writableNativeMap.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof Double) {
                    writableNativeMap.putDouble(next, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    writableNativeMap.putString(next, (String) obj);
                } else if (obj == null || obj == JSONObject.NULL) {
                    writableNativeMap.putNull(next);
                } else {
                    writableNativeMap.putString(next, obj.toString());
                }
            }
        } catch (JSONException e10) {
            writableNativeMap.putString("error", "Failed to convert JSONObject to WriteableMap: " + e10.getMessage());
        }
        return writableNativeMap;
    }

    private static JSONObject convertMapToJson(ReadableMap readableMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (a.f37288a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    jSONObject.put(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 2:
                    jSONObject.put(strNextKey, JSONObject.NULL);
                    break;
                case 3:
                    jSONObject.put(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 4:
                    jSONObject.put(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    jSONObject.put(strNextKey, convertMapToJson(readableMap.getMap(strNextKey)));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    jSONObject.put(strNextKey, convertArrayToJson(readableMap.getArray(strNextKey)));
                    break;
            }
        }
        return jSONObject;
    }

    public static p232oc.c createBranchEvent(String str, ReadableMap readableMap) {
        p232oc.c cVar;
        try {
            cVar = new p232oc.c(p232oc.a.valueOf(str));
        } catch (IllegalArgumentException unused) {
            cVar = new p232oc.c(str);
        }
        if (readableMap.hasKey("currency")) {
            String string = readableMap.getString("currency");
            p232oc.e eVarD = p232oc.e.d(string);
            if (eVarD != null) {
                cVar.j(eVarD);
            } else {
                Log.w("RNBranch", "Invalid currency " + string);
            }
        }
        if (readableMap.hasKey("transactionID")) {
            cVar.q(readableMap.getString("transactionID"));
        }
        if (readableMap.hasKey("revenue")) {
            cVar.m(Double.parseDouble(readableMap.getString("revenue")));
        }
        if (readableMap.hasKey("shipping")) {
            cVar.o(Double.parseDouble(readableMap.getString("shipping")));
        }
        if (readableMap.hasKey("tax")) {
            cVar.p(Double.parseDouble(readableMap.getString("tax")));
        }
        if (readableMap.hasKey("coupon")) {
            cVar.i(readableMap.getString("coupon"));
        }
        if (readableMap.hasKey("affiliation")) {
            cVar.h(readableMap.getString("affiliation"));
        }
        if (readableMap.hasKey("description")) {
            cVar.l(readableMap.getString("description"));
        }
        if (readableMap.hasKey("searchQuery")) {
            cVar.n(readableMap.getString("searchQuery"));
        }
        if (readableMap.hasKey("alias")) {
            cVar.k(readableMap.getString("alias"));
        }
        if (readableMap.hasKey("customData")) {
            ReadableMap map = readableMap.getMap("customData");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (map.getType(strNextKey) == ReadableType.String) {
                    cVar.c(strNextKey, map.getString(strNextKey));
                } else {
                    Log.w("RNBranch", "customData values must be strings. Value for property " + strNextKey + " is not a string type.");
                }
            }
        }
        return cVar;
    }

    public static p232oc.g createLinkProperties(ReadableMap readableMap, ReadableMap readableMap2) {
        p232oc.g gVar = new p232oc.g();
        if (readableMap.hasKey("alias")) {
            gVar.y(readableMap.getString("alias"));
        }
        if (readableMap.hasKey("campaign")) {
            gVar.z(readableMap.getString("campaign"));
        }
        if (readableMap.hasKey("channel")) {
            gVar.A(readableMap.getString("channel"));
        }
        if (readableMap.hasKey("feature")) {
            gVar.C(readableMap.getString("feature"));
        }
        if (readableMap.hasKey("stage")) {
            gVar.D(readableMap.getString("stage"));
        }
        if (readableMap.hasKey("tags")) {
            ReadableArray array = readableMap.getArray("tags");
            for (int i10 = 0; i10 < array.size(); i10++) {
                gVar.b(array.getString(i10));
            }
        }
        if (readableMap2 != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap2.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                gVar.a(strNextKey, getReadableMapObjectForKey(readableMap2, strNextKey).toString());
            }
        }
        return gVar;
    }

    public static void enableLogging() {
        C2955d.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p157jc.a findUniversalObjectOrReject(String str, Promise promise) {
        p157jc.a aVarB = this.mUniversalObjectMap.b(str);
        if (aVarB == null) {
            promise.reject(UNIVERSAL_OBJECT_NOT_FOUND_ERROR_CODE, "BranchUniversalObject not found for ident " + str + ".");
        }
        return aVarB;
    }

    public static void getAutoInstance(Context context) {
        C2955d.y0(PLUGIN_NAME, "6.2.1");
        C2955d.M(context);
    }

    private static Object getReadableMapObjectForKey(ReadableMap readableMap, String str) {
        int i10 = a.f37288a[readableMap.getType(str).ordinal()];
        if (i10 == 1) {
            return readableMap.getString(str);
        }
        if (i10 == 2) {
            return "Null";
        }
        if (i10 == 3) {
            return Boolean.valueOf(readableMap.getBoolean(str));
        }
        if (i10 != 4) {
            return "Unsupported Type";
        }
        return readableMap.getDouble(str) % 1.0d == 0.0d ? Integer.valueOf(readableMap.getInt(str)) : Double.valueOf(readableMap.getDouble(str));
    }

    public static void initSession(Uri uri, Activity activity, C2955d.g gVar) {
        Log.d("RNBranch", "initSession uri " + uri + " reactActivity " + activity + " anInitListener" + gVar);
        initSession(uri, activity);
    }

    private void listenForInitSessionEventsToReactNative(ReactApplicationContext reactApplicationContext) {
        this.mInitSessionFinishedEventReceiver = new c().b(this);
        X0.a.b(reactApplicationContext).c(this.mInitSessionFinishedEventReceiver, new IntentFilter(NATIVE_INIT_SESSION_FINISHED_EVENT));
        this.mInitSessionStartedEventReceiver = new d().b(this);
        X0.a.b(reactApplicationContext).c(this.mInitSessionStartedEventReceiver, new IntentFilter(NATIVE_INIT_SESSION_STARTED_EVENT));
    }

    private static void notifyJSOfInitSessionStart(Context context, Uri uri) {
        Log.d("RNBranch", "notifyJSOfInitSessionStart  " + uri);
        if (mNewIntent) {
            mNewIntent = false;
            Intent intent = new Intent(NATIVE_INIT_SESSION_STARTED_EVENT);
            if (uri != null) {
                intent.putExtra("uri", uri);
            }
            Log.d("RNBranch", "Broadcasting NATIVE_INIT_SESSION_STARTED_EVENT");
            X0.a.b(context).d(intent);
        }
    }

    public static void onNewIntent(Intent intent) {
        Log.d("RNBranch", "onNewIntent " + intent);
        mActivity.setIntent(intent);
        mNewIntent = true;
        reInitSession(mActivity);
    }

    public static void reInitSession(Activity activity) {
        C2955d.V();
        Intent intent = activity.getIntent();
        Log.d("RNBranch", "reInitSession intent " + intent);
        if (intent == null) {
            Log.w("RNBranch", "reInitSession was called but the Intent is null");
            return;
        }
        intent.putExtra("branch_force_new_session", true);
        notifyJSOfInitSessionStart(activity, intent.getData());
        C2955d.B0(activity).e(referralInitListener).d();
    }

    @ReactMethod
    public static void setPreinstallCampaign(String str) {
        C2955d.V().K0(str);
    }

    @ReactMethod
    public static void setPreinstallPartner(String str) {
        C2955d.V().L0(str);
    }

    public static void setRequestMetadata(String str, String str2) {
        if (str == null) {
            return;
        }
        if (mRequestMetadata.has(str) && str2 == null) {
            mRequestMetadata.remove(str);
        }
        try {
            mRequestMetadata.put(str, str2);
        } catch (JSONException unused) {
        }
    }

    private static C2955d setupBranch(Context context) {
        C2955d c2955dM = C2955d.M(context);
        if (!mInitialized) {
            Log.i("RNBranch", "Initializing Branch SDK v. 5.11.0");
            JSONObject jSONObject = mRequestMetadata;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        c2955dM.M0(next, mRequestMetadata.getString(next));
                    } catch (JSONException unused) {
                    }
                }
            }
            mInitialized = true;
        }
        return c2955dM;
    }

    @ReactMethod
    public void addFacebookPartnerParameter(String str, String str2) {
        C2955d.V().h(str, str2);
    }

    @ReactMethod
    public void addSnapPartnerParameter(String str, String str2) {
        C2955d.V().j(str, str2);
    }

    @ReactMethod
    public void clearPartnerParameters() {
        C2955d.V().s();
    }

    public p202mc.a createBranchQRCode(ReadableMap readableMap) {
        String string;
        p202mc.a aVar = new p202mc.a();
        if (readableMap.hasKey("codeColor")) {
            aVar.d(readableMap.getString("codeColor"));
        }
        if (readableMap.hasKey("backgroundColor")) {
            aVar.b(readableMap.getString("backgroundColor"));
        }
        if (readableMap.hasKey("centerLogo")) {
            aVar.c(readableMap.getString("centerLogo"));
        }
        if (readableMap.hasKey(Snapshot.WIDTH)) {
            aVar.g(Integer.valueOf(readableMap.getInt(Snapshot.WIDTH)));
        }
        if (readableMap.hasKey("margin")) {
            aVar.f(Integer.valueOf(readableMap.getInt("margin")));
        }
        if (readableMap.hasKey("imageFormat") && (string = readableMap.getString("imageFormat")) != null) {
            if (string.equals("JPEG")) {
                aVar.e(mc.a.b.JPEG);
            } else {
                aVar.e(mc.a.b.PNG);
            }
        }
        return aVar;
    }

    public p157jc.a createBranchUniversalObject(ReadableMap readableMap) {
        p157jc.a aVarC = new p157jc.a().C(readableMap.getString("canonicalIdentifier"));
        if (readableMap.hasKey("title")) {
            aVarC.M(readableMap.getString("title"));
        }
        if (readableMap.hasKey("canonicalUrl")) {
            aVarC.D(readableMap.getString("canonicalUrl"));
        }
        if (readableMap.hasKey("contentDescription")) {
            aVarC.E(readableMap.getString("contentDescription"));
        }
        if (readableMap.hasKey("contentImageUrl")) {
            aVarC.G(readableMap.getString("contentImageUrl"));
        }
        if (readableMap.hasKey("locallyIndex")) {
            if (readableMap.getBoolean("locallyIndex")) {
                aVarC.K(jc.a.b.PUBLIC);
            } else {
                aVarC.K(jc.a.b.PRIVATE);
            }
        }
        if (readableMap.hasKey("publiclyIndex")) {
            if (readableMap.getBoolean("publiclyIndex")) {
                aVarC.H(jc.a.b.PUBLIC);
            } else {
                aVarC.H(jc.a.b.PRIVATE);
            }
        }
        if (readableMap.hasKey("contentIndexingMode")) {
            if (a.f37288a[readableMap.getType("contentIndexingMode").ordinal()] != 1) {
                Log.w("RNBranch", "contentIndexingMode must be a String");
            } else {
                String string = readableMap.getString("contentIndexingMode");
                if (string.equals("private")) {
                    aVarC.H(jc.a.b.PRIVATE);
                } else if (string.equals("public")) {
                    aVarC.H(jc.a.b.PUBLIC);
                } else {
                    Log.w("RNBranch", "Unsupported value for contentIndexingMode: " + string + ". Supported values are \"public\" and \"private\"");
                }
            }
        }
        if (readableMap.hasKey("currency") && readableMap.hasKey("price")) {
            aVarC.L(readableMap.getDouble("price"), p232oc.e.valueOf(readableMap.getString("currency")));
        }
        if (readableMap.hasKey("expirationDate")) {
            String string2 = readableMap.getString("expirationDate");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                Date date = simpleDateFormat.parse(string2);
                Log.d("RNBranch", "Expiration date is " + date.toString());
                aVarC.F(date);
            } catch (ParseException unused) {
                Log.w("RNBranch", "Invalid expiration date format. Valid format is YYYY-mm-ddTHH:MM:SS, e.g. 2017-02-01T00:00:00. All times UTC.");
            }
        }
        if (readableMap.hasKey("keywords")) {
            ReadableArray array = readableMap.getArray("keywords");
            for (int i10 = 0; i10 < array.size(); i10++) {
                aVarC.c(array.getString(i10));
            }
        }
        if (readableMap.hasKey("metadata")) {
            ReadableMap map = readableMap.getMap("metadata");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                aVarC.b(strNextKey, getReadableMapObjectForKey(map, strNextKey).toString());
                aVarC.w();
            }
        }
        if (readableMap.hasKey("type")) {
            aVarC.J(readableMap.getString("type"));
        }
        if (readableMap.hasKey("contentMetadata")) {
            aVarC.I(createContentMetadata(readableMap.getMap("contentMetadata")));
        }
        return aVarC;
    }

    public p232oc.d createContentMetadata(ReadableMap readableMap) {
        p232oc.h productCategory;
        p232oc.d dVar = new p232oc.d();
        if (readableMap.hasKey("contentSchema")) {
            dVar.r(p232oc.b.valueOf(readableMap.getString("contentSchema")));
        }
        if (readableMap.hasKey("quantity")) {
            dVar.B(Double.valueOf(readableMap.getDouble("quantity")));
        }
        if (readableMap.hasKey("price")) {
            dVar.t(Double.valueOf(Double.parseDouble(readableMap.getString("price"))), readableMap.hasKey("currency") ? p232oc.e.valueOf(readableMap.getString("currency")) : null);
        }
        if (readableMap.hasKey("sku")) {
            dVar.D(readableMap.getString("sku"));
        }
        if (readableMap.hasKey("productName")) {
            dVar.z(readableMap.getString("productName"));
        }
        if (readableMap.hasKey("productBrand")) {
            dVar.w(readableMap.getString("productBrand"));
        }
        if (readableMap.hasKey("productCategory") && (productCategory = getProductCategory(readableMap.getString("productCategory"))) != null) {
            dVar.x(productCategory);
        }
        if (readableMap.hasKey("productVariant")) {
            dVar.A(readableMap.getString("productVariant"));
        }
        if (readableMap.hasKey("condition")) {
            dVar.y(oc.d.b.valueOf(readableMap.getString("condition")));
        }
        if (readableMap.hasKey("ratingAverage") || readableMap.hasKey("ratingMax") || readableMap.hasKey("ratingCount")) {
            dVar.C(readableMap.hasKey("ratingAverage") ? Double.valueOf(readableMap.getDouble("ratingAverage")) : null, readableMap.hasKey("ratingMax") ? Double.valueOf(readableMap.getDouble("ratingMax")) : null, readableMap.hasKey("ratingCount") ? Integer.valueOf(readableMap.getInt("ratingCount")) : null);
        }
        if (readableMap.hasKey("addressStreet") || readableMap.hasKey("addressCity") || readableMap.hasKey("addressRegion") || readableMap.hasKey("addressCountry") || readableMap.hasKey("addressPostalCode")) {
            String string = readableMap.hasKey("addressStreet") ? readableMap.getString("addressStreet") : null;
            if (readableMap.hasKey("addressCity")) {
                string = readableMap.getString("addressCity");
            }
            if (readableMap.hasKey("addressRegion")) {
                string = readableMap.getString("addressRegion");
            }
            if (readableMap.hasKey("addressCountry")) {
                string = readableMap.getString("addressCountry");
            }
            if (readableMap.hasKey("addressPostalCode")) {
                string = readableMap.getString("addressPostalCode");
            }
            dVar.p(string, null, null, null, null);
        }
        if (readableMap.hasKey("latitude") || readableMap.hasKey("longitude")) {
            dVar.s(readableMap.hasKey("latitude") ? Double.valueOf(readableMap.getDouble("latitude")) : null, readableMap.hasKey("longitude") ? Double.valueOf(readableMap.getDouble("longitude")) : null);
        }
        if (readableMap.hasKey("imageCaptions")) {
            ReadableArray array = readableMap.getArray("imageCaptions");
            for (int i10 = 0; i10 < array.size(); i10++) {
                dVar.b(array.getString(i10));
            }
        }
        if (readableMap.hasKey("customMetadata")) {
            ReadableMap map = readableMap.getMap("customMetadata");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                dVar.a(strNextKey, map.getString(strNextKey));
            }
        }
        return dVar;
    }

    @ReactMethod
    public void createUniversalObject(ReadableMap readableMap, Promise promise) {
        String string = UUID.randomUUID().toString();
        this.mUniversalObjectMap.c(string, createBranchUniversalObject(readableMap));
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString(IDENT_FIELD_NAME, string);
        promise.resolve(writableNativeMap);
    }

    @ReactMethod
    public void disableTracking(boolean z10) {
        C2955d.V().x(z10);
    }

    @ReactMethod
    public void generateShortUrl(String str, ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        p232oc.g gVarCreateLinkProperties = createLinkProperties(readableMap, readableMap2);
        p157jc.a aVarFindUniversalObjectOrReject = findUniversalObjectOrReject(str, promise);
        if (aVarFindUniversalObjectOrReject == null) {
            return;
        }
        aVarFindUniversalObjectOrReject.p(mActivity, gVarCreateLinkProperties, new h(promise));
    }

    @ReactMethod
    public void getBranchQRCode(ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, ReadableMap readableMap4, Promise promise) {
        p157jc.a aVarCreateBranchUniversalObject = createBranchUniversalObject(readableMap2);
        p232oc.g gVarCreateLinkProperties = createLinkProperties(readableMap3, readableMap4);
        try {
            createBranchQRCode(readableMap).a(getReactApplicationContext().getCurrentActivity(), aVarCreateBranchUniversalObject, gVarCreateLinkProperties, new i(promise));
        } catch (IOException e10) {
            e10.printStackTrace();
            Log.d("Failed to get QR Code", e10.getMessage());
            promise.reject("Failed to get QR Code", e10.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put(INIT_SESSION_SUCCESS, RN_INIT_SESSION_SUCCESS_EVENT);
        map.put(INIT_SESSION_ERROR, RN_INIT_SESSION_ERROR_EVENT);
        map.put(INIT_SESSION_START, RN_INIT_SESSION_START_EVENT);
        map.put(STANDARD_EVENT_ADD_TO_CART, p232oc.a.ADD_TO_CART.d());
        map.put(STANDARD_EVENT_ADD_TO_WISHLIST, p232oc.a.ADD_TO_WISHLIST.d());
        map.put(STANDARD_EVENT_VIEW_CART, p232oc.a.VIEW_CART.d());
        map.put(STANDARD_EVENT_INITIATE_PURCHASE, p232oc.a.INITIATE_PURCHASE.d());
        map.put(STANDARD_EVENT_ADD_PAYMENT_INFO, p232oc.a.ADD_PAYMENT_INFO.d());
        map.put(STANDARD_EVENT_PURCHASE, p232oc.a.PURCHASE.d());
        map.put(STANDARD_EVENT_VIEW_AD, p232oc.a.VIEW_AD.d());
        map.put(STANDARD_EVENT_CLICK_AD, p232oc.a.CLICK_AD.d());
        map.put(STANDARD_EVENT_SEARCH, p232oc.a.SEARCH.d());
        map.put(STANDARD_EVENT_VIEW_ITEM, p232oc.a.VIEW_ITEM.d());
        map.put(STANDARD_EVENT_VIEW_ITEMS, p232oc.a.VIEW_ITEMS.d());
        map.put(STANDARD_EVENT_RATE, p232oc.a.RATE.d());
        map.put(STANDARD_EVENT_SHARE, p232oc.a.SHARE.d());
        map.put(STANDARD_EVENT_COMPLETE_REGISTRATION, p232oc.a.COMPLETE_REGISTRATION.d());
        map.put(STANDARD_EVENT_COMPLETE_TUTORIAL, p232oc.a.COMPLETE_TUTORIAL.d());
        map.put(STANDARD_EVENT_ACHIEVE_LEVEL, p232oc.a.ACHIEVE_LEVEL.d());
        map.put(STANDARD_EVENT_UNLOCK_ACHIEVEMENT, p232oc.a.UNLOCK_ACHIEVEMENT.d());
        map.put(STANDARD_EVENT_INVITE, p232oc.a.INVITE.d());
        map.put(STANDARD_EVENT_LOGIN, p232oc.a.LOGIN.d());
        map.put(STANDARD_EVENT_RESERVE, p232oc.a.RESERVE.d());
        map.put(STANDARD_EVENT_SUBSCRIBE, p232oc.a.SUBSCRIBE.d());
        map.put(STANDARD_EVENT_START_TRIAL, p232oc.a.START_TRIAL.d());
        return map;
    }

    @ReactMethod
    public void getFirstReferringParams(Promise promise) {
        promise.resolve(convertJsonToMap(C2955d.V().S()));
    }

    @ReactMethod
    public void getLatestReferringParams(boolean z10, Promise promise) {
        C2955d c2955dV = C2955d.V();
        if (z10) {
            promise.resolve(convertJsonToMap(c2955dV.Y()));
        } else {
            promise.resolve(convertJsonToMap(c2955dV.X()));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNBranch";
    }

    public p232oc.h getProductCategory(String str) {
        for (p232oc.h hVar : (p232oc.h[]) p232oc.h.class.getEnumConstants()) {
            if (str.equals(hVar.d())) {
                return hVar;
            }
        }
        Log.w("RNBranch", "Could not find product category " + str);
        return null;
    }

    @ReactMethod
    public void isTrackingDisabled(Promise promise) {
        promise.resolve(Boolean.valueOf(C2955d.V().p0()));
    }

    @ReactMethod
    public void lastAttributedTouchData(int i10, Promise promise) {
        C2955d.V().W(new e(promise), i10);
    }

    @ReactMethod
    public void logEvent(ReadableArray readableArray, String str, ReadableMap readableMap, Promise promise) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            p157jc.a aVarFindUniversalObjectOrReject = findUniversalObjectOrReject(readableArray.getString(i10), promise);
            if (aVarFindUniversalObjectOrReject == null) {
                return;
            }
            arrayList.add(aVarFindUniversalObjectOrReject);
        }
        p232oc.c cVarCreateBranchEvent = createBranchEvent(str, readableMap);
        cVarCreateBranchEvent.a(arrayList);
        cVarCreateBranchEvent.f(mActivity);
        promise.resolve(null);
    }

    @ReactMethod
    public void logout() {
        C2955d.V().r0();
    }

    @ReactMethod
    public void notifyNativeToInit() {
        Log.d("RNBranch", "notifyNativeToInit");
        C2955d.t0();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        Log.d("RNBranch", "onCatalystInstanceDestroy ");
        X0.a.b(getReactApplicationContext()).e(this.mInitSessionFinishedEventReceiver);
        X0.a.b(getReactApplicationContext()).e(this.mInitSessionStartedEventReceiver);
    }

    @ReactMethod
    public void openURL(String str, ReadableMap readableMap) {
        Log.d("RNBranch", "openURL url: " + str);
        if (mActivity == null) {
            Log.e("RNBranch", "Branch native Android SDK not initialized in openURL");
            return;
        }
        Activity activity = mActivity;
        Intent intent = new Intent(activity, activity.getClass());
        intent.setData(Uri.parse(str));
        intent.putExtra("branch_force_new_session", true);
        mActivity.startActivity(intent);
    }

    @ReactMethod
    public void redeemInitSessionResult(Promise promise) {
        promise.resolve(convertJsonToMap(initSessionResult));
    }

    @ReactMethod
    public void registerView(String str, Promise promise) {
        p157jc.a aVarFindUniversalObjectOrReject = findUniversalObjectOrReject(str, promise);
        if (aVarFindUniversalObjectOrReject == null) {
            return;
        }
        aVarFindUniversalObjectOrReject.A();
        promise.resolve(null);
    }

    @ReactMethod
    public void releaseUniversalObject(String str) {
        this.mUniversalObjectMap.d(str);
    }

    public void sendRNEvent(String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        Handler handler = new Handler(reactApplicationContext.getMainLooper());
        Runnable runnableB = new j().b(reactApplicationContext, handler, str, writableMap);
        Log.d("RNBranch", "sendRNEvent");
        handler.post(runnableB);
    }

    @ReactMethod
    public void setDMAParamsForEEA(boolean z10, boolean z11, boolean z12) {
        C2955d.V().E0(z10, z11, z12);
    }

    @ReactMethod
    public void setIdentity(String str) {
        C2955d.V().F0(str);
    }

    @ReactMethod
    public void setIdentityAsync(String str, Promise promise) {
        C2955d.V().G0(str, new f(promise));
    }

    @ReactMethod
    public void setRequestMetadataKey(String str, String str2) {
        C2955d.V().M0(str, str2);
    }

    @ReactMethod
    public void showShareSheet(String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, Promise promise) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        new Handler(reactApplicationContext.getMainLooper()).post(new g().b(readableMap, str, readableMap2, readableMap3, promise, reactApplicationContext));
    }

    public static void initSession(Uri uri, Activity activity) {
        Log.d("RNBranch", "initSession uri " + uri + " reactActivity " + activity);
        setupBranch(activity.getApplicationContext());
        mActivity = activity;
        referralInitListener = new b(mNewIntent, uri).d(activity);
        notifyJSOfInitSessionStart(activity, uri);
        C2955d.l lVarF = C2955d.B0(activity).e(referralInitListener).f(uri);
        Log.d("RNBranch", "sessionBuilder " + lVarF);
        lVarF.b();
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Promise f37300q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Context f37301u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        ReadableMap f37302v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        ReadableMap f37303w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        ReadableMap f37304x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f37305y;

        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable b(ReadableMap readableMap, String str, ReadableMap readableMap2, ReadableMap readableMap3, Promise promise, Context context) {
            this.f37300q = promise;
            this.f37301u = context;
            this.f37302v = readableMap;
            this.f37305y = str;
            this.f37303w = readableMap2;
            this.f37304x = readableMap3;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            p232oc.i iVarA = new p232oc.i(this.f37301u, this.f37302v.hasKey("messageHeader") ? this.f37302v.getString("messageHeader") : "", this.f37302v.hasKey("messageBody") ? this.f37302v.getString("messageBody") : "").t(this.f37301u.getResources().getDrawable(R.drawable.ic_menu_send), "Copy", "Added to clipboard").u(this.f37301u.getResources().getDrawable(R.drawable.ic_menu_search), "Show more").a(M.EMAIL).a(M.TWITTER).a(M.MESSAGE).a(M.FACEBOOK);
            p157jc.a aVarFindUniversalObjectOrReject = RNBranchModule.this.findUniversalObjectOrReject(this.f37305y, this.f37300q);
            if (aVarFindUniversalObjectOrReject == null) {
                return;
            }
            aVarFindUniversalObjectOrReject.N(RNBranchModule.this.getCurrentActivity(), RNBranchModule.createLinkProperties(this.f37303w, this.f37304x), iVarA, new a().g(this.f37300q));
        }

        class a implements C2955d.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Promise f37307a = null;

            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public C2955d.e g(Promise promise) {
                this.f37307a = promise;
                return this;
            }

            @Override // p187lc.C2955d.e
            public void a() {
                if (this.f37307a == null) {
                    return;
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("channel", null);
                writableNativeMap.putBoolean("completed", false);
                writableNativeMap.putString("error", null);
                this.f37307a.resolve(writableNativeMap);
                this.f37307a = null;
            }

            @Override // p187lc.C2955d.e
            public void e(String str, String str2, C2958g c2958g) {
                if (this.f37307a == null) {
                    return;
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("channel", str2);
                writableNativeMap.putBoolean("completed", true);
                writableNativeMap.putString("error", c2958g != null ? c2958g.b() : null);
                this.f37307a.resolve(writableNativeMap);
                this.f37307a = null;
            }

            @Override // p187lc.C2955d.e
            public void b() {
            }

            @Override // p187lc.C2955d.e
            public void d(String str) {
            }
        }
    }
}
