package com.google.mlkit.vision.common.internal;

import M7.C0860j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f29136a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public static class C0350a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f29137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p199m9.b f29138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f29139c;

        final int a() {
            return this.f29139c;
        }

        final p199m9.b b() {
            return this.f29138b;
        }

        final Class c() {
            return this.f29137a;
        }
    }

    a(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0350a c0350a = (C0350a) it.next();
            Class clsC = c0350a.c();
            if (!this.f29136a.containsKey(clsC) || c0350a.a() >= ((Integer) C0860j.l((Integer) map.get(clsC))).intValue()) {
                this.f29136a.put(clsC, c0350a.b());
                map.put(clsC, Integer.valueOf(c0350a.a()));
            }
        }
    }
}
