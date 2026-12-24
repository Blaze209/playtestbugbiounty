package io.invertase.firebase.common;

import Y8.l;
import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import io.invertase.firebase.app.ReactNativeFirebaseAppModule;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RCTConvertFirebase {
    private static String TAG = "RCTConvertFirebase";

    public static Map<String, Object> firebaseAppToMap(Y8.e eVar) {
        String strP = eVar.p();
        l lVarQ = eVar.q();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("name", strP);
        map3.put("automaticDataCollectionEnabled", Boolean.valueOf(eVar.w()));
        map2.put("apiKey", lVarQ.b());
        map2.put("appId", lVarQ.c());
        map2.put("projectId", lVarQ.g());
        map2.put("databaseURL", lVarQ.d());
        map2.put("gaTrackingId", lVarQ.e());
        map2.put("messagingSenderId", lVarQ.f());
        map2.put("storageBucket", lVarQ.h());
        if (ReactNativeFirebaseAppModule.authDomains.get(strP) != null) {
            map2.put("authDomain", ReactNativeFirebaseAppModule.authDomains.get(strP));
        }
        map.put("options", map2);
        map.put("appConfig", map3);
        return map;
    }

    public static WritableMap firebaseAppToWritableMap(Y8.e eVar) {
        return Arguments.makeNativeMap(firebaseAppToMap(eVar));
    }

    public static WritableMap mapPutValue(String str, Object obj, WritableMap writableMap) {
        if (obj == null) {
            writableMap.putNull(str);
            return writableMap;
        }
        String name = obj.getClass().getName();
        if (name.equals("java.lang.Integer")) {
            writableMap.putInt(str, ((Integer) obj).intValue());
        } else if (name.equals("java.lang.Float")) {
            writableMap.putDouble(str, ((Float) obj).floatValue());
        } else if (name.equals("java.lang.Boolean")) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (name.equals("java.lang.Long")) {
            writableMap.putDouble(str, ((Long) obj).longValue());
        } else if (name.equals("java.lang.Double")) {
            writableMap.putDouble(str, ((Double) obj).doubleValue());
        } else if (name.equals("java.lang.String")) {
            writableMap.putString(str, (String) obj);
        } else if (name.equals("org.json.JSONObject$1")) {
            writableMap.putString(str, obj.toString());
        } else if (List.class.isAssignableFrom(obj.getClass())) {
            writableMap.putArray(str, Arguments.makeNativeArray((List) obj));
        } else if (Map.class.isAssignableFrom(obj.getClass())) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                mapPutValue((String) entry.getKey(), entry.getValue(), writableMapCreateMap);
            }
            writableMap.putMap(str, writableMapCreateMap);
        } else {
            Log.d(TAG, "utils:mapPutValue:unknownType:" + name);
            writableMap.putNull(str);
        }
        return writableMap;
    }

    public static Y8.e readableMapToFirebaseApp(ReadableMap readableMap, ReadableMap readableMap2, Context context) {
        l.b bVar = new l.b();
        String string = readableMap2.getString("name");
        bVar.b(readableMap.getString("apiKey"));
        bVar.c(readableMap.getString("appId"));
        bVar.g(readableMap.getString("projectId"));
        bVar.d(readableMap.getString("databaseURL"));
        if (readableMap.hasKey("gaTrackingId")) {
            bVar.e(readableMap.getString("gaTrackingId"));
        }
        bVar.h(readableMap.getString("storageBucket"));
        bVar.f(readableMap.getString("messagingSenderId"));
        Y8.e eVarU = string.equals("[DEFAULT]") ? Y8.e.u(context, bVar.a()) : Y8.e.v(context, bVar.a(), string);
        if (readableMap2.hasKey("automaticDataCollectionEnabled")) {
            eVarU.F(readableMap2.getBoolean("automaticDataCollectionEnabled"));
        }
        if (readableMap2.hasKey("automaticResourceManagement")) {
            eVarU.D(readableMap2.getBoolean("automaticResourceManagement"));
        }
        return eVarU;
    }

    public static WritableMap readableMapToWritableMap(ReadableMap readableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.merge(readableMap);
        return writableMapCreateMap;
    }

    public static List<Object> toArrayList(ReadableArray readableArray) {
        return readableArray.toArrayList();
    }

    public static Map<String, Object> toHashMap(ReadableMap readableMap) {
        return readableMap.toHashMap();
    }
}
