package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Stacktrace.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B-\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0005\u0010\u000fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/bugsnag/android/Stacktrace;", "Lcom/bugsnag/android/JsonStream$Streamable;", "", "Lcom/bugsnag/android/Stackframe;", "frames", "<init>", "(Ljava/util/List;)V", "", "Ljava/lang/StackTraceElement;", "stacktrace", "", "", "projectPackages", "Lcom/bugsnag/android/Logger;", "logger", "([Ljava/lang/StackTraceElement;Ljava/util/Collection;Lcom/bugsnag/android/Logger;)V", "limitTraceLength", "(Ljava/util/List;)Ljava/util/List;", "Lcom/bugsnag/android/JsonStream;", "writer", "Lqc/E;", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "trace", "Ljava/util/List;", "getTrace", "()Ljava/util/List;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class Stacktrace implements JsonStream.Streamable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int STACKTRACE_TRIM_LENGTH = 200;
    private final List<Stackframe> trace;

    /* JADX INFO: compiled from: Stacktrace.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/Stacktrace$Companion;", "", "()V", "STACKTRACE_TRIM_LENGTH", "", "inProject", "", "className", "", "projectPackages", "", "(Ljava/lang/String;Ljava/util/Collection;)Ljava/lang/Boolean;", "serializeStackframe", "Lcom/bugsnag/android/Stackframe;", "el", "Ljava/lang/StackTraceElement;", "logger", "Lcom/bugsnag/android/Logger;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Boolean inProject(String className, Collection<String> projectPackages) {
            if (projectPackages != null && projectPackages.isEmpty()) {
                return null;
            }
            Iterator<T> it = projectPackages.iterator();
            while (it.hasNext()) {
                if (Zd.l.H(className, (String) it.next(), false, 2, null)) {
                    return Boolean.TRUE;
                }
            }
            return null;
        }

        public final Stackframe serializeStackframe(StackTraceElement el, Collection<String> projectPackages, Logger logger) {
            String methodName;
            try {
                String className = el.getClassName();
                if (className.length() > 0) {
                    methodName = className + '.' + ((Object) el.getMethodName());
                } else {
                    methodName = el.getMethodName();
                }
                String str = methodName;
                String fileName = el.getFileName();
                if (fileName == null) {
                    fileName = "Unknown";
                }
                return new Stackframe(str, fileName, Integer.valueOf(el.getLineNumber()), inProject(className, projectPackages), null, null, 48, null);
            } catch (Exception e10) {
                logger.w("Failed to serialize stacktrace", e10);
                return null;
            }
        }

        private Companion() {
        }
    }

    public Stacktrace(List<Stackframe> list) {
        this.trace = limitTraceLength(list);
    }

    private final List<Stackframe> limitTraceLength(List<Stackframe> frames) {
        return frames.size() >= STACKTRACE_TRIM_LENGTH ? frames.subList(0, STACKTRACE_TRIM_LENGTH) : frames;
    }

    public final List<Stackframe> getTrace() {
        return this.trace;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream writer) throws Throwable {
        writer.beginArray();
        Iterator<T> it = this.trace.iterator();
        while (it.hasNext()) {
            writer.value((Stackframe) it.next());
        }
        writer.endArray();
    }

    public Stacktrace(StackTraceElement[] stackTraceElementArr, Collection<String> collection, Logger logger) {
        int iMin = Math.min(STACKTRACE_TRIM_LENGTH, stackTraceElementArr.length);
        this.trace = new ArrayList(iMin);
        if (iMin <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            Stackframe stackframeSerializeStackframe = INSTANCE.serializeStackframe(stackTraceElementArr[i10], collection, logger);
            if (stackframeSerializeStackframe != null) {
                this.trace.add(stackframeSerializeStackframe);
            }
            if (i11 >= iMin) {
                return;
            } else {
                i10 = i11;
            }
        }
    }
}
