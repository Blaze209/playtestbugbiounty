package p101g1;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: SimpleCacheSpan.java */
/* JADX INFO: loaded from: classes.dex */
final class s extends i {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f33788z = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Pattern f33786A = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Pattern f33787B = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private s(String str, long j10, long j11, long j12, File file) {
        super(str, j10, j11, j12, file);
    }

    public static s h(File file, long j10, long j11, k kVar) {
        File file2;
        String strI;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File fileN = n(file, kVar);
            if (fileN == null) {
                return null;
            }
            file2 = fileN;
            name = fileN.getName();
        }
        Matcher matcher = f33787B.matcher(name);
        if (!matcher.matches() || (strI = kVar.i(Integer.parseInt((String) C1774a.f(matcher.group(1))))) == null) {
            return null;
        }
        long length = j10 == -1 ? file2.length() : j10;
        if (length == 0) {
            return null;
        }
        return new s(strI, Long.parseLong((String) C1774a.f(matcher.group(2))), length, j11 == -9223372036854775807L ? Long.parseLong((String) C1774a.f(matcher.group(3))) : j11, file2);
    }

    public static s j(File file, long j10, k kVar) {
        return h(file, j10, -9223372036854775807L, kVar);
    }

    public static s k(String str, long j10, long j11) {
        return new s(str, j10, j11, -9223372036854775807L, null);
    }

    public static s l(String str, long j10) {
        return new s(str, j10, -1L, -9223372036854775807L, null);
    }

    public static File m(File file, int i10, long j10, long j11) {
        return new File(file, i10 + "." + j10 + "." + j11 + ".v3.exo");
    }

    private static File n(File file, k kVar) {
        String strL1;
        String name = file.getName();
        Matcher matcher = f33786A.matcher(name);
        if (matcher.matches()) {
            strL1 = S.L1((String) C1774a.f(matcher.group(1)));
        } else {
            matcher = f33788z.matcher(name);
            strL1 = matcher.matches() ? (String) C1774a.f(matcher.group(1)) : null;
        }
        if (strL1 == null) {
            return null;
        }
        File fileM = m((File) C1774a.j(file.getParentFile()), kVar.e(strL1), Long.parseLong((String) C1774a.f(matcher.group(2))), Long.parseLong((String) C1774a.f(matcher.group(3))));
        if (file.renameTo(fileM)) {
            return fileM;
        }
        return null;
    }

    public s f(File file, long j10) {
        C1774a.h(this.f33735w);
        return new s(this.f33732q, this.f33733u, this.f33734v, j10, file);
    }
}
