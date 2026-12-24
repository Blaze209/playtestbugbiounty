package p133i3;

import V2.Extras;
import X2.InterfaceC1200i;
import Z2.j;
import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p148j3.c;
import p148j3.f;
import p148j3.i;
import p238p3.C3057c;
import p238p3.C3059e;
import p238p3.E;
import p262qc.n;
import p277rc.I;
import p352wc.g;
import p352wc.h;
import ze.AbstractC3380l;

/* JADX INFO: renamed from: i3.f, reason: from toString */
/* JADX INFO: compiled from: ImageRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bC\u0018\u00002\u00020\u0001:\u0004?<76Bµ\u0002\b\u0002\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u001c\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b7\u00105J\u001d\u00109\u001a\u0002082\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b9\u0010:R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b6\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b?\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bP\u0010JR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR-\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bP\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bK\u0010ZR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b_\u0010\\\u001a\u0004\b_\u0010^R\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bV\u0010\\\u001a\u0004\bG\u0010^R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bS\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b]\u0010`\u001a\u0004\bX\u0010bR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bE\u0010`\u001a\u0004\bc\u0010bR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bI\u0010d\u001a\u0004\be\u0010fR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bM\u0010g\u001a\u0004\bh\u0010iR%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\ba\u0010g\u001a\u0004\bj\u0010iR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bc\u0010g\u001a\u0004\bk\u0010iR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\be\u0010l\u001a\u0004\bm\u0010nR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bq\u0010s\u001a\u0004\bo\u0010tR\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bm\u0010u\u001a\u0004\b[\u0010vR\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\bB\u0010w\u001a\u0004\bQ\u0010xR\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\b9\u0010y\u001a\u0004\bO\u0010z¨\u0006{"}, d2 = {"Li3/f;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "data", "Lm3/a;", "target", "Li3/f$d;", "listener", "", "memoryCacheKey", "", "memoryCacheKeyExtras", "diskCacheKey", "Lze/l;", "fileSystem", "Lqc/n;", "LZ2/j$a;", "LMc/d;", "fetcherFactory", "LX2/i$a;", "decoderFactory", "Lwc/g;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Li3/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Ld3/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "LV2/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lj3/i;", "sizeResolver", "Lj3/f;", "scale", "Lj3/c;", "precision", "LV2/l;", "extras", "Li3/f$c;", "defined", "Li3/f$b;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lm3/a;Li3/f$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lze/l;Lqc/n;LX2/i$a;Lwc/g;Lwc/g;Lwc/g;Li3/c;Li3/c;Li3/c;Ld3/d$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj3/i;Lj3/f;Lj3/c;LV2/l;Li3/f$c;Li3/f$b;)V", "B", "()LV2/n;", "a", "b", "Li3/f$a;", "z", "(Landroid/content/Context;)Li3/f$a;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Lm3/a;", "y", "()Lm3/a;", "Li3/f$d;", "p", "()Li3/f$d;", "e", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "f", "Ljava/util/Map;", "r", "()Ljava/util/Map;", "g", "i", "h", "Lze/l;", "n", "()Lze/l;", "Lqc/n;", "m", "()Lqc/n;", "j", "LX2/i$a;", "()LX2/i$a;", "k", "Lwc/g;", "o", "()Lwc/g;", "l", "Li3/c;", "s", "()Li3/c;", "t", "Ld3/d$b;", "u", "()Ld3/d$b;", "Lkotlin/jvm/functions/Function1;", "getPlaceholderFactory", "()Lkotlin/jvm/functions/Function1;", "getErrorFactory", "getFallbackFactory", "Lj3/i;", "x", "()Lj3/i;", "v", "Lj3/f;", "w", "()Lj3/f;", "Lj3/c;", "()Lj3/c;", "LV2/l;", "()LV2/l;", "Li3/f$c;", "()Li3/f$c;", "Li3/f$b;", "()Li3/f$b;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImageRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Object data;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final p193m3.a target;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final d listener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String memoryCacheKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, String> memoryCacheKeyExtras;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String diskCacheKey;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final AbstractC3380l fileSystem;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final n<j.a<?>, Mc.d<?>> fetcherFactory;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final InterfaceC1200i.a decoderFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final g interceptorCoroutineContext;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final g fetcherCoroutineContext;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final g decoderCoroutineContext;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final c memoryCachePolicy;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final c diskCachePolicy;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final c networkCachePolicy;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final p055d3.d.Key placeholderMemoryCacheKey;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final Function1<ImageRequest, V2.n> placeholderFactory;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final Function1<ImageRequest, V2.n> errorFactory;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final Function1<ImageRequest, V2.n> fallbackFactory;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final i sizeResolver;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final f scale;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final c precision;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final Extras extras;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final Defined defined;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final Defaults defaults;

    /* JADX INFO: renamed from: i3.f$b, reason: from toString */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 62\u00020\u0001:\u0001\u001cB½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJÃ\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b%\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b'\u0010+R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b0\u00101R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b(\u00101R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b#\u0010/\u001a\u0004\b-\u00101R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b0\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b,\u0010<¨\u0006="}, d2 = {"Li3/f$b;", "", "Lze/l;", "fileSystem", "Lwc/g;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Li3/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Li3/f;", "LV2/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lj3/i;", "sizeResolver", "Lj3/f;", "scale", "Lj3/c;", "precision", "LV2/l;", "extras", "<init>", "(Lze/l;Lwc/g;Lwc/g;Lwc/g;Li3/c;Li3/c;Li3/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj3/i;Lj3/f;Lj3/c;LV2/l;)V", "a", "(Lze/l;Lwc/g;Lwc/g;Lwc/g;Li3/c;Li3/c;Li3/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj3/i;Lj3/f;Lj3/c;LV2/l;)Li3/f$b;", "Lze/l;", "i", "()Lze/l;", "b", "Lwc/g;", "j", "()Lwc/g;", "c", "h", "d", "e", "Li3/c;", "k", "()Li3/c;", "f", "g", "l", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "Lj3/i;", "p", "()Lj3/i;", "Lj3/f;", "o", "()Lj3/f;", "Lj3/c;", "n", "()Lj3/c;", "LV2/l;", "()LV2/l;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Defaults {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Defaults f36912p = new Defaults(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final AbstractC3380l fileSystem;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final g interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final g fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final g decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final Function1<ImageRequest, V2.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final Function1<ImageRequest, V2.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
        private final Function1<ImageRequest, V2.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
        private final i sizeResolver;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
        private final f scale;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
        private final c precision;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
        private final Extras extras;

        public Defaults() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        public final Defaults a(AbstractC3380l fileSystem, g interceptorCoroutineContext, g fetcherCoroutineContext, g decoderCoroutineContext, c memoryCachePolicy, c diskCachePolicy, c networkCachePolicy, Function1<? super ImageRequest, ? extends V2.n> placeholderFactory, Function1<? super ImageRequest, ? extends V2.n> errorFactory, Function1<? super ImageRequest, ? extends V2.n> fallbackFactory, i sizeResolver, f scale, c precision, Extras extras) {
            return new Defaults(fileSystem, interceptorCoroutineContext, fetcherCoroutineContext, decoderCoroutineContext, memoryCachePolicy, diskCachePolicy, networkCachePolicy, placeholderFactory, errorFactory, fallbackFactory, sizeResolver, scale, precision, extras);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final g getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        public final Function1<ImageRequest, V2.n> e() {
            return this.errorFactory;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Defaults)) {
                return false;
            }
            Defaults defaults = (Defaults) obj;
            return l.c(this.fileSystem, defaults.fileSystem) && l.c(this.interceptorCoroutineContext, defaults.interceptorCoroutineContext) && l.c(this.fetcherCoroutineContext, defaults.fetcherCoroutineContext) && l.c(this.decoderCoroutineContext, defaults.decoderCoroutineContext) && this.memoryCachePolicy == defaults.memoryCachePolicy && this.diskCachePolicy == defaults.diskCachePolicy && this.networkCachePolicy == defaults.networkCachePolicy && l.c(this.placeholderFactory, defaults.placeholderFactory) && l.c(this.errorFactory, defaults.errorFactory) && l.c(this.fallbackFactory, defaults.fallbackFactory) && l.c(this.sizeResolver, defaults.sizeResolver) && this.scale == defaults.scale && this.precision == defaults.precision && l.c(this.extras, defaults.extras);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Extras getExtras() {
            return this.extras;
        }

        public final Function1<ImageRequest, V2.n> g() {
            return this.fallbackFactory;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final g getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.fileSystem.hashCode() * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final AbstractC3380l getFileSystem() {
            return this.fileSystem;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final g getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        public final Function1<ImageRequest, V2.n> m() {
            return this.placeholderFactory;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final c getPrecision() {
            return this.precision;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final f getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final i getSizeResolver() {
            return this.sizeResolver;
        }

        public String toString() {
            return "Defaults(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Defaults(AbstractC3380l abstractC3380l, g gVar, g gVar2, g gVar3, c cVar, c cVar2, c cVar3, Function1<? super ImageRequest, ? extends V2.n> function1, Function1<? super ImageRequest, ? extends V2.n> function2, Function1<? super ImageRequest, ? extends V2.n> function3, i iVar, f fVar, c cVar4, Extras lVar) {
            this.fileSystem = abstractC3380l;
            this.interceptorCoroutineContext = gVar;
            this.fetcherCoroutineContext = gVar2;
            this.decoderCoroutineContext = gVar3;
            this.memoryCachePolicy = cVar;
            this.diskCachePolicy = cVar2;
            this.networkCachePolicy = cVar3;
            this.placeholderFactory = function1;
            this.errorFactory = function2;
            this.fallbackFactory = function3;
            this.sizeResolver = iVar;
            this.scale = fVar;
            this.precision = cVar4;
            this.extras = lVar;
        }

        public /* synthetic */ Defaults(AbstractC3380l abstractC3380l, g gVar, g gVar2, g gVar3, c cVar, c cVar2, c cVar3, Function1 function1, Function1 function2, Function1 function3, i iVar, f fVar, c cVar4, Extras lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? p238p3.l.a() : abstractC3380l, (i10 & 2) != 0 ? h.f48253q : gVar, (i10 & 4) != 0 ? C3059e.a() : gVar2, (i10 & 8) != 0 ? C3059e.a() : gVar3, (i10 & 16) != 0 ? c.ENABLED : cVar, (i10 & 32) != 0 ? c.ENABLED : cVar2, (i10 & 64) != 0 ? c.ENABLED : cVar3, (i10 & 128) != 0 ? E.j() : function1, (i10 & 256) != 0 ? E.j() : function2, (i10 & 512) != 0 ? E.j() : function3, (i10 & 1024) != 0 ? i.f37615b : iVar, (i10 & 2048) != 0 ? f.FIT : fVar, (i10 & 4096) != 0 ? c.EXACT : cVar4, (i10 & 8192) != 0 ? Extras.f9720c : lVar);
        }
    }

    /* JADX INFO: renamed from: i3.f$c, reason: from toString */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\u001a\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\u001e\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b(\u0010'R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b*\u0010+R'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\"\u0010+R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b$\u0010+R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b,\u00104¨\u00065"}, d2 = {"Li3/f$c;", "", "Lze/l;", "fileSystem", "Lwc/g;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Li3/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Li3/f;", "LV2/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lj3/i;", "sizeResolver", "Lj3/f;", "scale", "Lj3/c;", "precision", "<init>", "(Lze/l;Lwc/g;Lwc/g;Lwc/g;Li3/c;Li3/c;Li3/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj3/i;Lj3/f;Lj3/c;)V", "a", "Lze/l;", "f", "()Lze/l;", "b", "Lwc/g;", "g", "()Lwc/g;", "c", "e", "d", "Li3/c;", "h", "()Li3/c;", "i", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "k", "Lj3/i;", "m", "()Lj3/i;", "l", "Lj3/f;", "()Lj3/f;", "Lj3/c;", "()Lj3/c;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Defined {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final AbstractC3380l fileSystem;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final g interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final g fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final g decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final Function1<ImageRequest, V2.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final Function1<ImageRequest, V2.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
        private final Function1<ImageRequest, V2.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
        private final i sizeResolver;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
        private final f scale;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
        private final c precision;

        /* JADX WARN: Multi-variable type inference failed */
        public Defined(AbstractC3380l abstractC3380l, g gVar, g gVar2, g gVar3, c cVar, c cVar2, c cVar3, Function1<? super ImageRequest, ? extends V2.n> function1, Function1<? super ImageRequest, ? extends V2.n> function2, Function1<? super ImageRequest, ? extends V2.n> function3, i iVar, f fVar, c cVar4) {
            this.fileSystem = abstractC3380l;
            this.interceptorCoroutineContext = gVar;
            this.fetcherCoroutineContext = gVar2;
            this.decoderCoroutineContext = gVar3;
            this.memoryCachePolicy = cVar;
            this.diskCachePolicy = cVar2;
            this.networkCachePolicy = cVar3;
            this.placeholderFactory = function1;
            this.errorFactory = function2;
            this.fallbackFactory = function3;
            this.sizeResolver = iVar;
            this.scale = fVar;
            this.precision = cVar4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final g getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        public final Function1<ImageRequest, V2.n> c() {
            return this.errorFactory;
        }

        public final Function1<ImageRequest, V2.n> d() {
            return this.fallbackFactory;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final g getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) obj;
            return l.c(this.fileSystem, defined.fileSystem) && l.c(this.interceptorCoroutineContext, defined.interceptorCoroutineContext) && l.c(this.fetcherCoroutineContext, defined.fetcherCoroutineContext) && l.c(this.decoderCoroutineContext, defined.decoderCoroutineContext) && this.memoryCachePolicy == defined.memoryCachePolicy && this.diskCachePolicy == defined.diskCachePolicy && this.networkCachePolicy == defined.networkCachePolicy && l.c(this.placeholderFactory, defined.placeholderFactory) && l.c(this.errorFactory, defined.errorFactory) && l.c(this.fallbackFactory, defined.fallbackFactory) && l.c(this.sizeResolver, defined.sizeResolver) && this.scale == defined.scale && this.precision == defined.precision;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final AbstractC3380l getFileSystem() {
            return this.fileSystem;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final g getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        public int hashCode() {
            AbstractC3380l abstractC3380l = this.fileSystem;
            int iHashCode = (abstractC3380l == null ? 0 : abstractC3380l.hashCode()) * 31;
            g gVar = this.interceptorCoroutineContext;
            int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
            g gVar2 = this.fetcherCoroutineContext;
            int iHashCode3 = (iHashCode2 + (gVar2 == null ? 0 : gVar2.hashCode())) * 31;
            g gVar3 = this.decoderCoroutineContext;
            int iHashCode4 = (iHashCode3 + (gVar3 == null ? 0 : gVar3.hashCode())) * 31;
            c cVar = this.memoryCachePolicy;
            int iHashCode5 = (iHashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31;
            c cVar2 = this.diskCachePolicy;
            int iHashCode6 = (iHashCode5 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
            c cVar3 = this.networkCachePolicy;
            int iHashCode7 = (iHashCode6 + (cVar3 == null ? 0 : cVar3.hashCode())) * 31;
            Function1<ImageRequest, V2.n> function1 = this.placeholderFactory;
            int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1<ImageRequest, V2.n> function2 = this.errorFactory;
            int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function1<ImageRequest, V2.n> function3 = this.fallbackFactory;
            int iHashCode10 = (iHashCode9 + (function3 == null ? 0 : function3.hashCode())) * 31;
            i iVar = this.sizeResolver;
            int iHashCode11 = (iHashCode10 + (iVar == null ? 0 : iVar.hashCode())) * 31;
            f fVar = this.scale;
            int iHashCode12 = (iHashCode11 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            c cVar4 = this.precision;
            return iHashCode12 + (cVar4 != null ? cVar4.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        public final Function1<ImageRequest, V2.n> j() {
            return this.placeholderFactory;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final c getPrecision() {
            return this.precision;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final f getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final i getSizeResolver() {
            return this.sizeResolver;
        }

        public String toString() {
            return "Defined(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ')';
        }
    }

    public /* synthetic */ ImageRequest(Context context, Object obj, p193m3.a aVar, d dVar, String str, Map map, String str2, AbstractC3380l abstractC3380l, n nVar, InterfaceC1200i.a aVar2, g gVar, g gVar2, g gVar3, c cVar, c cVar2, c cVar3, p055d3.d.Key key, Function1 function1, Function1 function2, Function1 function3, i iVar, f fVar, c cVar4, Extras lVar, Defined defined, Defaults defaults, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, aVar, dVar, str, map, str2, abstractC3380l, nVar, aVar2, gVar, gVar2, gVar3, cVar, cVar2, cVar3, key, function1, function2, function3, iVar, fVar, cVar4, lVar, defined, defaults);
    }

    public static /* synthetic */ a A(ImageRequest imageRequest, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = imageRequest.context;
        }
        return imageRequest.z(context);
    }

    public final V2.n B() {
        V2.n nVarInvoke = this.placeholderFactory.invoke(this);
        return nVarInvoke == null ? this.defaults.m().invoke(this) : nVarInvoke;
    }

    public final V2.n a() {
        V2.n nVarInvoke = this.errorFactory.invoke(this);
        return nVarInvoke == null ? this.defaults.e().invoke(this) : nVarInvoke;
    }

    public final V2.n b() {
        V2.n nVarInvoke = this.fallbackFactory.invoke(this);
        return nVarInvoke == null ? this.defaults.g().invoke(this) : nVarInvoke;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final g getDecoderCoroutineContext() {
        return this.decoderCoroutineContext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) obj;
        return l.c(this.context, imageRequest.context) && l.c(this.data, imageRequest.data) && l.c(this.target, imageRequest.target) && l.c(this.listener, imageRequest.listener) && l.c(this.memoryCacheKey, imageRequest.memoryCacheKey) && l.c(this.memoryCacheKeyExtras, imageRequest.memoryCacheKeyExtras) && l.c(this.diskCacheKey, imageRequest.diskCacheKey) && l.c(this.fileSystem, imageRequest.fileSystem) && l.c(this.fetcherFactory, imageRequest.fetcherFactory) && l.c(this.decoderFactory, imageRequest.decoderFactory) && l.c(this.interceptorCoroutineContext, imageRequest.interceptorCoroutineContext) && l.c(this.fetcherCoroutineContext, imageRequest.fetcherCoroutineContext) && l.c(this.decoderCoroutineContext, imageRequest.decoderCoroutineContext) && this.memoryCachePolicy == imageRequest.memoryCachePolicy && this.diskCachePolicy == imageRequest.diskCachePolicy && this.networkCachePolicy == imageRequest.networkCachePolicy && l.c(this.placeholderMemoryCacheKey, imageRequest.placeholderMemoryCacheKey) && l.c(this.placeholderFactory, imageRequest.placeholderFactory) && l.c(this.errorFactory, imageRequest.errorFactory) && l.c(this.fallbackFactory, imageRequest.fallbackFactory) && l.c(this.sizeResolver, imageRequest.sizeResolver) && this.scale == imageRequest.scale && this.precision == imageRequest.precision && l.c(this.extras, imageRequest.extras) && l.c(this.defined, imageRequest.defined) && l.c(this.defaults, imageRequest.defaults);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final InterfaceC1200i.a getDecoderFactory() {
        return this.decoderFactory;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Defaults getDefaults() {
        return this.defaults;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Defined getDefined() {
        return this.defined;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.data.hashCode()) * 31;
        p193m3.a aVar = this.target;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d dVar = this.listener;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.memoryCacheKey;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.memoryCacheKeyExtras.hashCode()) * 31;
        String str2 = this.diskCacheKey;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.fileSystem.hashCode()) * 31;
        n<j.a<?>, Mc.d<?>> nVar = this.fetcherFactory;
        int iHashCode6 = (iHashCode5 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        InterfaceC1200i.a aVar2 = this.decoderFactory;
        int iHashCode7 = (((((((((((((iHashCode6 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31;
        p055d3.d.Key key = this.placeholderMemoryCacheKey;
        return ((((((((((((((((((iHashCode7 + (key != null ? key.hashCode() : 0)) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode()) * 31) + this.defined.hashCode()) * 31) + this.defaults.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final c getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final g getFetcherCoroutineContext() {
        return this.fetcherCoroutineContext;
    }

    public final n<j.a<?>, Mc.d<?>> m() {
        return this.fetcherFactory;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final AbstractC3380l getFileSystem() {
        return this.fileSystem;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final g getInterceptorCoroutineContext() {
        return this.interceptorCoroutineContext;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getMemoryCacheKey() {
        return this.memoryCacheKey;
    }

    public final Map<String, String> r() {
        return this.memoryCacheKeyExtras;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final c getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final c getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    public String toString() {
        return "ImageRequest(context=" + this.context + ", data=" + this.data + ", target=" + this.target + ", listener=" + this.listener + ", memoryCacheKey=" + this.memoryCacheKey + ", memoryCacheKeyExtras=" + this.memoryCacheKeyExtras + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", fetcherFactory=" + this.fetcherFactory + ", decoderFactory=" + this.decoderFactory + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderMemoryCacheKey=" + this.placeholderMemoryCacheKey + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ", defined=" + this.defined + ", defaults=" + this.defaults + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final p055d3.d.Key getPlaceholderMemoryCacheKey() {
        return this.placeholderMemoryCacheKey;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final c getPrecision() {
        return this.precision;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final f getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final i getSizeResolver() {
        return this.sizeResolver;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final p193m3.a getTarget() {
        return this.target;
    }

    public final a z(Context context) {
        return new a(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImageRequest(Context context, Object obj, p193m3.a aVar, d dVar, String str, Map<String, String> map, String str2, AbstractC3380l abstractC3380l, n<? extends j.a<?>, ? extends Mc.d<?>> nVar, InterfaceC1200i.a aVar2, g gVar, g gVar2, g gVar3, c cVar, c cVar2, c cVar3, p055d3.d.Key key, Function1<? super ImageRequest, ? extends V2.n> function1, Function1<? super ImageRequest, ? extends V2.n> function2, Function1<? super ImageRequest, ? extends V2.n> function3, i iVar, f fVar, c cVar4, Extras lVar, Defined defined, Defaults defaults) {
        this.context = context;
        this.data = obj;
        this.target = aVar;
        this.listener = dVar;
        this.memoryCacheKey = str;
        this.memoryCacheKeyExtras = map;
        this.diskCacheKey = str2;
        this.fileSystem = abstractC3380l;
        this.fetcherFactory = nVar;
        this.decoderFactory = aVar2;
        this.interceptorCoroutineContext = gVar;
        this.fetcherCoroutineContext = gVar2;
        this.decoderCoroutineContext = gVar3;
        this.memoryCachePolicy = cVar;
        this.diskCachePolicy = cVar2;
        this.networkCachePolicy = cVar3;
        this.placeholderMemoryCacheKey = key;
        this.placeholderFactory = function1;
        this.errorFactory = function2;
        this.fallbackFactory = function3;
        this.sizeResolver = iVar;
        this.scale = fVar;
        this.precision = cVar4;
        this.extras = lVar;
        this.defined = defined;
        this.defaults = defaults;
    }

    /* JADX INFO: renamed from: i3.f$d */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Li3/f$d;", "", "Li3/f;", "request", "Lqc/E;", "c", "(Li3/f;)V", "b", "Li3/e;", "result", "a", "(Li3/f;Li3/e;)V", "Li3/r;", "d", "(Li3/f;Li3/r;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface d {
        default void b(ImageRequest request) {
        }

        default void c(ImageRequest request) {
        }

        default void a(ImageRequest request, ErrorResult result) {
        }

        default void d(ImageRequest request, SuccessResult result) {
        }
    }

    /* JADX INFO: renamed from: i3.f$a */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010)R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u00102\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0018\u00104\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R,\u0010>\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030:\u0012\b\u0012\u0006\u0012\u0002\b\u00030;\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR&\u0010[\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR&\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR&\u0010_\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0018\u0010b\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010)¨\u0006i"}, d2 = {"Li3/f$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Li3/f;", "request", "(Li3/f;Landroid/content/Context;)V", "data", "b", "(Ljava/lang/Object;)Li3/f$a;", "Lm3/a;", "target", "h", "(Lm3/a;)Li3/f$a;", "Li3/f$d;", "listener", "d", "(Li3/f$d;)Li3/f$a;", "Lj3/i;", "resolver", "g", "(Lj3/i;)Li3/f$a;", "Lj3/f;", "scale", "f", "(Lj3/f;)Li3/f$a;", "Lj3/c;", "precision", "e", "(Lj3/c;)Li3/f$a;", "Li3/f$b;", "defaults", "c", "(Li3/f$b;)Li3/f$a;", "a", "()Li3/f;", "Landroid/content/Context;", "Li3/f$b;", "Ljava/lang/Object;", "Lm3/a;", "Li3/f$d;", "", "Ljava/lang/String;", "memoryCacheKey", "", "Z", "memoryCacheKeyExtrasAreMutable", "lazyMemoryCacheKeyExtras", "i", "diskCacheKey", "Lze/l;", "j", "Lze/l;", "fileSystem", "Lqc/n;", "LZ2/j$a;", "LMc/d;", "k", "Lqc/n;", "fetcherFactory", "LX2/i$a;", "l", "LX2/i$a;", "decoderFactory", "Lwc/g;", "m", "Lwc/g;", "interceptorCoroutineContext", "n", "fetcherCoroutineContext", "o", "decoderCoroutineContext", "Li3/c;", "p", "Li3/c;", "memoryCachePolicy", "q", "diskCachePolicy", "r", "networkCachePolicy", "Ld3/d$b;", "s", "Ld3/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "LV2/n;", "t", "Lkotlin/jvm/functions/Function1;", "placeholderFactory", "u", "errorFactory", "v", "fallbackFactory", "w", "Lj3/i;", "sizeResolver", "x", "Lj3/f;", "y", "Lj3/c;", "z", "lazyExtras", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Defaults defaults;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private Object data;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private p193m3.a target;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private d listener;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private String memoryCacheKey;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean memoryCacheKeyExtrasAreMutable;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Object lazyMemoryCacheKeyExtras;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private String diskCacheKey;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private AbstractC3380l fileSystem;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private n<? extends j.a<?>, ? extends Mc.d<?>> fetcherFactory;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private InterfaceC1200i.a decoderFactory;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private g interceptorCoroutineContext;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private g fetcherCoroutineContext;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private g decoderCoroutineContext;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private c memoryCachePolicy;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private c diskCachePolicy;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private c networkCachePolicy;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private p055d3.d.Key placeholderMemoryCacheKey;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private Function1<? super ImageRequest, ? extends V2.n> placeholderFactory;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private Function1<? super ImageRequest, ? extends V2.n> errorFactory;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private Function1<? super ImageRequest, ? extends V2.n> fallbackFactory;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private i sizeResolver;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private f scale;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private c precision;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private Object lazyExtras;

        public a(Context context) {
            this.context = context;
            this.defaults = Defaults.f36912p;
            this.data = null;
            this.target = null;
            this.listener = null;
            this.memoryCacheKey = null;
            this.lazyMemoryCacheKeyExtras = I.h();
            this.diskCacheKey = null;
            this.fileSystem = null;
            this.fetcherFactory = null;
            this.decoderFactory = null;
            this.interceptorCoroutineContext = null;
            this.fetcherCoroutineContext = null;
            this.decoderCoroutineContext = null;
            this.memoryCachePolicy = null;
            this.diskCachePolicy = null;
            this.networkCachePolicy = null;
            this.placeholderMemoryCacheKey = null;
            this.placeholderFactory = E.j();
            this.errorFactory = E.j();
            this.fallbackFactory = E.j();
            this.sizeResolver = null;
            this.scale = null;
            this.precision = null;
            this.lazyExtras = Extras.f9720c;
        }

        public final ImageRequest a() {
            Map mapD;
            Extras lVarA;
            Context context = this.context;
            Object obj = this.data;
            if (obj == null) {
                obj = k.f36953a;
            }
            Object obj2 = obj;
            p193m3.a aVar = this.target;
            d dVar = this.listener;
            String str = this.memoryCacheKey;
            Object obj3 = this.lazyMemoryCacheKeyExtras;
            if (l.c(obj3, Boolean.valueOf(this.memoryCacheKeyExtrasAreMutable))) {
                l.e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapD = C3057c.d(kotlin.jvm.internal.I.d(obj3));
            } else {
                if (!(obj3 instanceof Map)) {
                    throw new AssertionError();
                }
                mapD = (Map) obj3;
            }
            Map map = mapD;
            l.e(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            String str2 = this.diskCacheKey;
            AbstractC3380l fileSystem = this.fileSystem;
            if (fileSystem == null) {
                fileSystem = this.defaults.getFileSystem();
            }
            AbstractC3380l abstractC3380l = fileSystem;
            n<? extends j.a<?>, ? extends Mc.d<?>> nVar = this.fetcherFactory;
            InterfaceC1200i.a aVar2 = this.decoderFactory;
            c memoryCachePolicy = this.memoryCachePolicy;
            if (memoryCachePolicy == null) {
                memoryCachePolicy = this.defaults.getMemoryCachePolicy();
            }
            c cVar = memoryCachePolicy;
            c diskCachePolicy = this.diskCachePolicy;
            if (diskCachePolicy == null) {
                diskCachePolicy = this.defaults.getDiskCachePolicy();
            }
            c cVar2 = diskCachePolicy;
            c networkCachePolicy = this.networkCachePolicy;
            if (networkCachePolicy == null) {
                networkCachePolicy = this.defaults.getNetworkCachePolicy();
            }
            c cVar3 = networkCachePolicy;
            g interceptorCoroutineContext = this.interceptorCoroutineContext;
            if (interceptorCoroutineContext == null) {
                interceptorCoroutineContext = this.defaults.getInterceptorCoroutineContext();
            }
            g gVar = interceptorCoroutineContext;
            g fetcherCoroutineContext = this.fetcherCoroutineContext;
            if (fetcherCoroutineContext == null) {
                fetcherCoroutineContext = this.defaults.getFetcherCoroutineContext();
            }
            g gVar2 = fetcherCoroutineContext;
            g decoderCoroutineContext = this.decoderCoroutineContext;
            if (decoderCoroutineContext == null) {
                decoderCoroutineContext = this.defaults.getDecoderCoroutineContext();
            }
            g gVar3 = decoderCoroutineContext;
            p055d3.d.Key key = this.placeholderMemoryCacheKey;
            Function1 function1M = this.placeholderFactory;
            if (function1M == null) {
                function1M = this.defaults.m();
            }
            Function1 function1 = function1M;
            Function1 function1E = this.errorFactory;
            if (function1E == null) {
                function1E = this.defaults.e();
            }
            Function1 function2 = function1E;
            Function1 function1G = this.fallbackFactory;
            if (function1G == null) {
                function1G = this.defaults.g();
            }
            Function1 function3 = function1G;
            i sizeResolver = this.sizeResolver;
            if (sizeResolver == null) {
                sizeResolver = this.defaults.getSizeResolver();
            }
            i iVar = sizeResolver;
            f scale = this.scale;
            if (scale == null) {
                scale = this.defaults.getScale();
            }
            f fVar = scale;
            c precision = this.precision;
            if (precision == null) {
                precision = this.defaults.getPrecision();
            }
            c cVar4 = precision;
            Object obj4 = this.lazyExtras;
            if (obj4 instanceof Extras.a) {
                lVarA = ((Extras.a) obj4).a();
            } else {
                if (!(obj4 instanceof Extras)) {
                    throw new AssertionError();
                }
                lVarA = (Extras) obj4;
            }
            return new ImageRequest(context, obj2, aVar, dVar, str, map, str2, abstractC3380l, nVar, aVar2, gVar, gVar2, gVar3, cVar, cVar2, cVar3, key, function1, function2, function3, iVar, fVar, cVar4, lVarA, new Defined(this.fileSystem, this.interceptorCoroutineContext, this.fetcherCoroutineContext, this.decoderCoroutineContext, this.memoryCachePolicy, this.diskCachePolicy, this.networkCachePolicy, this.placeholderFactory, this.errorFactory, this.fallbackFactory, this.sizeResolver, this.scale, this.precision), this.defaults, null);
        }

        public final a b(Object data) {
            this.data = data;
            return this;
        }

        public final a c(Defaults defaults) {
            this.defaults = defaults;
            return this;
        }

        public final a d(d listener) {
            this.listener = listener;
            return this;
        }

        public final a e(c precision) {
            this.precision = precision;
            return this;
        }

        public final a f(f scale) {
            this.scale = scale;
            return this;
        }

        public final a g(i resolver) {
            this.sizeResolver = resolver;
            return this;
        }

        public final a h(p193m3.a target) {
            this.target = target;
            return this;
        }

        public a(ImageRequest imageRequest, Context context) {
            this.context = context;
            this.defaults = imageRequest.getDefaults();
            this.data = imageRequest.getData();
            this.target = imageRequest.getTarget();
            this.listener = imageRequest.getListener();
            this.memoryCacheKey = imageRequest.getMemoryCacheKey();
            this.lazyMemoryCacheKeyExtras = imageRequest.r();
            this.diskCacheKey = imageRequest.getDiskCacheKey();
            this.fileSystem = imageRequest.getDefined().getFileSystem();
            this.fetcherFactory = imageRequest.m();
            this.decoderFactory = imageRequest.getDecoderFactory();
            this.interceptorCoroutineContext = imageRequest.getDefined().getInterceptorCoroutineContext();
            this.fetcherCoroutineContext = imageRequest.getDefined().getFetcherCoroutineContext();
            this.decoderCoroutineContext = imageRequest.getDefined().getDecoderCoroutineContext();
            this.memoryCachePolicy = imageRequest.getDefined().getMemoryCachePolicy();
            this.diskCachePolicy = imageRequest.getDefined().getDiskCachePolicy();
            this.networkCachePolicy = imageRequest.getDefined().getNetworkCachePolicy();
            this.placeholderMemoryCacheKey = imageRequest.getPlaceholderMemoryCacheKey();
            this.placeholderFactory = imageRequest.getDefined().j();
            this.errorFactory = imageRequest.getDefined().c();
            this.fallbackFactory = imageRequest.getDefined().d();
            this.sizeResolver = imageRequest.getDefined().getSizeResolver();
            this.scale = imageRequest.getDefined().getScale();
            this.precision = imageRequest.getDefined().getPrecision();
            this.lazyExtras = imageRequest.getExtras();
        }
    }
}
