package com.bugsnag.android;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes.dex */
class ExceptionHandler implements java.lang.Thread.UncaughtExceptionHandler {
    private static final String STRICT_MODE_KEY = "Violation";
    private static final String STRICT_MODE_TAB = "StrictMode";
    private final Client client;
    private final Logger logger;
    private final StrictModeHandler strictModeHandler = new StrictModeHandler();
    private final java.lang.Thread.UncaughtExceptionHandler originalHandler = java.lang.Thread.getDefaultUncaughtExceptionHandler();

    ExceptionHandler(Client client, Logger logger) {
        this.client = client;
        this.logger = logger;
    }

    private void forwardToOriginalHandler(java.lang.Thread thread, Throwable th) {
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.originalHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            System.err.printf("Exception in thread \"%s\" ", thread.getName());
            this.logger.w("Exception", th);
        }
    }

    void install() {
        java.lang.Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(java.lang.Thread thread, Throwable th) {
        String str;
        try {
            if (this.client.getConfig().shouldDiscardError(th)) {
                forwardToOriginalHandler(thread, th);
                return;
            }
            boolean zIsStrictModeThrowable = this.strictModeHandler.isStrictModeThrowable(th);
            Metadata metadata = new Metadata();
            if (zIsStrictModeThrowable) {
                String violationDescription = this.strictModeHandler.getViolationDescription(th.getMessage());
                Metadata metadata2 = new Metadata();
                metadata2.addMetadata(STRICT_MODE_TAB, STRICT_MODE_KEY, violationDescription);
                str = violationDescription;
                metadata = metadata2;
            } else {
                str = null;
            }
            String str2 = zIsStrictModeThrowable ? "strictMode" : "unhandledException";
            if (zIsStrictModeThrowable) {
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
                this.client.notifyUnhandledException(th, metadata, str2, str);
                StrictMode.setThreadPolicy(threadPolicy);
            } else {
                this.client.notifyUnhandledException(th, metadata, str2, null);
            }
            forwardToOriginalHandler(thread, th);
        } catch (Throwable unused) {
        }
    }

    void uninstall() {
        java.lang.Thread.setDefaultUncaughtExceptionHandler(this.originalHandler);
    }
}
