package p218nd;

import Id.C0772y;
import Kd.InterfaceC0818s;
import Kd.r;
import Vc.j0;
import kotlin.jvm.internal.l;
import p308td.e;

/* JADX INFO: compiled from: KotlinJvmBinarySourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements InterfaceC0818s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f41033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0772y<e> f41034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f41035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f41036e;

    public z(x binaryClass, C0772y<e> c0772y, boolean z10, r abiStability) {
        l.g(binaryClass, "binaryClass");
        l.g(abiStability, "abiStability");
        this.f41033b = binaryClass;
        this.f41034c = c0772y;
        this.f41035d = z10;
        this.f41036e = abiStability;
    }

    @Override // Vc.i0
    public j0 a() {
        j0 NO_SOURCE_FILE = j0.f10126a;
        l.f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // Kd.InterfaceC0818s
    public String c() {
        return "Class '" + this.f41033b.f().a().b() + '\'';
    }

    public final x d() {
        return this.f41033b;
    }

    public String toString() {
        return z.class.getSimpleName() + ": " + this.f41033b;
    }
}
