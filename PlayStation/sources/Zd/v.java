package Zd;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0015\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0016\u001a#\u0010\u001a\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0018\u001a#\u0010\u001b\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0016\u001a#\u0010\u001c\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0018\u001a#\u0010\u001d\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0016\u001a#\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0018\u001a)\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010%\u001a\u00020\t*\u00020\t2\u0006\u0010$\u001a\u00020\u0000¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010(\u001a\u00020\t*\u00020\t2\u0006\u0010'\u001a\u00020\u0000¢\u0006\u0004\b(\u0010&\u001a!\u0010)\u001a\u00020\t*\u00020\t2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b+\u0010&\u001a;\u00100\u001a\u00020\f*\u00020\u00002\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\b0\u00101\u001a#\u00103\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b3\u00104\u001a#\u00105\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b5\u00104\u001a#\u00106\u001a\u00020\f*\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\f*\u00020\u00002\u0006\u0010'\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b8\u00107\u001a-\u0010;\u001a\u00020\u0003*\u00020\u00002\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b;\u0010<\u001a-\u0010=\u001a\u00020\u0003*\u00020\u00002\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b=\u0010<\u001a=\u0010?\u001a\u00020\u0003*\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f2\b\b\u0002\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@\u001aG\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010C*\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\t0A2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010E\u001a-\u0010F\u001a\u00020\u0003*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bF\u0010G\u001a-\u0010I\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bI\u0010J\u001a-\u0010K\u001a\u00020\u0003*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bK\u0010G\u001a-\u0010L\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bL\u0010J\u001a&\u0010M\u001a\u00020\f*\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\bM\u00107\u001a&\u0010N\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\bN\u00104\u001a?\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000f0Q*\u00020\u00002\u0006\u0010O\u001a\u0002092\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bR\u0010S\u001aG\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000f0Q*\u00020\u00002\u000e\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010X\u001a\u00020W2\u0006\u0010P\u001a\u00020\u0003H\u0000¢\u0006\u0004\bX\u0010Y\u001a?\u0010Z\u001a\b\u0012\u0004\u0012\u00020\t0Q*\u00020\u00002\u0012\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T\"\u00020\t2\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\bZ\u0010[\u001a?\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0\\*\u00020\u00002\u0012\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T\"\u00020\t2\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\b]\u0010^\u001a7\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0Q*\u00020\u00002\n\u0010O\u001a\u000209\"\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\b_\u0010`\u001a7\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0\\*\u00020\u00002\n\u0010O\u001a\u000209\"\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\ba\u0010b\u001a1\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0\\*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010/\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bc\u0010d\u001a\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\t0Q*\u00020\u0000¢\u0006\u0004\be\u0010f\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0\\*\u00020\u0000¢\u0006\u0004\bg\u0010h\"\u0015\u0010k\u001a\u00020\u000f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bi\u0010j\"\u0015\u0010n\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006o"}, d2 = {"", "a1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "length", "", "padChar", "j0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "", "k0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "b0", "(Ljava/lang/CharSequence;)Z", "LLc/f;", "range", "J0", "(Ljava/lang/CharSequence;LLc/f;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "S0", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "T0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "K0", "L0", "W0", "X0", "O0", "P0", "startIndex", "endIndex", "replacement", "u0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "q0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "r0", "t0", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "s0", "thisOffset", "other", "otherOffset", "ignoreCase", "p0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "F0", "(Ljava/lang/CharSequence;CZ)Z", "N", "G0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "O", "", "chars", "a0", "(Ljava/lang/CharSequence;[CIZ)I", "g0", "last", "W", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lqc/n;", "R", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lqc/n;", "U", "(Ljava/lang/CharSequence;CIZ)I", "string", "V", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "c0", "d0", "K", "J", "delimiters", "limit", "LYd/i;", "l0", "(Ljava/lang/CharSequence;[CIZI)LYd/i;", "", "m0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)LYd/i;", "Lqc/E;", "v0", "(I)V", "C0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)LYd/i;", "", "x0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "B0", "(Ljava/lang/CharSequence;[CZI)LYd/i;", "w0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "y0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "h0", "(Ljava/lang/CharSequence;)LYd/i;", "i0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "S", "(Ljava/lang/CharSequence;)LLc/f;", "indices", "T", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class v extends u {

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "currentIndex", "Lqc/n;", "a", "(Ljava/lang/CharSequence;I)Lqc/n;"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.jvm.internal.n implements Fc.o<CharSequence, Integer, p262qc.n<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ char[] f12847q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f12848u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z10) {
            super(2);
            this.f12847q = cArr;
            this.f12848u = z10;
        }

        public final p262qc.n<Integer, Integer> a(CharSequence $receiver, int i10) {
            kotlin.jvm.internal.l.g($receiver, "$this$$receiver");
            int iA0 = v.a0($receiver, this.f12847q, i10, this.f12848u);
            if (iA0 < 0) {
                return null;
            }
            return p262qc.t.a(Integer.valueOf(iA0), 1);
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ p262qc.n<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "currentIndex", "Lqc/n;", "a", "(Ljava/lang/CharSequence;I)Lqc/n;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.n implements Fc.o<CharSequence, Integer, p262qc.n<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List<String> f12849q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f12850u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z10) {
            super(2);
            this.f12849q = list;
            this.f12850u = z10;
        }

        public final p262qc.n<Integer, Integer> a(CharSequence $receiver, int i10) {
            kotlin.jvm.internal.l.g($receiver, "$this$$receiver");
            p262qc.n nVarR = v.R($receiver, this.f12849q, i10, this.f12850u, false);
            if (nVarR != null) {
                return p262qc.t.a(nVarR.c(), Integer.valueOf(((String) nVarR.d()).length()));
            }
            return null;
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ p262qc.n<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LLc/f;", "it", "", "a", "(LLc/f;)Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.n implements Function1<Lc.f, String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ CharSequence f12851q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f12851q = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Lc.f it) {
            kotlin.jvm.internal.l.g(it, "it");
            return v.J0(this.f12851q, it);
        }
    }

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LLc/f;", "it", "", "a", "(LLc/f;)Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.jvm.internal.n implements Function1<Lc.f, String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ CharSequence f12852q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CharSequence charSequence) {
            super(1);
            this.f12852q = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Lc.f it) {
            kotlin.jvm.internal.l.g(it, "it");
            return v.J0(this.f12852q, it);
        }
    }

    public static /* synthetic */ List A0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return x0(charSequence, strArr, z10, i10);
    }

    public static final Yd.i<String> B0(CharSequence charSequence, char[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(delimiters, "delimiters");
        return Yd.l.A(n0(charSequence, delimiters, 0, z10, i10, 2, null), new d(charSequence));
    }

    public static final Yd.i<String> C0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(delimiters, "delimiters");
        return Yd.l.A(o0(charSequence, delimiters, 0, z10, i10, 2, null), new c(charSequence));
    }

    public static /* synthetic */ Yd.i D0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return B0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ Yd.i E0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return C0(charSequence, strArr, z10, i10);
    }

    public static final boolean F0(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return charSequence.length() > 0 && Zd.c.d(charSequence.charAt(0), c10, z10);
    }

    public static final boolean G0(CharSequence charSequence, CharSequence prefix, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? l.H((String) charSequence, (String) prefix, false, 2, null) : p0(charSequence, 0, prefix, 0, prefix.length(), z10);
    }

    public static /* synthetic */ boolean H0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return F0(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean I0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return G0(charSequence, charSequence2, z10);
    }

    public static final boolean J(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return l.Y(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static final String J0(CharSequence charSequence, Lc.f range) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(range, "range");
        return charSequence.subSequence(range.s().intValue(), range.r().intValue() + 1).toString();
    }

    public static final boolean K(CharSequence charSequence, CharSequence other, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(other, "other");
        if (other instanceof String) {
            if (l.Z(charSequence, (String) other, 0, z10, 2, null) < 0) {
                return false;
            }
        } else if (X(charSequence, other, 0, charSequence.length(), z10, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static final String K0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iY = l.Y(str, c10, 0, false, 6, null);
        if (iY == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iY + 1, str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean L(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return J(charSequence, c10, z10);
    }

    public static String L0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(delimiter, "delimiter");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iZ = l.Z(str, delimiter, 0, false, 6, null);
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iZ + delimiter.length(), str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean M(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return K(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ String M0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return K0(str, c10, str2);
    }

    public static final boolean N(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return charSequence.length() > 0 && Zd.c.d(charSequence.charAt(l.T(charSequence)), c10, z10);
    }

    public static /* synthetic */ String N0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return l.L0(str, str2, str3);
    }

    public static final boolean O(CharSequence charSequence, CharSequence suffix, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(suffix, "suffix");
        return (!z10 && (charSequence instanceof String) && (suffix instanceof String)) ? l.s((String) charSequence, (String) suffix, false, 2, null) : p0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    public static String O0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iE0 = l.e0(str, c10, 0, false, 6, null);
        if (iE0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iE0 + 1, str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean P(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return N(charSequence, c10, z10);
    }

    public static final String P0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(delimiter, "delimiter");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = l.f0(str, delimiter, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iF0 + delimiter.length(), str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean Q(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return O(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ String Q0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return l.O0(str, c10, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.n<Integer, String> R(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z10 && collection.size() == 1) {
            String str3 = (String) C3181o.C0(collection);
            int iZ = !z11 ? l.Z(charSequence, str3, i10, false, 4, null) : l.f0(charSequence, str3, i10, false, 4, null);
            if (iZ < 0) {
                return null;
            }
            return p262qc.t.a(Integer.valueOf(iZ), str3);
        }
        Lc.d fVar = !z11 ? new Lc.f(Lc.g.d(i10, 0), charSequence.length()) : Lc.g.m(Lc.g.h(i10, l.T(charSequence)), 0);
        if (charSequence instanceof String) {
            int iM = fVar.getFirst();
            int iN = fVar.getLast();
            int iO = fVar.getStep();
            if ((iO > 0 && iM <= iN) || (iO < 0 && iN <= iM)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!u.v(str2, 0, (String) charSequence, iM, str2.length(), z10));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return p262qc.t.a(Integer.valueOf(iM), str4);
                    }
                    if (iM != iN) {
                        iM += iO;
                    }
                }
            }
        } else {
            int iM2 = fVar.getFirst();
            int iN2 = fVar.getLast();
            int iO2 = fVar.getStep();
            if ((iO2 > 0 && iM2 <= iN2) || (iO2 < 0 && iN2 <= iM2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!p0(str, 0, charSequence, iM2, str.length(), z10));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return p262qc.t.a(Integer.valueOf(iM2), str5);
                    }
                    if (iM2 != iN2) {
                        iM2 += iO2;
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String R0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return P0(str, str2, str3);
    }

    public static Lc.f S(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return new Lc.f(0, charSequence.length() - 1);
    }

    public static final String S0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iY = l.Y(str, c10, 0, false, 6, null);
        if (iY == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iY);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static int T(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static String T0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(delimiter, "delimiter");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iZ = l.Z(str, delimiter, 0, false, 6, null);
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iZ);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int U(CharSequence charSequence, char c10, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? a0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    public static /* synthetic */ String U0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return S0(str, c10, str2);
    }

    public static final int V(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? X(charSequence, string, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    public static /* synthetic */ String V0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return l.T0(str, str2, str3);
    }

    private static final int W(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        Lc.d fVar = !z11 ? new Lc.f(Lc.g.d(i10, 0), Lc.g.h(i11, charSequence.length())) : Lc.g.m(Lc.g.h(i10, l.T(charSequence)), Lc.g.d(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM = fVar.getFirst();
            int iN = fVar.getLast();
            int iO = fVar.getStep();
            if ((iO <= 0 || iM > iN) && (iO >= 0 || iN > iM)) {
                return -1;
            }
            while (!u.v((String) charSequence2, 0, (String) charSequence, iM, charSequence2.length(), z10)) {
                if (iM == iN) {
                    return -1;
                }
                iM += iO;
            }
            return iM;
        }
        int iM2 = fVar.getFirst();
        int iN2 = fVar.getLast();
        int iO2 = fVar.getStep();
        if ((iO2 <= 0 || iM2 > iN2) && (iO2 >= 0 || iN2 > iM2)) {
            return -1;
        }
        while (!p0(charSequence2, 0, charSequence, iM2, charSequence2.length(), z10)) {
            if (iM2 == iN2) {
                return -1;
            }
            iM2 += iO2;
        }
        return iM2;
    }

    public static final String W0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iE0 = l.e0(str, c10, 0, false, 6, null);
        if (iE0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iE0);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    static /* synthetic */ int X(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return W(charSequence, charSequence2, i10, i11, z10, z11);
    }

    public static String X0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(delimiter, "delimiter");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = l.f0(str, delimiter, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iF0);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ int Y(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return U(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ String Y0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return W0(str, c10, str2);
    }

    public static /* synthetic */ int Z(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return V(charSequence, str, i10, z10);
    }

    public static /* synthetic */ String Z0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return l.X0(str, str2, str3);
    }

    public static final int a0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C3175i.c0(chars), i10);
        }
        int iD = Lc.g.d(i10, 0);
        int iT = l.T(charSequence);
        if (iD > iT) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iD);
            for (char c10 : chars) {
                if (Zd.c.d(c10, cCharAt, z10)) {
                    return iD;
                }
            }
            if (iD == iT) {
                return -1;
            }
            iD++;
        }
    }

    public static CharSequence a1(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zC = Zd.a.c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static boolean b0(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!Zd.a.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final int c0(CharSequence charSequence, char c10, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? g0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int d0(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? W(charSequence, string, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    public static /* synthetic */ int e0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = l.T(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return c0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = l.T(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return d0(charSequence, str, i10, z10);
    }

    public static final int g0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C3175i.c0(chars), i10);
        }
        for (int iH = Lc.g.h(i10, l.T(charSequence)); -1 < iH; iH--) {
            char cCharAt = charSequence.charAt(iH);
            for (char c10 : chars) {
                if (Zd.c.d(c10, cCharAt, z10)) {
                    return iH;
                }
            }
        }
        return -1;
    }

    public static final Yd.i<String> h0(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return E0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List<String> i0(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return Yd.l.I(h0(charSequence));
    }

    public static final CharSequence j0(CharSequence charSequence, int i10, char c10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String k0(String str, int i10, char c10) {
        kotlin.jvm.internal.l.g(str, "<this>");
        return j0(str, i10, c10).toString();
    }

    private static final Yd.i<Lc.f> l0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11) {
        v0(i11);
        return new e(charSequence, i10, i11, new a(cArr, z10));
    }

    private static final Yd.i<Lc.f> m0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11) {
        v0(i11);
        return new e(charSequence, i10, i11, new b(C3175i.e(strArr), z10));
    }

    static /* synthetic */ Yd.i n0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return l0(charSequence, cArr, i10, z10, i11);
    }

    static /* synthetic */ Yd.i o0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m0(charSequence, strArr, i10, z10, i11);
    }

    public static final boolean p0(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!Zd.c.d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String q0(String str, CharSequence prefix) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(prefix, "prefix");
        if (!I0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String r0(String str, CharSequence suffix) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(suffix, "suffix");
        if (!Q(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String s0(String str, CharSequence delimiter) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(delimiter, "delimiter");
        return t0(str, delimiter, delimiter);
    }

    public static final String t0(String str, CharSequence prefix, CharSequence suffix) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(prefix, "prefix");
        kotlin.jvm.internal.l.g(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !I0(str, prefix, false, 2, null) || !Q(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final CharSequence u0(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(replacement, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            kotlin.jvm.internal.l.f(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i11, charSequence.length());
            kotlin.jvm.internal.l.f(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    public static final void v0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final List<String> w0(CharSequence charSequence, char[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return y0(charSequence, String.valueOf(delimiters[0]), z10, i10);
        }
        Iterable iterableL = Yd.l.l(n0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C3181o.w(iterableL, 10));
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            arrayList.add(J0(charSequence, (Lc.f) it.next()));
        }
        return arrayList;
    }

    public static final List<String> x0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return y0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableL = Yd.l.l(o0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C3181o.w(iterableL, 10));
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            arrayList.add(J0(charSequence, (Lc.f) it.next()));
        }
        return arrayList;
    }

    private static final List<String> y0(CharSequence charSequence, String str, boolean z10, int i10) {
        v0(i10);
        int length = 0;
        int iV = V(charSequence, str, 0, z10);
        if (iV == -1 || i10 == 1) {
            return C3181o.e(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? Lc.g.h(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iV).toString());
            length = str.length() + iV;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iV = V(charSequence, str, length, z10);
        } while (iV != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List z0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return w0(charSequence, cArr, z10, i10);
    }
}
