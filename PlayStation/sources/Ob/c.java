package Ob;

/* JADX INFO: compiled from: ByteUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f6676a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        return b(bArr, 0, bArr.length, f6676a);
    }

    public static String b(byte[] bArr, int i10, int i11, char[] cArr) {
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        int length = bArr.length;
        if (i10 < 0 || i10 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (cArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i11 > length) {
            i11 = length;
        }
        StringBuilder sb2 = new StringBuilder((i11 - i10) * 2);
        while (i10 < i11) {
            byte b10 = bArr[i10];
            sb2.append(cArr[(b10 & 255) >>> 4]);
            sb2.append(cArr[b10 & 15]);
            i10++;
        }
        return sb2.toString();
    }
}
