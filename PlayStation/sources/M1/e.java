package M1;

import G1.O;
import Z0.J;
import p037c1.C;

/* JADX INFO: compiled from: TagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f5792a;

    /* JADX INFO: compiled from: TagPayloadReader.java */
    public static final class a extends J {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected e(O o10) {
        this.f5792a = o10;
    }

    public final boolean a(C c10, long j10) {
        return b(c10) && c(c10, j10);
    }

    protected abstract boolean b(C c10);

    protected abstract boolean c(C c10, long j10);
}
