package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.DateUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.Q;

/* JADX INFO: compiled from: ObjectJsonStreamer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017R0\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/bugsnag/android/ObjectJsonStreamer;", "", "<init>", "()V", "Lcom/bugsnag/android/JsonStream;", "writer", "", "obj", "", "shouldRedactKeys", "Lqc/E;", "mapToStream", "(Lcom/bugsnag/android/JsonStream;Ljava/util/Map;Z)V", "", "collectionToStream", "(Lcom/bugsnag/android/JsonStream;Ljava/util/Collection;)V", "arrayToStream", "(Lcom/bugsnag/android/JsonStream;Ljava/lang/Object;)V", "", "key", "isRedactedKey", "(Ljava/lang/String;)Z", "objectToStream", "(Ljava/lang/Object;Lcom/bugsnag/android/JsonStream;Z)V", "", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "redactedKeys", "Ljava/util/Set;", "getRedactedKeys", "()Ljava/util/Set;", "setRedactedKeys", "(Ljava/util/Set;)V", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ObjectJsonStreamer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Pattern> DEFAULT_REDACTED_KEYS = Q.c(Pattern.compile(".*password.*", 2));
    public static final String OBJECT_PLACEHOLDER = "[OBJECT]";
    public static final String REDACTED_PLACEHOLDER = "[REDACTED]";
    private Set<Pattern> redactedKeys = DEFAULT_REDACTED_KEYS;

    /* JADX INFO: compiled from: ObjectJsonStreamer.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/ObjectJsonStreamer$Companion;", "", "()V", "DEFAULT_REDACTED_KEYS", "", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "getDEFAULT_REDACTED_KEYS$bugsnag_android_core_release", "()Ljava/util/Set;", "OBJECT_PLACEHOLDER", "", "REDACTED_PLACEHOLDER", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<Pattern> getDEFAULT_REDACTED_KEYS$bugsnag_android_core_release() {
            return ObjectJsonStreamer.DEFAULT_REDACTED_KEYS;
        }

        private Companion() {
        }
    }

    private final void arrayToStream(JsonStream writer, Object obj) {
        writer.beginArray();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            objectToStream$default(this, Array.get(obj, i10), writer, false, 4, null);
        }
        writer.endArray();
    }

    private final void collectionToStream(JsonStream writer, Collection<?> obj) {
        writer.beginArray();
        Iterator<T> it = obj.iterator();
        while (it.hasNext()) {
            objectToStream$default(this, it.next(), writer, false, 4, null);
        }
        writer.endArray();
    }

    private final boolean isRedactedKey(String key) {
        Set<Pattern> set = this.redactedKeys;
        if (set != null && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (((Pattern) it.next()).matcher(key).matches()) {
                return true;
            }
        }
        return false;
    }

    private final void mapToStream(JsonStream writer, Map<?, ?> obj, boolean shouldRedactKeys) {
        writer.beginObject();
        Iterator<T> it = obj.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            if (key instanceof String) {
                String str = (String) key;
                writer.name(str);
                if (shouldRedactKeys && isRedactedKey(str)) {
                    writer.value(REDACTED_PLACEHOLDER);
                } else {
                    objectToStream(entry.getValue(), writer, shouldRedactKeys);
                }
            }
        }
        writer.endObject();
    }

    public static /* synthetic */ void objectToStream$default(ObjectJsonStreamer objectJsonStreamer, Object obj, JsonStream jsonStream, boolean z10, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        objectJsonStreamer.objectToStream(obj, jsonStream, z10);
    }

    public final Set<Pattern> getRedactedKeys() {
        return this.redactedKeys;
    }

    public final void objectToStream(Object obj, JsonStream writer, boolean shouldRedactKeys) {
        if (obj == null) {
            writer.nullValue();
            return;
        }
        if (obj instanceof String) {
            writer.value((String) obj);
            return;
        }
        if (obj instanceof Number) {
            writer.value((Number) obj);
            return;
        }
        if (obj instanceof Boolean) {
            writer.value(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof JsonStream.Streamable) {
            ((JsonStream.Streamable) obj).toStream(writer);
            return;
        }
        if (obj instanceof Date) {
            DateUtils dateUtils = DateUtils.INSTANCE;
            writer.value(DateUtils.toIso8601((Date) obj));
        } else {
            if (obj instanceof Map) {
                mapToStream(writer, (Map) obj, shouldRedactKeys);
                return;
            }
            if (obj instanceof Collection) {
                collectionToStream(writer, (Collection) obj);
            } else if (obj.getClass().isArray()) {
                arrayToStream(writer, obj);
            } else {
                writer.value(OBJECT_PLACEHOLDER);
            }
        }
    }

    public final void setRedactedKeys(Set<Pattern> set) {
        this.redactedKeys = set;
    }
}
