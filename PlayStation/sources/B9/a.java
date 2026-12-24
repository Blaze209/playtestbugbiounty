package B9;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.gson.internal.bind.e;
import com.google.gson.v;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import p379y9.f;
import p379y9.o;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f1020B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f1021C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f1022D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int[] f1023E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private String[] f1025G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f1026H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Reader f1027q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v f1028u = v.LEGACY_STRICT;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final char[] f1029v = new char[1024];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1030w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1031x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1032y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1033z = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f1019A = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f1024F = 1;

    /* JADX INFO: renamed from: B9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonReader.java */
    class C0012a extends f {
        C0012a() {
        }

        @Override // p379y9.f
        public void a(a aVar) throws IOException {
            if (aVar instanceof e) {
                ((e) aVar).b2();
                return;
            }
            int iD = aVar.f1019A;
            if (iD == 0) {
                iD = aVar.D();
            }
            if (iD == 13) {
                aVar.f1019A = 9;
            } else if (iD == 12) {
                aVar.f1019A = 8;
            } else {
                if (iD != 14) {
                    throw aVar.V1("a name");
                }
                aVar.f1019A = 10;
            }
        }
    }

    static {
        f.f50015a = new C0012a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f1023E = iArr;
        iArr[0] = 6;
        this.f1025G = new String[32];
        this.f1026H = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f1027q = reader;
    }

    private void A() throws IOException {
        d1(true);
        int i10 = this.f1030w;
        this.f1030w = i10 - 1;
        if (i10 + 4 <= this.f1031x || T(5)) {
            int i11 = this.f1030w;
            char[] cArr = this.f1029v;
            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                this.f1030w = i11 + 5;
            }
        }
    }

    private int K1() {
        String str;
        String str2;
        int i10;
        char c10 = this.f1029v[this.f1030w];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        boolean z10 = this.f1028u != v.STRICT;
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f1030w + i11 >= this.f1031x && !T(i11 + 1)) {
                return 0;
            }
            char c11 = this.f1029v[this.f1030w + i11];
            if (c11 != str.charAt(i11) && (!z10 || c11 != str2.charAt(i11))) {
                return 0;
            }
        }
        if ((this.f1030w + length < this.f1031x || T(length + 1)) && v0(this.f1029v[this.f1030w + length])) {
            return 0;
        }
        this.f1030w += length;
        this.f1019A = i10;
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00ec  */
    private int L1() {
        char c10;
        char c11;
        char[] cArr = this.f1029v;
        int i10 = this.f1030w;
        int i11 = this.f1031x;
        int i12 = 0;
        int i13 = 0;
        char c12 = 0;
        boolean z10 = false;
        boolean z11 = true;
        long j10 = 0;
        while (true) {
            if (i10 + i13 != i11) {
                c10 = cArr[i10 + i13];
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        i12 = 0;
                        if (c12 == 2 && c12 != 4) {
                            return 0;
                        }
                        c12 = 5;
                    } else if (c10 != '-') {
                        c11 = 3;
                        if (c10 == '.') {
                            i12 = 0;
                            if (c12 != 2) {
                                return 0;
                            }
                        } else {
                            if (c10 < '0' || c10 > '9') {
                                if (!v0(c10)) {
                                    break;
                                }
                                return 0;
                            }
                            if (c12 == 1 || c12 == 0) {
                                j10 = -(c10 - '0');
                                c12 = 2;
                            } else if (c12 == 2) {
                                if (j10 == 0) {
                                    return 0;
                                }
                                long j11 = (10 * j10) - ((long) (c10 - '0'));
                                z11 &= j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10);
                                j10 = j11;
                            } else if (c12 == 3) {
                                i12 = 0;
                                c12 = 4;
                            } else if (c12 == 5 || c12 == 6) {
                                i12 = 0;
                                c12 = 7;
                            }
                            i12 = 0;
                        }
                    } else {
                        c11 = 6;
                        i12 = 0;
                        if (c12 == 0) {
                            c12 = 1;
                            z10 = true;
                        } else if (c12 != 5) {
                            return 0;
                        }
                    }
                    i13++;
                } else {
                    c11 = 6;
                    i12 = 0;
                    if (c12 != 5) {
                        return 0;
                    }
                }
                c12 = c11;
                i13++;
            } else {
                if (i13 == cArr.length) {
                    return i12;
                }
                if (!T(i13 + 1)) {
                    break;
                }
                i10 = this.f1030w;
                i11 = this.f1031x;
                c10 = cArr[i10 + i13];
                if (c10 != '+') {
                    if (c10 != 'E') {
                        i12 = 0;
                        if (c12 == 2) {
                        }
                        c12 = 5;
                    } else {
                        i12 = 0;
                        if (c12 == 2) {
                        }
                        c12 = 5;
                    }
                    i13++;
                } else {
                    c11 = 6;
                    i12 = 0;
                    if (c12 != 5) {
                        return 0;
                    }
                }
                c12 = c11;
                i13++;
            }
        }
        if (c12 == 2 && z11 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f1020B = j10;
            this.f1030w += i13;
            this.f1019A = 15;
            return 15;
        }
        if (c12 != 2 && c12 != 4 && c12 != 7) {
            return 0;
        }
        this.f1021C = i13;
        this.f1019A = 16;
        return 16;
    }

    private void M1(int i10) {
        int i11 = this.f1024F;
        int[] iArr = this.f1023E;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f1023E = Arrays.copyOf(iArr, i12);
            this.f1026H = Arrays.copyOf(this.f1026H, i12);
            this.f1025G = (String[]) Arrays.copyOf(this.f1025G, i12);
        }
        int[] iArr2 = this.f1023E;
        int i13 = this.f1024F;
        this.f1024F = i13 + 1;
        iArr2[i13] = i10;
    }

    private char N1() throws d {
        int i10;
        if (this.f1030w == this.f1031x && !T(1)) {
            throw U1("Unterminated escape sequence");
        }
        char[] cArr = this.f1029v;
        int i11 = this.f1030w;
        int i12 = i11 + 1;
        this.f1030w = i12;
        char c10 = cArr[i11];
        if (c10 != '\n') {
            if (c10 != '\"') {
                if (c10 != '\'') {
                    if (c10 != '/' && c10 != '\\') {
                        if (c10 == 'b') {
                            return '\b';
                        }
                        if (c10 == 'f') {
                            return '\f';
                        }
                        if (c10 == 'n') {
                            return '\n';
                        }
                        if (c10 == 'r') {
                            return '\r';
                        }
                        if (c10 == 't') {
                            return '\t';
                        }
                        if (c10 != 'u') {
                            throw U1("Invalid escape sequence");
                        }
                        if (i11 + 5 > this.f1031x && !T(4)) {
                            throw U1("Unterminated escape sequence");
                        }
                        int i13 = this.f1030w;
                        int i14 = i13 + 4;
                        int i15 = 0;
                        while (i13 < i14) {
                            char c11 = this.f1029v[i13];
                            int i16 = i15 << 4;
                            if (c11 >= '0' && c11 <= '9') {
                                i10 = c11 - '0';
                            } else if (c11 >= 'a' && c11 <= 'f') {
                                i10 = c11 - 'W';
                            } else {
                                if (c11 < 'A' || c11 > 'F') {
                                    throw U1("Malformed Unicode escape \\u" + new String(this.f1029v, this.f1030w, 4));
                                }
                                i10 = c11 - '7';
                            }
                            i15 = i16 + i10;
                            i13++;
                        }
                        this.f1030w += 4;
                        return (char) i15;
                    }
                }
            }
            return c10;
        }
        if (this.f1028u == v.STRICT) {
            throw U1("Cannot escape a newline character in strict mode");
        }
        this.f1032y++;
        this.f1033z = i12;
        if (this.f1028u == v.STRICT) {
            throw U1("Invalid escaped character \"'\" in strict mode");
        }
        return c10;
    }

    private void P1(char c10) throws d {
        char[] cArr = this.f1029v;
        do {
            int i10 = this.f1030w;
            int i11 = this.f1031x;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f1030w = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f1030w = i12;
                    N1();
                    i10 = this.f1030w;
                    i11 = this.f1031x;
                } else {
                    if (c11 == '\n') {
                        this.f1032y++;
                        this.f1033z = i12;
                    }
                    i10 = i12;
                }
            }
            this.f1030w = i10;
        } while (T(1));
        throw U1("Unterminated string");
    }

    private boolean Q1(String str) {
        int length = str.length();
        while (true) {
            if (this.f1030w + length > this.f1031x && !T(length)) {
                return false;
            }
            char[] cArr = this.f1029v;
            int i10 = this.f1030w;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f1029v[this.f1030w + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f1032y++;
            this.f1033z = i10 + 1;
            this.f1030w++;
        }
    }

    private void R1() {
        char c10;
        do {
            if (this.f1030w >= this.f1031x && !T(1)) {
                return;
            }
            char[] cArr = this.f1029v;
            int i10 = this.f1030w;
            int i11 = i10 + 1;
            this.f1030w = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f1032y++;
                this.f1033z = i11;
                return;
            }
        } while (c10 != '\r');
    }

    private void S1() throws d {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f1030w;
                if (i11 + i10 < this.f1031x) {
                    char c10 = this.f1029v[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        t();
                    }
                    this.f1030w += i10;
                    return;
                }
                this.f1030w = i11 + i10;
            }
        } while (T(1));
    }

    private boolean T(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f1029v;
        int i13 = this.f1033z;
        int i14 = this.f1030w;
        this.f1033z = i13 - i14;
        int i15 = this.f1031x;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f1031x = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f1031x = 0;
        }
        this.f1030w = 0;
        do {
            Reader reader = this.f1027q;
            int i17 = this.f1031x;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f1031x + i18;
            this.f1031x = i11;
            if (this.f1032y == 0 && (i12 = this.f1033z) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f1030w++;
                this.f1033z = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    private d U1(String str) throws d {
        throw new d(str + B0() + "\nSee " + o.a("malformed-json"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IllegalStateException V1(String str) {
        return new IllegalStateException("Expected " + str + " but was " + J1() + B0() + "\nSee " + o.a(J1() == b.NULL ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    private String b0(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f1024F;
            if (i10 >= i11) {
                return sb2.toString();
            }
            int i12 = this.f1023E[i10];
            switch (i12) {
                case 1:
                case 2:
                    int i13 = this.f1026H[i10];
                    if (z10 && i13 > 0 && i10 == i11 - 1) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    sb2.append('.');
                    String str = this.f1025G[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    break;
                default:
                    throw new AssertionError("Unknown scope value: " + i12);
            }
            i10++;
        }
    }

    private int d1(boolean z10) throws IOException {
        char[] cArr = this.f1029v;
        int i10 = this.f1030w;
        int i11 = this.f1031x;
        while (true) {
            if (i10 == i11) {
                this.f1030w = i10;
                if (!T(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + B0());
                }
                i10 = this.f1030w;
                i11 = this.f1031x;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f1032y++;
                this.f1033z = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f1030w = i12;
                    if (i12 == i11) {
                        this.f1030w = i10;
                        boolean zT = T(2);
                        this.f1030w++;
                        if (!zT) {
                            return c10;
                        }
                    }
                    t();
                    int i13 = this.f1030w;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f1030w = i13 + 1;
                        if (!Q1("*/")) {
                            throw U1("Unterminated comment");
                        }
                        i10 = this.f1030w + 2;
                        i11 = this.f1031x;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f1030w = i13 + 1;
                        R1();
                        i10 = this.f1030w;
                        i11 = this.f1031x;
                    }
                } else {
                    if (c10 != '#') {
                        this.f1030w = i12;
                        return c10;
                    }
                    this.f1030w = i12;
                    t();
                    R1();
                    i10 = this.f1030w;
                    i11 = this.f1031x;
                }
            }
            i10 = i12;
        }
    }

    private void t() throws d {
        if (this.f1028u != v.LENIENT) {
            throw U1("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private String t1(char c10) throws d {
        int i10;
        char[] cArr = this.f1029v;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f1030w;
            int i12 = this.f1031x;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (this.f1028u == v.STRICT && c11 < ' ') {
                            throw U1("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                        }
                        if (c11 == c10) {
                            this.f1030w = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb2.append(cArr, i10, i15);
                            return sb2.toString();
                        }
                        if (c11 == '\\') {
                            this.f1030w = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb2.append(cArr, i10, i17);
                            sb2.append(N1());
                            i11 = this.f1030w;
                            i12 = this.f1031x;
                        } else {
                            if (c11 == '\n') {
                                this.f1032y++;
                                this.f1033z = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb2.append(cArr, i10, i11 - i10);
            this.f1030w = i11;
        } while (T(1));
        throw U1("Unterminated string");
    }

    private boolean v0(char c10) throws d {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        t();
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String w1() throws d {
        String string;
        StringBuilder sb2 = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f1030w;
                if (i12 + i11 < this.f1031x) {
                    char c10 = this.f1029v[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        t();
                    }
                    i10 = i11;
                } else if (i11 >= this.f1029v.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f1029v, this.f1030w, i11);
                    this.f1030w += i11;
                    if (!T(1)) {
                    }
                } else if (!T(i11 + 1)) {
                    i10 = i11;
                }
                if (sb2 == null) {
                    string = new String(this.f1029v, this.f1030w, i10);
                } else {
                    sb2.append(this.f1029v, this.f1030w, i10);
                    string = sb2.toString();
                }
                this.f1030w += i10;
                return string;
            }
        }
    }

    String B0() {
        return " at line " + (this.f1032y + 1) + " column " + ((this.f1030w - this.f1033z) + 1) + " path " + m();
    }

    int D() throws IOException {
        int iD1;
        int[] iArr = this.f1023E;
        int i10 = this.f1024F;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iD2 = d1(true);
            if (iD2 != 44) {
                if (iD2 != 59) {
                    if (iD2 != 93) {
                        throw U1("Unterminated array");
                    }
                    this.f1019A = 4;
                    return 4;
                }
                t();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iD1 = d1(true)) != 44) {
                    if (iD1 != 59) {
                        if (iD1 != 125) {
                            throw U1("Unterminated object");
                        }
                        this.f1019A = 2;
                        return 2;
                    }
                    t();
                }
                int iD3 = d1(true);
                if (iD3 == 34) {
                    this.f1019A = 13;
                    return 13;
                }
                if (iD3 == 39) {
                    t();
                    this.f1019A = 12;
                    return 12;
                }
                if (iD3 == 125) {
                    if (i11 == 5) {
                        throw U1("Expected name");
                    }
                    this.f1019A = 2;
                    return 2;
                }
                t();
                this.f1030w--;
                if (!v0((char) iD3)) {
                    throw U1("Expected name");
                }
                this.f1019A = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iD4 = d1(true);
                if (iD4 != 58) {
                    if (iD4 != 61) {
                        throw U1("Expected ':'");
                    }
                    t();
                    if (this.f1030w < this.f1031x || T(1)) {
                        char[] cArr = this.f1029v;
                        int i12 = this.f1030w;
                        if (cArr[i12] == '>') {
                            this.f1030w = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f1028u == v.LENIENT) {
                    A();
                }
                this.f1023E[this.f1024F - 1] = 7;
            } else if (i11 == 7) {
                if (d1(false) == -1) {
                    this.f1019A = 17;
                    return 17;
                }
                t();
                this.f1030w--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iD5 = d1(true);
        if (iD5 == 34) {
            this.f1019A = 9;
            return 9;
        }
        if (iD5 == 39) {
            t();
            this.f1019A = 8;
            return 8;
        }
        if (iD5 != 44 && iD5 != 59) {
            if (iD5 == 91) {
                this.f1019A = 3;
                return 3;
            }
            if (iD5 != 93) {
                if (iD5 == 123) {
                    this.f1019A = 1;
                    return 1;
                }
                this.f1030w--;
                int iK1 = K1();
                if (iK1 != 0) {
                    return iK1;
                }
                int iL1 = L1();
                if (iL1 != 0) {
                    return iL1;
                }
                if (!v0(this.f1029v[this.f1030w])) {
                    throw U1("Expected value");
                }
                t();
                this.f1019A = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f1019A = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw U1("Unexpected value");
        }
        t();
        this.f1030w--;
        this.f1019A = 7;
        return 7;
    }

    public void I() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD != 4) {
            throw V1("END_ARRAY");
        }
        int i10 = this.f1024F;
        this.f1024F = i10 - 1;
        int[] iArr = this.f1026H;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f1019A = 0;
    }

    public b J1() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        switch (iD) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return b.BOOLEAN;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return b.NULL;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return b.STRING;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public boolean L0() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD == 5) {
            this.f1019A = 0;
            int[] iArr = this.f1026H;
            int i10 = this.f1024F - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iD != 6) {
            throw V1("a boolean");
        }
        this.f1019A = 0;
        int[] iArr2 = this.f1026H;
        int i11 = this.f1024F - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    public final void O1(v vVar) {
        Objects.requireNonNull(vVar);
        this.f1028u = vVar;
    }

    public void S() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD != 2) {
            throw V1("END_OBJECT");
        }
        int i10 = this.f1024F;
        int i11 = i10 - 1;
        this.f1024F = i11;
        this.f1025G[i11] = null;
        int[] iArr = this.f1026H;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f1019A = 0;
    }

    public double T0() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD == 15) {
            this.f1019A = 0;
            int[] iArr = this.f1026H;
            int i10 = this.f1024F - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f1020B;
        }
        if (iD == 16) {
            this.f1022D = new String(this.f1029v, this.f1030w, this.f1021C);
            this.f1030w += this.f1021C;
        } else if (iD == 8 || iD == 9) {
            this.f1022D = t1(iD == 8 ? '\'' : '\"');
        } else if (iD == 10) {
            this.f1022D = w1();
        } else if (iD != 11) {
            throw V1("a double");
        }
        this.f1019A = 11;
        double d10 = Double.parseDouble(this.f1022D);
        if (this.f1028u != v.LENIENT && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw U1("JSON forbids NaN and infinities: " + d10);
        }
        this.f1022D = null;
        this.f1019A = 0;
        int[] iArr2 = this.f1026H;
        int i11 = this.f1024F - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void T1() throws IOException {
        int i10 = 0;
        do {
            int iD = this.f1019A;
            if (iD == 0) {
                iD = D();
            }
            switch (iD) {
                case 1:
                    M1(3);
                    i10++;
                    this.f1019A = 0;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.f1025G[this.f1024F - 1] = null;
                    }
                    this.f1024F--;
                    i10--;
                    this.f1019A = 0;
                    break;
                case 3:
                    M1(1);
                    i10++;
                    this.f1019A = 0;
                    break;
                case 4:
                    this.f1024F--;
                    i10--;
                    this.f1019A = 0;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 15:
                default:
                    this.f1019A = 0;
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    P1('\'');
                    this.f1019A = 0;
                    break;
                case 9:
                    P1('\"');
                    this.f1019A = 0;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    S1();
                    this.f1019A = 0;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    P1('\'');
                    if (i10 == 0) {
                        this.f1025G[this.f1024F - 1] = "<skipped>";
                    }
                    this.f1019A = 0;
                    break;
                case 13:
                    P1('\"');
                    if (i10 == 0) {
                        this.f1025G[this.f1024F - 1] = "<skipped>";
                    }
                    this.f1019A = 0;
                    break;
                case 14:
                    S1();
                    if (i10 == 0) {
                        this.f1025G[this.f1024F - 1] = "<skipped>";
                    }
                    this.f1019A = 0;
                    break;
                case 16:
                    this.f1030w += this.f1021C;
                    this.f1019A = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i10 > 0);
        int[] iArr = this.f1026H;
        int i11 = this.f1024F - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    public int V0() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD == 15) {
            long j10 = this.f1020B;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f1019A = 0;
                int[] iArr = this.f1026H;
                int i11 = this.f1024F - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f1020B + B0());
        }
        if (iD == 16) {
            this.f1022D = new String(this.f1029v, this.f1030w, this.f1021C);
            this.f1030w += this.f1021C;
        } else {
            if (iD != 8 && iD != 9 && iD != 10) {
                throw V1("an int");
            }
            if (iD == 10) {
                this.f1022D = w1();
            } else {
                this.f1022D = t1(iD == 8 ? '\'' : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f1022D);
                this.f1019A = 0;
                int[] iArr2 = this.f1026H;
                int i13 = this.f1024F - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f1019A = 11;
        double d10 = Double.parseDouble(this.f1022D);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f1022D + B0());
        }
        this.f1022D = null;
        this.f1019A = 0;
        int[] iArr3 = this.f1026H;
        int i15 = this.f1024F - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    public long Y0() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD == 15) {
            this.f1019A = 0;
            int[] iArr = this.f1026H;
            int i10 = this.f1024F - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f1020B;
        }
        if (iD == 16) {
            this.f1022D = new String(this.f1029v, this.f1030w, this.f1021C);
            this.f1030w += this.f1021C;
        } else {
            if (iD != 8 && iD != 9 && iD != 10) {
                throw V1("a long");
            }
            if (iD == 10) {
                this.f1022D = w1();
            } else {
                this.f1022D = t1(iD == 8 ? '\'' : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f1022D);
                this.f1019A = 0;
                int[] iArr2 = this.f1026H;
                int i11 = this.f1024F - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f1019A = 11;
        double d10 = Double.parseDouble(this.f1022D);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f1022D + B0());
        }
        this.f1022D = null;
        this.f1019A = 0;
        int[] iArr3 = this.f1026H;
        int i12 = this.f1024F - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    public String b1() throws IOException {
        String strT1;
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD == 14) {
            strT1 = w1();
        } else if (iD == 12) {
            strT1 = t1('\'');
        } else {
            if (iD != 13) {
                throw V1("a name");
            }
            strT1 = t1('\"');
        }
        this.f1019A = 0;
        this.f1025G[this.f1024F - 1] = strT1;
        return strT1;
    }

    public void c() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD != 3) {
            throw V1("BEGIN_ARRAY");
        }
        M1(1);
        this.f1026H[this.f1024F - 1] = 0;
        this.f1019A = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1019A = 0;
        this.f1023E[0] = 8;
        this.f1024F = 1;
        this.f1027q.close();
    }

    public String e0() {
        return b0(true);
    }

    public final v i0() {
        return this.f1028u;
    }

    public boolean j0() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        return (iD == 2 || iD == 4 || iD == 17) ? false : true;
    }

    public String m() {
        return b0(false);
    }

    public final boolean m0() {
        return this.f1028u == v.LENIENT;
    }

    public void n1() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD != 7) {
            throw V1("null");
        }
        this.f1019A = 0;
        int[] iArr = this.f1026H;
        int i10 = this.f1024F - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    public void p() throws IOException {
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD != 1) {
            throw V1("BEGIN_OBJECT");
        }
        M1(3);
        this.f1019A = 0;
    }

    public String toString() {
        return getClass().getSimpleName() + B0();
    }

    public String u1() throws IOException {
        String str;
        int iD = this.f1019A;
        if (iD == 0) {
            iD = D();
        }
        if (iD == 10) {
            str = w1();
        } else if (iD == 8) {
            str = t1('\'');
        } else if (iD == 9) {
            str = t1('\"');
        } else if (iD == 11) {
            str = this.f1022D;
            this.f1022D = null;
        } else if (iD == 15) {
            str = Long.toString(this.f1020B);
        } else {
            if (iD != 16) {
                throw V1("a string");
            }
            str = new String(this.f1029v, this.f1030w, this.f1021C);
            this.f1030w += this.f1021C;
        }
        this.f1019A = 0;
        int[] iArr = this.f1026H;
        int i10 = this.f1024F - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }
}
