package p218nd;

import kotlin.jvm.internal.l;
import p188ld.g;
import p308td.e;
import p323ud.b;

/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public static final x a(v vVar, g javaClass, e jvmMetadataVersion) {
        l.g(vVar, "<this>");
        l.g(javaClass, "javaClass");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        v.a aVarC = vVar.c(javaClass, jvmMetadataVersion);
        if (aVarC != null) {
            return aVarC.a();
        }
        return null;
    }

    public static final x b(v vVar, b classId, e jvmMetadataVersion) {
        l.g(vVar, "<this>");
        l.g(classId, "classId");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        v.a aVarA = vVar.a(classId, jvmMetadataVersion);
        if (aVarA != null) {
            return aVarA.a();
        }
        return null;
    }
}
