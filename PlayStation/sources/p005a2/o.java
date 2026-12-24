package p005a2;

import java.nio.ByteBuffer;
import java.util.UUID;
import p037c1.C;
import p037c1.r;

/* JADX INFO: compiled from: PsshAtomUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: compiled from: PsshAtomUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f13202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f13204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final UUID[] f13205d;

        a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f13202a = uuid;
            this.f13203b = i10;
            this.f13204c = bArr;
            this.f13205d = uuidArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    public static a d(byte[] bArr) {
        UUID[] uuidArr;
        C c10 = new C(bArr);
        if (c10.g() < 32) {
            return null;
        }
        c10.U(0);
        int iA = c10.a();
        int iQ = c10.q();
        if (iQ != iA) {
            r.i("PsshAtomUtil", "Advertised atom size (" + iQ + ") does not match buffer size: " + iA);
            return null;
        }
        int iQ2 = c10.q();
        if (iQ2 != 1886614376) {
            r.i("PsshAtomUtil", "Atom type is not pssh: " + iQ2);
            return null;
        }
        int iC = p005a2.a.c(c10.q());
        if (iC > 1) {
            r.i("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(c10.A(), c10.A());
        if (iC == 1) {
            int iL = c10.L();
            uuidArr = new UUID[iL];
            for (int i10 = 0; i10 < iL; i10++) {
                uuidArr[i10] = new UUID(c10.A(), c10.A());
            }
        } else {
            uuidArr = null;
        }
        int iL2 = c10.L();
        int iA2 = c10.a();
        if (iL2 == iA2) {
            byte[] bArr2 = new byte[iL2];
            c10.l(bArr2, 0, iL2);
            return new a(uuid, iC, bArr2, uuidArr);
        }
        r.i("PsshAtomUtil", "Atom data size (" + iL2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f13202a)) {
            return aVarD.f13204c;
        }
        r.i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f13202a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f13202a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f13203b;
    }
}
