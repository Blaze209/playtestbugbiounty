package Ae;

import Fc.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.z;
import p262qc.C3138a;
import p262qc.E;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import ze.AbstractC3378j;
import ze.AbstractC3380l;
import ze.InterfaceC3375g;
import ze.O;
import ze.w;

/* JADX INFO: compiled from: ZipFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001f\u001a\u00020\u001d*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u001d*\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\u0004\u0018\u00010\u0005*\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b&\u0010%\u001a\u0017\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0000¢\u0006\u0004\b,\u0010-\"\u0018\u00101\u001a\u00020.*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lze/C;", "zipPath", "Lze/l;", "fileSystem", "Lkotlin/Function1;", "LAe/i;", "", "predicate", "Lze/O;", "f", "(Lze/C;Lze/l;Lkotlin/jvm/functions/Function1;)Lze/O;", "", "entries", "", "b", "(Ljava/util/List;)Ljava/util/Map;", "Lze/g;", "h", "(Lze/g;)LAe/i;", "LAe/f;", "i", "(Lze/g;)LAe/f;", "regularRecord", "m", "(Lze/g;LAe/f;)LAe/f;", "", "extraSize", "Lkotlin/Function2;", "", "Lqc/E;", "block", "j", "(Lze/g;ILFc/o;)V", "n", "(Lze/g;)V", "centralDirectoryZipEntry", "k", "(Lze/g;LAe/i;)LAe/i;", "l", "filetime", "d", "(J)J", "date", "time", "c", "(II)Ljava/lang/Long;", "", "e", "(I)Ljava/lang/String;", "hex", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class j {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p322uc.a.d(((i) t10).getCanonicalPath(), ((i) t11).getCanonicalPath());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: ZipFiles.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LAe/i;", "it", "", "a", "(LAe/i;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class b extends n implements Function1<i, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f619q = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(i it) {
            l.g(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: ZipFiles.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "headerId", "", "dataSize", "Lqc/E;", "a", "(IJ)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends n implements o<Integer, Long, E> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ C<Long> f620A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ C<Long> f621B;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z f622q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f623u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ B f624v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC3375g f625w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ B f626x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ B f627y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ C<Long> f628z;

        /* JADX INFO: compiled from: ZipFiles.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "attributeId", "", "attributeSize", "Lqc/E;", "a", "(IJ)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends n implements o<Integer, Long, E> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C<Long> f629q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ InterfaceC3375g f630u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ C<Long> f631v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ C<Long> f632w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C<Long> c10, InterfaceC3375g interfaceC3375g, C<Long> c11, C<Long> c12) {
                super(2);
                this.f629q = c10;
                this.f630u = interfaceC3375g;
                this.f631v = c11;
                this.f632w = c12;
            }

            /* JADX WARN: Type inference failed for: r4v12, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r4v6, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r4v9, types: [T, java.lang.Long] */
            public final void a(int i10, long j10) throws IOException {
                if (i10 == 1) {
                    C<Long> c10 = this.f629q;
                    if (c10.f38641q != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (j10 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    c10.f38641q = Long.valueOf(this.f630u.r1());
                    this.f631v.f38641q = Long.valueOf(this.f630u.r1());
                    this.f632w.f38641q = Long.valueOf(this.f630u.r1());
                }
            }

            @Override // Fc.o
            public /* bridge */ /* synthetic */ E invoke(Integer num, Long l10) throws IOException {
                a(num.intValue(), l10.longValue());
                return E.f45250a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z zVar, long j10, B b10, InterfaceC3375g interfaceC3375g, B b11, B b12, C<Long> c10, C<Long> c11, C<Long> c12) {
            super(2);
            this.f622q = zVar;
            this.f623u = j10;
            this.f624v = b10;
            this.f625w = interfaceC3375g;
            this.f626x = b11;
            this.f627y = b12;
            this.f628z = c10;
            this.f620A = c11;
            this.f621B = c12;
        }

        public final void a(int i10, long j10) throws IOException {
            if (i10 != 1) {
                if (i10 != 10) {
                    return;
                }
                if (j10 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                this.f625w.skip(4L);
                InterfaceC3375g interfaceC3375g = this.f625w;
                j.j(interfaceC3375g, (int) (j10 - 4), new a(this.f628z, interfaceC3375g, this.f620A, this.f621B));
                return;
            }
            z zVar = this.f622q;
            if (zVar.f38662q) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            zVar.f38662q = true;
            if (j10 < this.f623u) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            B b10 = this.f624v;
            long jR1 = b10.f38640q;
            if (jR1 == 4294967295L) {
                jR1 = this.f625w.r1();
            }
            b10.f38640q = jR1;
            B b11 = this.f626x;
            b11.f38640q = b11.f38640q == 4294967295L ? this.f625w.r1() : 0L;
            B b12 = this.f627y;
            b12.f38640q = b12.f38640q == 4294967295L ? this.f625w.r1() : 0L;
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ E invoke(Integer num, Long l10) throws IOException {
            a(num.intValue(), l10.longValue());
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: ZipFiles.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "headerId", "", "dataSize", "Lqc/E;", "a", "(IJ)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends n implements o<Integer, Long, E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3375g f633q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ C<Integer> f634u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C<Integer> f635v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ C<Integer> f636w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InterfaceC3375g interfaceC3375g, C<Integer> c10, C<Integer> c11, C<Integer> c12) {
            super(2);
            this.f633q = interfaceC3375g;
            this.f634u = c10;
            this.f635v = c11;
            this.f636w = c12;
        }

        /* JADX WARN: Type inference failed for: r10v11, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r11v4, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r11v7, types: [T, java.lang.Integer] */
        public final void a(int i10, long j10) throws IOException {
            if (i10 == 21589) {
                if (j10 < 1) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                byte b10 = this.f633q.readByte();
                boolean z10 = (b10 & 1) == 1;
                boolean z11 = (b10 & 2) == 2;
                boolean z12 = (b10 & 4) == 4;
                InterfaceC3375g interfaceC3375g = this.f633q;
                long j11 = z10 ? 5L : 1L;
                if (z11) {
                    j11 += 4;
                }
                if (z12) {
                    j11 += 4;
                }
                if (j10 < j11) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                if (z10) {
                    this.f634u.f38641q = Integer.valueOf(interfaceC3375g.c1());
                }
                if (z11) {
                    this.f635v.f38641q = Integer.valueOf(this.f633q.c1());
                }
                if (z12) {
                    this.f636w.f38641q = Integer.valueOf(this.f633q.c1());
                }
            }
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ E invoke(Integer num, Long l10) throws IOException {
            a(num.intValue(), l10.longValue());
            return E.f45250a;
        }
    }

    private static final Map<ze.C, i> b(List<i> list) {
        ze.C cE = ze.C.Companion.e(ze.C.INSTANCE, "/", false, 1, null);
        Map<ze.C, i> mapM = I.m(t.a(cE, new i(cE, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        Iterator it = C3181o.J0(list, new a()).iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            if (mapM.put(iVar.getCanonicalPath(), iVar) == null) {
                while (true) {
                    ze.C cL = iVar.getCanonicalPath().l();
                    if (cL == null) {
                        break;
                    }
                    i iVar2 = mapM.get(cL);
                    if (iVar2 != null) {
                        iVar2.c().add(iVar.getCanonicalPath());
                        break;
                    }
                    i iVar3 = new i(cL, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapM.put(cL, iVar3);
                    iVar3.c().add(iVar.getCanonicalPath());
                    iVar = iVar3;
                    it = it;
                }
            }
        }
        return mapM;
    }

    public static final Long c(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(k.a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    public static final long d(long j10) {
        return (j10 / ((long) 10000)) - 11644473600000L;
    }

    private static final String e(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i10, Zd.a.a(16));
        l.f(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public static final O f(ze.C zipPath, AbstractC3380l fileSystem, Function1<? super i, Boolean> predicate) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        l.g(zipPath, "zipPath");
        l.g(fileSystem, "fileSystem");
        l.g(predicate, "predicate");
        AbstractC3378j abstractC3378jN = fileSystem.n(zipPath);
        try {
            long size = abstractC3378jN.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC3378jN.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                InterfaceC3375g interfaceC3375gD = w.d(abstractC3378jN.b0(size));
                try {
                    if (interfaceC3375gD.c1() == 101010256) {
                        f fVarI = i(interfaceC3375gD);
                        String strU = interfaceC3375gD.u(fVarI.getCommentByteCount());
                        interfaceC3375gD.close();
                        long j10 = size - ((long) 20);
                        Throwable th4 = null;
                        if (j10 > 0) {
                            InterfaceC3375g interfaceC3375gD2 = w.d(abstractC3378jN.b0(j10));
                            try {
                                if (interfaceC3375gD2.c1() == 117853008) {
                                    int iC1 = interfaceC3375gD2.c1();
                                    long jR1 = interfaceC3375gD2.r1();
                                    if (interfaceC3375gD2.c1() != 1 || iC1 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    InterfaceC3375g interfaceC3375gD3 = w.d(abstractC3378jN.b0(jR1));
                                    try {
                                        int iC2 = interfaceC3375gD3.c1();
                                        if (iC2 != 101075792) {
                                            throw new IOException("bad zip: expected " + e(101075792) + " but was " + e(iC2));
                                        }
                                        fVarI = m(interfaceC3375gD3, fVarI);
                                        E e10 = E.f45250a;
                                        if (interfaceC3375gD3 != null) {
                                            try {
                                                interfaceC3375gD3.close();
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                            }
                                        }
                                        th3 = null;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th6) {
                                        if (interfaceC3375gD3 != null) {
                                            try {
                                                interfaceC3375gD3.close();
                                            } catch (Throwable th7) {
                                                try {
                                                    C3138a.a(th6, th7);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    fVarI = fVarI;
                                                    if (interfaceC3375gD2 != null) {
                                                        try {
                                                            interfaceC3375gD2.close();
                                                        } catch (Throwable th9) {
                                                            C3138a.a(th, th9);
                                                        }
                                                    }
                                                    th2 = th;
                                                }
                                            }
                                        }
                                        th3 = th6;
                                        fVarI = fVarI;
                                    }
                                }
                                E e11 = E.f45250a;
                                if (interfaceC3375gD2 != null) {
                                    try {
                                        interfaceC3375gD2.close();
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                }
                                th2 = null;
                            } catch (Throwable th11) {
                                th = th11;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        InterfaceC3375g interfaceC3375gD4 = w.d(abstractC3378jN.b0(fVarI.getCentralDirectoryOffset()));
                        try {
                            long entryCount = fVarI.getEntryCount();
                            for (long j11 = 0; j11 < entryCount; j11++) {
                                i iVarH = h(interfaceC3375gD4);
                                if (iVarH.getOffset() >= fVarI.getCentralDirectoryOffset()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (predicate.invoke(iVarH).booleanValue()) {
                                    arrayList.add(iVarH);
                                }
                            }
                            E e12 = E.f45250a;
                            if (interfaceC3375gD4 != null) {
                                try {
                                    interfaceC3375gD4.close();
                                } catch (Throwable th12) {
                                    th4 = th12;
                                }
                            }
                        } catch (Throwable th13) {
                            th4 = th13;
                            if (interfaceC3375gD4 != null) {
                                try {
                                    interfaceC3375gD4.close();
                                } catch (Throwable th14) {
                                    C3138a.a(th4, th14);
                                }
                            }
                        }
                        if (th4 != null) {
                            throw th4;
                        }
                        O o10 = new O(zipPath, fileSystem, b(arrayList), strU);
                        if (abstractC3378jN != null) {
                            try {
                                abstractC3378jN.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return o10;
                    }
                    interfaceC3375gD.close();
                    size--;
                } catch (Throwable th15) {
                    interfaceC3375gD.close();
                    throw th15;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th16) {
            if (abstractC3378jN == null) {
                throw th16;
            }
            try {
                abstractC3378jN.close();
                throw th16;
            } catch (Throwable th17) {
                C3138a.a(th16, th17);
                throw th16;
            }
        }
    }

    public static /* synthetic */ O g(ze.C c10, AbstractC3380l abstractC3380l, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = b.f619q;
        }
        return f(c10, abstractC3380l, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final i h(InterfaceC3375g interfaceC3375g) throws IOException {
        l.g(interfaceC3375g, "<this>");
        int iC1 = interfaceC3375g.c1();
        if (iC1 != 33639248) {
            throw new IOException("bad zip: expected " + e(33639248) + " but was " + e(iC1));
        }
        interfaceC3375g.skip(4L);
        short sO1 = interfaceC3375g.o1();
        int i10 = sO1 & 65535;
        if ((sO1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        int iO1 = interfaceC3375g.o1() & 65535;
        int iO2 = interfaceC3375g.o1() & 65535;
        int iO3 = interfaceC3375g.o1() & 65535;
        long jC1 = ((long) interfaceC3375g.c1()) & 4294967295L;
        B b10 = new B();
        b10.f38640q = ((long) interfaceC3375g.c1()) & 4294967295L;
        B b11 = new B();
        b11.f38640q = ((long) interfaceC3375g.c1()) & 4294967295L;
        int iO4 = interfaceC3375g.o1() & 65535;
        int iO5 = interfaceC3375g.o1() & 65535;
        int iO6 = interfaceC3375g.o1() & 65535;
        interfaceC3375g.skip(8L);
        B b12 = new B();
        b12.f38640q = ((long) interfaceC3375g.c1()) & 4294967295L;
        String strU = interfaceC3375g.u(iO4);
        if (Zd.l.L(strU, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = b11.f38640q == 4294967295L ? 8 : 0L;
        if (b10.f38640q == 4294967295L) {
            j10 += (long) 8;
        }
        if (b12.f38640q == 4294967295L) {
            j10 += (long) 8;
        }
        long j11 = j10;
        C c10 = new C();
        C c11 = new C();
        C c12 = new C();
        z zVar = new z();
        j(interfaceC3375g, iO5, new c(zVar, j11, b11, interfaceC3375g, b10, b12, c10, c11, c12));
        if (j11 <= 0 || zVar.f38662q) {
            return new i(ze.C.Companion.e(ze.C.INSTANCE, "/", false, 1, null).n(strU), Zd.l.s(strU, "/", false, 2, null), interfaceC3375g.u(iO6), jC1, b10.f38640q, b11.f38640q, iO1, b12.f38640q, iO3, iO2, (Long) c10.f38641q, (Long) c11.f38641q, (Long) c12.f38641q, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    private static final f i(InterfaceC3375g interfaceC3375g) throws IOException {
        int iO1 = interfaceC3375g.o1() & 65535;
        int iO2 = interfaceC3375g.o1() & 65535;
        long jO1 = interfaceC3375g.o1() & 65535;
        if (jO1 != (interfaceC3375g.o1() & 65535) || iO1 != 0 || iO2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC3375g.skip(4L);
        return new f(jO1, 4294967295L & ((long) interfaceC3375g.c1()), interfaceC3375g.o1() & 65535);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(InterfaceC3375g interfaceC3375g, int i10, o<? super Integer, ? super Long, E> oVar) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iO1 = interfaceC3375g.o1() & 65535;
            long jO1 = ((long) interfaceC3375g.o1()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jO1) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            interfaceC3375g.A1(jO1);
            long size = interfaceC3375g.e().getSize();
            oVar.invoke(Integer.valueOf(iO1), Long.valueOf(jO1));
            long size2 = (interfaceC3375g.e().getSize() + jO1) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iO1);
            }
            if (size2 > 0) {
                interfaceC3375g.e().skip(size2);
            }
            j10 = j11 - jO1;
        }
    }

    public static final i k(InterfaceC3375g interfaceC3375g, i centralDirectoryZipEntry) throws IOException {
        l.g(interfaceC3375g, "<this>");
        l.g(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        i iVarL = l(interfaceC3375g, centralDirectoryZipEntry);
        l.d(iVarL);
        return iVarL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final i l(InterfaceC3375g interfaceC3375g, i iVar) throws IOException {
        int iC1 = interfaceC3375g.c1();
        if (iC1 != 67324752) {
            throw new IOException("bad zip: expected " + e(67324752) + " but was " + e(iC1));
        }
        interfaceC3375g.skip(2L);
        short sO1 = interfaceC3375g.o1();
        int i10 = sO1 & 65535;
        if ((sO1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        interfaceC3375g.skip(18L);
        long jO1 = ((long) interfaceC3375g.o1()) & 65535;
        int iO1 = interfaceC3375g.o1() & 65535;
        interfaceC3375g.skip(jO1);
        if (iVar == null) {
            interfaceC3375g.skip(iO1);
            return null;
        }
        C c10 = new C();
        C c11 = new C();
        C c12 = new C();
        j(interfaceC3375g, iO1, new d(interfaceC3375g, c10, c11, c12));
        return iVar.a((Integer) c10.f38641q, (Integer) c11.f38641q, (Integer) c12.f38641q);
    }

    private static final f m(InterfaceC3375g interfaceC3375g, f fVar) throws IOException {
        interfaceC3375g.skip(12L);
        int iC1 = interfaceC3375g.c1();
        int iC2 = interfaceC3375g.c1();
        long jR1 = interfaceC3375g.r1();
        if (jR1 != interfaceC3375g.r1() || iC1 != 0 || iC2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC3375g.skip(8L);
        return new f(jR1, interfaceC3375g.r1(), fVar.getCommentByteCount());
    }

    public static final void n(InterfaceC3375g interfaceC3375g) throws IOException {
        l.g(interfaceC3375g, "<this>");
        l(interfaceC3375g, null);
    }
}
