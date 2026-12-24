package Ca;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: compiled from: PerformanceClass.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1387a;

    /* JADX INFO: compiled from: PerformanceClass.java */
    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i10 = 3; i10 < name.length(); i10++) {
                if (!Character.isDigit(name.charAt(i10))) {
                    return false;
                }
            }
            return true;
        }
    }

    public i(Context context) {
        this.f1387a = context;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    private int a(byte[] bArr, int i10) {
        byte b10;
        int i11 = 0;
        int i12 = 0;
        while (i10 < bArr.length && (b10 = bArr[i10]) != 10) {
            if (Character.isDigit(b10)) {
                int i13 = i10 + 1;
                while (i13 < bArr.length && Character.isDigit(bArr[i13])) {
                    i13++;
                }
                i12 = i13 - i10;
                if (i12 > 0) {
                    if (i12 > 0) {
                        try {
                            return Integer.parseInt(new String(bArr, i10, i12));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return -1;
                }
                int i14 = i13;
                i11 = i10;
                i10 = i14;
            } else {
                i11 = 0;
                i12 = 0;
            }
            i10++;
        }
        i10 = i11;
        if (i12 > 0) {
            return Integer.parseInt(new String(bArr, i10, i12));
        }
        return -1;
    }

    private int b(int i10) {
        FileInputStream fileInputStream;
        File file = new File("/sys/devices/system/cpu/cpu" + i10 + "/cpufreq/cpuinfo_max_freq");
        int i11 = -1;
        if (file.exists() && file.canRead()) {
            try {
                fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[128];
                try {
                    fileInputStream.read(bArr);
                    int i12 = 0;
                    while (Character.isDigit(bArr[i12]) && i12 < 128) {
                        i12++;
                    }
                    i11 = Integer.parseInt(new String(bArr, 0, i12));
                } catch (IOException | NumberFormatException unused) {
                }
            } catch (FileNotFoundException unused2) {
                fileInputStream = null;
            }
        } else {
            fileInputStream = null;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException unused3) {
            }
        }
        return i11;
    }

    private int c() {
        int iK;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream("/proc/cpuinfo");
            iK = k("cpu MHz", fileInputStream) * 1000;
        } catch (FileNotFoundException unused) {
            iK = -1;
            fileInputStream = null;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
        }
        return iK;
    }

    private int d() {
        int iC;
        int iH = h();
        int i10 = -1;
        for (int i11 = 0; i11 < iH; i11++) {
            int iB = b(i11);
            if (iB > i10) {
                i10 = iB;
            }
        }
        return (i10 != -1 || (iC = c()) <= i10) ? i10 : iC;
    }

    private int e() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new a()).length;
        } catch (SecurityException unused) {
            return -1;
        }
    }

    private int f(String str) {
        int iG;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                iG = g(line);
            } catch (IOException unused) {
                fileInputStream2 = fileInputStream;
                iG = -1;
                fileInputStream = fileInputStream2;
            }
        } catch (IOException unused2) {
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException unused3) {
            }
        }
        return iG;
    }

    private int g(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    private int h() {
        int iF = f("/sys/devices/system/cpu/possible");
        if (iF == -1) {
            iF = f("/sys/devices/system/cpu/present");
        }
        return iF == -1 ? e() : iF;
    }

    @TargetApi(16)
    private long j() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) this.f1387a.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private int k(String str, FileInputStream fileInputStream) {
        int i10;
        byte[] bArr = new byte[1024];
        int i11 = 0;
        try {
            i10 = fileInputStream.read(bArr);
        } catch (IOException unused) {
            i10 = 0;
        }
        int iA = -1;
        while (i11 < i10) {
            byte b10 = bArr[i11];
            if (b10 == 10 || i11 == 0) {
                if (b10 == 10) {
                    i11++;
                }
                for (int i12 = i11; i12 < i10; i12++) {
                    int i13 = i12 - i11;
                    if (bArr[i12] != str.charAt(i13)) {
                        break;
                    }
                    if (i13 == str.length() - 1) {
                        iA = a(bArr, i12);
                        break;
                    }
                }
                if (iA != -1) {
                    break;
                }
            }
            i11++;
        }
        return iA;
    }

    public String i() {
        long j10 = j();
        if (j10 == -1) {
            return "unknown";
        }
        int iH = h();
        int iD = d();
        if (iH < 8 || iD < 2000000 || j10 < 4294967296L) {
            return "low";
        }
        return (iD < 2500000 || j10 < 6442450944L) ? "medium" : "high";
    }
}
