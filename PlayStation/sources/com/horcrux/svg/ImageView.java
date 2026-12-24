package com.horcrux.svg;

import J4.i;
import K5.C0792t;
import O5.d;
import O5.e;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.datasource.c;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.horcrux.svg.events.SvgLoadEvent;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class ImageView extends RenderableView {
    private String mAlign;
    private SVGLength mH;
    private int mImageHeight;
    private int mImageWidth;
    private final AtomicBoolean mLoading;
    private int mMeetOrSlice;
    private SVGLength mW;
    private SVGLength mX;
    private SVGLength mY;
    private String uriString;

    public ImageView(ReactContext reactContext) {
        super(reactContext);
        this.mLoading = new AtomicBoolean(false);
    }

    private void doRender(Canvas canvas, Paint paint, Bitmap bitmap, float f10) {
        if (this.mImageWidth == 0 || this.mImageHeight == 0) {
            this.mImageWidth = bitmap.getWidth();
            this.mImageHeight = bitmap.getHeight();
        }
        RectF rect = getRect();
        RectF rectF = new RectF(0.0f, 0.0f, this.mImageWidth, this.mImageHeight);
        ViewBox.getTransform(rectF, rect, this.mAlign, this.mMeetOrSlice).mapRect(rectF);
        canvas.clipPath(getPath(canvas, paint));
        Path clipPath = getClipPath(canvas, paint);
        if (clipPath != null) {
            canvas.clipPath(clipPath);
        }
        Paint paint2 = new Paint();
        paint2.setAlpha((int) (f10 * 255.0f));
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint2);
        this.mCTM.mapRect(rectF);
        setClientRect(rectF);
    }

    private RectF getRect() {
        double dRelativeOnWidth = relativeOnWidth(this.mX);
        double dRelativeOnHeight = relativeOnHeight(this.mY);
        double dRelativeOnWidth2 = relativeOnWidth(this.mW);
        double dRelativeOnHeight2 = relativeOnHeight(this.mH);
        if (dRelativeOnWidth2 == 0.0d) {
            dRelativeOnWidth2 = this.mImageWidth * this.mScale;
        }
        if (dRelativeOnHeight2 == 0.0d) {
            dRelativeOnHeight2 = this.mImageHeight * this.mScale;
        }
        return new RectF((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) (dRelativeOnWidth + dRelativeOnWidth2), (float) (dRelativeOnHeight + dRelativeOnHeight2));
    }

    private void loadBitmap(C0792t c0792t, U5.b bVar) {
        this.mLoading.set(true);
        c0792t.k(bVar, this.mContext).f(new com.facebook.imagepipeline.datasource.b() { // from class: com.horcrux.svg.ImageView.1
            @Override // com.facebook.datasource.b
            public void onFailureImpl(c<P4.a<e>> cVar) {
                ImageView.this.mLoading.set(false);
                M4.a.M("ReactNative", cVar.c(), "RNSVG: fetchDecodedImage failed!", new Object[0]);
            }

            @Override // com.facebook.imagepipeline.datasource.b
            public void onNewResultImpl(Bitmap bitmap) {
                ImageView imageView = ImageView.this;
                EventDispatcher eventDispatcherC = J0.c(imageView.mContext, imageView.getId());
                int iF = J0.f(ImageView.this);
                int id2 = ImageView.this.getId();
                ImageView imageView2 = ImageView.this;
                eventDispatcherC.c(new SvgLoadEvent(iF, id2, imageView2.mContext, imageView2.uriString, bitmap.getWidth(), bitmap.getHeight()));
                ImageView.this.mLoading.set(false);
                SvgView svgView = ImageView.this.getSvgView();
                if (svgView != null) {
                    svgView.invalidate();
                }
            }
        }, i.S());
    }

    private void tryRenderFromBitmapCache(C0792t c0792t, U5.b bVar, Canvas canvas, Paint paint, float f10) {
        c<P4.a<e>> cVarO = c0792t.o(bVar, this.mContext);
        try {
            try {
                P4.a<e> result = cVarO.getResult();
                try {
                    if (result == null) {
                        cVarO.close();
                        return;
                    }
                    try {
                        e eVarM0 = result.m0();
                        if (!(eVarM0 instanceof d)) {
                            P4.a.i0(result);
                            cVarO.close();
                            return;
                        }
                        Bitmap bitmapS0 = ((d) eVarM0).S0();
                        if (bitmapS0 == null) {
                            P4.a.i0(result);
                            cVarO.close();
                        } else {
                            doRender(canvas, paint, bitmapS0, f10);
                            P4.a.i0(result);
                            cVarO.close();
                        }
                    } catch (Exception e10) {
                        throw new IllegalStateException(e10);
                    }
                } catch (Throwable th) {
                    P4.a.i0(result);
                    throw th;
                }
            } catch (Exception e11) {
                throw new IllegalStateException(e11);
            }
        } catch (Throwable th2) {
            cVarO.close();
            throw th2;
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f10) {
        if (this.mLoading.get()) {
            return;
        }
        C0792t c0792tA = Z4.d.a();
        U5.b bVarA = U5.b.a(new R6.a(this.mContext, this.uriString).getUri());
        if (c0792tA.t(bVarA)) {
            tryRenderFromBitmapCache(c0792tA, bVarA, canvas, paint, f10 * this.mOpacity);
        } else {
            loadBitmap(c0792tA, bVarA);
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        this.mPath = path;
        path.addRect(getRect(), Path.Direction.CW);
        return this.mPath;
    }

    public void setAlign(String str) {
        this.mAlign = str;
        invalidate();
    }

    public void setHeight(Dynamic dynamic) {
        this.mH = SVGLength.from(dynamic);
        invalidate();
    }

    public void setMeetOrSlice(int i10) {
        this.mMeetOrSlice = i10;
        invalidate();
    }

    public void setSrc(ReadableMap readableMap) {
        if (readableMap != null) {
            String string = readableMap.getString("uri");
            this.uriString = string;
            if (string == null || string.isEmpty()) {
                return;
            }
            if (readableMap.hasKey(Snapshot.WIDTH) && readableMap.hasKey(Snapshot.HEIGHT)) {
                this.mImageWidth = readableMap.getInt(Snapshot.WIDTH);
                this.mImageHeight = readableMap.getInt(Snapshot.HEIGHT);
            } else {
                this.mImageWidth = 0;
                this.mImageHeight = 0;
            }
            if (Uri.parse(this.uriString).getScheme() == null) {
                R6.c.d().g(this.mContext, this.uriString);
            }
        }
    }

    public void setWidth(Dynamic dynamic) {
        this.mW = SVGLength.from(dynamic);
        invalidate();
    }

    public void setX(Dynamic dynamic) {
        this.mX = SVGLength.from(dynamic);
        invalidate();
    }

    public void setY(Dynamic dynamic) {
        this.mY = SVGLength.from(dynamic);
        invalidate();
    }
}
