package p277rc;

import Lc.f;
import Lc.g;
import Yd.i;
import app.notifee.core.event.BlockStateEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2918b;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: rc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a*\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0018\u0010\u0017\u001a)\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010 \u001a\u00020\u000f*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010&\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b(\u0010\u0017\u001a\u0019\u0010)\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b)\u0010%\u001a\u001f\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b*\u0010\u0017\u001a\u0011\u0010-\u001a\u00020,*\u00020+¢\u0006\u0004\b-\u0010.\u001a!\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b/\u0010\u0017\u001a-\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00100\u001a\u00020\u000f¢\u0006\u0004\b2\u00103\u001a+\u00105\u001a\b\u0012\u0004\u0012\u00028\u000001\"\b\b\u0000\u0010\u0000*\u000204*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b5\u00106\u001a?\u00108\u001a\u00028\u0000\"\u0010\b\u0000\u00108*\n\u0012\u0006\b\u0000\u0012\u00028\u000107\"\b\b\u0001\u0010\u0000*\u000204*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u00109\u001a\u00028\u0000¢\u0006\u0004\b8\u0010:\u001a-\u0010;\u001a\b\u0012\u0004\u0012\u00028\u000001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00100\u001a\u00020\u000f¢\u0006\u0004\b;\u00103\u001aC\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010>\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000<j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`=¢\u0006\u0004\b?\u0010@\u001aA\u0010A\u001a\b\u0012\u0004\u0012\u00028\u000001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010>\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000<j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`=¢\u0006\u0004\bA\u0010B\u001a\u0019\u0010C\u001a\u00020\u000e*\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u0001¢\u0006\u0004\bC\u0010D\u001a9\u0010E\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u00108*\n\u0012\u0006\b\u0000\u0012\u00028\u000007*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00109\u001a\u00028\u0001¢\u0006\u0004\bE\u0010:\u001a%\u0010F\u001a\b\u0012\u0004\u0012\u00028\u000001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bF\u00106\u001a\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000701*\u00020\u0006¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b01*\u00020\n¢\u0006\u0004\bI\u0010J\u001a\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f01*\u00020\u000e¢\u0006\u0004\bK\u0010L\u001a\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001301*\u00020\u0012¢\u0006\u0004\bM\u0010N\u001a\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020P01*\u00020O¢\u0006\u0004\bQ\u0010R\u001a\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020T01*\u00020S¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000301*\u00020W¢\u0006\u0004\bX\u0010Y\u001a\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020,01*\u00020+¢\u0006\u0004\bZ\u0010[\u001a%\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\\\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b]\u00106\u001a\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00070\\*\u00020\u0006¢\u0006\u0004\b^\u0010H\u001a\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000b0\\*\u00020\n¢\u0006\u0004\b_\u0010J\u001a\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000f0\\*\u00020\u000e¢\u0006\u0004\b`\u0010L\u001a\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00130\\*\u00020\u0012¢\u0006\u0004\ba\u0010N\u001a\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020P0\\*\u00020O¢\u0006\u0004\bb\u0010R\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020T0\\*\u00020S¢\u0006\u0004\bc\u0010V\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00030\\*\u00020W¢\u0006\u0004\bd\u0010Y\u001a\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020,0\\*\u00020+¢\u0006\u0004\be\u0010[\u001a%\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bg\u0010h\u001aE\u0010l\u001a\b\u0012\u0004\u0012\u00028\u000101\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010i*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010jH\u0086\bø\u0001\u0000¢\u0006\u0004\bl\u0010m\u001a+\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000o0n\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bp\u0010q\u001a-\u0010s\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000r*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bs\u0010t\u001a\u0015\u0010u\u001a\u0004\u0018\u00010P*\u00020OH\u0007¢\u0006\u0004\bu\u0010v\u001aJ\u0010y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010x01\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010i*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u000e\u0010w\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\by\u0010z\u001aH\u0010{\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010x01\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010i*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00010nH\u0086\u0004¢\u0006\u0004\b{\u0010|\u001a\u008a\u0001\u0010i\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u00102*\u00060}j\u0002`~*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u007f\u001a\u00028\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010k\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010j¢\u0006\u0005\bi\u0010\u0086\u0001\u001a~\u0010\u0087\u0001\u001a\u00028\u0000\"\f\b\u0000\u00102*\u00060}j\u0002`~*\u00020\u000e2\u0006\u0010\u007f\u001a\u00028\u00002\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010k\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010j¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001aw\u0010\u008a\u0001\u001a\u00030\u0089\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010k\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010j¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001ag\u0010\u0000\u001a\u00030\u0089\u0001*\u00020\u000e2\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010k\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010j¢\u0006\u0005\b\u0000\u0010\u008c\u0001\u001a'\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000n\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0005\b\u008d\u0001\u0010q\u001a)\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008e\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0019\u0010\u0094\u0001\u001a\u00030\u0091\u0001*\u00020\u00068F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"&\u0010\u0097\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0018\u0010\u0097\u0001\u001a\u00020\u000f*\u00020\u00068F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0018\u0010\u0097\u0001\u001a\u00020\u000f*\u00020O8F¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u009c\u0001"}, d2 = {"T", "", "element", "", "y", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "v", "([BB)Z", "", "", "z", "([SS)Z", "", "", "w", "([II)Z", "", "", "x", "([JJ)Z", "D", "([Ljava/lang/Object;)Ljava/lang/Object;", "E", "index", "K", "([Ljava/lang/Object;I)Ljava/lang/Object;", "J", "([II)Ljava/lang/Integer;", "O", "([Ljava/lang/Object;Ljava/lang/Object;)I", "L", "([BB)I", "P", "([SS)I", "M", "([II)I", "N", "([JJ)I", "X", "Y", "d0", "", "", "c0", "([C)C", "e0", "n", "", "A", "([Ljava/lang/Object;I)Ljava/util/List;", "", "B", "([Ljava/lang/Object;)Ljava/util/List;", "", "C", "destination", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "h0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "f0", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "g0", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "j0", "([Ljava/lang/Integer;)[I", "i0", "q0", "k0", "([B)Ljava/util/List;", "r0", "([S)Ljava/util/List;", "o0", "([I)Ljava/util/List;", "p0", "([J)Ljava/util/List;", "", "", "n0", "([F)Ljava/util/List;", "", "", "m0", "([D)Ljava/util/List;", "", "s0", "([Z)Ljava/util/List;", "l0", "([C)Ljava/util/List;", "", "z0", "t0", "A0", "x0", "y0", "w0", "v0", "B0", "u0", "", "C0", "([Ljava/lang/Object;)Ljava/util/Set;", "R", "Lkotlin/Function1;", "transform", "Z", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "Lrc/D;", "D0", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "", "a0", "([Ljava/lang/Comparable;)Ljava/lang/Comparable;", "b0", "([F)Ljava/lang/Float;", "other", "Lqc/n;", "F0", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "E0", "([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "Q", "([ILjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "U", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "([ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "t", "LYd/i;", "u", "([Ljava/lang/Object;)LYd/i;", "LLc/f;", "F", "([B)LLc/f;", "indices", "I", "([Ljava/lang/Object;)I", "lastIndex", "G", "([B)I", "H", "([F)I", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
public class C3179m extends C3178l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rc.m$a */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"rc/m$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a<T> implements Iterable<T>, Gc.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object[] f45798q;

        public a(Object[] objArr) {
            this.f45798q = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C2918b.a(this.f45798q);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rc.m$b */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"rc/m$b", "LYd/i;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f45799a;

        public b(Object[] objArr) {
            this.f45799a = objArr;
        }

        @Override // Yd.i
        public Iterator<T> iterator() {
            return C2918b.a(this.f45799a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rc.m$c */
    /* JADX INFO: compiled from: _Arrays.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "a", "()Ljava/util/Iterator;"}, k = 3, mv = {1, 9, 0})
    static final class c<T> extends n implements Fc.a<Iterator<? extends T>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ T[] f45800q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(T[] tArr) {
            super(0);
            this.f45800q = tArr;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return C2918b.a(this.f45800q);
        }
    }

    public static <T> List<T> A(T[] tArr, int i10) {
        l.g(tArr, "<this>");
        if (i10 >= 0) {
            return h0(tArr, g.d(tArr.length - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final List<Short> A0(short[] sArr) {
        l.g(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s10 : sArr) {
            arrayList.add(Short.valueOf(s10));
        }
        return arrayList;
    }

    public static <T> List<T> B(T[] tArr) {
        l.g(tArr, "<this>");
        return (List) C(tArr, new ArrayList());
    }

    public static final List<Boolean> B0(boolean[] zArr) {
        l.g(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z10 : zArr) {
            arrayList.add(Boolean.valueOf(z10));
        }
        return arrayList;
    }

    public static final <C extends Collection<? super T>, T> C C(T[] tArr, C destination) {
        l.g(tArr, "<this>");
        l.g(destination, "destination");
        for (T t10 : tArr) {
            if (t10 != null) {
                destination.add(t10);
            }
        }
        return destination;
    }

    public static <T> Set<T> C0(T[] tArr) {
        l.g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) i0(tArr, new LinkedHashSet(I.d(tArr.length))) : Q.c(tArr[0]);
        }
        return Q.d();
    }

    public static <T> T D(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static <T> Iterable<IndexedValue<T>> D0(T[] tArr) {
        l.g(tArr, "<this>");
        return new E(new c(tArr));
    }

    public static <T> T E(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static <T, R> List<p262qc.n<T, R>> E0(T[] tArr, Iterable<? extends R> other) {
        l.g(tArr, "<this>");
        l.g(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3181o.w(other, 10), length));
        int i10 = 0;
        for (R r10 : other) {
            if (i10 >= length) {
                break;
            }
            arrayList.add(t.a(tArr[i10], r10));
            i10++;
        }
        return arrayList;
    }

    public static f F(byte[] bArr) {
        l.g(bArr, "<this>");
        return new f(0, G(bArr));
    }

    public static <T, R> List<p262qc.n<T, R>> F0(T[] tArr, R[] other) {
        l.g(tArr, "<this>");
        l.g(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(t.a(tArr[i10], other[i10]));
        }
        return arrayList;
    }

    public static final int G(byte[] bArr) {
        l.g(bArr, "<this>");
        return bArr.length - 1;
    }

    public static final int H(float[] fArr) {
        l.g(fArr, "<this>");
        return fArr.length - 1;
    }

    public static <T> int I(T[] tArr) {
        l.g(tArr, "<this>");
        return tArr.length - 1;
    }

    public static Integer J(int[] iArr, int i10) {
        l.g(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static <T> T K(T[] tArr, int i10) {
        l.g(tArr, "<this>");
        if (i10 < 0 || i10 >= tArr.length) {
            return null;
        }
        return tArr[i10];
    }

    public static final int L(byte[] bArr, byte b10) {
        l.g(bArr, "<this>");
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int M(int[] iArr, int i10) {
        l.g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static final int N(long[] jArr, long j10) {
        l.g(jArr, "<this>");
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static <T> int O(T[] tArr, T t10) {
        l.g(tArr, "<this>");
        int i10 = 0;
        if (t10 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (l.c(t10, tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final int P(short[] sArr, short s10) {
        l.g(sArr, "<this>");
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final <A extends Appendable> A Q(int[] iArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super Integer, ? extends CharSequence> function1) throws IOException {
        l.g(iArr, "<this>");
        l.g(buffer, "buffer");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        l.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (int i12 : iArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                buffer.append(function1.invoke(Integer.valueOf(i12)));
            } else {
                buffer.append(String.valueOf(i12));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T, A extends Appendable> A R(T[] tArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        l.g(tArr, "<this>");
        l.g(buffer, "buffer");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        l.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : tArr) {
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

    public static final String T(int[] iArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super Integer, ? extends CharSequence> function1) {
        l.g(iArr, "<this>");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        l.g(truncated, "truncated");
        String string = ((StringBuilder) Q(iArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static final <T> String U(T[] tArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        l.g(tArr, "<this>");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        l.g(truncated, "truncated");
        String string = ((StringBuilder) R(tArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String V(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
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
        return T(iArr, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    public static /* synthetic */ String W(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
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
        return U(objArr, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    public static <T> T X(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[C3175i.I(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int Y(int[] iArr, int i10) {
        l.g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (i10 == iArr[length]) {
                    return length;
                }
                if (i11 >= 0) {
                    length = i11;
                }
            }
        }
        return -1;
    }

    public static <T, R> List<R> Z(T[] tArr, Function1<? super T, ? extends R> transform) {
        l.g(tArr, "<this>");
        l.g(transform, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t10 : tArr) {
            arrayList.add(transform.invoke(t10));
        }
        return arrayList;
    }

    public static <T extends Comparable<? super T>> T a0(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t10 = tArr[0];
        int I10 = C3175i.I(tArr);
        int i10 = 1;
        if (1 <= I10) {
            while (true) {
                T t11 = tArr[i10];
                if (t10.compareTo(t11) < 0) {
                    t10 = t11;
                }
                if (i10 == I10) {
                    break;
                }
                i10++;
            }
        }
        return t10;
    }

    public static Float b0(float[] fArr) {
        l.g(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        int iH = H(fArr);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                fMin = Math.min(fMin, fArr[i10]);
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return Float.valueOf(fMin);
    }

    public static char c0(char[] cArr) {
        l.g(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T d0(T[] tArr) {
        l.g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T e0(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <T> T[] f0(T[] tArr, Comparator<? super T> comparator) {
        l.g(tArr, "<this>");
        l.g(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        l.f(tArr2, "copyOf(...)");
        C3175i.s(tArr2, comparator);
        return tArr2;
    }

    public static <T> List<T> g0(T[] tArr, Comparator<? super T> comparator) {
        l.g(tArr, "<this>");
        l.g(comparator, "comparator");
        return C3175i.e(f0(tArr, comparator));
    }

    public static final <T> List<T> h0(T[] tArr, int i10) {
        l.g(tArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C3181o.l();
        }
        int length = tArr.length;
        if (i10 >= length) {
            return C3175i.q0(tArr);
        }
        if (i10 == 1) {
            return C3181o.e(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = length - i10; i11 < length; i11++) {
            arrayList.add(tArr[i11]);
        }
        return arrayList;
    }

    public static final <T, C extends Collection<? super T>> C i0(T[] tArr, C destination) {
        l.g(tArr, "<this>");
        l.g(destination, "destination");
        for (T t10 : tArr) {
            destination.add(t10);
        }
        return destination;
    }

    public static int[] j0(Integer[] numArr) {
        l.g(numArr, "<this>");
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    public static List<Byte> k0(byte[] bArr) {
        l.g(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? t0(bArr) : C3181o.e(Byte.valueOf(bArr[0]));
        }
        return C3181o.l();
    }

    public static List<Character> l0(char[] cArr) {
        l.g(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? u0(cArr) : C3181o.e(Character.valueOf(cArr[0]));
        }
        return C3181o.l();
    }

    public static List<Double> m0(double[] dArr) {
        l.g(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? v0(dArr) : C3181o.e(Double.valueOf(dArr[0]));
        }
        return C3181o.l();
    }

    public static List<Float> n0(float[] fArr) {
        l.g(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? w0(fArr) : C3181o.e(Float.valueOf(fArr[0]));
        }
        return C3181o.l();
    }

    public static List<Integer> o0(int[] iArr) {
        l.g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? x0(iArr) : C3181o.e(Integer.valueOf(iArr[0]));
        }
        return C3181o.l();
    }

    public static List<Long> p0(long[] jArr) {
        l.g(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? y0(jArr) : C3181o.e(Long.valueOf(jArr[0]));
        }
        return C3181o.l();
    }

    public static <T> List<T> q0(T[] tArr) {
        l.g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? C3175i.z0(tArr) : C3181o.e(tArr[0]);
        }
        return C3181o.l();
    }

    public static List<Short> r0(short[] sArr) {
        l.g(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? A0(sArr) : C3181o.e(Short.valueOf(sArr[0]));
        }
        return C3181o.l();
    }

    public static List<Boolean> s0(boolean[] zArr) {
        l.g(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? B0(zArr) : C3181o.e(Boolean.valueOf(zArr[0]));
        }
        return C3181o.l();
    }

    public static <T> Iterable<T> t(T[] tArr) {
        l.g(tArr, "<this>");
        return tArr.length == 0 ? C3181o.l() : new a(tArr);
    }

    public static final List<Byte> t0(byte[] bArr) {
        l.g(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    public static <T> i<T> u(T[] tArr) {
        l.g(tArr, "<this>");
        return tArr.length == 0 ? Yd.l.e() : new b(tArr);
    }

    public static final List<Character> u0(char[] cArr) {
        l.g(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c10 : cArr) {
            arrayList.add(Character.valueOf(c10));
        }
        return arrayList;
    }

    public static boolean v(byte[] bArr, byte b10) {
        l.g(bArr, "<this>");
        return L(bArr, b10) >= 0;
    }

    public static final List<Double> v0(double[] dArr) {
        l.g(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d10 : dArr) {
            arrayList.add(Double.valueOf(d10));
        }
        return arrayList;
    }

    public static boolean w(int[] iArr, int i10) {
        l.g(iArr, "<this>");
        return M(iArr, i10) >= 0;
    }

    public static final List<Float> w0(float[] fArr) {
        l.g(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    public static boolean x(long[] jArr, long j10) {
        l.g(jArr, "<this>");
        return N(jArr, j10) >= 0;
    }

    public static final List<Integer> x0(int[] iArr) {
        l.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public static <T> boolean y(T[] tArr, T t10) {
        l.g(tArr, "<this>");
        return C3175i.O(tArr, t10) >= 0;
    }

    public static final List<Long> y0(long[] jArr) {
        l.g(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static boolean z(short[] sArr, short s10) {
        l.g(sArr, "<this>");
        return P(sArr, s10) >= 0;
    }

    public static <T> List<T> z0(T[] tArr) {
        l.g(tArr, "<this>");
        return new ArrayList(C3183q.h(tArr));
    }
}
