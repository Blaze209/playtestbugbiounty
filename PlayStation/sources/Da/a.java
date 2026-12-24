package Da;

import app.notifee.core.event.BlockStateEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MapArrayUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: Da.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapArrayUtils.java */
    static /* synthetic */ class C0027a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1636a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            f1636a = iArr;
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1636a[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1636a[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1636a[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1636a[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1636a[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static Object[] a(ReadableArray readableArray) {
        Object[] objArr = new Object[readableArray.size()];
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            switch (C0027a.f1636a[readableArray.getType(i10).ordinal()]) {
                case 1:
                    objArr[i10] = null;
                    break;
                case 2:
                    objArr[i10] = Boolean.valueOf(readableArray.getBoolean(i10));
                    break;
                case 3:
                    objArr[i10] = Double.valueOf(readableArray.getDouble(i10));
                    break;
                case 4:
                    objArr[i10] = readableArray.getString(i10);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    objArr[i10] = b(readableArray.getMap(i10));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[i10] = a(readableArray.getArray(i10));
                    break;
            }
        }
        return objArr;
    }

    public static Map<String, Object> b(ReadableMap readableMap) {
        HashMap map = new HashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (C0027a.f1636a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    map.put(strNextKey, null);
                    break;
                case 2:
                    map.put(strNextKey, Boolean.valueOf(readableMap.getBoolean(strNextKey)));
                    break;
                case 3:
                    map.put(strNextKey, Double.valueOf(readableMap.getDouble(strNextKey)));
                    break;
                case 4:
                    map.put(strNextKey, readableMap.getString(strNextKey));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    map.put(strNextKey, b(readableMap.getMap(strNextKey)));
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    map.put(strNextKey, a(readableMap.getArray(strNextKey)));
                    break;
            }
        }
        return map;
    }

    public static WritableArray c(Object[] objArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (Object obj : objArr) {
            if (obj == null) {
                writableArrayCreateArray.pushNull();
            } else if (obj instanceof Boolean) {
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Double) {
                writableArrayCreateArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Map) {
                writableArrayCreateArray.pushMap(d((Map) obj));
            } else if (obj.getClass().isArray()) {
                writableArrayCreateArray.pushArray(c((Object[]) obj));
            }
        }
        return writableArrayCreateArray;
    }

    public static WritableMap d(Map<String, Object> map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            if (value == null) {
                writableMapCreateMap.putNull(key);
            } else if (value instanceof Boolean) {
                writableMapCreateMap.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                writableMapCreateMap.putDouble(key, ((Double) value).doubleValue());
            } else if (value instanceof String) {
                writableMapCreateMap.putString(key, (String) value);
            } else if (value instanceof Map) {
                writableMapCreateMap.putMap(key, d((Map) value));
            } else if (value.getClass().isArray()) {
                writableMapCreateMap.putArray(key, c((Object[]) value));
            }
        }
        return writableMapCreateMap;
    }
}
