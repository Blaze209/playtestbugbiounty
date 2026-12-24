package com.google.gson;

/* JADX INFO: compiled from: ReflectionAccessFilter.java */
/* JADX INFO: loaded from: classes2.dex */
public interface u {

    /* JADX INFO: compiled from: ReflectionAccessFilter.java */
    public enum a {
        ALLOW,
        INDECISIVE,
        BLOCK_INACCESSIBLE,
        BLOCK_ALL
    }

    a a(Class<?> cls);
}
