package p221o1;

import S8.d;
import Z0.C1265i;
import Z0.C1271o;
import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p005a2.o;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;
import p161k1.B1;

/* JADX INFO: compiled from: FrameworkMediaDrm.java */
/* JADX INFO: loaded from: classes.dex */
public final class I implements A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A.c f41518d = new A.c() { // from class: o1.C
        @Override // o1.A.c
        public final A a(UUID uuid) {
            return I.B(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f41519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f41520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41521c;

    /* JADX INFO: compiled from: FrameworkMediaDrm.java */
    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, B1 b10) {
            LogSessionId logSessionIdA = b10.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            F.a(C1774a.f(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private I(UUID uuid) {
        C1774a.f(uuid);
        C1774a.b(!C1265i.f12217b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f41519a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.f41520b = mediaDrm;
        this.f41521c = 1;
        if (C1265i.f12219d.equals(uuid) && C()) {
            w(mediaDrm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(A.b bVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        bVar.a(this, bArr, i10, i11, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ A B(UUID uuid) {
        try {
            return D(uuid);
        } catch (N unused) {
            r.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new y();
        }
    }

    private static boolean C() {
        return "ASUS_Z00AD".equals(S.f22450d);
    }

    public static I D(UUID uuid) throws N {
        try {
            return new I(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new N(1, e10);
        } catch (Exception e11) {
            throw new N(2, e11);
        }
    }

    private boolean F() {
        return S.f22447a < 21 && C1265i.f12219d.equals(this.f41519a) && "L3".equals(x("securityLevel"));
    }

    private static byte[] p(byte[] bArr) {
        C c10 = new C(bArr);
        int iU = c10.u();
        short sW = c10.w();
        short sW2 = c10.w();
        if (sW != 1 || sW2 != 1) {
            r.g("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sW3 = c10.w();
        Charset charset = d.f7953e;
        String strF = c10.F(sW3, charset);
        if (strF.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strF.indexOf("</DATA>");
        if (iIndexOf == -1) {
            r.i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strF.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strF.substring(iIndexOf);
        int i10 = iU + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sW);
        byteBufferAllocate.putShort(sW2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String q(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (S.f22447a >= 33 && "https://default.url".equals(str)) {
            String strX = x("version");
            if (Objects.equals(strX, "1.2") || Objects.equals(strX, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] r(UUID uuid, byte[] bArr) {
        return C1265i.f12218c.equals(uuid) ? C3040a.a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    private static byte[] s(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        UUID uuid2 = C1265i.f12220e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = o.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = o.a(uuid2, p(bArr));
        }
        if (S.f22447a < 23 && C1265i.f12219d.equals(uuid)) {
            bArrE = o.e(bArr, uuid);
            if (bArrE != null) {
                return bArrE;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(S.f22449c)) {
            String str = S.f22450d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrE = o.e(bArr, uuid);
                if (bArrE != null) {
                    return bArrE;
                }
            }
        }
        return bArr;
    }

    private static String t(UUID uuid, String str) {
        return (S.f22447a < 26 && C1265i.f12218c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID u(UUID uuid) {
        return (S.f22447a >= 27 || !C1265i.f12218c.equals(uuid)) ? uuid : C1265i.f12217b;
    }

    private static void w(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static C1271o.b y(UUID uuid, List<C1271o.b> list) {
        if (!C1265i.f12219d.equals(uuid)) {
            return list.get(0);
        }
        if (S.f22447a >= 28 && list.size() > 1) {
            C1271o.b bVar = list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) C1774a.f(list.get(i12).f12274x);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return bVar.b(bArr);
                }
                C1271o.b bVar2 = list.get(i10);
                byte[] bArr3 = (byte[]) C1774a.f(bVar2.f12274x);
                if (!S.f(bVar2.f12273w, bVar.f12273w) || !S.f(bVar2.f12272v, bVar.f12272v) || !o.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            C1271o.b bVar3 = list.get(i13);
            int iG = o.g((byte[]) C1774a.f(bVar3.f12274x));
            int i14 = S.f22447a;
            if (i14 < 23 && iG == 0) {
                return bVar3;
            }
            if (i14 >= 23 && iG == 1) {
                return bVar3;
            }
        }
        return list.get(0);
    }

    private boolean z() {
        if (!this.f41519a.equals(C1265i.f12219d)) {
            return this.f41519a.equals(C1265i.f12218c);
        }
        String strX = x("version");
        return (strX.startsWith("v5.") || strX.startsWith("14.") || strX.startsWith("15.") || strX.startsWith("16.0")) ? false : true;
    }

    public void E(String str, String str2) {
        this.f41520b.setPropertyString(str, str2);
    }

    @Override // p221o1.A
    public Map<String, String> a(byte[] bArr) {
        return this.f41520b.queryKeyStatus(bArr);
    }

    @Override // p221o1.A
    public A.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f41520b.getProvisionRequest();
        return new A.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p221o1.A
    public void c(byte[] bArr, B1 b10) {
        if (S.f22447a >= 31) {
            try {
                a.b(this.f41520b, bArr, b10);
            } catch (UnsupportedOperationException unused) {
                r.i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // p221o1.A
    public byte[] e() {
        return this.f41520b.openSession();
    }

    @Override // p221o1.A
    public boolean f(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (S.f22447a < 31 || !z()) {
            MediaCrypto mediaCrypto = null;
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(this.f41519a, bArr);
                try {
                    zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    zRequiresSecureDecoderComponent = true;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (MediaCryptoException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            zRequiresSecureDecoderComponent = a.a(this.f41520b, str);
        }
        return zRequiresSecureDecoderComponent && !F();
    }

    @Override // p221o1.A
    public void g(byte[] bArr, byte[] bArr2) {
        this.f41520b.restoreKeys(bArr, bArr2);
    }

    @Override // p221o1.A
    public void h(byte[] bArr) {
        this.f41520b.closeSession(bArr);
    }

    @Override // p221o1.A
    public void i(final A.b bVar) {
        this.f41520b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: o1.D
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                this.f41516a.A(bVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // p221o1.A
    public byte[] j(byte[] bArr, byte[] bArr2) {
        if (C1265i.f12218c.equals(this.f41519a)) {
            bArr2 = C3040a.b(bArr2);
        }
        return this.f41520b.provideKeyResponse(bArr, bArr2);
    }

    @Override // p221o1.A
    public void k(byte[] bArr) throws DeniedByServerException {
        this.f41520b.provideProvisionResponse(bArr);
    }

    @Override // p221o1.A
    @SuppressLint({"WrongConstant"})
    public A.a l(byte[] bArr, List<C1271o.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        C1271o.b bVarY;
        byte[] bArrS;
        String strT;
        if (list != null) {
            bVarY = y(this.f41519a, list);
            bArrS = s(this.f41519a, (byte[]) C1774a.f(bVarY.f12274x));
            strT = t(this.f41519a, bVarY.f12273w);
        } else {
            bVarY = null;
            bArrS = null;
            strT = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f41520b.getKeyRequest(bArr, bArrS, strT, i10, map);
        byte[] bArrR = r(this.f41519a, keyRequest.getData());
        String strQ = q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strQ) && bVarY != null && !TextUtils.isEmpty(bVarY.f12272v)) {
            strQ = bVarY.f12272v;
        }
        return new A.a(bArrR, strQ, S.f22447a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // p221o1.A
    public int m() {
        return 2;
    }

    @Override // p221o1.A
    public synchronized void release() {
        int i10 = this.f41521c - 1;
        this.f41521c = i10;
        if (i10 == 0) {
            this.f41520b.release();
        }
    }

    @Override // p221o1.A
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public B d(byte[] bArr) {
        return new B(u(this.f41519a), bArr, F());
    }

    public String x(String str) {
        return this.f41520b.getPropertyString(str);
    }
}
