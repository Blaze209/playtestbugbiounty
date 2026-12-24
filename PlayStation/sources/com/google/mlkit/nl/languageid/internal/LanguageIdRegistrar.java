package com.google.mlkit.nl.languageid.internal;

import G9.C0723d;
import M7.C0860j;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p092f8.o5;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return o5.q(C1738c.e(d.class).b(q.k(Context.class)).b(q.m(K9.a.class)).e(new g() { // from class: K9.c
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                ArrayList arrayList = new ArrayList(interfaceC1739d.e(a.class));
                C0860j.p(!arrayList.isEmpty(), "No delegate creator registered.");
                Collections.sort(arrayList, new Comparator() { // from class: K9.e
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((a) obj2).b() - ((a) obj).b();
                    }
                });
                return new com.google.mlkit.nl.languageid.internal.d((Context) interfaceC1739d.a(Context.class), (a) arrayList.get(0));
            }
        }).d(), C1738c.e(a.C0349a.class).b(q.k(d.class)).b(q.k(C0723d.class)).e(new g() { // from class: K9.d
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new com.google.mlkit.nl.languageid.internal.a.C0349a((com.google.mlkit.nl.languageid.internal.d) interfaceC1739d.a(com.google.mlkit.nl.languageid.internal.d.class), (C0723d) interfaceC1739d.a(C0723d.class));
            }
        }).d());
    }
}
