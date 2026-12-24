package com.bugsnag.android.internal;

import Cc.c;
import Zd.l;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.JsonStream;
import com.bugsnag.android.repackaged.dslplatform.json.DslJson;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: JsonHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\nJ\u001d\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\u000eJ\u001d\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0007\u0010\u0011J!\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0015\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\u0014\u0012\u0006\b\u0001\u0012\u00020\u00010\u00132\u0006\u0010\f\u001a\u00020\u0017¢\u0006\u0004\b\u0015\u0010\u0018J%\u0010\u0015\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\u0014\u0012\u0006\b\u0001\u0012\u00020\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001d\u0010\u001eRn\u0010!\u001aV\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001  *\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00130\u0013  **\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001  *\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00130\u0013\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b!\u0010\"\u0012\u0004\b#\u0010\u0003R:\u0010%\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001  *\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00130\u00130$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/bugsnag/android/internal/JsonHelper;", "", "<init>", "()V", "Lcom/bugsnag/android/JsonStream$Streamable;", "streamable", "", "serialize", "(Lcom/bugsnag/android/JsonStream$Streamable;)[B", "value", "(Ljava/lang/Object;)[B", "Ljava/io/OutputStream;", "stream", "Lqc/E;", "(Ljava/lang/Object;Ljava/io/OutputStream;)V", "Ljava/io/File;", "file", "(Ljava/lang/Object;Ljava/io/File;)V", "bytes", "", "", "deserialize", "([B)Ljava/util/Map;", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)Ljava/util/Map;", "(Ljava/io/File;)Ljava/util/Map;", "", "ulongToHex", "(Ljava/lang/Long;)Ljava/lang/String;", "jsonToLong", "(Ljava/lang/Object;)Ljava/lang/Long;", "Lcom/bugsnag/android/repackaged/dslplatform/json/DslJson$Settings;", "kotlin.jvm.PlatformType", "settings", "Lcom/bugsnag/android/repackaged/dslplatform/json/DslJson$Settings;", "getSettings$annotations", "Lcom/bugsnag/android/repackaged/dslplatform/json/DslJson;", "dslJson", "Lcom/bugsnag/android/repackaged/dslplatform/json/DslJson;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class JsonHelper {
    public static final JsonHelper INSTANCE = new JsonHelper();
    private static final DslJson<Map<String, Object>> dslJson;
    private static final DslJson.Settings<Map<String, Object>> settings;

    static {
        DslJson.Settings<Map<String, Object>> settingsFallbackTo = new DslJson.Settings().fallbackTo(new FallbackWriter());
        settings = settingsFallbackTo;
        DslJson<Map<String, Object>> dslJson2 = new DslJson<>(settingsFallbackTo);
        dslJson = dslJson2;
        dslJson2.registerWriter(Date.class, new JsonWriter.WriteObject() { // from class: com.bugsnag.android.internal.b
            @Override // com.bugsnag.android.repackaged.dslplatform.json.JsonWriter.WriteObject
            public final void write(JsonWriter jsonWriter, Object obj) {
                JsonHelper.m27_init_$lambda1(jsonWriter, (Date) obj);
            }
        });
    }

    private JsonHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m27_init_$lambda1(JsonWriter jsonWriter, Date date) {
        if (date == null) {
            return;
        }
        jsonWriter.writeString(DateUtils.toIso8601(date));
    }

    public final Map<String, Object> deserialize(byte[] bytes) {
        Map<String, Object> map = (Map) dslJson.deserialize(Map.class, bytes, bytes.length);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException("JSON document is invalid");
    }

    public final Long jsonToLong(Object value) {
        long jLongValue;
        Long lValueOf;
        if (value == null) {
            return null;
        }
        if (value instanceof Number) {
            return Long.valueOf(((Number) value).longValue());
        }
        if (!(value instanceof String)) {
            throw new IllegalArgumentException("Cannot convert " + value + " to long");
        }
        String str = (String) value;
        if (str.length() == 0) {
            return null;
        }
        try {
            lValueOf = Long.decode((String) value);
        } catch (NumberFormatException e10) {
            if (l.H(str, "0x", false, 2, null)) {
                if (str.length() != 18) {
                    throw e10;
                }
                int length = str.length() - 2;
                String strSubstring = str.substring(0, length);
                kotlin.jvm.internal.l.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                long jLongValue2 = Long.decode(strSubstring).longValue() << 8;
                String strSubstring2 = str.substring(length, str.length());
                kotlin.jvm.internal.l.f(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                jLongValue = Long.parseLong(strSubstring2, Zd.a.a(16)) | jLongValue2;
            } else {
                if (str.length() < 19) {
                    throw e10;
                }
                int length2 = str.length() - 3;
                String strSubstring3 = str.substring(0, length2);
                kotlin.jvm.internal.l.f(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                long jLongValue3 = Long.decode(strSubstring3).longValue() * ((long) 1000);
                String strSubstring4 = str.substring(length2, str.length());
                kotlin.jvm.internal.l.f(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                jLongValue = Long.decode(strSubstring4).longValue() + jLongValue3;
            }
            lValueOf = Long.valueOf(jLongValue);
        }
        return lValueOf;
    }

    public final byte[] serialize(JsonStream.Streamable streamable) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            JsonStream jsonStream = new JsonStream(new PrintWriter(byteArrayOutputStream));
            try {
                streamable.toStream(jsonStream);
                E e10 = E.f45250a;
                Cc.a.a(jsonStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Cc.a.a(byteArrayOutputStream, null);
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(jsonStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Cc.a.a(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public final String ulongToHex(Long value) {
        if (value == null) {
            return null;
        }
        if (value.longValue() >= 0) {
            String str = String.format("0x%x", Arrays.copyOf(new Object[]{value}, 1));
            kotlin.jvm.internal.l.f(str, "java.lang.String.format(this, *args)");
            return str;
        }
        String str2 = String.format("0x%x%02x", Arrays.copyOf(new Object[]{Long.valueOf(value.longValue() >>> 8), Long.valueOf(value.longValue() & 255)}, 2));
        kotlin.jvm.internal.l.f(str2, "java.lang.String.format(this, *args)");
        return str2;
    }

    public final Map<? super String, ? extends Object> deserialize(InputStream stream) {
        Map<? super String, ? extends Object> map = (Map) dslJson.deserialize(Map.class, stream);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException("JSON document is invalid");
    }

    public final Map<? super String, ? extends Object> deserialize(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                Map<? super String, ? extends Object> mapDeserialize = INSTANCE.deserialize(fileInputStream);
                Cc.a.a(fileInputStream, null);
                return mapDeserialize;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new IOException(kotlin.jvm.internal.l.n("Could not deserialize from ", file), e11);
        }
    }

    public final byte[] serialize(Object value) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            INSTANCE.serialize(value, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Cc.a.a(byteArrayOutputStream, null);
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public final void serialize(Object value, OutputStream stream) {
        dslJson.serialize(value, stream);
    }

    public final void serialize(Object value, File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new c(file, null, "Could not create parent dirs of file");
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                dslJson.serialize(value, fileOutputStream);
                E e10 = E.f45250a;
                Cc.a.a(fileOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e11) {
            throw new IOException(kotlin.jvm.internal.l.n("Could not serialize JSON document to ", file), e11);
        }
    }

    private static /* synthetic */ void getSettings$annotations() {
    }
}
