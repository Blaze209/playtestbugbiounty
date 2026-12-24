package com.taluttasgiran.rnsecurestorage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: Storage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static boolean a(Context context, String str) {
        File fileStreamPath = context.getFileStreamPath(str);
        return fileStreamPath != null && fileStreamPath.exists();
    }

    public static byte[] b(Context context, String str) throws IOException {
        FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        byte[] bArr = new byte[1024];
        for (int i10 = fileInputStreamOpenFileInput.read(bArr); i10 != -1; i10 = fileInputStreamOpenFileInput.read(bArr)) {
            byteArrayOutputStream.write(bArr, 0, i10);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void c(Context context, String str, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
        fileOutputStreamOpenFileOutput.write(bArr);
        fileOutputStreamOpenFileOutput.close();
    }
}
