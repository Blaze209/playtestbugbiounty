package p308td;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JvmMetadataVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends p278rd.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f46864h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f46865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f46866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f46867k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f46868g;

    /* JADX INFO: compiled from: JvmMetadataVersion.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        e eVar = new e(2, 0, 0);
        f46865i = eVar;
        f46866j = eVar.m();
        f46867k = new e(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        l.g(versionArray, "versionArray");
        this.f46868g = z10;
    }

    private final boolean i(e eVar) {
        if ((a() == 1 && b() == 0) || a() == 0) {
            return false;
        }
        return !l(eVar);
    }

    private final boolean l(e eVar) {
        if (a() > eVar.a()) {
            return true;
        }
        return a() >= eVar.a() && b() > eVar.b();
    }

    public final boolean h(e metadataVersionFromLanguageVersion) {
        l.g(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (a() == 2 && b() == 0) {
            e eVar = f46865i;
            if (eVar.a() == 1 && eVar.b() == 8) {
                return true;
            }
        }
        return i(metadataVersionFromLanguageVersion.k(this.f46868g));
    }

    public final boolean j() {
        return this.f46868g;
    }

    public final e k(boolean z10) {
        e eVar = z10 ? f46865i : f46866j;
        return eVar.l(this) ? eVar : this;
    }

    public final e m() {
        return (a() == 1 && b() == 9) ? new e(2, 0, 0) : new e(a(), b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(int... numbers) {
        this(numbers, false);
        l.g(numbers, "numbers");
    }
}
