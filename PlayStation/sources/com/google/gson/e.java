package com.google.gson;

import java.util.Objects;

/* JADX INFO: compiled from: FormattingStyle.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f28884d = new e("", "", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f28885e = new e("\n", "  ", true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28888c;

    private e(String str, String str2, boolean z10) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f28886a = str;
        this.f28887b = str2;
        this.f28888c = z10;
    }

    public String a() {
        return this.f28887b;
    }

    public String b() {
        return this.f28886a;
    }

    public boolean c() {
        return this.f28888c;
    }
}
