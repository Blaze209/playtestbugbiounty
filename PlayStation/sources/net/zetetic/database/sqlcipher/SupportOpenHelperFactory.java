package net.zetetic.database.sqlcipher;

import p357x2.h;

/* JADX INFO: loaded from: classes3.dex */
public class SupportOpenHelperFactory implements h.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteDatabaseHook f41290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f41291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41292d;

    public SupportOpenHelperFactory(byte[] bArr) {
        this(bArr, null, false);
    }

    @Override // x2.h.c
    public h a(h.b bVar) {
        int i10 = this.f41292d;
        return i10 == -1 ? new SupportHelper(bVar, this.f41289a, this.f41290b, this.f41291c) : new SupportHelper(bVar, this.f41289a, this.f41290b, this.f41291c, i10);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        this(bArr, sQLiteDatabaseHook, z10, -1);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10, int i10) {
        this.f41289a = bArr;
        this.f41290b = sQLiteDatabaseHook;
        this.f41291c = z10;
        this.f41292d = i10;
    }
}
