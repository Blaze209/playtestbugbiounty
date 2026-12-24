package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LongSerializationPolicy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t f29088q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t f29089u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ t[] f29090v;

    /* JADX INFO: compiled from: LongSerializationPolicy.java */
    final enum a extends t {
        a(String str, int i10) {
            super(str, i10, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f29088q = aVar;
        t tVar = new t("STRING", 1) { // from class: com.google.gson.t.b
            {
                a aVar2 = null;
            }
        };
        f29089u = tVar;
        f29090v = new t[]{aVar, tVar};
    }

    private t(String str, int i10) {
        super(str, i10);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f29090v.clone();
    }

    /* synthetic */ t(String str, int i10, a aVar) {
        this(str, i10);
    }
}
