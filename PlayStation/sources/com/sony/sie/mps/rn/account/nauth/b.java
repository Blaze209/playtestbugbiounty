package com.sony.sie.mps.rn.account.nauth;

import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import p079eb.g;

/* JADX INFO: compiled from: NativeAuthErrorUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<C0364b> f30030a = new SparseArray<>();

    /* JADX INFO: compiled from: NativeAuthErrorUtils.java */
    public static class a extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f30031q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f30032u;

        public a(String str, String str2) {
            this.f30031q = str;
            this.f30032u = str2;
        }

        public String a() {
            return this.f30031q;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f30032u;
        }
    }

    /* JADX INFO: renamed from: com.sony.sie.mps.rn.account.nauth.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NativeAuthErrorUtils.java */
    private static class C0364b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f30034b;

        public String a() {
            return this.f30034b;
        }

        private C0364b(int i10, String str) {
            this.f30033a = i10;
            this.f30034b = str;
        }
    }

    static {
        e(-2097151989, "NATIVE_AUTH_NOT_INVOKED");
        e(-2097151988, "NATIVE_AUTH_RESET");
        e(-2097151987, "NATIVE_AUTH_FAILED");
        e(-2097151986, "NATIVE_AUTH_TIMEOUT");
        e(-2097151985, "NATIVE_AUTH_CANCELLED");
        e(-2097151984, "NATIVE_AUTH_INTERRUPTED");
        e(-2097151983, "NATIVE_AUTH_INCORRECT");
        e(-2097151982, "NATIVE_AUTH_UNKNOWN");
    }

    public static a a(Exception exc) {
        if (!(exc instanceof Ya.b)) {
            return exc instanceof a ? (a) exc : new a(d(c(exc)), b(exc));
        }
        Ya.b bVar = (Ya.b) exc;
        return new a(bVar.a(), bVar.getMessage());
    }

    private static String b(Exception exc) {
        if (exc instanceof ExecutionException) {
            return exc.getCause().getMessage();
        }
        String message = exc.getMessage();
        return !TextUtils.isEmpty(message) ? message : exc.getClass().getName();
    }

    private static int c(Exception exc) {
        if (exc instanceof g) {
            return -2097151983;
        }
        if (exc instanceof OperationCanceledException) {
            return -2097151985;
        }
        if ((exc instanceof IOException) || (exc instanceof AuthenticatorException)) {
            return -2097151987;
        }
        if (exc instanceof InterruptedException) {
            return -2097151984;
        }
        if (exc instanceof TimeoutException) {
            return -2097151986;
        }
        return exc instanceof ExecutionException ? -2097151987 : -2097151982;
    }

    public static String d(int i10) {
        C0364b c0364b = f30030a.get(i10);
        return c0364b != null ? c0364b.a() : "NATIVE_AUTH_UNKNOWN";
    }

    private static void e(int i10, String str) {
        f30030a.put(i10, new C0364b(i10, str));
    }
}
