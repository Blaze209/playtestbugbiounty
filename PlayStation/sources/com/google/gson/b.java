package com.google.gson;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: FieldAttributes.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f28875a;

    public b(Field field) {
        Objects.requireNonNull(field);
        this.f28875a = field;
    }

    public String toString() {
        return this.f28875a.toString();
    }
}
