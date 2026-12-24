package p359x4;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: RegexValidator.java */
/* JADX INFO: loaded from: classes.dex */
class e implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Pattern[] f49519q;

    public e(String str) {
        this(str, true);
    }

    public boolean a(String str) {
        if (str == null) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Pattern[] patternArr = this.f49519q;
            if (i10 >= patternArr.length) {
                return false;
            }
            if (patternArr[i10].matcher(str).matches()) {
                return true;
            }
            i10++;
        }
    }

    public String[] b(String str) {
        if (str == null) {
            return null;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Pattern[] patternArr = this.f49519q;
            if (i11 >= patternArr.length) {
                return null;
            }
            Matcher matcher = patternArr[i11].matcher(str);
            if (matcher.matches()) {
                int iGroupCount = matcher.groupCount();
                String[] strArr = new String[iGroupCount];
                while (i10 < iGroupCount) {
                    int i12 = i10 + 1;
                    strArr[i10] = matcher.group(i12);
                    i10 = i12;
                }
                return strArr;
            }
            i11++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("RegexValidator{");
        for (int i10 = 0; i10 < this.f49519q.length; i10++) {
            if (i10 > 0) {
                sb2.append(",");
            }
            sb2.append(this.f49519q[i10].pattern());
        }
        sb2.append("}");
        return sb2.toString();
    }

    public e(String str, boolean z10) {
        this(new String[]{str}, z10);
    }

    public e(String[] strArr, boolean z10) {
        if (strArr != null && strArr.length != 0) {
            this.f49519q = new Pattern[strArr.length];
            int i10 = z10 ? 0 : 2;
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str = strArr[i11];
                if (str != null && str.length() != 0) {
                    this.f49519q[i11] = Pattern.compile(strArr[i11], i10);
                } else {
                    throw new IllegalArgumentException("Regular expression[" + i11 + "] is missing");
                }
            }
            return;
        }
        throw new IllegalArgumentException("Regular expressions are missing");
    }
}
