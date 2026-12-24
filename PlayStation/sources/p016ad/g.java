package p016ad;

import Jd.a;
import Jd.d;
import Sc.p;
import java.io.InputStream;
import kotlin.jvm.internal.l;
import p218nd.v;
import p308td.e;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f13404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f13405b;

    public g(ClassLoader classLoader) {
        l.g(classLoader, "classLoader");
        this.f13404a = classLoader;
        this.f13405b = new d();
    }

    private final v.a d(String str) {
        f fVarA;
        Class<?> clsA = e.a(this.f13404a, str);
        if (clsA == null || (fVarA = f.f13401c.a(clsA)) == null) {
            return null;
        }
        return new v.a.b(fVarA, null, 2, null);
    }

    @Override // p218nd.v
    public v.a a(b classId, e jvmMetadataVersion) {
        l.g(classId, "classId");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        return d(h.b(classId));
    }

    @Override // Id.A
    public InputStream b(c packageFqName) {
        l.g(packageFqName, "packageFqName");
        if (packageFqName.i(p.f8316z)) {
            return this.f13405b.a(a.f4491r.r(packageFqName));
        }
        return null;
    }

    @Override // p218nd.v
    public v.a c(p188ld.g javaClass, e jvmMetadataVersion) {
        String strB;
        l.g(javaClass, "javaClass");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        c cVarD = javaClass.d();
        if (cVarD == null || (strB = cVarD.b()) == null) {
            return null;
        }
        return d(strB);
    }
}
