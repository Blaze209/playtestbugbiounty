package p104g4;

import Z3.v;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Log;
import java.io.IOException;
import p007a4.d;
import p007a4.e;
import p088f4.c;

/* JADX INFO: renamed from: g4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2337d extends c<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f33825b = new e();

    @Override // p088f4.c
    protected v<Bitmap> d(ImageDecoder.Source source, int i10, int i11, ImageDecoder$OnHeaderDecodedListener imageDecoder$OnHeaderDecodedListener) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, imageDecoder$OnHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new e(bitmapDecodeBitmap, this.f33825b);
    }
}
