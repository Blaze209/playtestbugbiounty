package com.facebook.yoga;

/* JADX INFO: compiled from: YogaErrata.java */
/* JADX INFO: loaded from: classes2.dex */
public enum k {
    NONE(0),
    STRETCH_FLEX_BASIS(1),
    ABSOLUTE_POSITION_WITHOUT_INSETS_EXCLUDES_PADDING(2),
    ABSOLUTE_PERCENT_AGAINST_INNER_SIZE(4),
    ALL(Integer.MAX_VALUE),
    CLASSIC(2147483646);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26248q;

    k(int i10) {
        this.f26248q = i10;
    }

    public int d() {
        return this.f26248q;
    }
}
