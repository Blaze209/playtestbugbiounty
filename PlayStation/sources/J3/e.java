package J3;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.EOFException;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends c {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final C3376h f4171G = C3376h.h("'\\");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final C3376h f4172H = C3376h.h("\"\\");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final C3376h f4173I = C3376h.h("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final C3376h f4174J = C3376h.h("\n\r");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final C3376h f4175K = C3376h.h("*/");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final InterfaceC3375g f4176A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C3373e f4177B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f4178C = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f4179D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f4180E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private String f4181F;

    e(InterfaceC3375g interfaceC3375g) {
        if (interfaceC3375g == null) {
            throw new NullPointerException("source == null");
        }
        this.f4176A = interfaceC3375g;
        this.f4177B = interfaceC3375g.getBufferField();
        m0(6);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int J1() throws EOFException {
        String str;
        String str2;
        int i10;
        byte bM0 = this.f4177B.m0(0L);
        if (bM0 == 116 || bM0 == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bM0 == 102 || bM0 == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bM0 != 110 && bM0 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f4176A.Q0(i12)) {
                return 0;
            }
            byte bM1 = this.f4177B.m0(i11);
            if (bM1 != str.charAt(i11) && bM1 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f4176A.Q0(length + 1) && n1(this.f4177B.m0(length))) {
            return 0;
        }
        this.f4177B.skip(length);
        this.f4178C = i10;
        return i10;
    }

    private int K1() throws EOFException {
        char c10;
        boolean z10 = true;
        long j10 = 0;
        int i10 = 0;
        char c11 = 0;
        boolean z11 = false;
        boolean z12 = true;
        while (true) {
            int i11 = i10 + 1;
            if (!this.f4176A.Q0(i11)) {
                break;
            }
            byte bM0 = this.f4177B.m0(i10);
            if (bM0 != 43) {
                if (bM0 == 69 || bM0 == 101) {
                    if (c11 != 2 && c11 != 4) {
                        return 0;
                    }
                    c11 = 5;
                } else if (bM0 == 45) {
                    c10 = 6;
                    if (c11 == 0) {
                        c11 = 1;
                        z11 = true;
                    } else if (c11 != 5) {
                        return 0;
                    }
                } else if (bM0 != 46) {
                    if (bM0 < 48 || bM0 > 57) {
                        if (!n1(bM0)) {
                            break;
                        }
                        return 0;
                    }
                    if (c11 == z10 || c11 == 0) {
                        j10 = -(bM0 - 48);
                        c11 = 2;
                    } else if (c11 == 2) {
                        if (j10 == 0) {
                            return 0;
                        }
                        long j11 = (10 * j10) - ((long) (bM0 - 48));
                        z12 &= j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10);
                        j10 = j11;
                    } else if (c11 == 3) {
                        c11 = 4;
                    } else if (c11 == 5 || c11 == 6) {
                        c11 = 7;
                    }
                } else {
                    if (c11 != 2) {
                        return 0;
                    }
                    c11 = 3;
                }
                i10 = i11;
                z10 = true;
            } else {
                c10 = 6;
                if (c11 != 5) {
                    return 0;
                }
            }
            c11 = c10;
            i10 = i11;
            z10 = true;
        }
        if (c11 == 2 && z12 && ((j10 != Long.MIN_VALUE || z11) && (j10 != 0 || !z11))) {
            if (!z11) {
                j10 = -j10;
            }
            this.f4179D = j10;
            this.f4177B.skip(i10);
            this.f4178C = 16;
            return 16;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return 0;
        }
        this.f4180E = i10;
        this.f4178C = 17;
        return 17;
    }

    private char L1() throws EOFException, b {
        int i10;
        if (!this.f4176A.Q0(1L)) {
            throw V0("Unterminated escape sequence");
        }
        byte b10 = this.f4177B.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return '\r';
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.f4156x) {
                return (char) b10;
            }
            throw V0("Invalid escape sequence: \\" + ((char) b10));
        }
        if (!this.f4176A.Q0(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bM0 = this.f4177B.m0(i11);
            char c11 = (char) (c10 << 4);
            if (bM0 >= 48 && bM0 <= 57) {
                i10 = bM0 - 48;
            } else if (bM0 >= 97 && bM0 <= 102) {
                i10 = bM0 - 87;
            } else {
                if (bM0 < 65 || bM0 > 70) {
                    throw V0("\\u" + this.f4177B.u(4L));
                }
                i10 = bM0 - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f4177B.skip(4L);
        return c10;
    }

    private void M1(C3376h c3376h) throws EOFException, b {
        while (true) {
            long jC0 = this.f4176A.c0(c3376h);
            if (jC0 == -1) {
                throw V0("Unterminated string");
            }
            if (this.f4177B.m0(jC0) != 92) {
                this.f4177B.skip(jC0 + 1);
                return;
            } else {
                this.f4177B.skip(jC0 + 1);
                L1();
            }
        }
    }

    private boolean N1() throws EOFException {
        InterfaceC3375g interfaceC3375g = this.f4176A;
        C3376h c3376h = f4175K;
        long jR = interfaceC3375g.R(c3376h);
        boolean z10 = jR != -1;
        C3373e c3373e = this.f4177B;
        c3373e.skip(z10 ? jR + ((long) c3376h.I()) : c3373e.getSize());
        return z10;
    }

    private void O1() throws EOFException {
        long jC0 = this.f4176A.c0(f4174J);
        C3373e c3373e = this.f4177B;
        c3373e.skip(jC0 != -1 ? jC0 + 1 : c3373e.getSize());
    }

    private void P1() throws EOFException {
        long jC0 = this.f4176A.c0(f4173I);
        C3373e c3373e = this.f4177B;
        if (jC0 == -1) {
            jC0 = c3373e.getSize();
        }
        c3373e.skip(jC0);
    }

    private void Y0() throws b {
        if (!this.f4156x) {
            throw V0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int b1() throws EOFException, b {
        int[] iArr = this.f4153u;
        int i10 = this.f4152q;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iT1 = t1(true);
            this.f4177B.readByte();
            if (iT1 != 44) {
                if (iT1 != 59) {
                    if (iT1 != 93) {
                        throw V0("Unterminated array");
                    }
                    this.f4178C = 4;
                    return 4;
                }
                Y0();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iT2 = t1(true);
                    this.f4177B.readByte();
                    if (iT2 != 44) {
                        if (iT2 != 59) {
                            if (iT2 != 125) {
                                throw V0("Unterminated object");
                            }
                            this.f4178C = 2;
                            return 2;
                        }
                        Y0();
                    }
                }
                int iT3 = t1(true);
                if (iT3 == 34) {
                    this.f4177B.readByte();
                    this.f4178C = 13;
                    return 13;
                }
                if (iT3 == 39) {
                    this.f4177B.readByte();
                    Y0();
                    this.f4178C = 12;
                    return 12;
                }
                if (iT3 != 125) {
                    Y0();
                    if (!n1((char) iT3)) {
                        throw V0("Expected name");
                    }
                    this.f4178C = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw V0("Expected name");
                }
                this.f4177B.readByte();
                this.f4178C = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iT4 = t1(true);
                this.f4177B.readByte();
                if (iT4 != 58) {
                    if (iT4 != 61) {
                        throw V0("Expected ':'");
                    }
                    Y0();
                    if (this.f4176A.Q0(1L) && this.f4177B.m0(0L) == 62) {
                        this.f4177B.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (t1(false) == -1) {
                    this.f4178C = 18;
                    return 18;
                }
                Y0();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iT5 = t1(true);
        if (iT5 == 34) {
            this.f4177B.readByte();
            this.f4178C = 9;
            return 9;
        }
        if (iT5 == 39) {
            Y0();
            this.f4177B.readByte();
            this.f4178C = 8;
            return 8;
        }
        if (iT5 != 44 && iT5 != 59) {
            if (iT5 == 91) {
                this.f4177B.readByte();
                this.f4178C = 3;
                return 3;
            }
            if (iT5 != 93) {
                if (iT5 == 123) {
                    this.f4177B.readByte();
                    this.f4178C = 1;
                    return 1;
                }
                int iJ1 = J1();
                if (iJ1 != 0) {
                    return iJ1;
                }
                int iK1 = K1();
                if (iK1 != 0) {
                    return iK1;
                }
                if (!n1(this.f4177B.m0(0L))) {
                    throw V0("Expected value");
                }
                Y0();
                this.f4178C = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f4177B.readByte();
                this.f4178C = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw V0("Unexpected value");
        }
        Y0();
        this.f4178C = 7;
        return 7;
    }

    private int d1(String str, c.a aVar) {
        int length = aVar.f4158a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f4158a[i10])) {
                this.f4178C = 0;
                this.f4154v[this.f4152q - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    private boolean n1(int i10) throws b {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        Y0();
        return false;
    }

    private int t1(boolean z10) throws EOFException, b {
        byte bM0;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f4176A.Q0(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM0 = this.f4177B.m0(i10);
                if (bM0 == 10 || bM0 == 32 || bM0 == 13 || bM0 == 9) {
                    i10 = i11;
                }
            }
            this.f4177B.skip(i10);
            if (bM0 == 47) {
                if (!this.f4176A.Q0(2L)) {
                    return bM0;
                }
                Y0();
                byte bM1 = this.f4177B.m0(1L);
                if (bM1 == 42) {
                    this.f4177B.readByte();
                    this.f4177B.readByte();
                    if (!N1()) {
                        throw V0("Unterminated comment");
                    }
                } else {
                    if (bM1 != 47) {
                        return bM0;
                    }
                    this.f4177B.readByte();
                    this.f4177B.readByte();
                    O1();
                }
            } else {
                if (bM0 != 35) {
                    return bM0;
                }
                Y0();
                O1();
            }
        }
    }

    private String u1(C3376h c3376h) throws EOFException, b {
        StringBuilder sb2 = null;
        while (true) {
            long jC0 = this.f4176A.c0(c3376h);
            if (jC0 == -1) {
                throw V0("Unterminated string");
            }
            if (this.f4177B.m0(jC0) != 92) {
                if (sb2 == null) {
                    String strU = this.f4177B.u(jC0);
                    this.f4177B.readByte();
                    return strU;
                }
                sb2.append(this.f4177B.u(jC0));
                this.f4177B.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f4177B.u(jC0));
            this.f4177B.readByte();
            sb2.append(L1());
        }
    }

    private String w1() {
        long jC0 = this.f4176A.c0(f4173I);
        return jC0 != -1 ? this.f4177B.u(jC0) : this.f4177B.n1();
    }

    @Override // J3.c
    public void A() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 != 2) {
            throw new a("Expected END_OBJECT but was " + j0() + " at path " + m());
        }
        int i10 = this.f4152q;
        int i11 = i10 - 1;
        this.f4152q = i11;
        this.f4154v[i11] = null;
        int[] iArr = this.f4155w;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f4178C = 0;
    }

    @Override // J3.c
    public void B0() throws EOFException, b {
        if (this.f4157y) {
            throw new a("Cannot skip unexpected " + j0() + " at " + m());
        }
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 14) {
            P1();
        } else if (iB1 == 13) {
            M1(f4172H);
        } else if (iB1 == 12) {
            M1(f4171G);
        } else if (iB1 != 15) {
            throw new a("Expected a name but was " + j0() + " at path " + m());
        }
        this.f4178C = 0;
        this.f4154v[this.f4152q - 1] = "null";
    }

    @Override // J3.c
    public boolean D() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        return (iB1 == 2 || iB1 == 4 || iB1 == 18) ? false : true;
    }

    @Override // J3.c
    public boolean I() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 5) {
            this.f4178C = 0;
            int[] iArr = this.f4155w;
            int i10 = this.f4152q - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iB1 == 6) {
            this.f4178C = 0;
            int[] iArr2 = this.f4155w;
            int i11 = this.f4152q - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + j0() + " at path " + m());
    }

    @Override // J3.c
    public void L0() throws EOFException, b {
        if (this.f4157y) {
            throw new a("Cannot skip unexpected " + j0() + " at " + m());
        }
        int i10 = 0;
        do {
            int iB1 = this.f4178C;
            if (iB1 == 0) {
                iB1 = b1();
            }
            if (iB1 == 3) {
                m0(1);
            } else {
                if (iB1 == 1) {
                    m0(3);
                } else if (iB1 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + j0() + " at path " + m());
                    }
                    this.f4152q--;
                } else if (iB1 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + j0() + " at path " + m());
                    }
                    this.f4152q--;
                } else if (iB1 == 14 || iB1 == 10) {
                    P1();
                } else if (iB1 == 9 || iB1 == 13) {
                    M1(f4172H);
                } else if (iB1 == 8 || iB1 == 12) {
                    M1(f4171G);
                } else if (iB1 == 17) {
                    this.f4177B.skip(this.f4180E);
                } else if (iB1 == 18) {
                    throw new a("Expected a value but was " + j0() + " at path " + m());
                }
                this.f4178C = 0;
            }
            i10++;
            this.f4178C = 0;
        } while (i10 != 0);
        int[] iArr = this.f4155w;
        int i11 = this.f4152q;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f4154v[i11 - 1] = "null";
    }

    @Override // J3.c
    public double S() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 16) {
            this.f4178C = 0;
            int[] iArr = this.f4155w;
            int i10 = this.f4152q - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f4179D;
        }
        if (iB1 == 17) {
            this.f4181F = this.f4177B.u(this.f4180E);
        } else if (iB1 == 9) {
            this.f4181F = u1(f4172H);
        } else if (iB1 == 8) {
            this.f4181F = u1(f4171G);
        } else if (iB1 == 10) {
            this.f4181F = w1();
        } else if (iB1 != 11) {
            throw new a("Expected a double but was " + j0() + " at path " + m());
        }
        this.f4178C = 11;
        try {
            double d10 = Double.parseDouble(this.f4181F);
            if (this.f4156x || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f4181F = null;
                this.f4178C = 0;
                int[] iArr2 = this.f4155w;
                int i11 = this.f4152q - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new b("JSON forbids NaN and infinities: " + d10 + " at path " + m());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f4181F + " at path " + m());
        }
    }

    @Override // J3.c
    public int T() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 16) {
            long j10 = this.f4179D;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f4178C = 0;
                int[] iArr = this.f4155w;
                int i11 = this.f4152q - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new a("Expected an int but was " + this.f4179D + " at path " + m());
        }
        if (iB1 == 17) {
            this.f4181F = this.f4177B.u(this.f4180E);
        } else if (iB1 == 9 || iB1 == 8) {
            String strU1 = iB1 == 9 ? u1(f4172H) : u1(f4171G);
            this.f4181F = strU1;
            try {
                int i12 = Integer.parseInt(strU1);
                this.f4178C = 0;
                int[] iArr2 = this.f4155w;
                int i13 = this.f4152q - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iB1 != 11) {
            throw new a("Expected an int but was " + j0() + " at path " + m());
        }
        this.f4178C = 11;
        try {
            double d10 = Double.parseDouble(this.f4181F);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f4181F = null;
                this.f4178C = 0;
                int[] iArr3 = this.f4155w;
                int i15 = this.f4152q - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new a("Expected an int but was " + this.f4181F + " at path " + m());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f4181F + " at path " + m());
        }
    }

    @Override // J3.c
    public String b0() throws EOFException, b {
        String strU1;
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 14) {
            strU1 = w1();
        } else if (iB1 == 13) {
            strU1 = u1(f4172H);
        } else if (iB1 == 12) {
            strU1 = u1(f4171G);
        } else {
            if (iB1 != 15) {
                throw new a("Expected a name but was " + j0() + " at path " + m());
            }
            strU1 = this.f4181F;
        }
        this.f4178C = 0;
        this.f4154v[this.f4152q - 1] = strU1;
        return strU1;
    }

    @Override // J3.c
    public void c() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 3) {
            m0(1);
            this.f4155w[this.f4152q - 1] = 0;
            this.f4178C = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + j0() + " at path " + m());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.f4178C = 0;
        this.f4153u[0] = 8;
        this.f4152q = 1;
        this.f4177B.I();
        this.f4176A.close();
    }

    @Override // J3.c
    public String e0() throws EOFException, b {
        String strU;
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 10) {
            strU = w1();
        } else if (iB1 == 9) {
            strU = u1(f4172H);
        } else if (iB1 == 8) {
            strU = u1(f4171G);
        } else if (iB1 == 11) {
            strU = this.f4181F;
            this.f4181F = null;
        } else if (iB1 == 16) {
            strU = Long.toString(this.f4179D);
        } else {
            if (iB1 != 17) {
                throw new a("Expected a string but was " + j0() + " at path " + m());
            }
            strU = this.f4177B.u(this.f4180E);
        }
        this.f4178C = 0;
        int[] iArr = this.f4155w;
        int i10 = this.f4152q - 1;
        iArr[i10] = iArr[i10] + 1;
        return strU;
    }

    @Override // J3.c
    public c.b j0() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        switch (iB1) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return c.b.BOOLEAN;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return c.b.NULL;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return c.b.STRING;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // J3.c
    public void p() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 == 1) {
            m0(3);
            this.f4178C = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + j0() + " at path " + m());
    }

    @Override // J3.c
    public void t() throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 != 4) {
            throw new a("Expected END_ARRAY but was " + j0() + " at path " + m());
        }
        int i10 = this.f4152q;
        this.f4152q = i10 - 1;
        int[] iArr = this.f4155w;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f4178C = 0;
    }

    public String toString() {
        return "JsonReader(" + this.f4176A + ")";
    }

    @Override // J3.c
    public int v0(c.a aVar) throws EOFException, b {
        int iB1 = this.f4178C;
        if (iB1 == 0) {
            iB1 = b1();
        }
        if (iB1 < 12 || iB1 > 15) {
            return -1;
        }
        if (iB1 == 15) {
            return d1(this.f4181F, aVar);
        }
        int iP1 = this.f4176A.p1(aVar.f4159b);
        if (iP1 != -1) {
            this.f4178C = 0;
            this.f4154v[this.f4152q - 1] = aVar.f4158a[iP1];
            return iP1;
        }
        String str = this.f4154v[this.f4152q - 1];
        String strB0 = b0();
        int iD1 = d1(strB0, aVar);
        if (iD1 == -1) {
            this.f4178C = 15;
            this.f4181F = strB0;
            this.f4154v[this.f4152q - 1] = str;
        }
        return iD1;
    }
}
