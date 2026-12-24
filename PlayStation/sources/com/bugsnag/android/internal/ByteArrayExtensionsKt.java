package com.bugsnag.android.internal;

import app.notifee.core.event.BlockStateEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ByteArrayExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"HEX_RADIX", "", "toHexString", "", "", "bugsnag-android-core_release"}, k = 2, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ByteArrayExtensionsKt {
    private static final int HEX_RADIX = 16;

    public static final String toHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        int length = bArr.length;
        int i10 = 0;
        while (i10 < length) {
            byte b10 = bArr[i10];
            i10++;
            int i11 = b10 & 255;
            if (i11 < HEX_RADIX) {
                sb2.append('0');
            }
            String string = Integer.toString(i11, Zd.a.a(HEX_RADIX));
            l.f(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb2.append(string);
        }
        String string2 = sb2.toString();
        l.f(string2, "StringBuilder(capacity).…builderAction).toString()");
        return string2;
    }
}
