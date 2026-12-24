package p044c8;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque f22664a = new ArrayDeque(16);

    private V0(boolean z10) {
    }

    public static V0 a() {
        return new V0(false);
    }

    private final long h() {
        if (this.f22664a.isEmpty()) {
            return 0L;
        }
        return ((Long) this.f22664a.peek()).longValue();
    }

    private final void i(long j10) {
        this.f22664a.pop();
        this.f22664a.push(Long.valueOf(j10));
    }

    public final void b() throws IOException {
        if (!this.f22664a.isEmpty()) {
            throw new IOException(String.format("data item not completed, stackSize: %s scope: %s", Integer.valueOf(this.f22664a.size()), Long.valueOf(h())));
        }
    }

    public final void c() throws IOException {
        long jH = h();
        if (jH >= 0) {
            throw new IOException(String.format("expected indefinite length scope but found %s", Long.valueOf(jH)));
        }
        if (jH == -5) {
            throw new IOException("expected a value for dangling key in indefinite-length map");
        }
        this.f22664a.pop();
    }

    public final void d() throws IOException {
        long jH = h();
        if (jH != -1) {
            if (jH != -2) {
                return;
            } else {
                jH = -2;
            }
        }
        throw new IOException(String.format("expected non-string scope but found %s", Long.valueOf(jH)));
    }

    public final void e(long j10) throws IOException {
        long jH = h();
        if (jH != j10) {
            if (jH != -1) {
                if (jH != -2) {
                    return;
                } else {
                    jH = -2;
                }
            }
            throw new IOException(String.format("expected non-string scope or scope %s but found %s", Long.valueOf(j10), Long.valueOf(jH)));
        }
    }

    public final void f() {
        long jH = h();
        if (jH == 1) {
            this.f22664a.pop();
            return;
        }
        if (jH > 1) {
            i(jH - 1);
        } else if (jH == -4) {
            i(-5L);
        } else if (jH == -5) {
            i(-4L);
        }
    }

    public final void g(long j10) {
        this.f22664a.push(Long.valueOf(j10));
    }
}
