package app.notifee.core.event;

import app.notifee.core.KeepForSdk;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class LogEvent {

    @KeepForSdk
    public static final String LEVEL_DEBUG = "debug";

    @KeepForSdk
    public static final String LEVEL_ERROR = "error";

    @KeepForSdk
    public static final String LEVEL_INFO = "info";

    @KeepForSdk
    public static final String LEVEL_VERBOSE = "verbose";

    @KeepForSdk
    public static final String LEVEL_WARN = "warn";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f21507d;

    public LogEvent(String str, String str2, String str3) {
        this.f21504a = str2;
        this.f21505b = str;
        this.f21506c = str3;
        this.f21507d = null;
    }

    @KeepForSdk
    public String getLevel() {
        return this.f21505b;
    }

    @KeepForSdk
    public String getMessage() {
        return this.f21506c;
    }

    @KeepForSdk
    public String getTag() {
        return this.f21504a;
    }

    @KeepForSdk
    public Throwable getThrowable() {
        return this.f21507d;
    }

    public LogEvent(String str, String str2, String str3, Throwable th) {
        this.f21504a = str2;
        this.f21505b = str;
        this.f21506c = str3;
        this.f21507d = th;
    }
}
