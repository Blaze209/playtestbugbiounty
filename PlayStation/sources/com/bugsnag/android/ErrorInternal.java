package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ErrorInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B-\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0#8\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/bugsnag/android/ErrorInternal;", "Lcom/bugsnag/android/JsonStream$Streamable;", "", "errorClass", "errorMessage", "Lcom/bugsnag/android/Stacktrace;", "stacktrace", "Lcom/bugsnag/android/ErrorType;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/bugsnag/android/Stacktrace;Lcom/bugsnag/android/ErrorType;)V", "method", "file", "", "lineNumber", "Lcom/bugsnag/android/Stackframe;", "addStackframe", "(Ljava/lang/String;Ljava/lang/String;J)Lcom/bugsnag/android/Stackframe;", "Lcom/bugsnag/android/JsonStream;", "writer", "Lqc/E;", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "Ljava/lang/String;", "getErrorClass", "()Ljava/lang/String;", "setErrorClass", "(Ljava/lang/String;)V", "getErrorMessage", "setErrorMessage", "Lcom/bugsnag/android/ErrorType;", "getType", "()Lcom/bugsnag/android/ErrorType;", "setType", "(Lcom/bugsnag/android/ErrorType;)V", "", "Ljava/util/List;", "getStacktrace", "()Ljava/util/List;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ErrorInternal implements JsonStream.Streamable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String errorClass;
    private String errorMessage;
    private final List<Stackframe> stacktrace;
    private ErrorType type;

    /* JADX INFO: compiled from: ErrorInternal.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/ErrorInternal$Companion;", "", "()V", "createError", "", "Lcom/bugsnag/android/Error;", "exc", "", "projectPackages", "", "", "logger", "Lcom/bugsnag/android/Logger;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<Error> createError(Throwable exc, Collection<String> projectPackages, Logger logger) {
            List<Throwable> listSafeUnrollCauses = ThrowableUtils.safeUnrollCauses(exc);
            ArrayList arrayList = new ArrayList();
            for (Throwable th : listSafeUnrollCauses) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                if (stackTrace == null) {
                    stackTrace = new StackTraceElement[0];
                }
                arrayList.add(new Error(new ErrorInternal(th.getClass().getName(), th.getLocalizedMessage(), new Stacktrace(stackTrace, projectPackages, logger), null, 8, null), logger));
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public ErrorInternal(String str, String str2, Stacktrace stacktrace) {
        this(str, str2, stacktrace, null, 8, null);
    }

    public final Stackframe addStackframe(String method, String file, long lineNumber) {
        Stackframe stackframe = new Stackframe(method, file, Long.valueOf(lineNumber), null, null, null, 48, null);
        this.stacktrace.add(stackframe);
        return stackframe;
    }

    public final String getErrorClass() {
        return this.errorClass;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final List<Stackframe> getStacktrace() {
        return this.stacktrace;
    }

    public final ErrorType getType() {
        return this.type;
    }

    public final void setErrorClass(String str) {
        this.errorClass = str;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setType(ErrorType errorType) {
        this.type = errorType;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream writer) {
        writer.beginObject();
        writer.name("errorClass").value(this.errorClass);
        writer.name("message").value(this.errorMessage);
        writer.name("type").value(this.type.getDesc());
        writer.name("stacktrace").value(this.stacktrace);
        writer.endObject();
    }

    public ErrorInternal(String str, String str2, Stacktrace stacktrace, ErrorType errorType) {
        this.errorClass = str;
        this.errorMessage = str2;
        this.type = errorType;
        this.stacktrace = stacktrace.getTrace();
    }

    public /* synthetic */ ErrorInternal(String str, String str2, Stacktrace stacktrace, ErrorType errorType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, stacktrace, (i10 & 8) != 0 ? ErrorType.ANDROID : errorType);
    }
}
