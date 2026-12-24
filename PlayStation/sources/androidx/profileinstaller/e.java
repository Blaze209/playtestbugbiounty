package androidx.profileinstaller;

/* JADX INFO: compiled from: FileSectionType.java */
/* JADX INFO: loaded from: classes.dex */
enum e {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f20221q;

    e(long j10) {
        this.f20221q = j10;
    }

    public long d() {
        return this.f20221q;
    }
}
