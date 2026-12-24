package p384z;

import D.g;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;
import p354x.X;
import p354x.Y;

/* JADX INFO: renamed from: z.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3347z {
    private static Uri a(File file, File file2) throws Y {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new Y(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    private static Uri b(File file, X.g gVar) throws Throwable {
        ContentResolver contentResolverA = gVar.a();
        Objects.requireNonNull(contentResolverA);
        ContentValues contentValues = gVar.b() != null ? new ContentValues(gVar.b()) : new ContentValues();
        k(contentValues, 1);
        Uri uri = null;
        try {
            try {
                Uri uriInsert = contentResolverA.insert(gVar.f(), contentValues);
                try {
                    if (uriInsert == null) {
                        throw new Y(1, "Failed to insert a MediaStore URI.", null);
                    }
                    d(file, uriInsert, contentResolverA);
                    m(uriInsert, contentResolverA, 0);
                    return uriInsert;
                } catch (IOException e10) {
                    e = e10;
                    uri = uriInsert;
                    throw new Y(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (SecurityException e11) {
                    e = e11;
                    uri = uriInsert;
                    throw new Y(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (Throwable th) {
                    th = th;
                    uri = uriInsert;
                    if (uri != null) {
                        m(uri, contentResolverA, 0);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (SecurityException e13) {
            e = e13;
        }
    }

    private static void c(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void d(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                c(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static File e(X.g gVar) {
        try {
            File fileC = gVar.c();
            if (fileC == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            return new File(fileC.getParent(), "CameraX" + UUID.randomUUID().toString() + f(fileC));
        } catch (IOException e10) {
            throw new Y(1, "Failed to create temp file.", e10);
        }
    }

    private static String f(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "";
    }

    private static boolean g(X.g gVar) {
        return gVar.c() != null;
    }

    private static boolean h(X.g gVar) {
        return (gVar.f() == null || gVar.a() == null || gVar.b() == null) ? false : true;
    }

    private static boolean i(X.g gVar) {
        return gVar.e() != null;
    }

    static Uri j(File file, X.g gVar) {
        Uri uriA = null;
        try {
            try {
                if (h(gVar)) {
                    uriA = b(file, gVar);
                } else if (i(gVar)) {
                    OutputStream outputStreamE = gVar.e();
                    Objects.requireNonNull(outputStreamE);
                    c(file, outputStreamE);
                } else if (g(gVar)) {
                    File fileC = gVar.c();
                    Objects.requireNonNull(fileC);
                    uriA = a(file, fileC);
                }
                file.delete();
                return uriA;
            } catch (IOException unused) {
                throw new Y(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
    }

    private static void k(ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    static void l(File file, g gVar, X.g gVar2, int i10) {
        try {
            g gVarH = g.h(file);
            gVar.g(gVarH);
            if (gVarH.s() == 0 && i10 != 0) {
                gVarH.z(i10);
            }
            X.d dVarD = gVar2.d();
            if (dVarD.b()) {
                gVarH.l();
            }
            if (dVarD.c()) {
                gVarH.m();
            }
            if (dVarD.a() != null) {
                gVarH.b(dVarD.a());
            }
            gVarH.A();
        } catch (IOException e10) {
            throw new Y(1, "Failed to update Exif data", e10);
        }
    }

    private static void m(Uri uri, ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            k(contentValues, i10);
            contentResolver.update(uri, contentValues, null, null);
        }
    }
}
