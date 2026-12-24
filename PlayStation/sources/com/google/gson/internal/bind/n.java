package com.google.gson.internal.bind;

import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: TypeAdapters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final com.google.gson.y<BigInteger> f29005A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final com.google.gson.y<p379y9.g> f29006B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final com.google.gson.z f29007C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final com.google.gson.y<StringBuilder> f29008D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final com.google.gson.z f29009E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final com.google.gson.y<StringBuffer> f29010F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final com.google.gson.z f29011G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final com.google.gson.y<URL> f29012H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final com.google.gson.z f29013I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final com.google.gson.y<URI> f29014J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final com.google.gson.z f29015K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final com.google.gson.y<InetAddress> f29016L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final com.google.gson.z f29017M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final com.google.gson.y<UUID> f29018N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final com.google.gson.z f29019O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final com.google.gson.y<Currency> f29020P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final com.google.gson.z f29021Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final com.google.gson.y<Calendar> f29022R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final com.google.gson.z f29023S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final com.google.gson.y<Locale> f29024T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final com.google.gson.z f29025U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final com.google.gson.y<com.google.gson.k> f29026V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final com.google.gson.z f29027W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final com.google.gson.z f29028X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.y<Class> f29029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.z f29030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.y<BitSet> f29031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.z f29032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.y<Boolean> f29033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.y<Boolean> f29034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.z f29035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.y<Number> f29036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.z f29037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.gson.y<Number> f29038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.gson.z f29039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.y<Number> f29040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.gson.z f29041m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.gson.y<AtomicInteger> f29042n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.gson.z f29043o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.y<AtomicBoolean> f29044p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.z f29045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.y<AtomicIntegerArray> f29046r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.z f29047s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.gson.y<Number> f29048t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.gson.y<Number> f29049u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.gson.y<Number> f29050v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.y<Character> f29051w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.gson.z f29052x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.gson.y<String> f29053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.gson.y<BigDecimal> f29054z;

    /* JADX INFO: compiled from: TypeAdapters.java */
    class A extends com.google.gson.y<Boolean> {
        A() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(B9.a aVar) throws IOException {
            B9.b bVarJ1 = aVar.J1();
            if (bVarJ1 != B9.b.NULL) {
                return bVarJ1 == B9.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.u1())) : Boolean.valueOf(aVar.L0());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Boolean bool) throws IOException {
            cVar.J1(bool);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static /* synthetic */ class B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f29055a;

        static {
            int[] iArr = new int[B9.b.values().length];
            f29055a = iArr;
            try {
                iArr[B9.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29055a[B9.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29055a[B9.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29055a[B9.b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29055a[B9.b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29055a[B9.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class C extends com.google.gson.y<Boolean> {
        C() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return Boolean.valueOf(aVar.u1());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Boolean bool) throws IOException {
            cVar.L1(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class D extends com.google.gson.y<Number> {
        D() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            try {
                int iV0 = aVar.V0();
                if (iV0 <= 255 && iV0 >= -128) {
                    return Byte.valueOf((byte) iV0);
                }
                throw new com.google.gson.s("Lossy conversion from " + iV0 + " to byte; at path " + aVar.e0());
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
            } else {
                cVar.w1(number.byteValue());
            }
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class E extends com.google.gson.y<Number> {
        E() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            try {
                int iV0 = aVar.V0();
                if (iV0 <= 65535 && iV0 >= -32768) {
                    return Short.valueOf((short) iV0);
                }
                throw new com.google.gson.s("Lossy conversion from " + iV0 + " to short; at path " + aVar.e0());
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
            } else {
                cVar.w1(number.shortValue());
            }
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class F extends com.google.gson.y<Number> {
        F() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            try {
                return Integer.valueOf(aVar.V0());
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
            } else {
                cVar.w1(number.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class G extends com.google.gson.y<AtomicInteger> {
        G() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(B9.a aVar) {
            try {
                return new AtomicInteger(aVar.V0());
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.w1(atomicInteger.get());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class H extends com.google.gson.y<AtomicBoolean> {
        H() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(B9.a aVar) {
            return new AtomicBoolean(aVar.L0());
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.M1(atomicBoolean.get());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    private static final class I<T extends Enum<T>> extends com.google.gson.y<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, T> f29056a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, T> f29057b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<T, String> f29058c = new HashMap();

        /* JADX INFO: compiled from: TypeAdapters.java */
        class a implements PrivilegedAction<Field[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f29059a;

            a(Class cls) {
                this.f29059a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() {
                Field[] declaredFields = this.f29059a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public I(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r10 = (Enum) field.get(null);
                    String strName = r10.name();
                    String string = r10.toString();
                    p364x9.c cVar = (p364x9.c) field.getAnnotation(p364x9.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.f29056a.put(str, (T) r10);
                        }
                    }
                    this.f29056a.put(strName, (T) r10);
                    this.f29057b.put(string, (T) r10);
                    this.f29058c.put((T) r10, strName);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            String strU1 = aVar.u1();
            T t10 = this.f29056a.get(strU1);
            return t10 == null ? this.f29057b.get(strU1) : t10;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, T t10) throws IOException {
            cVar.L1(t10 == null ? null : this.f29058c.get(t10));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2072a extends com.google.gson.y<AtomicIntegerArray> {
        C2072a() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(B9.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.c();
            while (aVar.j0()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.V0()));
                } catch (NumberFormatException e10) {
                    throw new com.google.gson.s(e10);
                }
            }
            aVar.I();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.p();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.w1(atomicIntegerArray.get(i10));
            }
            cVar.D();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2073b extends com.google.gson.y<Number> {
        C2073b() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            try {
                return Long.valueOf(aVar.Y0());
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
            } else {
                cVar.w1(number.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2074c extends com.google.gson.y<Number> {
        C2074c() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return Float.valueOf((float) aVar.T0());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            cVar.K1(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2075d extends com.google.gson.y<Number> {
        C2075d() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return Double.valueOf(aVar.T0());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.v0();
            } else {
                cVar.u1(number.doubleValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2076e extends com.google.gson.y<Character> {
        C2076e() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            String strU1 = aVar.u1();
            if (strU1.length() == 1) {
                return Character.valueOf(strU1.charAt(0));
            }
            throw new com.google.gson.s("Expecting character, got: " + strU1 + "; at " + aVar.e0());
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Character ch) throws IOException {
            cVar.L1(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2077f extends com.google.gson.y<String> {
        C2077f() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(B9.a aVar) throws IOException {
            B9.b bVarJ1 = aVar.J1();
            if (bVarJ1 != B9.b.NULL) {
                return bVarJ1 == B9.b.BOOLEAN ? Boolean.toString(aVar.L0()) : aVar.u1();
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, String str) throws IOException {
            cVar.L1(str);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2078g extends com.google.gson.y<BigDecimal> {
        C2078g() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            String strU1 = aVar.u1();
            try {
                return p379y9.i.b(strU1);
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s("Failed parsing '" + strU1 + "' as BigDecimal; at path " + aVar.e0(), e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.K1(bigDecimal);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2079h extends com.google.gson.y<BigInteger> {
        C2079h() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            String strU1 = aVar.u1();
            try {
                return p379y9.i.c(strU1);
            } catch (NumberFormatException e10) {
                throw new com.google.gson.s("Failed parsing '" + strU1 + "' as BigInteger; at path " + aVar.e0(), e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, BigInteger bigInteger) throws IOException {
            cVar.K1(bigInteger);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C2080i extends com.google.gson.y<p379y9.g> {
        C2080i() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p379y9.g b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return new p379y9.g(aVar.u1());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, p379y9.g gVar) throws IOException {
            cVar.K1(gVar);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class j extends com.google.gson.y<StringBuilder> {
        j() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return new StringBuilder(aVar.u1());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, StringBuilder sb2) throws IOException {
            cVar.L1(sb2 == null ? null : sb2.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class k extends com.google.gson.y<Class> {
        k() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(B9.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee " + p379y9.o.a("java-lang-class-unsupported"));
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?\nSee " + p379y9.o.a("java-lang-class-unsupported"));
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class l extends com.google.gson.y<StringBuffer> {
        l() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return new StringBuffer(aVar.u1());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.L1(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class m extends com.google.gson.y<URL> {
        m() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            String strU1 = aVar.u1();
            if (strU1.equals("null")) {
                return null;
            }
            return new URL(strU1);
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, URL url) throws IOException {
            cVar.L1(url == null ? null : url.toExternalForm());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.n$n, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TypeAdapters.java */
    class C0347n extends com.google.gson.y<URI> {
        C0347n() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            try {
                String strU1 = aVar.u1();
                if (strU1.equals("null")) {
                    return null;
                }
                return new URI(strU1);
            } catch (URISyntaxException e10) {
                throw new com.google.gson.l(e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, URI uri) throws IOException {
            cVar.L1(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class o extends com.google.gson.y<InetAddress> {
        o() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return InetAddress.getByName(aVar.u1());
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, InetAddress inetAddress) throws IOException {
            cVar.L1(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class p extends com.google.gson.y<UUID> {
        p() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            String strU1 = aVar.u1();
            try {
                return UUID.fromString(strU1);
            } catch (IllegalArgumentException e10) {
                throw new com.google.gson.s("Failed parsing '" + strU1 + "' as UUID; at path " + aVar.e0(), e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, UUID uuid) throws IOException {
            cVar.L1(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class q extends com.google.gson.y<Currency> {
        q() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(B9.a aVar) throws IOException {
            String strU1 = aVar.u1();
            try {
                return Currency.getInstance(strU1);
            } catch (IllegalArgumentException e10) {
                throw new com.google.gson.s("Failed parsing '" + strU1 + "' as Currency; at path " + aVar.e0(), e10);
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Currency currency) throws IOException {
            cVar.L1(currency.getCurrencyCode());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class r extends com.google.gson.y<Calendar> {
        r() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            aVar.p();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (aVar.J1() != B9.b.END_OBJECT) {
                String strB1 = aVar.b1();
                int iV0 = aVar.V0();
                strB1.hashCode();
                switch (strB1) {
                    case "dayOfMonth":
                        i12 = iV0;
                        break;
                    case "minute":
                        i14 = iV0;
                        break;
                    case "second":
                        i15 = iV0;
                        break;
                    case "year":
                        i10 = iV0;
                        break;
                    case "month":
                        i11 = iV0;
                        break;
                    case "hourOfDay":
                        i13 = iV0;
                        break;
                }
            }
            aVar.S();
            return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.v0();
                return;
            }
            cVar.t();
            cVar.j0("year");
            cVar.w1(calendar.get(1));
            cVar.j0("month");
            cVar.w1(calendar.get(2));
            cVar.j0("dayOfMonth");
            cVar.w1(calendar.get(5));
            cVar.j0("hourOfDay");
            cVar.w1(calendar.get(11));
            cVar.j0("minute");
            cVar.w1(calendar.get(12));
            cVar.j0("second");
            cVar.w1(calendar.get(13));
            cVar.I();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class s extends com.google.gson.y<Locale> {
        s() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.u1(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Locale locale) throws IOException {
            cVar.L1(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class t extends com.google.gson.y<com.google.gson.k> {
        t() {
        }

        private com.google.gson.k f(B9.a aVar, B9.b bVar) throws IOException {
            int i10 = B.f29055a[bVar.ordinal()];
            if (i10 == 1) {
                return new com.google.gson.p(new p379y9.g(aVar.u1()));
            }
            if (i10 == 2) {
                return new com.google.gson.p(aVar.u1());
            }
            if (i10 == 3) {
                return new com.google.gson.p(Boolean.valueOf(aVar.L0()));
            }
            if (i10 == 6) {
                aVar.n1();
                return com.google.gson.m.f29085q;
            }
            throw new IllegalStateException("Unexpected token: " + bVar);
        }

        private com.google.gson.k g(B9.a aVar, B9.b bVar) throws IOException {
            int i10 = B.f29055a[bVar.ordinal()];
            if (i10 == 4) {
                aVar.c();
                return new com.google.gson.h();
            }
            if (i10 != 5) {
                return null;
            }
            aVar.p();
            return new com.google.gson.n();
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.gson.k b(B9.a aVar) throws IOException {
            if (aVar instanceof e) {
                return ((e) aVar).X1();
            }
            B9.b bVarJ1 = aVar.J1();
            com.google.gson.k kVarG = g(aVar, bVarJ1);
            if (kVarG == null) {
                return f(aVar, bVarJ1);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.j0()) {
                    String strB1 = kVarG instanceof com.google.gson.n ? aVar.b1() : null;
                    B9.b bVarJ2 = aVar.J1();
                    com.google.gson.k kVarG2 = g(aVar, bVarJ2);
                    boolean z10 = kVarG2 != null;
                    if (kVarG2 == null) {
                        kVarG2 = f(aVar, bVarJ2);
                    }
                    if (kVarG instanceof com.google.gson.h) {
                        ((com.google.gson.h) kVarG).q(kVarG2);
                    } else {
                        ((com.google.gson.n) kVarG).q(strB1, kVarG2);
                    }
                    if (z10) {
                        arrayDeque.addLast(kVarG);
                        kVarG = kVarG2;
                    }
                } else {
                    if (kVarG instanceof com.google.gson.h) {
                        aVar.I();
                    } else {
                        aVar.S();
                    }
                    if (arrayDeque.isEmpty()) {
                        return kVarG;
                    }
                    kVarG = (com.google.gson.k) arrayDeque.removeLast();
                }
            }
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, com.google.gson.k kVar) throws IOException {
            if (kVar == null || kVar.n()) {
                cVar.v0();
                return;
            }
            if (kVar.p()) {
                com.google.gson.p pVarF = kVar.f();
                if (pVarF.A()) {
                    cVar.K1(pVarF.w());
                    return;
                } else if (pVarF.y()) {
                    cVar.M1(pVarF.s());
                    return;
                } else {
                    cVar.L1(pVarF.x());
                    return;
                }
            }
            if (kVar.m()) {
                cVar.p();
                Iterator<com.google.gson.k> it = kVar.b().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.D();
                return;
            }
            if (!kVar.o()) {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
            cVar.t();
            for (Map.Entry<String, com.google.gson.k> entry : kVar.c().r()) {
                cVar.j0(entry.getKey());
                d(cVar, entry.getValue());
            }
            cVar.I();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class u implements com.google.gson.z {
        u() {
        }

        @Override // com.google.gson.z
        public <T> com.google.gson.y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new I(rawType);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class v extends com.google.gson.y<BitSet> {
        v() {
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(B9.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.c();
            B9.b bVarJ1 = aVar.J1();
            int i10 = 0;
            while (bVarJ1 != B9.b.END_ARRAY) {
                int i11 = B.f29055a[bVarJ1.ordinal()];
                boolean zL0 = true;
                if (i11 == 1 || i11 == 2) {
                    int iV0 = aVar.V0();
                    if (iV0 == 0) {
                        zL0 = false;
                    } else if (iV0 != 1) {
                        throw new com.google.gson.s("Invalid bitset value " + iV0 + ", expected 0 or 1; at path " + aVar.e0());
                    }
                } else {
                    if (i11 != 3) {
                        throw new com.google.gson.s("Invalid bitset value type: " + bVarJ1 + "; at path " + aVar.m());
                    }
                    zL0 = aVar.L0();
                }
                if (zL0) {
                    bitSet.set(i10);
                }
                i10++;
                bVarJ1 = aVar.J1();
            }
            aVar.I();
            return bitSet;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, BitSet bitSet) throws IOException {
            cVar.p();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.w1(bitSet.get(i10) ? 1L : 0L);
            }
            cVar.D();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class w implements com.google.gson.z {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Class f29061q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ com.google.gson.y f29062u;

        w(Class cls, com.google.gson.y yVar) {
            this.f29061q = cls;
            this.f29062u = yVar;
        }

        @Override // com.google.gson.z
        public <T> com.google.gson.y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == this.f29061q) {
                return this.f29062u;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f29061q.getName() + ",adapter=" + this.f29062u + "]";
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class x implements com.google.gson.z {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Class f29063q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Class f29064u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ com.google.gson.y f29065v;

        x(Class cls, Class cls2, com.google.gson.y yVar) {
            this.f29063q = cls;
            this.f29064u = cls2;
            this.f29065v = yVar;
        }

        @Override // com.google.gson.z
        public <T> com.google.gson.y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType == this.f29063q || rawType == this.f29064u) {
                return this.f29065v;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f29064u.getName() + "+" + this.f29063q.getName() + ",adapter=" + this.f29065v + "]";
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class y implements com.google.gson.z {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Class f29066q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Class f29067u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ com.google.gson.y f29068v;

        y(Class cls, Class cls2, com.google.gson.y yVar) {
            this.f29066q = cls;
            this.f29067u = cls2;
            this.f29068v = yVar;
        }

        @Override // com.google.gson.z
        public <T> com.google.gson.y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType == this.f29066q || rawType == this.f29067u) {
                return this.f29068v;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f29066q.getName() + "+" + this.f29067u.getName() + ",adapter=" + this.f29068v + "]";
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    class z implements com.google.gson.z {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Class f29069q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ com.google.gson.y f29070u;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* JADX INFO: compiled from: TypeAdapters.java */
        class a<T1> extends com.google.gson.y<T1> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f29071a;

            a(Class cls) {
                this.f29071a = cls;
            }

            @Override // com.google.gson.y
            public T1 b(B9.a aVar) {
                T1 t10 = (T1) z.this.f29070u.b(aVar);
                if (t10 == null || this.f29071a.isInstance(t10)) {
                    return t10;
                }
                throw new com.google.gson.s("Expected a " + this.f29071a.getName() + " but was " + t10.getClass().getName() + "; at path " + aVar.e0());
            }

            @Override // com.google.gson.y
            public void d(B9.c cVar, T1 t10) {
                z.this.f29070u.d(cVar, t10);
            }
        }

        z(Class cls, com.google.gson.y yVar) {
            this.f29069q = cls;
            this.f29070u = yVar;
        }

        @Override // com.google.gson.z
        public <T2> com.google.gson.y<T2> a(com.google.gson.f fVar, com.google.gson.reflect.a<T2> aVar) {
            Class<? super T2> rawType = aVar.getRawType();
            if (this.f29069q.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f29069q.getName() + ",adapter=" + this.f29070u + "]";
        }
    }

    static {
        com.google.gson.y<Class> yVarA = new k().a();
        f29029a = yVarA;
        f29030b = a(Class.class, yVarA);
        com.google.gson.y<BitSet> yVarA2 = new v().a();
        f29031c = yVarA2;
        f29032d = a(BitSet.class, yVarA2);
        A a10 = new A();
        f29033e = a10;
        f29034f = new C();
        f29035g = b(Boolean.TYPE, Boolean.class, a10);
        D d10 = new D();
        f29036h = d10;
        f29037i = b(Byte.TYPE, Byte.class, d10);
        E e10 = new E();
        f29038j = e10;
        f29039k = b(Short.TYPE, Short.class, e10);
        F f10 = new F();
        f29040l = f10;
        f29041m = b(Integer.TYPE, Integer.class, f10);
        com.google.gson.y<AtomicInteger> yVarA3 = new G().a();
        f29042n = yVarA3;
        f29043o = a(AtomicInteger.class, yVarA3);
        com.google.gson.y<AtomicBoolean> yVarA4 = new H().a();
        f29044p = yVarA4;
        f29045q = a(AtomicBoolean.class, yVarA4);
        com.google.gson.y<AtomicIntegerArray> yVarA5 = new C2072a().a();
        f29046r = yVarA5;
        f29047s = a(AtomicIntegerArray.class, yVarA5);
        f29048t = new C2073b();
        f29049u = new C2074c();
        f29050v = new C2075d();
        C2076e c2076e = new C2076e();
        f29051w = c2076e;
        f29052x = b(Character.TYPE, Character.class, c2076e);
        C2077f c2077f = new C2077f();
        f29053y = c2077f;
        f29054z = new C2078g();
        f29005A = new C2079h();
        f29006B = new C2080i();
        f29007C = a(String.class, c2077f);
        j jVar = new j();
        f29008D = jVar;
        f29009E = a(StringBuilder.class, jVar);
        l lVar = new l();
        f29010F = lVar;
        f29011G = a(StringBuffer.class, lVar);
        m mVar = new m();
        f29012H = mVar;
        f29013I = a(URL.class, mVar);
        C0347n c0347n = new C0347n();
        f29014J = c0347n;
        f29015K = a(URI.class, c0347n);
        o oVar = new o();
        f29016L = oVar;
        f29017M = d(InetAddress.class, oVar);
        p pVar = new p();
        f29018N = pVar;
        f29019O = a(UUID.class, pVar);
        com.google.gson.y<Currency> yVarA6 = new q().a();
        f29020P = yVarA6;
        f29021Q = a(Currency.class, yVarA6);
        r rVar = new r();
        f29022R = rVar;
        f29023S = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        f29024T = sVar;
        f29025U = a(Locale.class, sVar);
        t tVar = new t();
        f29026V = tVar;
        f29027W = d(com.google.gson.k.class, tVar);
        f29028X = new u();
    }

    public static <TT> com.google.gson.z a(Class<TT> cls, com.google.gson.y<TT> yVar) {
        return new w(cls, yVar);
    }

    public static <TT> com.google.gson.z b(Class<TT> cls, Class<TT> cls2, com.google.gson.y<? super TT> yVar) {
        return new x(cls, cls2, yVar);
    }

    public static <TT> com.google.gson.z c(Class<TT> cls, Class<? extends TT> cls2, com.google.gson.y<? super TT> yVar) {
        return new y(cls, cls2, yVar);
    }

    public static <T1> com.google.gson.z d(Class<T1> cls, com.google.gson.y<T1> yVar) {
        return new z(cls, yVar);
    }
}
