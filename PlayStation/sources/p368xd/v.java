package p368xd;

import java.util.ArrayList;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum v {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);


    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f49748M = p382yc.a.a(b());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f49749u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Set<v> f49750v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Set<v> f49751w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f49755q;

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        v[] vVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (v vVar : vVarArrValues) {
            if (vVar.f49755q) {
                arrayList.add(vVar);
            }
        }
        f49750v = C3181o.T0(arrayList);
        f49751w = C3175i.C0(values());
    }

    v(boolean z10) {
        this.f49755q = z10;
    }
}
