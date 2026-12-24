package Jd;

import Cd.e;
import Id.AbstractC0768u;
import Ld.n;
import Vc.I;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p248pd.m;

/* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC0768u implements Sc.c {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f4493H = new a(null);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f4494G;

    /* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(p323ud.c fqName, n storageManager, I module, InputStream inputStream, boolean z10) throws IOException {
            l.g(fqName, "fqName");
            l.g(storageManager, "storageManager");
            l.g(module, "module");
            l.g(inputStream, "inputStream");
            p262qc.n<m, p263qd.a> nVarA = p263qd.c.a(inputStream);
            m mVarA = nVarA.a();
            p263qd.a aVarB = nVarA.b();
            if (mVarA != null) {
                return new c(fqName, storageManager, module, mVarA, aVarB, z10, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + p263qd.a.f45299h + ", actual " + aVarB + ". Please update Kotlin");
        }

        private a() {
        }
    }

    public /* synthetic */ c(p323ud.c cVar, n nVar, I i10, m mVar, p263qd.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, nVar, i10, mVar, aVar, z10);
    }

    @Override // Yc.H, Yc.AbstractC1245m
    public String toString() {
        return "builtins package fragment for " + d() + " from " + e.s(this);
    }

    private c(p323ud.c cVar, n nVar, I i10, m mVar, p263qd.a aVar, boolean z10) {
        super(cVar, nVar, i10, mVar, aVar, null);
        this.f4494G = z10;
    }
}
