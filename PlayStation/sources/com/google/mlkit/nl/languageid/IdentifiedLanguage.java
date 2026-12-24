package com.google.mlkit.nl.languageid;

import com.google.android.apps.common.proguard.UsedByNative;
import java.util.Arrays;
import p092f8.C2211f1;
import p092f8.C2224h2;
import p092f8.G1;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@UsedByNative("language_id_jni.cc")
public final class IdentifiedLanguage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f29107b;

    @UsedByNative("language_id_jni.cc")
    public IdentifiedLanguage(String str, float f10) {
        this.f29106a = str;
        this.f29107b = f10;
    }

    public float a() {
        return this.f29107b;
    }

    public String b() {
        return this.f29106a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdentifiedLanguage)) {
            return false;
        }
        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
        return Float.compare(identifiedLanguage.f29107b, this.f29107b) == 0 && C2224h2.a(this.f29106a, identifiedLanguage.f29106a);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29106a, Float.valueOf(this.f29107b)});
    }

    public String toString() {
        C2211f1 c2211f1A = G1.a(this);
        c2211f1A.b("languageTag", this.f29106a);
        c2211f1A.a("confidence", this.f29107b);
        return c2211f1A.toString();
    }
}
