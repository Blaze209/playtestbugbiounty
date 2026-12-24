package com.brentvatne.exoplayer;

import O3.CMCDProps;
import T8.C1094z;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CMCDConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0015\u001a\u00020\u00102\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00170\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/brentvatne/exoplayer/d;", "", "LO3/d;", "props", "<init>", "(LO3/d;)V", "LZ0/A;", "mediaItem", "LC1/e;", "e", "(LZ0/A;)LC1/e;", "", "mode", "g", "(I)I", "LT8/z;", "", "d", "()LT8/z;", "LT8/z$a;", "builder", "key", "", "Lqc/n;", "dataList", "Lqc/E;", "c", "(LT8/z$a;Ljava/lang/String;Ljava/util/List;)V", "value", "f", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;", "LC1/e$a;", "h", "()LC1/e$a;", "a", "LO3/d;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1848d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CMCDProps props;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.d$a */
    /* JADX INFO: compiled from: CMCDConfig.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/brentvatne/exoplayer/d$a", "LC1/e$b;", "LT8/z;", "", "c", "()LT8/z;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements C1.e.b {
        a() {
        }

        @Override // C1.e.b
        public C1094z<String, String> c() {
            return C1848d.this.d();
        }
    }

    public C1848d(CMCDProps props) {
        kotlin.jvm.internal.l.g(props, "props");
        this.props = props;
    }

    private final void c(C1094z.a<String, String> builder, String key, List<? extends p262qc.n<String, ? extends Object>> dataList) {
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            p262qc.n nVar = (p262qc.n) it.next();
            builder.f(key, f((String) nVar.a(), nVar.b()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1094z<String, String> d() {
        C1094z.a<String, String> aVarU = C1094z.u();
        kotlin.jvm.internal.l.d(aVarU);
        c(aVarU, "CMCD-Object", this.props.a());
        c(aVarU, "CMCD-Request", this.props.b());
        c(aVarU, "CMCD-Session", this.props.c());
        c(aVarU, "CMCD-Status", this.props.d());
        C1094z<String, String> c1094zE = aVarU.e();
        kotlin.jvm.internal.l.f(c1094zE, "build(...)");
        return c1094zE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1.e e(Z0.A mediaItem) {
        return new C1.e(UUID.randomUUID().toString(), mediaItem.f11672a, new a(), g(this.props.getMode()));
    }

    private final String f(String key, Object value) {
        if (value instanceof String) {
            return key + "=\"" + value + "\"";
        }
        if (value instanceof Number) {
            return key + "=" + value;
        }
        throw new IllegalArgumentException("Unsupported value type: " + value.getClass());
    }

    private final int g(int mode) {
        if (mode == 0) {
            return 0;
        }
        if (mode == 1) {
            return 1;
        }
        Q3.a.b("CMCDConfig", "Unsupported mode: " + mode + ", fallback on MODE_REQUEST_HEADER");
        return 0;
    }

    public final C1.e.a h() {
        return new C1.e.a() { // from class: com.brentvatne.exoplayer.c
            @Override // C1.e.a
            public final C1.e a(Z0.A a10) {
                return this.f23155a.e(a10);
            }
        };
    }
}
