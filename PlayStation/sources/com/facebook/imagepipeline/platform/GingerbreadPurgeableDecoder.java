package com.facebook.imagepipeline.platform;

import L4.d;
import L4.k;
import L4.p;
import O4.h;
import O4.j;
import P4.a;
import U4.b;
import U4.c;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@d
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f23777d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f23778c = c.i();

    @d
    public GingerbreadPurgeableDecoder() {
    }

    private static MemoryFile h(a<h> aVar, int i10, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        R4.a aVar2;
        j jVar = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i10);
        memoryFile.allowPurging(false);
        try {
            j jVar2 = new j(aVar.m0());
            try {
                aVar2 = new R4.a(jVar2, i10);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    L4.a.a(aVar2, outputStream2);
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i10, bArr.length);
                    }
                    a.i0(aVar);
                    L4.b.b(jVar2);
                    L4.b.b(aVar2);
                    L4.b.a(outputStream2, true);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    jVar = jVar2;
                    a.i0(aVar);
                    L4.b.b(jVar);
                    L4.b.b(aVar2);
                    L4.b.a(outputStream, true);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                aVar2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            aVar2 = null;
        }
    }

    private Bitmap i(a<h> aVar, int i10, byte[] bArr, BitmapFactory.Options options) throws Throwable {
        MemoryFile memoryFile = null;
        try {
            try {
                MemoryFile memoryFileH = h(aVar, i10, bArr);
                try {
                    FileDescriptor fileDescriptorK = k(memoryFileH);
                    b bVar = this.f23778c;
                    if (bVar == null) {
                        throw new IllegalStateException("WebpBitmapFactory is null");
                    }
                    Bitmap bitmap = (Bitmap) k.h(bVar.a(fileDescriptorK, null, options), "BitmapFactory returned null");
                    if (memoryFileH != null) {
                        memoryFileH.close();
                    }
                    return bitmap;
                } catch (IOException e10) {
                    e = e10;
                    memoryFile = memoryFileH;
                    throw p.a(e);
                } catch (Throwable th) {
                    th = th;
                    memoryFile = memoryFileH;
                    if (memoryFile != null) {
                        memoryFile.close();
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private synchronized Method j() {
        if (f23777d == null) {
            try {
                f23777d = MemoryFile.class.getDeclaredMethod("getFileDescriptor", new Class[0]);
            } catch (Exception e10) {
                throw p.a(e10);
            }
        }
        return f23777d;
    }

    private FileDescriptor k(MemoryFile memoryFile) {
        try {
            return (FileDescriptor) k.g(j().invoke(memoryFile, new Object[0]));
        } catch (Exception e10) {
            throw p.a(e10);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap c(a<h> aVar, BitmapFactory.Options options) {
        return i(aVar, aVar.m0().size(), null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap d(a<h> aVar, int i10, BitmapFactory.Options options) {
        return i(aVar, i10, DalvikPurgeableDecoder.e(aVar, i10) ? null : DalvikPurgeableDecoder.f23766b, options);
    }
}
