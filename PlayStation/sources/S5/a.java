package S5;

import H5.f;
import L4.k;
import O5.j;
import P4.h;
import R5.i;
import R5.r;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DefaultDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class<?> f7924f = a.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f7925g = {-1, -39};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f7926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PreverificationHelper f7929d = new PreverificationHelper();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final p340w0.d<ByteBuffer> f7930e;

    public a(i iVar, p340w0.d<ByteBuffer> dVar, e eVar) {
        this.f7926a = iVar;
        if (iVar instanceof r) {
            this.f7927b = eVar.getAvoidPoolGet();
            this.f7928c = eVar.getAvoidPoolRelease();
        }
        this.f7930e = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5 A[Catch: all -> 0x0098, RuntimeException -> 0x009b, IllegalArgumentException -> 0x009d, TryCatch #4 {IllegalArgumentException -> 0x009d, blocks: (B:32:0x0072, B:35:0x007c, B:45:0x0094, B:64:0x00bc, B:60:0x00b5, B:61:0x00b8, B:58:0x00af), top: B:95:0x0072, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc A[Catch: all -> 0x0098, RuntimeException -> 0x009b, IllegalArgumentException -> 0x009d, TRY_LEAVE, TryCatch #4 {IllegalArgumentException -> 0x009d, blocks: (B:32:0x0072, B:35:0x007c, B:45:0x0094, B:64:0x00bc, B:60:0x00b5, B:61:0x00b8, B:58:0x00af), top: B:95:0x0072, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private P4.a<Bitmap> c(InputStream inputStream, BitmapFactory.Options options, Rect rect, ColorSpace colorSpace) {
        Bitmap bitmap;
        ByteBuffer byteBufferB;
        Bitmap bitmapDecodeStream;
        Bitmap.Config config;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        k.g(inputStream);
        int iWidth = options.outWidth;
        int iHeight = options.outHeight;
        if (rect != null) {
            iWidth = rect.width() / options.inSampleSize;
            iHeight = rect.height() / options.inSampleSize;
        }
        PreverificationHelper preverificationHelper = this.f7929d;
        boolean z10 = preverificationHelper != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        BitmapRegionDecoder bitmapRegionDecoder = null;
        try {
            try {
                try {
                    if (rect != null || !z10) {
                        if (rect != null && z10) {
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        }
                        if (!this.f7927b) {
                            bitmap = this.f7926a.get(d(iWidth, iHeight, options));
                            if (bitmap == null) {
                                throw new NullPointerException("BitmapPool.get returned null");
                            }
                        }
                        options.inBitmap = bitmap;
                        if (colorSpace == null) {
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                        options.inPreferredColorSpace = colorSpace;
                        byteBufferB = this.f7930e.b();
                        if (byteBufferB == null) {
                            byteBufferB = ByteBuffer.allocate(O4.b.e());
                        }
                        options.inTempStorage = byteBufferB.array();
                        if (rect != null || bitmap == null || (config = options.inPreferredConfig) == null) {
                            bitmapDecodeStream = null;
                        } else {
                            try {
                                bitmap.reconfigure(iWidth, iHeight, config);
                                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, true);
                                if (bitmapRegionDecoderNewInstance != null) {
                                    try {
                                        try {
                                            bitmapDecodeStream = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                                        } catch (IOException unused) {
                                            M4.a.k(f7924f, "Could not decode region %s, decoding full bitmap instead.", rect);
                                            if (bitmapRegionDecoderNewInstance != null) {
                                                bitmapRegionDecoderNewInstance.recycle();
                                            }
                                            bitmapDecodeStream = null;
                                            if (bitmapDecodeStream == null) {
                                                bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                                            }
                                            this.f7930e.a(byteBufferB);
                                            if (bitmap != null) {
                                            }
                                            return this.f7928c ? P4.a.Y0(bitmapDecodeStream, C0116a.f7931a) : P4.a.Y0(bitmapDecodeStream, this.f7926a);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bitmapRegionDecoder = bitmapRegionDecoderNewInstance;
                                        if (bitmapRegionDecoder != null) {
                                            bitmapRegionDecoder.recycle();
                                        }
                                        throw th;
                                    }
                                } else {
                                    bitmapDecodeStream = null;
                                }
                                if (bitmapRegionDecoderNewInstance != null) {
                                    bitmapRegionDecoderNewInstance.recycle();
                                }
                            } catch (IOException unused2) {
                                bitmapRegionDecoderNewInstance = null;
                            } catch (Throwable th2) {
                                th = th2;
                                if (bitmapRegionDecoder != null) {
                                    bitmapRegionDecoder.recycle();
                                }
                                throw th;
                            }
                        }
                        if (bitmapDecodeStream == null) {
                            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                        }
                        this.f7930e.a(byteBufferB);
                        if (bitmap != null || bitmap == bitmapDecodeStream) {
                            if (this.f7928c) {
                            }
                        }
                        this.f7926a.a(bitmap);
                        if (bitmapDecodeStream != null) {
                            bitmapDecodeStream.recycle();
                        }
                        throw new IllegalStateException();
                    }
                    options.inMutable = false;
                    options.inTempStorage = byteBufferB.array();
                    if (rect != null) {
                        bitmapDecodeStream = null;
                    } else {
                        bitmapDecodeStream = null;
                    }
                    if (bitmapDecodeStream == null) {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    }
                    this.f7930e.a(byteBufferB);
                    if (bitmap != null) {
                    }
                    if (this.f7928c) {
                    }
                } catch (Throwable th3) {
                    this.f7930e.a(byteBufferB);
                    throw th3;
                }
            } catch (IllegalArgumentException e10) {
                if (bitmap != null) {
                    this.f7926a.a(bitmap);
                }
                try {
                    inputStream.reset();
                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                    if (bitmapDecodeStream2 == null) {
                        throw e10;
                    }
                    P4.a<Bitmap> aVarY0 = P4.a.Y0(bitmapDecodeStream2, f.b());
                    this.f7930e.a(byteBufferB);
                    return aVarY0;
                } catch (IOException unused3) {
                    throw e10;
                }
            }
        } catch (RuntimeException e11) {
            if (bitmap != null) {
                this.f7926a.a(bitmap);
            }
            throw e11;
        }
        bitmap = null;
        options.inBitmap = bitmap;
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        options.inPreferredColorSpace = colorSpace;
        byteBufferB = this.f7930e.b();
        if (byteBufferB == null) {
            byteBufferB = ByteBuffer.allocate(O4.b.e());
        }
    }

    private static BitmapFactory.Options e(j jVar, Bitmap.Config config, boolean z10) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = jVar.i0();
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z11 = config == Bitmap.Config.HARDWARE;
        if (!z11) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z10) {
            BitmapFactory.decodeStream(jVar.b0(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z11) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // S5.c
    public P4.a<Bitmap> a(j jVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsE = e(jVar, config, this.f7927b);
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return c((InputStream) k.g(jVar.b0()), optionsE, rect, colorSpace);
        } catch (RuntimeException e10) {
            if (z10) {
                return a(jVar, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e10;
        }
    }

    @Override // S5.c
    public P4.a<Bitmap> b(j jVar, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        boolean zL0 = jVar.L0(i10);
        BitmapFactory.Options optionsE = e(jVar, config, this.f7927b);
        InputStream inputStreamB0 = jVar.b0();
        k.g(inputStreamB0);
        if (jVar.j0() > i10) {
            inputStreamB0 = new R4.a(inputStreamB0, i10);
        }
        if (!zL0) {
            inputStreamB0 = new R4.b(inputStreamB0, f7925g);
        }
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                P4.a<Bitmap> aVarC = c(inputStreamB0, optionsE, rect, colorSpace);
                try {
                    inputStreamB0.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
                return aVarC;
            } catch (RuntimeException e11) {
                if (!z10) {
                    throw e11;
                }
                P4.a<Bitmap> aVarB = b(jVar, Bitmap.Config.ARGB_8888, rect, i10, colorSpace);
                try {
                    inputStreamB0.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                return aVarB;
            }
        } catch (Throwable th) {
            try {
                inputStreamB0.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            throw th;
        }
    }

    public abstract int d(int i10, int i11, BitmapFactory.Options options);

    /* JADX INFO: renamed from: S5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultDecoder.java */
    private static final class C0116a implements h<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0116a f7931a = new C0116a();

        private C0116a() {
        }

        @Override // P4.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Bitmap bitmap) {
        }
    }
}
