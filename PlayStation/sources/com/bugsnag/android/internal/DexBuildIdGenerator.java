package com.bugsnag.android.internal;

import android.content.pm.ApplicationInfo;
import app.notifee.core.event.BlockStateEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import p277rc.C3175i;

/* JADX INFO: compiled from: DexBuildIdGenerator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0001¢\u0006\u0004\b \u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010'\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010%R\u0014\u0010)\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010%¨\u0006*"}, d2 = {"Lcom/bugsnag/android/internal/DexBuildIdGenerator;", "", "<init>", "()V", "Landroid/content/pm/ApplicationInfo;", "appInfo", "", "unsafeGenerateBuildId", "(Landroid/content/pm/ApplicationInfo;)[B", "buildId", "signature", "Lqc/E;", "mergeSignatureInfoBuildId", "([B[B)V", "Ljava/util/zip/ZipFile;", "zip", "Ljava/util/zip/ZipEntry;", "dexEntry", "signatureFromZipEntry", "(Ljava/util/zip/ZipFile;Ljava/util/zip/ZipEntry;)[B", "header", "", "validateHeader", "([B)Z", "", "generateBuildId", "(Landroid/content/pm/ApplicationInfo;)Ljava/lang/String;", "Ljava/io/File;", "apk", "generateApkBuildId$bugsnag_android_core_release", "(Ljava/io/File;)[B", "generateApkBuildId", "extractDexSignature$bugsnag_android_core_release", "([B)[B", "extractDexSignature", "", "MAGIC_NUMBER_BYTE_COUNT", "I", "CHECKSUM_BYTE_COUNT", "SIGNATURE_START_BYTE", "SIGNATURE_BYTE_COUNT", "HEADER_SIZE", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DexBuildIdGenerator {
    private static final int CHECKSUM_BYTE_COUNT = 4;
    private static final int HEADER_SIZE = 32;
    public static final DexBuildIdGenerator INSTANCE = new DexBuildIdGenerator();
    private static final int MAGIC_NUMBER_BYTE_COUNT = 8;
    private static final int SIGNATURE_BYTE_COUNT = 20;
    private static final int SIGNATURE_START_BYTE = 12;

    private DexBuildIdGenerator() {
    }

    private final void mergeSignatureInfoBuildId(byte[] buildId, byte[] signature) {
        int length = buildId.length - 1;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            buildId[i10] = (byte) (buildId[i10] ^ signature[i10]);
            if (i11 > length) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    private final byte[] signatureFromZipEntry(ZipFile zip, ZipEntry dexEntry) throws IOException {
        InputStream inputStream = zip.getInputStream(dexEntry);
        try {
            byte[] bArr = new byte[32];
            byte[] bArrExtractDexSignature$bugsnag_android_core_release = inputStream.read(bArr, 0, 32) == 32 ? INSTANCE.extractDexSignature$bugsnag_android_core_release(bArr) : null;
            Cc.a.a(inputStream, null);
            return bArrExtractDexSignature$bugsnag_android_core_release;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(inputStream, th);
                throw th2;
            }
        }
    }

    private final byte[] unsafeGenerateBuildId(ApplicationInfo appInfo) {
        File file = new File(appInfo.sourceDir);
        if (file.canRead()) {
            return generateApkBuildId$bugsnag_android_core_release(file);
        }
        return null;
    }

    private final boolean validateHeader(byte[] header) {
        return (header[0] & 255) == 100 && (header[1] & 255) == 101 && (header[2] & 255) == 120 && (header[3] & 255) == 10 && (header[7] & 255) == 0;
    }

    public final byte[] extractDexSignature$bugsnag_android_core_release(byte[] header) {
        if (validateHeader(header)) {
            return C3175i.m(header, 12, 32);
        }
        return null;
    }

    public final byte[] generateApkBuildId$bugsnag_android_core_release(File apk) throws IOException {
        DexBuildIdGenerator dexBuildIdGenerator;
        byte[] bArrSignatureFromZipEntry;
        ZipFile zipFile = new ZipFile(apk, 1);
        try {
            ZipEntry entry = zipFile.getEntry("classes.dex");
            if (entry == null) {
                Cc.a.a(zipFile, null);
                return null;
            }
            byte[] bArrSignatureFromZipEntry2 = INSTANCE.signatureFromZipEntry(zipFile, entry);
            if (bArrSignatureFromZipEntry2 == null) {
                Cc.a.a(zipFile, null);
                return null;
            }
            int i10 = 2;
            while (true) {
                ZipEntry entry2 = zipFile.getEntry("classes" + i10 + ".dex");
                if (entry2 == null || (bArrSignatureFromZipEntry = (dexBuildIdGenerator = INSTANCE).signatureFromZipEntry(zipFile, entry2)) == null) {
                    break;
                    break;
                }
                dexBuildIdGenerator.mergeSignatureInfoBuildId(bArrSignatureFromZipEntry2, bArrSignatureFromZipEntry);
                i10++;
            }
            Cc.a.a(zipFile, null);
            return bArrSignatureFromZipEntry2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(zipFile, th);
                throw th2;
            }
        }
    }

    public final String generateBuildId(ApplicationInfo appInfo) {
        try {
            byte[] bArrUnsafeGenerateBuildId = unsafeGenerateBuildId(appInfo);
            if (bArrUnsafeGenerateBuildId == null) {
                return null;
            }
            return ByteArrayExtensionsKt.toHexString(bArrUnsafeGenerateBuildId);
        } catch (Throwable unused) {
            return null;
        }
    }
}
