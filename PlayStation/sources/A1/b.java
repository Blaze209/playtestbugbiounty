package A1;

import p054d2.j;
import p054d2.r;

/* JADX INFO: compiled from: DelegatingSubtitleDecoder.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends p054d2.i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r f428p;

    public b(String str, r rVar) {
        super(str);
        this.f428p = rVar;
    }

    @Override // p054d2.i
    protected j B(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f428p.reset();
        }
        return this.f428p.a(bArr, 0, i10);
    }
}
