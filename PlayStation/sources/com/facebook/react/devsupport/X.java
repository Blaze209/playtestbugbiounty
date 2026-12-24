package com.facebook.react.devsupport;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: StackTraceHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f24617a = Pattern.compile("^(?:(.*?)@)?(.*?)\\:([0-9]+)\\:([0-9]+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f24618b = Pattern.compile("\\s*(?:at)\\s*(.+?)\\s*[@(](.*):([0-9]+):([0-9]+)[)]$");

    /* JADX INFO: compiled from: StackTraceHelper.java */
    public static class a implements p151j6.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f24620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f24621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f24622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f24623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f24624f;

        @Override // p151j6.j
        public int a() {
            return this.f24621c;
        }

        @Override // p151j6.j
        public String b() {
            return this.f24620b;
        }

        @Override // p151j6.j
        public String c() {
            return this.f24623e;
        }

        @Override // p151j6.j
        public boolean d() {
            return this.f24624f;
        }

        @Override // p151j6.j
        public int getColumn() {
            return this.f24622d;
        }

        @Override // p151j6.j
        public String getFile() {
            return this.f24619a;
        }

        private a(String str, String str2, String str3, int i10, int i11) {
            this.f24619a = str;
            this.f24623e = str2;
            this.f24620b = str3;
            this.f24621c = i10;
            this.f24622d = i11;
            this.f24624f = false;
        }
    }

    public static p151j6.j[] a(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        p151j6.j[] jVarArr = new p151j6.j[stackTrace.length];
        for (int i10 = 0; i10 < stackTrace.length; i10++) {
            jVarArr[i10] = new a(stackTrace[i10].getClassName(), stackTrace[i10].getFileName(), stackTrace[i10].getMethodName(), stackTrace[i10].getLineNumber(), -1);
        }
        return jVarArr;
    }

    public static String b(p151j6.j jVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jVar.c());
        int iA = jVar.a();
        if (iA > 0) {
            sb2.append(":");
            sb2.append(iA);
            int column = jVar.getColumn();
            if (column > 0) {
                sb2.append(":");
                sb2.append(column);
            }
        }
        return sb2.toString();
    }
}
