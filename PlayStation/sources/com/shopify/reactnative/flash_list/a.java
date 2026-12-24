package com.shopify.reactnative.flash_list;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: AutoLayoutShadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010'\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\"\u0010*\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010\u001eR\"\u0010-\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001a\u001a\u0004\b$\u0010\u001c\"\u0004\b,\u0010\u001eR\"\u0010/\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b.\u0010\u001eR\"\u00101\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b0\u0010\u001eR\u0016\u00102\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001aR\u0016\u00103\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001a¨\u00064"}, d2 = {"Lcom/shopify/reactnative/flash_list/a;", "", "<init>", "()V", "Lcom/shopify/reactnative/flash_list/d;", "cell", "", "g", "(Lcom/shopify/reactnative/flash_list/d;)Z", "", "sortedItems", "Lqc/E;", "a", "([Lcom/shopify/reactnative/flash_list/d;)V", "", "actualScrollOffset", "distanceFromWindowStart", "distanceFromWindowEnd", "b", "(III)I", "Z", "e", "()Z", "h", "(Z)V", "horizontal", "I", "getScrollOffset", "()I", "l", "(I)V", "scrollOffset", "c", "getOffsetFromStart", "j", "offsetFromStart", "d", "getWindowSize", "m", "windowSize", "getRenderOffset", "k", "renderOffset", "f", "setBlankOffsetAtStart", "blankOffsetAtStart", "setBlankOffsetAtEnd", "blankOffsetAtEnd", "i", "lastMaxBoundOverall", "lastMaxBound", "lastMinBound", "shopify_flash-list_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean horizontal;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int scrollOffset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int offsetFromStart;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int windowSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int renderOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int blankOffsetAtStart;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int blankOffsetAtEnd;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int lastMaxBoundOverall;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int lastMaxBound;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int lastMinBound;

    private final boolean g(d cell) {
        int i10 = this.scrollOffset - this.offsetFromStart;
        if (this.horizontal) {
            if ((cell.getLeft() >= i10 - this.renderOffset || cell.getRight() >= i10 - this.renderOffset) && (cell.getLeft() <= this.windowSize + i10 || cell.getRight() <= i10 + this.windowSize)) {
                return true;
            }
        } else if ((cell.getTop() >= i10 - this.renderOffset || cell.getBottom() >= i10 - this.renderOffset) && (cell.getTop() <= this.windowSize + i10 || cell.getBottom() <= i10 + this.windowSize)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ac A[PHI: r3 r5
      0x00ac: PHI (r3v3 int) = (r3v2 int), (r3v5 int) binds: [B:42:0x0114, B:26:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r5v5 int) = (r5v4 int), (r5v9 int) binds: [B:42:0x0114, B:26:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(d[] sortedItems) {
        int iMax;
        l.g(sortedItems, "sortedItems");
        this.lastMaxBoundOverall = 0;
        int length = sortedItems.length - 1;
        int iMin = Integer.MAX_VALUE;
        int i10 = 0;
        int iMax2 = 0;
        int i11 = 0;
        while (i10 < length) {
            d dVar = sortedItems[i10];
            i10++;
            d dVar2 = sortedItems[i10];
            boolean z10 = dVar2.getIndex() == dVar.getIndex() + 1;
            if (g(dVar) || g(dVar2)) {
                if (this.horizontal) {
                    iMax2 = Math.max(i11, dVar.getRight());
                    iMin = Math.min(iMin, dVar.getLeft());
                    if (z10) {
                        if (dVar.getTop() < dVar2.getTop()) {
                            if (dVar.getBottom() != dVar2.getTop()) {
                                dVar2.setBottom(dVar.getBottom() + dVar2.getHeight());
                                dVar2.setTop(dVar.getBottom());
                            }
                            if (dVar.getLeft() != dVar2.getLeft()) {
                                dVar2.setRight(dVar.getLeft() + dVar2.getWidth());
                                dVar2.setLeft(dVar.getLeft());
                            }
                        } else {
                            dVar2.setRight(dVar2.getWidth() + iMax2);
                            dVar2.setLeft(iMax2);
                        }
                    }
                    if (g(dVar2)) {
                        iMax = Math.max(iMax2, dVar2.getRight());
                        int i12 = iMax;
                        i11 = iMax2;
                        iMax2 = i12;
                    } else {
                        i11 = iMax2;
                    }
                } else {
                    iMax2 = Math.max(i11, dVar.getBottom());
                    iMin = Math.min(iMin, dVar.getTop());
                    if (z10) {
                        if (dVar.getLeft() < dVar2.getLeft()) {
                            if (dVar.getRight() != dVar2.getLeft()) {
                                dVar2.setRight(dVar.getRight() + dVar2.getWidth());
                                dVar2.setLeft(dVar.getRight());
                            }
                            if (dVar.getTop() != dVar2.getTop()) {
                                dVar2.setBottom(dVar.getTop() + dVar2.getHeight());
                                dVar2.setTop(dVar.getTop());
                            }
                        } else {
                            dVar2.setBottom(dVar2.getHeight() + iMax2);
                            dVar2.setTop(iMax2);
                        }
                    }
                    if (g(dVar2)) {
                        iMax = Math.max(iMax2, dVar2.getBottom());
                        int i13 = iMax;
                        i11 = iMax2;
                        iMax2 = i13;
                    } else {
                        i11 = iMax2;
                    }
                }
            }
            int iMax3 = Math.max(this.lastMaxBoundOverall, this.horizontal ? dVar.getRight() : dVar.getBottom());
            this.lastMaxBoundOverall = iMax3;
            this.lastMaxBoundOverall = Math.max(iMax3, this.horizontal ? dVar2.getRight() : dVar2.getBottom());
        }
        this.lastMaxBound = iMax2;
        this.lastMinBound = iMin;
    }

    public final int b(int actualScrollOffset, int distanceFromWindowStart, int distanceFromWindowEnd) {
        int i10 = actualScrollOffset - this.offsetFromStart;
        int i11 = (this.lastMinBound - i10) - distanceFromWindowStart;
        this.blankOffsetAtStart = i11;
        int i12 = (((i10 + this.windowSize) - this.renderOffset) - this.lastMaxBound) - distanceFromWindowEnd;
        this.blankOffsetAtEnd = i12;
        return Math.max(i11, i12);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBlankOffsetAtEnd() {
        return this.blankOffsetAtEnd;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getBlankOffsetAtStart() {
        return this.blankOffsetAtStart;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getHorizontal() {
        return this.horizontal;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getLastMaxBoundOverall() {
        return this.lastMaxBoundOverall;
    }

    public final void h(boolean z10) {
        this.horizontal = z10;
    }

    public final void i(int i10) {
        this.lastMaxBoundOverall = i10;
    }

    public final void j(int i10) {
        this.offsetFromStart = i10;
    }

    public final void k(int i10) {
        this.renderOffset = i10;
    }

    public final void l(int i10) {
        this.scrollOffset = i10;
    }

    public final void m(int i10) {
        this.windowSize = i10;
    }
}
