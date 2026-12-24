package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.io.BufferedOutputStream;
import java.security.DigestOutputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.H;
import p262qc.C3142e;
import p262qc.E;

/* JADX INFO: compiled from: Deliverable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/bugsnag/android/Deliverable;", "", "integrityToken", "", "getIntegrityToken", "()Ljava/lang/String;", "toByteArray", "", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public interface Deliverable {

    /* JADX INFO: compiled from: Deliverable.kt */
    @kotlin.Metadata(k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class DefaultImpls {
        public static String getIntegrityToken(Deliverable deliverable) {
            try {
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                StringBuilder sb2 = new StringBuilder("sha1 ");
                DigestOutputStream digestOutputStream = new DigestOutputStream(new NullOutputStream(), messageDigest);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(digestOutputStream, 8192);
                    try {
                        bufferedOutputStream.write(deliverable.toByteArray());
                        E e10 = E.f45250a;
                        Cc.a.a(bufferedOutputStream, null);
                        for (byte b10 : messageDigest.digest()) {
                            H h10 = H.f38645a;
                            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
                            kotlin.jvm.internal.l.f(str, "java.lang.String.format(format, *args)");
                            sb2.append(str);
                        }
                        E e11 = E.f45250a;
                        Cc.a.a(digestOutputStream, null);
                        return sb2.toString();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Cc.a.a(bufferedOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        Cc.a.a(digestOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                if (p262qc.o.d(p262qc.o.b(p262qc.p.a(th5))) != null) {
                    return null;
                }
                throw new C3142e();
            }
        }
    }

    String getIntegrityToken();

    byte[] toByteArray();
}
