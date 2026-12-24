package com.bugsnag.android.repackaged.dslplatform.json;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ParsingException extends IOException {
    public static ParsingException create(String str, boolean z10) {
        return z10 ? new ParsingException(str) : new ParsingStacklessException(str);
    }

    private static class ParsingStacklessException extends ParsingException {
        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }

        private ParsingStacklessException(String str) {
            super(str);
        }

        private ParsingStacklessException(String str, Throwable th) {
            super(str, th);
        }
    }

    private ParsingException(String str) {
        super(str);
    }

    public static ParsingException create(String str, Throwable th, boolean z10) {
        if (z10) {
            return new ParsingException(str, th);
        }
        return new ParsingStacklessException(str, th);
    }

    private ParsingException(String str, Throwable th) {
        super(str, th);
    }
}
