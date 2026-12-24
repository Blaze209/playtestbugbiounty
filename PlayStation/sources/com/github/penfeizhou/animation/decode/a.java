package com.github.penfeizhou.animation.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.github.penfeizhou.animation.io.Reader;
import com.github.penfeizhou.animation.io.e;

/* JADX INFO: compiled from: Frame.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<R extends Reader, W extends e> {
    public int frameDuration;
    public int frameHeight;
    public int frameWidth;
    public int frameX;
    public int frameY;
    protected final R reader;
    protected final Rect srcRect = new Rect();
    protected final Rect dstRect = new Rect();

    public a(R r10) {
        this.reader = r10;
    }

    public abstract Bitmap draw(Canvas canvas, Paint paint, int i10, Bitmap bitmap, W w10);
}
