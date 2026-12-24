package p221o1;

import java.util.UUID;
import p037c1.S;
import p131i1.b;

/* JADX INFO: compiled from: FrameworkCryptoConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class B implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f41512d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f41513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f41514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final boolean f41515c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(S.f22449c)) {
            String str = S.f22450d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f41512d = z10;
    }

    public B(UUID uuid, byte[] bArr, boolean z10) {
        this.f41513a = uuid;
        this.f41514b = bArr;
        this.f41515c = z10;
    }
}
