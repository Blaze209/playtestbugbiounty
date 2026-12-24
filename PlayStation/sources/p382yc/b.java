package p382yc;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.l;
import p277rc.AbstractC3169c;
import p277rc.C3175i;

/* JADX INFO: compiled from: EnumEntries.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0003\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lyc/b;", "", "T", "Lkotlin/enums/EnumEntries;", "Lrc/c;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "entries", "<init>", "([Ljava/lang/Enum;)V", "", "index", "m", "(I)Ljava/lang/Enum;", "element", "", "c", "(Ljava/lang/Enum;)Z", "n", "(Ljava/lang/Enum;)I", "o", "u", "[Ljava/lang/Enum;", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class b<T extends Enum<T>> extends AbstractC3169c<T> implements EnumEntries<T>, Serializable {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final T[] entries;

    public b(T[] entries) {
        l.g(entries, "entries");
        this.entries = entries;
    }

    @Override // p277rc.AbstractC3167a
    /* JADX INFO: renamed from: b */
    public int get_size() {
        return this.entries.length;
    }

    public boolean c(T element) {
        l.g(element, "element");
        return ((Enum) C3175i.K(this.entries, element.ordinal())) == element;
    }

    @Override // p277rc.AbstractC3167a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return c((Enum) obj);
        }
        return false;
    }

    @Override // p277rc.AbstractC3169c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return n((Enum) obj);
        }
        return -1;
    }

    @Override // p277rc.AbstractC3169c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return o((Enum) obj);
        }
        return -1;
    }

    @Override // p277rc.AbstractC3169c, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public T get(int index) {
        AbstractC3169c.INSTANCE.b(index, this.entries.length);
        return this.entries[index];
    }

    public int n(T element) {
        l.g(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) C3175i.K(this.entries, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    public int o(T element) {
        l.g(element, "element");
        return indexOf(element);
    }
}
