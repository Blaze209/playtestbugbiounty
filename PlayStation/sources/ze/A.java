package ze;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.AbstractC3169c;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u001bB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lze/A;", "Lrc/c;", "Lze/h;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([Lze/h;[I)V", "", "index", "m", "(I)Lze/h;", "u", "[Lze/h;", "n", "()[Lze/h;", "v", "[I", "o", "()[I", "b", "()I", "size", "w", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class A extends AbstractC3169c<C3376h> implements RandomAccess {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final C3376h[] byteStrings;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int[] trie;

    /* JADX INFO: renamed from: ze.A$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Options.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lze/A$a;", "", "<init>", "()V", "", "nodeOffset", "Lze/e;", "node", "", "byteStringOffset", "", "Lze/h;", "byteStrings", "fromIndex", "toIndex", "indexes", "Lqc/E;", "a", "(JLze/e;ILjava/util/List;IILjava/util/List;)V", "", "Lze/A;", "d", "([Lze/h;)Lze/A;", "c", "(Lze/e;)J", "intCount", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long nodeOffset, C3373e node, int byteStringOffset, List<? extends C3376h> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) {
            int i10;
            int i11;
            int i12;
            int i13 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i14 = fromIndex; i14 < toIndex; i14++) {
                if (byteStrings.get(i14).I() < i13) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C3376h c3376h = byteStrings.get(fromIndex);
            C3376h c3376h2 = byteStrings.get(toIndex - 1);
            int i15 = -1;
            if (i13 == c3376h.I()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i16 = fromIndex + 1;
                C3376h c3376h3 = byteStrings.get(i16);
                i10 = i16;
                i11 = iIntValue;
                c3376h = c3376h3;
            } else {
                i10 = fromIndex;
                i11 = -1;
            }
            if (c3376h.k(i13) == c3376h2.k(i13)) {
                int iMin = Math.min(c3376h.I(), c3376h2.I());
                int i17 = 0;
                for (int i18 = i13; i18 < iMin && c3376h.k(i18) == c3376h2.k(i18); i18++) {
                    i17++;
                }
                long jC = nodeOffset + c(node) + ((long) 2) + ((long) i17) + 1;
                node.Q(-i17);
                node.Q(i11);
                int i19 = i17 + i13;
                while (i13 < i19) {
                    node.Q(c3376h.k(i13) & 255);
                    i13++;
                }
                if (i10 + 1 == toIndex) {
                    if (i19 != byteStrings.get(i10).I()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.Q(indexes.get(i10).intValue());
                    return;
                } else {
                    C3373e c3373e = new C3373e();
                    node.Q(((int) (c(c3373e) + jC)) * (-1));
                    a(jC, c3373e, i19, byteStrings, i10, toIndex, indexes);
                    node.v1(c3373e);
                    return;
                }
            }
            int i20 = 1;
            for (int i21 = i10 + 1; i21 < toIndex; i21++) {
                if (byteStrings.get(i21 - 1).k(i13) != byteStrings.get(i21).k(i13)) {
                    i20++;
                }
            }
            long jC2 = nodeOffset + c(node) + ((long) 2) + ((long) (i20 * 2));
            node.Q(i20);
            node.Q(i11);
            for (int i22 = i10; i22 < toIndex; i22++) {
                byte bK = byteStrings.get(i22).k(i13);
                if (i22 == i10 || bK != byteStrings.get(i22 - 1).k(i13)) {
                    node.Q(bK & 255);
                }
            }
            C3373e c3373e2 = new C3373e();
            while (i10 < toIndex) {
                byte bK2 = byteStrings.get(i10).k(i13);
                int i23 = i10 + 1;
                int i24 = i23;
                while (true) {
                    if (i24 >= toIndex) {
                        i12 = toIndex;
                        break;
                    } else {
                        if (bK2 != byteStrings.get(i24).k(i13)) {
                            i12 = i24;
                            break;
                        }
                        i24++;
                    }
                }
                if (i23 == i12 && i13 + 1 == byteStrings.get(i10).I()) {
                    node.Q(indexes.get(i10).intValue());
                } else {
                    node.Q(((int) (jC2 + c(c3373e2))) * i15);
                    a(jC2, c3373e2, i13 + 1, byteStrings, i10, i12, indexes);
                }
                c3373e2 = c3373e2;
                i10 = i12;
                i15 = -1;
            }
            node.v1(c3373e2);
        }

        static /* synthetic */ void b(Companion companion, long j10, C3373e c3373e, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            companion.a((i13 & 1) != 0 ? 0L : j10, c3373e, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(C3373e c3373e) {
            return c3373e.getSize() / ((long) 4);
        }

        public final A d(C3376h... byteStrings) {
            kotlin.jvm.internal.l.g(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new A(new C3376h[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listZ0 = C3175i.z0(byteStrings);
            C3181o.z(listZ0);
            int size = listZ0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(C3181o.k(listZ0, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((C3376h) listZ0.get(0)).I() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listZ0.size()) {
                C3376h c3376h = (C3376h) listZ0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listZ0.size()) {
                    C3376h c3376h2 = (C3376h) listZ0.get(i15);
                    if (!c3376h2.J(c3376h)) {
                        break;
                    }
                    if (c3376h2.I() == c3376h.I()) {
                        throw new IllegalArgumentException(("duplicate option: " + c3376h2).toString());
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        listZ0.remove(i15);
                        arrayList.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C3373e c3373e = new C3373e();
            b(this, 0L, c3373e, 0, listZ0, 0, 0, arrayList, 53, null);
            int iC = (int) c(c3373e);
            int[] iArr = new int[iC];
            for (int i16 = 0; i16 < iC; i16++) {
                iArr[i16] = c3373e.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            return new A((C3376h[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    public /* synthetic */ A(C3376h[] c3376hArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3376hArr, iArr);
    }

    public static final A r(C3376h... c3376hArr) {
        return INSTANCE.d(c3376hArr);
    }

    @Override // p277rc.AbstractC3167a
    /* JADX INFO: renamed from: b */
    public int get_size() {
        return this.byteStrings.length;
    }

    public /* bridge */ boolean c(C3376h c3376h) {
        return super.contains(c3376h);
    }

    @Override // p277rc.AbstractC3167a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C3376h) {
            return c((C3376h) obj);
        }
        return false;
    }

    @Override // p277rc.AbstractC3169c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C3376h) {
            return p((C3376h) obj);
        }
        return -1;
    }

    @Override // p277rc.AbstractC3169c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C3376h) {
            return q((C3376h) obj);
        }
        return -1;
    }

    @Override // p277rc.AbstractC3169c, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3376h get(int index) {
        return this.byteStrings[index];
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final C3376h[] getByteStrings() {
        return this.byteStrings;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    public /* bridge */ int p(C3376h c3376h) {
        return super.indexOf(c3376h);
    }

    public /* bridge */ int q(C3376h c3376h) {
        return super.lastIndexOf(c3376h);
    }

    private A(C3376h[] c3376hArr, int[] iArr) {
        this.byteStrings = c3376hArr;
        this.trie = iArr;
    }
}
