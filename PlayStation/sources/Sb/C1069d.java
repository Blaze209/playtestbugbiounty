package Sb;

import Sb.C1069d;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C1950e0;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.E;
import p277rc.C3175i;

/* JADX INFO: renamed from: Sb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b)\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b,\b\u0016\u0018\u0000 æ\u0001*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0006\u008e\u0001\u0091\u0001\u0094\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\n \"*\u0004\u0018\u00010!0!2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00028\u0000H\u0004¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\n2\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010,J\u000f\u00103\u001a\u00020\u0015H\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0015H\u0016¢\u0006\u0004\b4\u0010\u0004J\u0019\u00106\u001a\u00020\u000f2\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00028\u00002\u0006\u00108\u001a\u00020\u000f¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00028\u00002\u0006\u0010;\u001a\u00020\u000f¢\u0006\u0004\b<\u0010:J\u0015\u0010>\u001a\u00028\u00002\u0006\u0010=\u001a\u00020\u000f¢\u0006\u0004\b>\u0010:J=\u0010F\u001a\u00028\u00002\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020?2\u0006\u0010D\u001a\u00020?2\u0006\u0010E\u001a\u00020?¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00028\u00002\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\u001b\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010L\u001a\u00020\n¢\u0006\u0004\bM\u0010NJ!\u0010S\u001a\u00020\u00152\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0015H\u0014¢\u0006\u0004\bU\u0010\u0004J\u0015\u0010W\u001a\u00020\u00152\u0006\u0010V\u001a\u00020\n¢\u0006\u0004\bW\u0010'J\u0015\u0010X\u001a\u00020\u00152\u0006\u0010V\u001a\u00020\n¢\u0006\u0004\bX\u0010'J\u001d\u0010Z\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\bZ\u0010\u0017J\u001d\u0010[\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b[\u0010\u0017J\u000f\u0010]\u001a\u0004\u0018\u00010\\¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u0004\u0018\u00010\\¢\u0006\u0004\b_\u0010^J\r\u0010`\u001a\u00020\u000f¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u00020\u000f2\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016¢\u0006\u0004\bc\u00107J\u0019\u0010d\u001a\u00020\u000f2\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\bd\u00107J\u001b\u0010e\u001a\u00020\u000f2\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016¢\u0006\u0004\be\u00107J\u001b\u0010f\u001a\u00020\u000f2\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016¢\u0006\u0004\bf\u00107J'\u0010i\u001a\u00020\u000f2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010g\u001a\u00020?2\u0006\u0010h\u001a\u00020?¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\u0015¢\u0006\u0004\bk\u0010\u0004J\r\u0010l\u001a\u00020\u0015¢\u0006\u0004\bl\u0010\u0004J\r\u0010m\u001a\u00020\u0015¢\u0006\u0004\bm\u0010\u0004J\u0017\u0010o\u001a\u00020\u00152\u0006\u0010n\u001a\u00020\u000fH\u0016¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u0015¢\u0006\u0004\bq\u0010\u0004J\r\u0010r\u001a\u00020\u0015¢\u0006\u0004\br\u0010\u0004J\u0019\u0010t\u001a\u00020\u000f2\n\u0010s\u001a\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\bt\u00107J\u000f\u0010u\u001a\u00020\u0015H\u0016¢\u0006\u0004\bu\u0010\u0004J\u001f\u0010v\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\bv\u0010\u0017J\u001f\u0010w\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\bw\u0010\u0017J\u001f\u0010y\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\n2\u0006\u0010x\u001a\u00020\nH\u0014¢\u0006\u0004\by\u00101J\u000f\u0010z\u001a\u00020\u0015H\u0014¢\u0006\u0004\bz\u0010\u0004J\u000f\u0010{\u001a\u00020\u0015H\u0014¢\u0006\u0004\b{\u0010\u0004J\u0017\u0010|\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\rH\u0004¢\u0006\u0004\b|\u0010\u0011J\u0018\u0010\u007f\u001a\u00020}2\u0006\u0010~\u001a\u00020}H\u0004¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020\u0015¢\u0006\u0005\b\u0081\u0001\u0010\u0004J \u0010\u0084\u0001\u001a\u00020\u00152\u000e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0082\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J \u0010\u0088\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008f\u0001R'\u0010\u0099\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0096\u0001\u0010\u0092\u0001\u001a\u0005\b\u0097\u0001\u0010\f\"\u0005\b\u0098\u0001\u0010'R-\u0010P\u001a\u0004\u0018\u00010O2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010O8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R)\u0010¡\u0001\u001a\u00020\n2\u0007\u0010\u009a\u0001\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u009f\u0001\u0010\u0092\u0001\u001a\u0005\b \u0001\u0010\fR(\u0010\u0019\u001a\u00020?2\u0007\u0010\u009a\u0001\u001a\u00020?8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b¢\u0001\u0010\b\u001a\u0006\b£\u0001\u0010¤\u0001R(\u0010\u0018\u001a\u00020?2\u0007\u0010\u009a\u0001\u001a\u00020?8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b¥\u0001\u0010\b\u001a\u0006\b¦\u0001\u0010¤\u0001R'\u0010¨\u0001\u001a\u00020\u000f2\u0007\u0010\u009a\u0001\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\bm\u0010)\u001a\u0005\b§\u0001\u0010aR'\u0010ª\u0001\u001a\u00020\u000f2\u0007\u0010\u009a\u0001\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\bo\u0010)\u001a\u0005\b©\u0001\u0010aR&\u0010\u00ad\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0012\u0010\u0092\u0001\u001a\u0005\b«\u0001\u0010\f\"\u0005\b¬\u0001\u0010'R,\u0010°\u0001\u001a\u0004\u0018\u00010\\2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\\8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u001e\u0010®\u0001\u001a\u0005\b¯\u0001\u0010^R,\u0010²\u0001\u001a\u0004\u0018\u00010\\2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\\8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b \u0010®\u0001\u001a\u0005\b±\u0001\u0010^R(\u0010´\u0001\u001a\u00020\n2\u0007\u0010\u009a\u0001\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bq\u0010\u0092\u0001\u001a\u0005\b³\u0001\u0010\fR(\u0010¶\u0001\u001a\u00020\n2\u0007\u0010\u009a\u0001\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bk\u0010\u0092\u0001\u001a\u0005\bµ\u0001\u0010\fR\u001f\u0010¹\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0·\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010¸\u0001R%\u0010¼\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b_\u0010)\u001a\u0005\bº\u0001\u0010a\"\u0005\b»\u0001\u0010pR\u001b\u0010¿\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010¾\u0001R+\u0010Ã\u0001\u001a\u00030À\u00012\b\u0010\u009a\u0001\u001a\u00030À\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b#\u0010³\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R(\u0010Å\u0001\u001a\u00020?2\u0007\u0010\u009a\u0001\u001a\u00020?8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0004\b2\u0010\b\u001a\u0006\bÄ\u0001\u0010¤\u0001R(\u0010Ç\u0001\u001a\u00020?2\u0007\u0010\u009a\u0001\u001a\u00020?8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0004\b0\u0010\b\u001a\u0006\bÆ\u0001\u0010¤\u0001R\u0016\u0010=\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0017\u0010È\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\bR\u0017\u0010É\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\bR\u0016\u00108\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010)R(\u0010Ë\u0001\u001a\u00020\n2\u0007\u0010\u009a\u0001\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\br\u0010\u0092\u0001\u001a\u0005\bÊ\u0001\u0010\fR)\u0010R\u001a\u0004\u0018\u00010Q8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u001a\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R\u001b\u0010Ò\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bl\u0010Ñ\u0001R\u001a\u0010Ô\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010Ó\u0001R)\u0010Ö\u0001\u001a\u00020\n2\u0007\u0010\u009a\u0001\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b«\u0001\u0010\u0092\u0001\u001a\u0005\bÕ\u0001\u0010\fR&\u0010L\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b×\u0001\u0010\u0092\u0001\u001a\u0005\bØ\u0001\u0010\f\"\u0005\bÙ\u0001\u0010'R&\u0010Û\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\b\u0010\u0092\u0001\u001a\u0005\b×\u0001\u0010\f\"\u0005\bÚ\u0001\u0010'R&\u0010Þ\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010)\u001a\u0005\bÜ\u0001\u0010a\"\u0005\bÝ\u0001\u0010pR&\u0010â\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bß\u0001\u0010)\u001a\u0005\bà\u0001\u0010a\"\u0005\bá\u0001\u0010pR&\u0010å\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010)\u001a\u0005\bã\u0001\u0010a\"\u0005\bä\u0001\u0010pR\u0014\u0010ç\u0001\u001a\u00020?8F¢\u0006\b\u001a\u0006\bæ\u0001\u0010¤\u0001R\u0014\u0010é\u0001\u001a\u00020?8F¢\u0006\b\u001a\u0006\bè\u0001\u0010¤\u0001R\u0014\u0010ê\u0001\u001a\u00020?8F¢\u0006\b\u001a\u0006\bß\u0001\u0010¤\u0001R\u0014\u0010ë\u0001\u001a\u00020?8F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010¤\u0001¨\u0006ì\u0001"}, d2 = {"LSb/d;", "ConcreteGestureHandlerT", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "F", "(Landroid/content/Context;)Landroid/app/Activity;", "", "C", "()I", "Landroid/view/MotionEvent;", "event", "", "f0", "(Landroid/view/MotionEvent;)Z", "k", "(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;", "sourceEvent", "Lqc/E;", "v", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "y", "x", "A", "p", "LSb/d$c;", "pointerData", "l", "(LSb/d$c;)V", "m", "Lcom/facebook/react/bridge/WritableMap;", "kotlin.jvm.PlatformType", "s", "(LSb/d$c;)Lcom/facebook/react/bridge/WritableMap;", "newState", "e0", "(I)V", "clickedButton", "Z", "(I)Z", "D0", "(Landroid/view/MotionEvent;)V", "q0", "()LSb/d;", "prevState", "u", "(II)V", "t", "w", "o0", "other", "W", "(LSb/d;)Z", "shouldCancelWhenOutside", "E0", "(Z)LSb/d;", "enabled", "v0", "manualActivation", "z0", "", "leftPad", "topPad", "rightPad", "bottomPad", Snapshot.WIDTH, Snapshot.HEIGHT, "x0", "(FFFFFF)LSb/d;", "LSb/e;", "controller", "y0", "(LSb/e;)LSb/d;", "mouseButton", "A0", "(I)LSb/d;", "Landroid/view/View;", "view", "LSb/i;", "orchestrator", "m0", "(Landroid/view/View;LSb/i;)V", "j0", "pointerId", "M0", "N0", "transformedEvent", "V", "P0", "Lcom/facebook/react/bridge/WritableArray;", "r", "()Lcom/facebook/react/bridge/WritableArray;", "q", "Q0", "()Z", "handler", "K0", "L0", "J0", "I0", "posX", "posY", "d0", "(Landroid/view/View;FF)Z", "o", "B", "i", "force", "j", "(Z)V", "n", "z", "of", "a0", "p0", "h0", "i0", "previousState", "l0", "k0", "g0", "H0", "Landroid/graphics/PointF;", "point", "O0", "(Landroid/graphics/PointF;)Landroid/graphics/PointF;", "n0", "Lkotlin/Function0;", "closure", "R0", "(LFc/a;)V", "LSb/r;", "listener", "C0", "(LSb/r;)LSb/d;", "", "toString", "()Ljava/lang/String;", "", "a", "[I", "trackedPointerIDs", "b", "I", "trackedPointersIDsCount", "c", "windowOffset", "d", "R", "G0", "tag", "value", "e", "Landroid/view/View;", "U", "()Landroid/view/View;", "f", "Q", "state", "g", "getX", "()F", "h", "getY", "c0", "isWithinBounds", "b0", "isEnabled", "D", "r0", "actionType", "Lcom/facebook/react/bridge/WritableArray;", "getChangedTouchesPayload", "changedTouchesPayload", "getAllTouchesPayload", "allTouchesPayload", "S", "touchEventType", "T", "trackedPointersCount", "", "[LSb/d$c;", "trackedPointers", "L", "B0", "needsPointerData", "", "[F", "hitSlop", "", "G", "()S", "eventCoalescingKey", "getLastAbsolutePositionX", "lastAbsolutePositionX", "getLastAbsolutePositionY", "lastAbsolutePositionY", "lastEventOffsetX", "lastEventOffsetY", "M", "numberOfPointers", "LSb/i;", "N", "()LSb/i;", "setOrchestrator", "(LSb/i;)V", "LSb/r;", "onTouchEventListener", "LSb/e;", "interactionController", "O", "pointerType", "E", "getMouseButton", "setMouseButton", "s0", "activationIndex", "X", "t0", "isActive", "H", "Y", "u0", "isAwaiting", "P", "F0", "shouldResetProgress", "J", "lastRelativePositionX", "K", "lastRelativePositionY", "lastPositionInWindowX", "lastPositionInWindowY", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1069d<ConcreteGestureHandlerT extends C1069d<ConcreteGestureHandlerT>> {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static MotionEvent.PointerProperties[] f8038K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static MotionEvent.PointerCoords[] f8039L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static short f8040M;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private i orchestrator;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private r onTouchEventListener;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private e interactionController;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private int pointerType;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private int mouseButton;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private int activationIndex;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean isActive;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean isAwaiting;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean shouldResetProgress;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int[] trackedPointerIDs = new int[12];

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int trackedPointersIDsCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int[] windowOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int tag;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View view;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float x;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float y;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isWithinBounds;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isEnabled;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int actionType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private WritableArray changedTouchesPayload;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private WritableArray allTouchesPayload;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int touchEventType;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int trackedPointersCount;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final PointerData[] trackedPointers;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean needsPointerData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float[] hitSlop;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private short eventCoalescingKey;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private float lastAbsolutePositionX;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private float lastAbsolutePositionY;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean manualActivation;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private float lastEventOffsetX;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float lastEventOffsetY;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean shouldCancelWhenOutside;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int numberOfPointers;

    /* JADX INFO: renamed from: Sb.d$a */
    /* JADX INFO: compiled from: GestureHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\t\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LSb/d$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "LSb/d;", "handler", "Landroid/view/MotionEvent;", "event", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "e", "<init>", "(LSb/d;Landroid/view/MotionEvent;Ljava/lang/IllegalArgumentException;)V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1069d<?> handler, MotionEvent event, IllegalArgumentException e10) {
            super(Zd.l.f("\n    handler: " + kotlin.jvm.internal.D.b(handler.getClass()).r() + "\n    state: " + handler.getState() + "\n    view: " + handler.getView() + "\n    orchestrator: " + handler.getOrchestrator() + "\n    isEnabled: " + handler.getIsEnabled() + "\n    isActive: " + handler.getIsActive() + "\n    isAwaiting: " + handler.getIsAwaiting() + "\n    trackedPointersCount: " + ((C1069d) handler).trackedPointersIDsCount + "\n    trackedPointers: " + C3175i.V(((C1069d) handler).trackedPointerIDs, ", ", null, null, 0, null, null, 62, null) + "\n    while handling event: " + event + "\n    "), e10);
            kotlin.jvm.internal.l.g(handler, "handler");
            kotlin.jvm.internal.l.g(event, "event");
            kotlin.jvm.internal.l.g(e10, "e");
        }
    }

    /* JADX INFO: renamed from: Sb.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GestureHandler.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000fR\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u000fR\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u000fR\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u000fR\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u000fR\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u000fR\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u000fR\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u000fR\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u000fR\u0014\u0010(\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u000fR\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u000fR\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"LSb/d$b;", "", "<init>", "()V", "", "size", "Lqc/E;", "d", "(I)V", "", "value", "", "c", "(F)Z", "STATE_UNDETERMINED", "I", "STATE_FAILED", "STATE_BEGAN", "STATE_CANCELLED", "STATE_ACTIVE", "STATE_END", "HIT_SLOP_NONE", "F", "HIT_SLOP_LEFT_IDX", "HIT_SLOP_TOP_IDX", "HIT_SLOP_RIGHT_IDX", "HIT_SLOP_BOTTOM_IDX", "HIT_SLOP_WIDTH_IDX", "HIT_SLOP_HEIGHT_IDX", "DIRECTION_RIGHT", "DIRECTION_LEFT", "DIRECTION_UP", "DIRECTION_DOWN", "ACTION_TYPE_REANIMATED_WORKLET", "ACTION_TYPE_NATIVE_ANIMATED_EVENT", "ACTION_TYPE_JS_FUNCTION_OLD_API", "ACTION_TYPE_JS_FUNCTION_NEW_API", "POINTER_TYPE_TOUCH", "POINTER_TYPE_STYLUS", "POINTER_TYPE_MOUSE", "POINTER_TYPE_OTHER", "MAX_POINTERS_COUNT", "", "Landroid/view/MotionEvent$PointerProperties;", "pointerProps", "[Landroid/view/MotionEvent$PointerProperties;", "Landroid/view/MotionEvent$PointerCoords;", "pointerCoords", "[Landroid/view/MotionEvent$PointerCoords;", "", "nextEventCoalescingKey", "S", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(float value) {
            return !Float.isNaN(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int size) {
            if (C1069d.f8038K == null) {
                C1069d.f8038K = new MotionEvent.PointerProperties[12];
                C1069d.f8039L = new MotionEvent.PointerCoords[12];
            }
            while (size > 0) {
                MotionEvent.PointerProperties[] pointerPropertiesArr = C1069d.f8038K;
                MotionEvent.PointerCoords[] pointerCoordsArr = null;
                if (pointerPropertiesArr == null) {
                    kotlin.jvm.internal.l.u("pointerProps");
                    pointerPropertiesArr = null;
                }
                int i10 = size - 1;
                if (pointerPropertiesArr[i10] != null) {
                    return;
                }
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = C1069d.f8038K;
                if (pointerPropertiesArr2 == null) {
                    kotlin.jvm.internal.l.u("pointerProps");
                    pointerPropertiesArr2 = null;
                }
                pointerPropertiesArr2[i10] = new MotionEvent.PointerProperties();
                MotionEvent.PointerCoords[] pointerCoordsArr2 = C1069d.f8039L;
                if (pointerCoordsArr2 == null) {
                    kotlin.jvm.internal.l.u("pointerCoords");
                } else {
                    pointerCoordsArr = pointerCoordsArr2;
                }
                pointerCoordsArr[i10] = new MotionEvent.PointerCoords();
                size--;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: Sb.d$c, reason: from toString */
    /* JADX INFO: compiled from: GestureHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0014\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a\"\u0004\b \u0010\u001c¨\u0006!"}, d2 = {"LSb/d$c;", "", "", "pointerId", "", "x", "y", "absoluteX", "absoluteY", "<init>", "(IFFFF)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "F", "d", "()F", "h", "(F)V", "e", "i", "f", "g", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class PointerData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int pointerId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private float x;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private float y;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private float absoluteX;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private float absoluteY;

        public PointerData(int i10, float f10, float f11, float f12, float f13) {
            this.pointerId = i10;
            this.x = f10;
            this.y = f11;
            this.absoluteX = f12;
            this.absoluteY = f13;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getAbsoluteX() {
            return this.absoluteX;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getAbsoluteY() {
            return this.absoluteY;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPointerId() {
            return this.pointerId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final float getY() {
            return this.y;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PointerData)) {
                return false;
            }
            PointerData pointerData = (PointerData) other;
            return this.pointerId == pointerData.pointerId && Float.compare(this.x, pointerData.x) == 0 && Float.compare(this.y, pointerData.y) == 0 && Float.compare(this.absoluteX, pointerData.absoluteX) == 0 && Float.compare(this.absoluteY, pointerData.absoluteY) == 0;
        }

        public final void f(float f10) {
            this.absoluteX = f10;
        }

        public final void g(float f10) {
            this.absoluteY = f10;
        }

        public final void h(float f10) {
            this.x = f10;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.pointerId) * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.absoluteX)) * 31) + Float.hashCode(this.absoluteY);
        }

        public final void i(float f10) {
            this.y = f10;
        }

        public String toString() {
            return "PointerData(pointerId=" + this.pointerId + ", x=" + this.x + ", y=" + this.y + ", absoluteX=" + this.absoluteX + ", absoluteY=" + this.absoluteY + ")";
        }
    }

    public C1069d() {
        int[] iArr = new int[2];
        for (int i10 = 0; i10 < 2; i10++) {
            iArr[i10] = 0;
        }
        this.windowOffset = iArr;
        this.isEnabled = true;
        PointerData[] pointerDataArr = new PointerData[12];
        for (int i11 = 0; i11 < 12; i11++) {
            pointerDataArr[i11] = null;
        }
        this.trackedPointers = pointerDataArr;
        this.pointerType = 3;
    }

    private final void A() {
        this.allTouchesPayload = null;
        for (PointerData pointerData : this.trackedPointers) {
            if (pointerData != null) {
                m(pointerData);
            }
        }
    }

    private final int C() {
        int[] iArr;
        int i10 = 0;
        while (i10 < this.trackedPointersIDsCount) {
            int i11 = 0;
            while (true) {
                iArr = this.trackedPointerIDs;
                if (i11 >= iArr.length || iArr[i11] == i10) {
                    break;
                }
                i11++;
            }
            if (i11 == iArr.length) {
                return i10;
            }
            i10++;
        }
        return i10;
    }

    private final void D0(MotionEvent event) {
        int toolType = event.getToolType(event.getActionIndex());
        int i10 = 1;
        if (toolType == 1) {
            i10 = 0;
        } else if (toolType != 2) {
            i10 = 3;
            if (toolType == 3) {
                i10 = 2;
            }
        }
        this.pointerType = i10;
    }

    private final Activity F(Context context) {
        if (context instanceof ReactContext) {
            return ((ReactContext) context).getCurrentActivity();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return F(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private final boolean Z(int clickedButton) {
        int i10 = this.mouseButton;
        if (i10 == 0) {
            return clickedButton == 1;
        }
        return (clickedButton & i10) != 0;
    }

    private final void e0(int newState) {
        UiThreadUtil.assertOnUiThread();
        if (this.state == newState) {
            return;
        }
        if (this.trackedPointersCount > 0 && (newState == 5 || newState == 3 || newState == 1)) {
            p();
        }
        int i10 = this.state;
        this.state = newState;
        if (newState == 4) {
            short s10 = f8040M;
            f8040M = (short) (s10 + 1);
            this.eventCoalescingKey = s10;
        }
        i iVar = this.orchestrator;
        kotlin.jvm.internal.l.d(iVar);
        iVar.A(this, newState, i10);
        l0(newState, i10);
    }

    private final boolean f0(MotionEvent event) {
        if (event.getPointerCount() != this.trackedPointersIDsCount) {
            return true;
        }
        int length = this.trackedPointerIDs.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = this.trackedPointerIDs[i10];
            if (i11 != -1 && i11 != i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    private final MotionEvent k(MotionEvent event) throws a {
        int actionIndex;
        MotionEvent.PointerProperties[] pointerPropertiesArr;
        MotionEvent.PointerProperties[] pointerPropertiesArr2;
        MotionEvent.PointerCoords[] pointerCoordsArr;
        if (!f0(event)) {
            return event;
        }
        int actionMasked = event.getActionMasked();
        int i10 = 2;
        int i11 = 0;
        if (actionMasked == 0) {
            actionIndex = event.getActionIndex();
            if (this.trackedPointerIDs[event.getPointerId(actionIndex)] != -1) {
                if (this.trackedPointersIDsCount == 1) {
                    i10 = 0;
                } else {
                    i10 = 5;
                }
            }
        } else if (actionMasked == 1) {
            actionIndex = event.getActionIndex();
            if (this.trackedPointerIDs[event.getPointerId(actionIndex)] != -1) {
                if (this.trackedPointersIDsCount == 1) {
                    i10 = 1;
                } else {
                    i10 = 6;
                }
            }
        } else if (actionMasked == 5) {
            actionIndex = event.getActionIndex();
            if (this.trackedPointerIDs[event.getPointerId(actionIndex)] != -1) {
                if (this.trackedPointersIDsCount == 1) {
                    i10 = 0;
                } else {
                    i10 = 5;
                }
            }
        } else if (actionMasked != 6) {
            i10 = actionMasked;
            actionIndex = -1;
        } else {
            actionIndex = event.getActionIndex();
            if (this.trackedPointerIDs[event.getPointerId(actionIndex)] != -1) {
                if (this.trackedPointersIDsCount == 1) {
                    i10 = 1;
                } else {
                    i10 = 6;
                }
            }
        }
        INSTANCE.d(this.trackedPointersIDsCount);
        float rawX = event.getRawX() - event.getX();
        float rawY = event.getRawY() - event.getY();
        event.offsetLocation(rawX, rawY);
        int pointerCount = event.getPointerCount();
        int i12 = i10;
        int i13 = 0;
        while (true) {
            pointerPropertiesArr = null;
            MotionEvent.PointerCoords[] pointerCoordsArr2 = null;
            if (i11 >= pointerCount) {
                break;
            }
            int pointerId = event.getPointerId(i11);
            if (this.trackedPointerIDs[pointerId] != -1) {
                MotionEvent.PointerProperties[] pointerPropertiesArr3 = f8038K;
                if (pointerPropertiesArr3 == null) {
                    kotlin.jvm.internal.l.u("pointerProps");
                    pointerPropertiesArr3 = null;
                }
                event.getPointerProperties(i11, pointerPropertiesArr3[i13]);
                MotionEvent.PointerProperties[] pointerPropertiesArr4 = f8038K;
                if (pointerPropertiesArr4 == null) {
                    kotlin.jvm.internal.l.u("pointerProps");
                    pointerPropertiesArr4 = null;
                }
                MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr4[i13];
                kotlin.jvm.internal.l.d(pointerProperties);
                pointerProperties.id = this.trackedPointerIDs[pointerId];
                MotionEvent.PointerCoords[] pointerCoordsArr3 = f8039L;
                if (pointerCoordsArr3 == null) {
                    kotlin.jvm.internal.l.u("pointerCoords");
                } else {
                    pointerCoordsArr2 = pointerCoordsArr3;
                }
                event.getPointerCoords(i11, pointerCoordsArr2[i13]);
                if (i11 == actionIndex) {
                    i12 |= i13 << 8;
                }
                i13++;
            }
            i11++;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr5 = f8038K;
        if (pointerPropertiesArr5 == null) {
            kotlin.jvm.internal.l.u("pointerProps");
            pointerPropertiesArr5 = null;
        }
        if (pointerPropertiesArr5.length != 0) {
            MotionEvent.PointerCoords[] pointerCoordsArr4 = f8039L;
            if (pointerCoordsArr4 == null) {
                kotlin.jvm.internal.l.u("pointerCoords");
                pointerCoordsArr4 = null;
            }
            if (pointerCoordsArr4.length != 0) {
                try {
                    long downTime = event.getDownTime();
                    long eventTime = event.getEventTime();
                    MotionEvent.PointerProperties[] pointerPropertiesArr6 = f8038K;
                    if (pointerPropertiesArr6 == null) {
                        kotlin.jvm.internal.l.u("pointerProps");
                        pointerPropertiesArr2 = null;
                    } else {
                        pointerPropertiesArr2 = pointerPropertiesArr6;
                    }
                    MotionEvent.PointerCoords[] pointerCoordsArr5 = f8039L;
                    if (pointerCoordsArr5 == null) {
                        kotlin.jvm.internal.l.u("pointerCoords");
                        pointerCoordsArr = null;
                    } else {
                        pointerCoordsArr = pointerCoordsArr5;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(downTime, eventTime, i12, i13, pointerPropertiesArr2, pointerCoordsArr, event.getMetaState(), event.getButtonState(), event.getXPrecision(), event.getYPrecision(), event.getDeviceId(), event.getEdgeFlags(), event.getSource(), event.getFlags());
                    float f10 = -rawX;
                    float f11 = -rawY;
                    event.offsetLocation(f10, f11);
                    motionEventObtain.offsetLocation(f10, f11);
                    return motionEventObtain;
                } catch (IllegalArgumentException e10) {
                    throw new a(this, event, e10);
                }
            }
        }
        MotionEvent.PointerCoords[] pointerCoordsArr6 = f8039L;
        if (pointerCoordsArr6 == null) {
            kotlin.jvm.internal.l.u("pointerCoords");
            pointerCoordsArr6 = null;
        }
        int length = pointerCoordsArr6.length;
        MotionEvent.PointerProperties[] pointerPropertiesArr7 = f8038K;
        if (pointerPropertiesArr7 == null) {
            kotlin.jvm.internal.l.u("pointerProps");
        } else {
            pointerPropertiesArr = pointerPropertiesArr7;
        }
        throw new IllegalStateException("pointerCoords.size=" + length + ", pointerProps.size=" + pointerPropertiesArr.length);
    }

    private final void l(PointerData pointerData) {
        if (this.changedTouchesPayload == null) {
            this.changedTouchesPayload = Arguments.createArray();
        }
        WritableArray writableArray = this.changedTouchesPayload;
        kotlin.jvm.internal.l.d(writableArray);
        writableArray.pushMap(s(pointerData));
    }

    private final void m(PointerData pointerData) {
        if (this.allTouchesPayload == null) {
            this.allTouchesPayload = Arguments.createArray();
        }
        WritableArray writableArray = this.allTouchesPayload;
        kotlin.jvm.internal.l.d(writableArray);
        writableArray.pushMap(s(pointerData));
    }

    private final void p() {
        this.touchEventType = 4;
        this.changedTouchesPayload = null;
        A();
        for (PointerData pointerData : this.trackedPointers) {
            if (pointerData != null) {
                l(pointerData);
            }
        }
        this.trackedPointersCount = 0;
        C3175i.p(this.trackedPointers, null, 0, 0, 6, null);
        w();
    }

    private final WritableMap s(PointerData pointerData) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", pointerData.getPointerId());
        writableMapCreateMap.putDouble("x", C1950e0.f(pointerData.getX()));
        writableMapCreateMap.putDouble("y", C1950e0.f(pointerData.getY()));
        writableMapCreateMap.putDouble("absoluteX", C1950e0.f(pointerData.getAbsoluteX()));
        writableMapCreateMap.putDouble("absoluteY", C1950e0.f(pointerData.getAbsoluteY()));
        return writableMapCreateMap;
    }

    private final void v(MotionEvent event, MotionEvent sourceEvent) {
        this.changedTouchesPayload = null;
        this.touchEventType = 1;
        int pointerId = event.getPointerId(event.getActionIndex());
        this.trackedPointers[pointerId] = new PointerData(pointerId, event.getX(event.getActionIndex()), event.getY(event.getActionIndex()), (sourceEvent.getX(event.getActionIndex()) + (sourceEvent.getRawX() - sourceEvent.getX())) - this.windowOffset[0], (sourceEvent.getY(event.getActionIndex()) + (sourceEvent.getRawY() - sourceEvent.getY())) - this.windowOffset[1]);
        this.trackedPointersCount++;
        PointerData pointerData = this.trackedPointers[pointerId];
        kotlin.jvm.internal.l.d(pointerData);
        l(pointerData);
        A();
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(C1069d c1069d) {
        c1069d.o();
    }

    private final void x(MotionEvent event, MotionEvent sourceEvent) {
        this.changedTouchesPayload = null;
        this.touchEventType = 2;
        float rawX = sourceEvent.getRawX() - sourceEvent.getX();
        float rawY = sourceEvent.getRawY() - sourceEvent.getY();
        int pointerCount = event.getPointerCount();
        int i10 = 0;
        for (int i11 = 0; i11 < pointerCount; i11++) {
            PointerData pointerData = this.trackedPointers[event.getPointerId(i11)];
            if (pointerData != null && (pointerData.getX() != event.getX(i11) || pointerData.getY() != event.getY(i11))) {
                pointerData.h(event.getX(i11));
                pointerData.i(event.getY(i11));
                pointerData.f((sourceEvent.getX(i11) + rawX) - this.windowOffset[0]);
                pointerData.g((sourceEvent.getY(i11) + rawY) - this.windowOffset[1]);
                l(pointerData);
                i10++;
            }
        }
        if (i10 > 0) {
            A();
            w();
        }
    }

    private final void y(MotionEvent event, MotionEvent sourceEvent) {
        A();
        this.changedTouchesPayload = null;
        this.touchEventType = 3;
        int pointerId = event.getPointerId(event.getActionIndex());
        this.trackedPointers[pointerId] = new PointerData(pointerId, event.getX(event.getActionIndex()), event.getY(event.getActionIndex()), (sourceEvent.getX(event.getActionIndex()) + (sourceEvent.getRawX() - sourceEvent.getX())) - this.windowOffset[0], (sourceEvent.getY(event.getActionIndex()) + (sourceEvent.getRawY() - sourceEvent.getY())) - this.windowOffset[1]);
        PointerData pointerData = this.trackedPointers[pointerId];
        kotlin.jvm.internal.l.d(pointerData);
        l(pointerData);
        this.trackedPointers[pointerId] = null;
        this.trackedPointersCount--;
        w();
    }

    public final C1069d<ConcreteGestureHandlerT> A0(int mouseButton) {
        this.mouseButton = mouseButton;
        return this;
    }

    public final void B() {
        int i10 = this.state;
        if (i10 == 4 || i10 == 0 || i10 == 2) {
            e0(1);
        }
    }

    public final void B0(boolean z10) {
        this.needsPointerData = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1069d<?> C0(r listener) {
        this.onTouchEventListener = listener;
        return this;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final int getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getActivationIndex() {
        return this.activationIndex;
    }

    public final ConcreteGestureHandlerT E0(boolean shouldCancelWhenOutside) {
        ConcreteGestureHandlerT concretegesturehandlert = (ConcreteGestureHandlerT) q0();
        concretegesturehandlert.shouldCancelWhenOutside = shouldCancelWhenOutside;
        return concretegesturehandlert;
    }

    public final void F0(boolean z10) {
        this.shouldResetProgress = z10;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final short getEventCoalescingKey() {
        return this.eventCoalescingKey;
    }

    public final void G0(int i10) {
        this.tag = i10;
    }

    public final float H() {
        return (this.lastAbsolutePositionX + this.lastEventOffsetX) - this.windowOffset[0];
    }

    protected final boolean H0(MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (sourceEvent.getToolType(0) == 3) {
            if (sourceEvent.getAction() == 0 || sourceEvent.getAction() == 1 || sourceEvent.getAction() == 6 || sourceEvent.getAction() == 5 || !(sourceEvent.getAction() == 2 || Z(sourceEvent.getActionButton()))) {
                return false;
            }
            if (sourceEvent.getAction() == 2 && !Z(sourceEvent.getButtonState())) {
                return false;
            }
        }
        return true;
    }

    public final float I() {
        return (this.lastAbsolutePositionY + this.lastEventOffsetY) - this.windowOffset[1];
    }

    public boolean I0(C1069d<?> handler) {
        e eVar;
        kotlin.jvm.internal.l.g(handler, "handler");
        if (handler == this || (eVar = this.interactionController) == null) {
            return false;
        }
        return eVar.c(this, handler);
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final float getLastAbsolutePositionX() {
        return this.lastAbsolutePositionX;
    }

    public boolean J0(C1069d<?> handler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        if (handler == this) {
            return true;
        }
        e eVar = this.interactionController;
        if (eVar != null) {
            return eVar.b(this, handler);
        }
        return false;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final float getLastAbsolutePositionY() {
        return this.lastAbsolutePositionY;
    }

    public boolean K0(C1069d<?> handler) {
        e eVar;
        kotlin.jvm.internal.l.g(handler, "handler");
        if (handler == this || (eVar = this.interactionController) == null) {
            return false;
        }
        return eVar.a(this, handler);
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getNeedsPointerData() {
        return this.needsPointerData;
    }

    public final boolean L0(C1069d<?> handler) {
        e eVar;
        kotlin.jvm.internal.l.g(handler, "handler");
        if (handler == this || (eVar = this.interactionController) == null) {
            return false;
        }
        return eVar.d(this, handler);
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final int getNumberOfPointers() {
        return this.numberOfPointers;
    }

    public final void M0(int pointerId) {
        int[] iArr = this.trackedPointerIDs;
        if (iArr[pointerId] == -1) {
            iArr[pointerId] = C();
            this.trackedPointersIDsCount++;
        }
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    protected final i getOrchestrator() {
        return this.orchestrator;
    }

    public final void N0(int pointerId) {
        int[] iArr = this.trackedPointerIDs;
        if (iArr[pointerId] != -1) {
            iArr[pointerId] = -1;
            this.trackedPointersIDsCount--;
        }
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final int getPointerType() {
        return this.pointerType;
    }

    protected final PointF O0(PointF point) {
        PointF pointFK;
        kotlin.jvm.internal.l.g(point, "point");
        i iVar = this.orchestrator;
        if (iVar != null && (pointFK = iVar.K(this.view, point)) != null) {
            return pointFK;
        }
        point.x = Float.NaN;
        point.y = Float.NaN;
        return point;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getShouldResetProgress() {
        return this.shouldResetProgress;
    }

    public final void P0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (event.getActionMasked() == 0 || event.getActionMasked() == 5) {
            v(event, sourceEvent);
            x(event, sourceEvent);
        } else if (event.getActionMasked() == 1 || event.getActionMasked() == 6) {
            x(event, sourceEvent);
            y(event, sourceEvent);
        } else if (event.getActionMasked() == 2) {
            x(event, sourceEvent);
        }
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final boolean Q0() {
        int i10;
        return (!this.isEnabled || (i10 = this.state) == 1 || i10 == 3 || i10 == 5 || this.trackedPointersIDsCount <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final int getTag() {
        return this.tag;
    }

    public final void R0(Fc.a<E> closure) {
        kotlin.jvm.internal.l.g(closure, "closure");
        this.isWithinBounds = true;
        closure.invoke();
        this.isWithinBounds = false;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final int getTouchEventType() {
        return this.touchEventType;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final int getTrackedPointersCount() {
        return this.trackedPointersCount;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public final void V(MotionEvent transformedEvent, MotionEvent sourceEvent) {
        int i10;
        kotlin.jvm.internal.l.g(transformedEvent, "transformedEvent");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        if (!this.isEnabled || (i10 = this.state) == 3 || i10 == 1 || i10 == 5 || this.trackedPointersIDsCount < 1) {
            return;
        }
        try {
            MotionEvent[] motionEventArr = {k(transformedEvent), k(sourceEvent)};
            MotionEvent motionEvent = motionEventArr[0];
            MotionEvent motionEvent2 = motionEventArr[1];
            this.x = motionEvent.getX();
            this.y = motionEvent.getY();
            this.numberOfPointers = motionEvent.getPointerCount();
            boolean zD0 = d0(this.view, this.x, this.y);
            this.isWithinBounds = zD0;
            if (this.shouldCancelWhenOutside && !zD0) {
                int i11 = this.state;
                if (i11 == 4) {
                    o();
                    return;
                } else {
                    if (i11 == 2) {
                        B();
                        return;
                    }
                    return;
                }
            }
            k kVar = k.f8101a;
            this.lastAbsolutePositionX = kVar.b(motionEvent, true);
            this.lastAbsolutePositionY = kVar.c(motionEvent, true);
            this.lastEventOffsetX = motionEvent.getRawX() - motionEvent.getX();
            this.lastEventOffsetY = motionEvent.getRawY() - motionEvent.getY();
            if (sourceEvent.getAction() == 0 || sourceEvent.getAction() == 9 || sourceEvent.getAction() == 7) {
                D0(sourceEvent);
            }
            if (sourceEvent.getAction() == 9 || sourceEvent.getAction() == 7 || sourceEvent.getAction() == 10) {
                i0(motionEvent, motionEvent2);
            } else {
                h0(motionEvent, motionEvent2);
            }
            if (!kotlin.jvm.internal.l.c(motionEvent, transformedEvent)) {
                motionEvent.recycle();
            }
            if (kotlin.jvm.internal.l.c(motionEvent2, sourceEvent)) {
                return;
            }
            motionEvent2.recycle();
        } catch (a unused) {
            B();
        }
    }

    public final boolean W(C1069d<?> other) {
        kotlin.jvm.internal.l.g(other, "other");
        int length = this.trackedPointerIDs.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.trackedPointerIDs[i10] != -1 && other.trackedPointerIDs[i10] != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final boolean getIsAwaiting() {
        return this.isAwaiting;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0018, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a0(Sb.C1069d<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "of"
            kotlin.jvm.internal.l.g(r4, r0)
            android.view.View r0 = r3.view
            r1 = 0
            if (r0 == 0) goto Lf
            android.view.ViewParent r0 = r0.getParent()
            goto L10
        Lf:
            r0 = r1
        L10:
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L17
            android.view.View r0 = (android.view.View) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L2f
            android.view.View r2 = r4.view
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L24
            r4 = 1
            return r4
        L24:
            android.view.ViewParent r0 = r0.getParent()
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L17
            android.view.View r0 = (android.view.View) r0
            goto L18
        L2f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Sb.C1069d.a0(Sb.d):boolean");
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final boolean getIsWithinBounds() {
        return this.isWithinBounds;
    }

    public final boolean d0(View view, float posX, float posY) {
        float f10;
        Rb.g.Companion companion = Rb.g.INSTANCE;
        kotlin.jvm.internal.l.d(view);
        if (companion.e(view)) {
            return companion.c(view, posX, posY);
        }
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = this.hitSlop;
        float f11 = 0.0f;
        if (fArr != null) {
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[2];
            float f15 = fArr[3];
            Companion companion2 = INSTANCE;
            float f16 = companion2.c(f12) ? 0.0f - f12 : 0.0f;
            f11 = companion2.c(f13) ? 0.0f - f13 : 0.0f;
            if (companion2.c(f14)) {
                width += f14;
            }
            if (companion2.c(f15)) {
                height += f15;
            }
            float f17 = fArr[4];
            float f18 = fArr[5];
            if (companion2.c(f17)) {
                if (!companion2.c(f12)) {
                    f16 = width - f17;
                } else if (!companion2.c(f14)) {
                    width = f17 + f16;
                }
            }
            if (companion2.c(f18)) {
                if (!companion2.c(f13)) {
                    f11 = height - f18;
                } else if (!companion2.c(f15)) {
                    height = f18 + f11;
                }
            }
            f10 = f11;
            f11 = f16;
        } else {
            f10 = 0.0f;
        }
        return f11 <= posX && posX <= width && f10 <= posY && posY <= height;
    }

    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        e0(1);
    }

    public final void i() {
        j(false);
    }

    protected void i0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
    }

    public void j(boolean force) {
        if (!this.manualActivation || force) {
            int i10 = this.state;
            if (i10 == 0 || i10 == 2) {
                e0(4);
            }
        }
    }

    public final void m0(View view, i orchestrator) {
        if (this.view != null || this.orchestrator != null) {
            throw new IllegalStateException("Already prepared or hasn't been reset");
        }
        Arrays.fill(this.trackedPointerIDs, -1);
        this.trackedPointersIDsCount = 0;
        this.state = 0;
        this.view = view;
        this.orchestrator = orchestrator;
        Activity activityF = F(view != null ? view.getContext() : null);
        View viewFindViewById = activityF != null ? activityF.findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            viewFindViewById.getLocationOnScreen(this.windowOffset);
        } else {
            int[] iArr = this.windowOffset;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        j0();
    }

    public final void n() {
        if (this.state == 0) {
            e0(2);
        }
    }

    public final void n0() {
        this.view = null;
        this.orchestrator = null;
        Arrays.fill(this.trackedPointerIDs, -1);
        this.trackedPointersIDsCount = 0;
        this.trackedPointersCount = 0;
        C3175i.p(this.trackedPointers, null, 0, 0, 6, null);
        this.touchEventType = 0;
        k0();
    }

    public final void o() {
        int i10 = this.state;
        if (i10 == 4 || i10 == 0 || i10 == 2 || this.isAwaiting) {
            g0();
            e0(3);
        }
    }

    public void o0() {
        this.needsPointerData = false;
        this.manualActivation = false;
        this.shouldCancelWhenOutside = false;
        this.isEnabled = true;
        this.hitSlop = null;
    }

    public final WritableArray q() {
        WritableArray writableArray = this.allTouchesPayload;
        this.allTouchesPayload = null;
        return writableArray;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ConcreteGestureHandlerT q0() {
        kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type ConcreteGestureHandlerT of com.swmansion.gesturehandler.core.GestureHandler");
        return this;
    }

    public final WritableArray r() {
        WritableArray writableArray = this.changedTouchesPayload;
        this.changedTouchesPayload = null;
        return writableArray;
    }

    public final void r0(int i10) {
        this.actionType = i10;
    }

    public final void s0(int i10) {
        this.activationIndex = i10;
    }

    public void t(MotionEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        r rVar = this.onTouchEventListener;
        if (rVar != null) {
            rVar.a(q0(), event);
        }
    }

    public final void t0(boolean z10) {
        this.isActive = z10;
    }

    public String toString() {
        String simpleName;
        View view = this.view;
        if (view == null) {
            simpleName = null;
        } else {
            kotlin.jvm.internal.l.d(view);
            simpleName = view.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "@[" + this.tag + "]:" + simpleName;
    }

    public void u(int newState, int prevState) {
        r rVar = this.onTouchEventListener;
        if (rVar != null) {
            rVar.b(q0(), newState, prevState);
        }
    }

    public final void u0(boolean z10) {
        this.isAwaiting = z10;
    }

    public final ConcreteGestureHandlerT v0(boolean enabled) {
        final ConcreteGestureHandlerT concretegesturehandlert = (ConcreteGestureHandlerT) q0();
        if (concretegesturehandlert.view != null && concretegesturehandlert.isEnabled != enabled) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: Sb.c
                @Override // java.lang.Runnable
                public final void run() {
                    C1069d.w0(this.f8036q);
                }
            });
        }
        concretegesturehandlert.isEnabled = enabled;
        return concretegesturehandlert;
    }

    public void w() {
        r rVar;
        if (this.changedTouchesPayload == null || (rVar = this.onTouchEventListener) == null) {
            return;
        }
        rVar.c(q0());
    }

    public final ConcreteGestureHandlerT x0(float leftPad, float topPad, float rightPad, float bottomPad, float width, float height) {
        ConcreteGestureHandlerT concretegesturehandlert = (ConcreteGestureHandlerT) q0();
        if (concretegesturehandlert.hitSlop == null) {
            concretegesturehandlert.hitSlop = new float[6];
        }
        float[] fArr = concretegesturehandlert.hitSlop;
        kotlin.jvm.internal.l.d(fArr);
        fArr[0] = leftPad;
        float[] fArr2 = concretegesturehandlert.hitSlop;
        kotlin.jvm.internal.l.d(fArr2);
        fArr2[1] = topPad;
        float[] fArr3 = concretegesturehandlert.hitSlop;
        kotlin.jvm.internal.l.d(fArr3);
        fArr3[2] = rightPad;
        float[] fArr4 = concretegesturehandlert.hitSlop;
        kotlin.jvm.internal.l.d(fArr4);
        fArr4[3] = bottomPad;
        float[] fArr5 = concretegesturehandlert.hitSlop;
        kotlin.jvm.internal.l.d(fArr5);
        fArr5[4] = width;
        float[] fArr6 = concretegesturehandlert.hitSlop;
        kotlin.jvm.internal.l.d(fArr6);
        fArr6[5] = height;
        Companion companion = INSTANCE;
        if (companion.c(width) && companion.c(leftPad) && companion.c(rightPad)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined");
        }
        if (companion.c(width) && !companion.c(leftPad) && !companion.c(rightPad)) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined");
        }
        if (companion.c(height) && companion.c(bottomPad) && companion.c(topPad)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined");
        }
        if (!companion.c(height) || companion.c(bottomPad) || companion.c(topPad)) {
            return concretegesturehandlert;
        }
        throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined");
    }

    public final ConcreteGestureHandlerT y0(e controller) {
        ConcreteGestureHandlerT concretegesturehandlert = (ConcreteGestureHandlerT) q0();
        concretegesturehandlert.interactionController = controller;
        return concretegesturehandlert;
    }

    public final void z() {
        int i10 = this.state;
        if (i10 == 2 || i10 == 4) {
            e0(5);
        }
    }

    public final ConcreteGestureHandlerT z0(boolean manualActivation) {
        ConcreteGestureHandlerT concretegesturehandlert = (ConcreteGestureHandlerT) q0();
        concretegesturehandlert.manualActivation = manualActivation;
        return concretegesturehandlert;
    }

    protected void g0() {
    }

    protected void j0() {
    }

    protected void k0() {
    }

    public void p0() {
    }

    protected void l0(int newState, int previousState) {
    }
}
