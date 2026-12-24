package com.facebook.react.modules.network;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: compiled from: ProgressiveStringDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f24915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f24916b = null;

    public o(Charset charset) {
        this.f24915a = charset.newDecoder();
    }

    public String a(byte[] bArr, int i10) {
        byte[] bArr2 = this.f24916b;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i10];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, this.f24916b.length, i10);
            i10 += this.f24916b.length;
            bArr = bArr3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10);
        boolean z10 = false;
        int i11 = 0;
        CharBuffer charBufferDecode = null;
        while (!z10 && i11 < 4) {
            try {
                charBufferDecode = this.f24915a.decode(byteBufferWrap);
                z10 = true;
            } catch (CharacterCodingException unused) {
                i11++;
                byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10 - i11);
            }
        }
        if (!z10 || i11 <= 0) {
            this.f24916b = null;
        } else {
            byte[] bArr4 = new byte[i11];
            this.f24916b = bArr4;
            System.arraycopy(bArr, i10 - i11, bArr4, 0, i11);
        }
        if (z10) {
            return new String(charBufferDecode.array(), 0, charBufferDecode.length());
        }
        M4.a.J("ReactNative", "failed to decode string from byte array");
        return "";
    }
}
