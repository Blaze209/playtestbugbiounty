package p277rc;

import Lc.f;
import Lc.g;
import Yd.i;
import app.notifee.core.event.BlockStateEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u001f\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\f\u0010\n\u001a'\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0013\u0010\u0007\u001a\u001d\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0014\u0010\n\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0015\u0010\u0007\u001a\u001f\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0016\u0010\n\u001a\u001d\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0017\u0010\u0007\u001a\u001d\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0018\u0010\n\u001a\u001f\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0019\u0010\u0007\u001a\u001f\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u001a\u0010\n\u001a+\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030 H\u0086\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a)\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0000*\u00020$*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b%\u0010&\u001a=\u0010*\u001a\u00028\u0000\"\u0010\b\u0000\u0010(*\n\u0012\u0006\b\u0000\u0012\u00028\u00010'\"\b\b\u0001\u0010\u0000*\u00020$*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+\u001a+\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/\u001a+\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b0\u0010\u001d\u001a+\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b1\u0010\u001f\u001a#\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b2\u0010&\u001a'\u00106\u001a\u000205\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u000003*\b\u0012\u0004\u0012\u00028\u000004¢\u0006\u0004\b6\u00107\u001a-\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u000003*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b8\u0010&\u001a?\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010;\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u000009j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`:¢\u0006\u0004\b<\u0010=\u001a\u0017\u0010A\u001a\u00020@*\b\u0012\u0004\u0012\u00020?0>¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010D\u001a\u00020C*\b\u0012\u0004\u0012\u00020\r0>¢\u0006\u0004\bD\u0010E\u001a7\u0010F\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010(*\n\u0012\u0006\b\u0000\u0012\u00028\u00000'*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010)\u001a\u00028\u0001¢\u0006\u0004\bF\u0010+\u001a#\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bG\u0010&\u001a#\u0010H\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bH\u0010&\u001a#\u0010I\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>¢\u0006\u0004\bI\u0010J\u001a#\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000K\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bL\u0010M\u001aC\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010N*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 H\u0086\bø\u0001\u0000¢\u0006\u0004\bP\u0010#\u001a)\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000Q0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bR\u0010S\u001a#\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bT\u0010&\u001a4\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000K\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bV\u0010W\u001a#\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000X\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bY\u0010M\u001a4\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000K\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bZ\u0010W\u001a7\u0010[\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030 H\u0086\bø\u0001\u0000¢\u0006\u0004\b[\u0010\\\u001a+\u0010]\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u000003*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b]\u0010^\u001a.\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b_\u0010`\u001a.\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\ba\u0010`\u001a.\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bb\u0010c\u001a4\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\be\u0010f\u001a4\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>2\f\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bg\u0010h\u001aF\u0010j\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010i0\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010N*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\bj\u0010f\u001a}\u0010u\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010m*\u00060kj\u0002`l*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010n\u001a\u00028\u00012\b\b\u0002\u0010p\u001a\u00020o2\b\b\u0002\u0010q\u001a\u00020o2\b\b\u0002\u0010r\u001a\u00020o2\b\b\u0002\u0010s\u001a\u00020\r2\b\b\u0002\u0010t\u001a\u00020o2\u0016\b\u0002\u0010O\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020o\u0018\u00010 ¢\u0006\u0004\bu\u0010v\u001ag\u0010x\u001a\u00020w\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010p\u001a\u00020o2\b\b\u0002\u0010q\u001a\u00020o2\b\b\u0002\u0010r\u001a\u00020o2\b\b\u0002\u0010s\u001a\u00020\r2\b\b\u0002\u0010t\u001a\u00020o2\u0016\b\u0002\u0010O\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020o\u0018\u00010 ¢\u0006\u0004\bx\u0010y\u001a#\u0010{\u001a\b\u0012\u0004\u0012\u00028\u00000z\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b{\u0010|\u001a\u0019\u0010~\u001a\u00020}*\b\u0012\u0004\u0012\u00020?0\u0001H\u0007¢\u0006\u0004\b~\u0010\u007f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0080\u0001"}, d2 = {"T", "", "element", "", "Y", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "f0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "g0", "(Ljava/util/List;)Ljava/lang/Object;", "h0", "i0", "", "index", "j0", "(Ljava/util/List;I)Ljava/lang/Object;", "k0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "q0", "r0", "s0", "t0", "C0", "D0", "E0", "F0", "n", "a0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "b0", "(Ljava/util/List;I)Ljava/util/List;", "Lkotlin/Function1;", "predicate", "c0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "d0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "e0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "LLc/f;", "indices", "G0", "(Ljava/util/List;LLc/f;)Ljava/util/List;", "K0", "L0", "B0", "", "", "Lqc/E;", "H0", "(Ljava/util/List;)V", "I0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "J0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "", "", "N0", "(Ljava/util/Collection;)[F", "", "O0", "(Ljava/util/Collection;)[I", "M0", "P0", "Q0", "R0", "(Ljava/util/Collection;)Ljava/util/List;", "", "T0", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "u0", "Lrc/D;", "V0", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "Z", "other", "l0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "", "S0", "U0", "V", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "v0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "w0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "y0", "A0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "elements", "x0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "z0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "Lqc/n;", "W0", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "m0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "o0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "LYd/i;", "W", "(Ljava/lang/Iterable;)LYd/i;", "", "X", "(Ljava/lang/Iterable;)D", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class y extends x {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"rc/y$a", "LYd/i;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f45801a;

        public a(Iterable iterable) {
            this.f45801a = iterable;
        }

        @Override // Yd.i
        public Iterator<T> iterator() {
            return this.f45801a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "a", "()Ljava/util/Iterator;"}, k = 3, mv = {1, 9, 0})
    static final class b<T> extends n implements Fc.a<Iterator<? extends T>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Iterable<T> f45802q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Iterable<? extends T> iterable) {
            super(0);
            this.f45802q = iterable;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return this.f45802q.iterator();
        }
    }

    public static <T> List<T> A0(Collection<? extends T> collection, T t10) {
        l.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t10);
        return arrayList;
    }

    public static <T> List<T> B0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return C3181o.P0(iterable);
        }
        List<T> listQ0 = Q0(iterable);
        C3181o.U(listQ0);
        return listQ0;
    }

    public static <T> T C0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) C3181o.D0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static <T> T D0(List<? extends T> list) {
        l.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static <T> T E0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static <T> T F0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static <T> List<T> G0(List<? extends T> list, f indices) {
        l.g(list, "<this>");
        l.g(indices, "indices");
        return indices.isEmpty() ? C3181o.l() : C3181o.P0(list.subList(indices.s().intValue(), indices.r().intValue() + 1));
    }

    public static <T extends Comparable<? super T>> void H0(List<T> list) {
        l.g(list, "<this>");
        C3181o.A(list, p322uc.a.g());
    }

    public static <T extends Comparable<? super T>> List<T> I0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listQ0 = Q0(iterable);
            C3181o.z(listQ0);
            return listQ0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return C3181o.P0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        C3178l.r((Comparable[]) array);
        return C3175i.e(array);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> J0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        l.g(iterable, "<this>");
        l.g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listQ0 = Q0(iterable);
            C3181o.A(listQ0, comparator);
            return listQ0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return C3181o.P0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C3175i.s(array, comparator);
        return C3175i.e(array);
    }

    public static <T> List<T> K0(Iterable<? extends T> iterable, int i10) {
        l.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C3181o.l();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return C3181o.P0(iterable);
            }
            if (i10 == 1) {
                return C3181o.e(C3181o.f0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return C3183q.s(arrayList);
    }

    public static <T> List<T> L0(List<? extends T> list, int i10) {
        l.g(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C3181o.l();
        }
        int size = list.size();
        if (i10 >= size) {
            return C3181o.P0(list);
        }
        if (i10 == 1) {
            return C3181o.e(C3181o.r0(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final <T, C extends Collection<? super T>> C M0(Iterable<? extends T> iterable, C destination) {
        l.g(iterable, "<this>");
        l.g(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static float[] N0(Collection<Float> collection) {
        l.g(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = it.next().floatValue();
            i10++;
        }
        return fArr;
    }

    public static int[] O0(Collection<Integer> collection) {
        l.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        return iArr;
    }

    public static <T> List<T> P0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C3183q.s(Q0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C3181o.l();
        }
        if (size != 1) {
            return C3181o.R0(collection);
        }
        return C3181o.e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <T> List<T> Q0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return iterable instanceof Collection ? C3181o.R0((Collection) iterable) : (List) M0(iterable, new ArrayList());
    }

    public static <T> List<T> R0(Collection<? extends T> collection) {
        l.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static <T> Set<T> S0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) M0(iterable, new LinkedHashSet());
    }

    public static <T> Set<T> T0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return T.g((Set) M0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Q.d();
        }
        if (size != 1) {
            return (Set) M0(iterable, new LinkedHashSet(I.d(collection.size())));
        }
        return Q.c(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static <T> Set<T> U0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        l.g(iterable, "<this>");
        l.g(other, "other");
        Set<T> setS0 = C3181o.S0(iterable);
        C3181o.C(setS0, other);
        return setS0;
    }

    public static <T> boolean V(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        l.g(iterable, "<this>");
        l.g(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static <T> Iterable<IndexedValue<T>> V0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return new E(new b(iterable));
    }

    public static <T> i<T> W(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return new a(iterable);
    }

    public static <T, R> List<p262qc.n<T, R>> W0(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        l.g(iterable, "<this>");
        l.g(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C3181o.w(iterable, 10), C3181o.w(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(t.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static double X(Iterable<Float> iterable) {
        l.g(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) it.next().floatValue();
            i10++;
            if (i10 < 0) {
                C3181o.u();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i10);
    }

    public static <T> boolean Y(Iterable<? extends T> iterable, T t10) {
        l.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t10);
        }
        return k0(iterable, t10) >= 0;
    }

    public static <T> List<T> Z(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return C3181o.P0(C3181o.S0(iterable));
    }

    public static <T> List<T> a0(Iterable<? extends T> iterable, int i10) {
        ArrayList arrayList;
        l.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C3181o.P0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i10;
            if (size <= 0) {
                return C3181o.l();
            }
            if (size == 1) {
                return C3181o.e(C3181o.q0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i10 < size2) {
                        arrayList.add(((List) iterable).get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (T t10 : iterable) {
            if (i11 >= i10) {
                arrayList.add(t10);
            } else {
                i11++;
            }
        }
        return C3183q.s(arrayList);
    }

    public static <T> List<T> b0(List<? extends T> list, int i10) {
        l.g(list, "<this>");
        if (i10 >= 0) {
            return C3181o.K0(list, g.d(list.size() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static <T> List<T> c0(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        l.g(iterable, "<this>");
        l.g(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t10 : iterable) {
            if (predicate.invoke(t10).booleanValue()) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static <T> List<T> d0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return (List) C3181o.e0(iterable, new ArrayList());
    }

    public static <C extends Collection<? super T>, T> C e0(Iterable<? extends T> iterable, C destination) {
        l.g(iterable, "<this>");
        l.g(destination, "destination");
        for (T t10 : iterable) {
            if (t10 != null) {
                destination.add(t10);
            }
        }
        return destination;
    }

    public static <T> T f0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) C3181o.g0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T g0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> T h0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static <T> T i0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T> T j0(List<? extends T> list, int i10) {
        l.g(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static final <T> int k0(Iterable<? extends T> iterable, T t10) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t10);
        }
        int i10 = 0;
        for (T t11 : iterable) {
            if (i10 < 0) {
                C3181o.v();
            }
            if (l.c(t10, t11)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static <T> Set<T> l0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        l.g(iterable, "<this>");
        l.g(other, "other");
        Set<T> setS0 = C3181o.S0(iterable);
        v.L(setS0, other);
        return setS0;
    }

    public static final <T, A extends Appendable> A m0(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        l.g(iterable, "<this>");
        l.g(buffer, "buffer");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        l.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : iterable) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            Zd.l.a(buffer, t10, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T> String o0(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        l.g(iterable, "<this>");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        l.g(truncated, "truncated");
        String string = ((StringBuilder) m0(iterable, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String p0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return o0(iterable, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    public static <T> T q0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) C3181o.r0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T r0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C3181o.n(list));
    }

    public static <T> T s0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T t0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static <T, R> List<R> u0(Iterable<? extends T> iterable, Function1<? super T, ? extends R> transform) {
        l.g(iterable, "<this>");
        l.g(transform, "transform");
        ArrayList arrayList = new ArrayList(C3181o.w(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static <T extends Comparable<? super T>> T v0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static <T> List<T> w0(Iterable<? extends T> iterable, T t10) {
        l.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList(C3181o.w(iterable, 10));
        boolean z10 = false;
        for (T t11 : iterable) {
            boolean z11 = true;
            if (!z10 && l.c(t11, t10)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    public static <T> List<T> x0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        l.g(iterable, "<this>");
        l.g(elements, "elements");
        if (iterable instanceof Collection) {
            return C3181o.z0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        C3181o.C(arrayList, iterable);
        C3181o.C(arrayList, elements);
        return arrayList;
    }

    public static <T> List<T> y0(Iterable<? extends T> iterable, T t10) {
        l.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return C3181o.A0((Collection) iterable, t10);
        }
        ArrayList arrayList = new ArrayList();
        C3181o.C(arrayList, iterable);
        arrayList.add(t10);
        return arrayList;
    }

    public static <T> List<T> z0(Collection<? extends T> collection, Iterable<? extends T> elements) {
        l.g(collection, "<this>");
        l.g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C3181o.C(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }
}
