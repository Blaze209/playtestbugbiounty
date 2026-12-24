package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p277rc.C3181o;

/* JADX INFO: compiled from: ThreadSerializer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/ThreadSerializer;", "Lcom/bugsnag/android/MapSerializer;", "Lcom/bugsnag/android/Thread;", "<init>", "()V", "", "", "", "map", "thread", "Lqc/E;", "serialize", "(Ljava/util/Map;Lcom/bugsnag/android/Thread;)V", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ThreadSerializer implements MapSerializer<Thread> {
    @Override // com.bugsnag.android.MapSerializer
    public /* bridge */ /* synthetic */ void serialize(Map map, Thread thread) {
        serialize2((Map<String, Object>) map, thread);
    }

    /* JADX INFO: renamed from: serialize, reason: avoid collision after fix types in other method */
    public void serialize2(Map<String, Object> map, Thread thread) {
        map.put("id", thread.getId());
        map.put("name", thread.getName());
        String string = thread.getType().toString();
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        Object lowerCase = string.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        map.put("type", lowerCase);
        map.put("errorReportingThread", Boolean.valueOf(thread.getErrorReportingThread()));
        map.put("state", thread.getState().getDescriptor());
        List<Stackframe> stacktrace = thread.getStacktrace();
        ArrayList arrayList = new ArrayList(C3181o.w(stacktrace, 10));
        for (Stackframe stackframe : stacktrace) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("method", stackframe.getMethod());
            linkedHashMap.put("lineNumber", stackframe.getLineNumber());
            linkedHashMap.put("file", stackframe.getFile());
            linkedHashMap.put("inProject", stackframe.getInProject());
            arrayList.add(linkedHashMap);
        }
        map.put("stacktrace", arrayList);
    }
}
