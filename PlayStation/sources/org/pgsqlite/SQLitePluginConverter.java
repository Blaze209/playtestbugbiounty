package org.pgsqlite;

import app.notifee.core.event.BlockStateEvent;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SQLitePluginConverter {

    /* JADX INFO: renamed from: org.pgsqlite.SQLitePluginConverter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType;

        static {
            int[] iArr = new int[ReadableType.values().length];
            $SwitchMap$com$facebook$react$bridge$ReadableType = iArr;
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.String.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Null.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static Object get(ReadableMap readableMap, String str, Object obj) {
        if (readableMap == null) {
            return obj;
        }
        try {
            switch (AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableMap.getType(str).ordinal()]) {
                case 1:
                    return Double.valueOf(readableMap.getDouble(str));
                case 2:
                    return Boolean.valueOf(readableMap.getBoolean(str));
                case 3:
                    return readableMap.getString(str);
                case 4:
                    return null;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return readableMap.getMap(str);
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    return readableMap.getArray(str);
                default:
                    return null;
            }
        } catch (NoSuchKeyException unused) {
            return obj;
        }
    }

    static boolean getBoolean(ReadableMap readableMap, String str, boolean z10) {
        if (readableMap == null) {
            return z10;
        }
        try {
            int i10 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableMap.getType(str).ordinal()];
            if (i10 == 1) {
                return readableMap.getDouble(str) != 0.0d;
            }
            if (i10 == 2) {
                return readableMap.getBoolean(str);
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return z10;
                }
                return false;
            }
            String string = readableMap.getString(str);
            if ("true".equalsIgnoreCase(string)) {
                return true;
            }
            "false".equalsIgnoreCase(string);
            return false;
        } catch (NoSuchKeyException unused) {
            return z10;
        }
    }

    static String getString(ReadableMap readableMap, String str, String str2) {
        if (readableMap == null) {
            return str2;
        }
        try {
            int i10 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableMap.getType(str).ordinal()];
            if (i10 == 1) {
                double d10 = readableMap.getDouble(str);
                long j10 = (long) d10;
                return d10 == ((double) j10) ? String.valueOf(j10) : String.valueOf(d10);
            }
            if (i10 == 2) {
                return String.valueOf(readableMap.getBoolean(str));
            }
            if (i10 == 3) {
                return readableMap.getString(str);
            }
            if (i10 != 4) {
                return str2;
            }
            return null;
        } catch (NoSuchKeyException unused) {
            return str2;
        }
    }

    static Object get(ReadableArray readableArray, int i10, Object obj) {
        if (readableArray == null) {
            return obj;
        }
        try {
            int i11 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableArray.getType(i10).ordinal()];
            if (i11 == 1) {
                return Double.valueOf(readableArray.getDouble(i10));
            }
            if (i11 == 2) {
                return Boolean.valueOf(readableArray.getBoolean(i10));
            }
            if (i11 == 3) {
                return readableArray.getString(i10);
            }
            if (i11 == 5) {
                return readableArray.getMap(i10);
            }
            if (i11 != 6) {
                return null;
            }
            return readableArray.getArray(i10);
        } catch (NoSuchKeyException unused) {
            return obj;
        }
    }

    static boolean getBoolean(ReadableArray readableArray, int i10, boolean z10) {
        if (readableArray == null) {
            return z10;
        }
        try {
            int i11 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableArray.getType(i10).ordinal()];
            if (i11 == 1) {
                return readableArray.getDouble(i10) != 0.0d;
            }
            if (i11 == 2) {
                return readableArray.getBoolean(i10);
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    return z10;
                }
                return false;
            }
            String string = readableArray.getString(i10);
            if ("true".equalsIgnoreCase(string)) {
                return true;
            }
            "false".equalsIgnoreCase(string);
            return false;
        } catch (NoSuchKeyException unused) {
            return z10;
        }
    }

    static String getString(ReadableArray readableArray, int i10, String str) {
        if (readableArray == null) {
            return str;
        }
        try {
            int i11 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableArray.getType(i10).ordinal()];
            if (i11 == 1) {
                double d10 = readableArray.getDouble(i10);
                long j10 = (long) d10;
                if (d10 == j10) {
                    return String.valueOf(j10);
                }
                return String.valueOf(d10);
            }
            if (i11 == 2) {
                return String.valueOf(readableArray.getBoolean(i10));
            }
            if (i11 == 3) {
                return readableArray.getString(i10);
            }
            if (i11 != 4) {
                return str;
            }
            return null;
        } catch (NoSuchKeyException unused) {
            return str;
        }
    }
}
