package com.google.mlkit.nl.languageid.internal;

import G9.AbstractC0730k;
import M7.C0860j;
import android.content.Context;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC0730k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private K9.b f29131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private I9.b f29132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f29133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final K9.a f29134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f29135h;

    public d(Context context, K9.a aVar) {
        this.f29133f = context;
        this.f29134g = aVar;
        this.f29135h = aVar.b() == 100;
    }

    @Override // G9.AbstractC0730k
    public final void c() {
        this.f3360a.a();
        if (this.f29131d == null) {
            K9.b bVarC = this.f29134g.c(this.f29133f, this.f29132e);
            this.f29131d = bVarC;
            bVarC.b();
        }
    }

    @Override // G9.AbstractC0730k
    public final void e() {
        this.f3360a.a();
        K9.b bVar = this.f29131d;
        if (bVar != null) {
            bVar.release();
            this.f29131d = null;
        }
    }

    public final List j(String str, float f10) {
        if (this.f29131d == null) {
            c();
        }
        ArrayList arrayList = new ArrayList();
        if (str.isEmpty()) {
            arrayList.add(new IdentifiedLanguage("und", 1.0f));
            return arrayList;
        }
        for (IdentifiedLanguage identifiedLanguage : ((K9.b) C0860j.l(this.f29131d)).a(str, f10)) {
            if (!"unknown".equals(identifiedLanguage.b())) {
                arrayList.add(new IdentifiedLanguage("iw".equals(identifiedLanguage.b()) ? "he" : identifiedLanguage.b(), identifiedLanguage.a()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new IdentifiedLanguage("und", 1.0f));
        }
        return arrayList;
    }

    final void k(I9.b bVar) {
        this.f29132e = bVar;
    }

    public final boolean l() {
        return this.f29135h;
    }
}
