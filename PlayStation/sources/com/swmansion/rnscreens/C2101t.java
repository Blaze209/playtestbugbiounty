package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1394l0;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p277rc.C3181o;

/* JADX INFO: renamed from: com.swmansion.rnscreens.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u008f\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0006R!\u0011+\u0016:B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J7\u0010+\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0014¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0014¢\u0006\u0004\b6\u00105J7\u0010;\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000bH\u0014¢\u0006\u0004\b;\u0010,J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u0015H\u0000¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0015¢\u0006\u0004\b@\u0010>J\r\u0010A\u001a\u00020\u0015¢\u0006\u0004\bA\u0010BJ!\u0010F\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u000b2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0015\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\b2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0015\u0010:\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u000b¢\u0006\u0004\b:\u0010\u001eJ\r\u0010Q\u001a\u00020\b¢\u0006\u0004\bQ\u0010\nJ\r\u0010R\u001a\u00020\b¢\u0006\u0004\bR\u0010\nJ\u0019\u0010U\u001a\u00020\u00152\b\u0010T\u001a\u0004\u0018\u00010SH\u0017¢\u0006\u0004\bU\u0010VJ\u001f\u00108\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0015H\u0000¢\u0006\u0004\b8\u0010\"J\u000f\u0010W\u001a\u00020\bH\u0014¢\u0006\u0004\bW\u0010\nJ\u000f\u00109\u001a\u00020\bH\u0000¢\u0006\u0004\b9\u0010\nJ\u000f\u0010X\u001a\u00020\bH\u0000¢\u0006\u0004\bX\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010Y\u001a\u0004\bZ\u0010[R$\u0010b\u001a\u0004\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u00103\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010I\u001a\u0004\u0018\u00010H2\b\u0010i\u001a\u0004\u0018\u00010H8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010j\u001a\u0004\bk\u0010lR\u0016\u0010n\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010mR\"\u0010u\u001a\u00020o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0085\u0001\u001a\u00020~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u0087\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010m\u001a\u0005\b\u0087\u0001\u0010B\"\u0005\b\u0088\u0001\u0010>R,\u0010M\u001a\u0004\u0018\u00010\u000b2\b\u0010i\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u0092\u0001\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0005\b\u0091\u0001\u0010OR*\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b7\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R&\u0010\u009c\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010m\u001a\u0005\b\u009a\u0001\u0010B\"\u0005\b\u009b\u0001\u0010>R&\u0010\u009e\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010m\u001a\u0005\b\u009e\u0001\u0010B\"\u0005\b\u009f\u0001\u0010>R\u0018\u0010¡\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010mR3\u0010¨\u0001\u001a\u00030¢\u00012\u0007\u0010i\u001a\u00030¢\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010\u0099\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R&\u0010¬\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010m\u001a\u0005\bª\u0001\u0010B\"\u0005\b«\u0001\u0010>R1\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R(\u0010º\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¶\u0001\u0010£\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0005\b¹\u0001\u0010\u001eR(\u0010¾\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b»\u0001\u0010£\u0001\u001a\u0006\b¼\u0001\u0010¸\u0001\"\u0005\b½\u0001\u0010\u001eR&\u0010Â\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0001\u0010m\u001a\u0005\bÀ\u0001\u0010B\"\u0005\bÁ\u0001\u0010>R*\u0010Æ\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010\u0099\u0001\u001a\u0006\bÄ\u0001\u0010¥\u0001\"\u0006\bÅ\u0001\u0010§\u0001R&\u0010Ê\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÇ\u0001\u0010m\u001a\u0005\bÈ\u0001\u0010B\"\u0005\bÉ\u0001\u0010>R7\u0010Ò\u0001\u001a\u0005\u0018\u00010Ë\u00012\t\u0010i\u001a\u0005\u0018\u00010Ë\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R5\u0010Ó\u0001\u001a\u0004\u0018\u00010L2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010L8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÔ\u0001\u0010\u008e\u0001\u001a\u0006\bÕ\u0001\u0010\u0090\u0001\"\u0005\bÖ\u0001\u0010OR6\u0010Û\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010×\u0001\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010\u0094\u0001\u001a\u0006\bÙ\u0001\u0010\u0095\u0001\"\u0006\bÚ\u0001\u0010\u0097\u0001R=\u0010á\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0087\u000e¢\u0006\u001f\n\u0006\bÝ\u0001\u0010\u0094\u0001\u0012\u0005\bà\u0001\u0010\n\u001a\u0006\bÞ\u0001\u0010\u0095\u0001\"\u0006\bß\u0001\u0010\u0097\u0001R=\u0010â\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010â\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u0087\u000e¢\u0006\u001f\n\u0006\bã\u0001\u0010\u008a\u0001\u0012\u0005\bç\u0001\u0010\n\u001a\u0006\bä\u0001\u0010\u008c\u0001\"\u0006\bå\u0001\u0010æ\u0001R=\u0010è\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010è\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u0087\u000e¢\u0006\u001f\n\u0006\bé\u0001\u0010\u008a\u0001\u0012\u0005\bì\u0001\u0010\n\u001a\u0006\bê\u0001\u0010\u008c\u0001\"\u0006\bë\u0001\u0010æ\u0001R=\u0010ò\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010í\u0001\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0087\u000e¢\u0006\u001f\n\u0006\bî\u0001\u0010\u0094\u0001\u0012\u0005\bñ\u0001\u0010\n\u001a\u0006\bï\u0001\u0010\u0095\u0001\"\u0006\bð\u0001\u0010\u0097\u0001R6\u0010÷\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010ó\u0001\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bô\u0001\u0010\u0094\u0001\u001a\u0006\bõ\u0001\u0010\u0095\u0001\"\u0006\bö\u0001\u0010\u0097\u0001R&\u0010û\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bø\u0001\u0010m\u001a\u0005\bù\u0001\u0010B\"\u0005\bú\u0001\u0010>R\u0016\u0010ý\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010BR\u0015\u0010ÿ\u0001\u001a\u0004\u0018\u00010#8F¢\u0006\u0007\u001a\u0005\bþ\u0001\u0010%R\u001d\u0010\u0083\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0080\u00028F¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0017\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0084\u00028F¢\u0006\b\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0017\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u0088\u00028F¢\u0006\b\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0016\u0010\u008e\u0002\u001a\u0004\u0018\u00010-8F¢\u0006\b\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002¨\u0006\u0090\u0002"}, d2 = {"Lcom/swmansion/rnscreens/t;", "Lcom/swmansion/rnscreens/g;", "Lcom/swmansion/rnscreens/w$a;", "LXb/b;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "<init>", "(Lcom/facebook/react/uimanager/D0;)V", "Lqc/E;", "x", "()V", "", Snapshot.WIDTH, Snapshot.HEIGHT, "y", "(II)V", "offsetY", "c", "(III)V", "Landroid/view/ViewGroup;", "viewGroup", "", "g", "(Landroid/view/ViewGroup;)Z", "parent", "f", "(Landroid/view/ViewGroup;)V", "w", "headerHeight", "p", "(I)V", "detentIndex", "isStable", "d", "(IZ)V", "Landroidx/fragment/app/i;", "getAssociatedFragment", "()Landroidx/fragment/app/i;", "changed", "left", "top", "right", "bottom", "a", "(ZIIII)V", "Lcom/swmansion/rnscreens/w;", "wrapper", "u", "(Lcom/swmansion/rnscreens/w;)V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "dispatchSaveInstanceState", "(Landroid/util/SparseArray;)V", "dispatchRestoreInstanceState", "l", "t", "r", "b", "onLayout", "coordinatorLayoutDidChange", "q", "(Z)V", "transitioning", "setTransitioning", "o", "()Z", "layerType", "Landroid/graphics/Paint;", "paint", "setLayerType", "(ILandroid/graphics/Paint;)V", "Lcom/swmansion/rnscreens/t$a;", "activityState", "setActivityState", "(Lcom/swmansion/rnscreens/t$a;)V", "", "screenOrientation", "setScreenOrientation", "(Ljava/lang/String;)V", "mode", "v", "e", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onAttachedToWindow", "s", "Lcom/facebook/react/uimanager/D0;", "getReactContext", "()Lcom/facebook/react/uimanager/D0;", "Lcom/swmansion/rnscreens/B;", "Lcom/swmansion/rnscreens/B;", "getFragmentWrapper", "()Lcom/swmansion/rnscreens/B;", "setFragmentWrapper", "(Lcom/swmansion/rnscreens/B;)V", "fragmentWrapper", "Lcom/swmansion/rnscreens/v;", "Lcom/swmansion/rnscreens/v;", "getContainer", "()Lcom/swmansion/rnscreens/v;", "setContainer", "(Lcom/swmansion/rnscreens/v;)V", "value", "Lcom/swmansion/rnscreens/t$a;", "getActivityState", "()Lcom/swmansion/rnscreens/t$a;", "Z", "isTransitioning", "Lcom/swmansion/rnscreens/t$e;", "Lcom/swmansion/rnscreens/t$e;", "getStackPresentation", "()Lcom/swmansion/rnscreens/t$e;", "setStackPresentation", "(Lcom/swmansion/rnscreens/t$e;)V", "stackPresentation", "Lcom/swmansion/rnscreens/t$c;", "z", "Lcom/swmansion/rnscreens/t$c;", "getReplaceAnimation", "()Lcom/swmansion/rnscreens/t$c;", "setReplaceAnimation", "(Lcom/swmansion/rnscreens/t$c;)V", "replaceAnimation", "Lcom/swmansion/rnscreens/t$d;", "A", "Lcom/swmansion/rnscreens/t$d;", "getStackAnimation", "()Lcom/swmansion/rnscreens/t$d;", "setStackAnimation", "(Lcom/swmansion/rnscreens/t$d;)V", "stackAnimation", "B", "isGestureEnabled", "setGestureEnabled", "C", "Ljava/lang/Integer;", "getScreenOrientation", "()Ljava/lang/Integer;", "D", "Ljava/lang/String;", "getScreenId", "()Ljava/lang/String;", "setScreenId", "screenId", "E", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setStatusBarAnimated", "(Ljava/lang/Boolean;)V", "isStatusBarAnimated", "F", "h", "setBeingRemoved", "isBeingRemoved", "G", "isSheetGrabberVisible", "setSheetGrabberVisible", "H", "shouldUpdateSheetCornerRadius", "", "I", "getSheetCornerRadius", "()F", "setSheetCornerRadius", "(F)V", "sheetCornerRadius", "J", "getSheetExpandsWhenScrolledToEdge", "setSheetExpandsWhenScrolledToEdge", "sheetExpandsWhenScrolledToEdge", "", "", "K", "Ljava/util/List;", "getSheetDetents", "()Ljava/util/List;", "setSheetDetents", "(Ljava/util/List;)V", "sheetDetents", "L", "getSheetLargestUndimmedDetentIndex", "()I", "setSheetLargestUndimmedDetentIndex", "sheetLargestUndimmedDetentIndex", "M", "getSheetInitialDetentIndex", "setSheetInitialDetentIndex", "sheetInitialDetentIndex", "N", "getSheetClosesOnTouchOutside", "setSheetClosesOnTouchOutside", "sheetClosesOnTouchOutside", "O", "getSheetElevation", "setSheetElevation", "sheetElevation", "P", "getShouldTriggerPostponedTransitionAfterLayout", "setShouldTriggerPostponedTransitionAfterLayout", "shouldTriggerPostponedTransitionAfterLayout", "Lcom/swmansion/rnscreens/y;", "Q", "Lcom/swmansion/rnscreens/y;", "getFooter", "()Lcom/swmansion/rnscreens/y;", "setFooter", "(Lcom/swmansion/rnscreens/y;)V", "footer", "statusBarStyle", "R", "getStatusBarStyle", "setStatusBarStyle", "statusBarHidden", "S", "m", "setStatusBarHidden", "isStatusBarHidden", "statusBarTranslucent", "T", "n", "setStatusBarTranslucent", "isStatusBarTranslucent$annotations", "isStatusBarTranslucent", "statusBarColor", "U", "getStatusBarColor", "setStatusBarColor", "(Ljava/lang/Integer;)V", "getStatusBarColor$annotations", "navigationBarColor", "V", "getNavigationBarColor", "setNavigationBarColor", "getNavigationBarColor$annotations", "navigationBarTranslucent", "W", "k", "setNavigationBarTranslucent", "isNavigationBarTranslucent$annotations", "isNavigationBarTranslucent", "navigationBarHidden", "a0", "j", "setNavigationBarHidden", "isNavigationBarHidden", "b0", "getNativeBackButtonDismissalEnabled", "setNativeBackButtonDismissalEnabled", "nativeBackButtonDismissalEnabled", "i", "isNativeStackScreen", "getFragment", "fragment", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getSheetBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "sheetBehavior", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "getReactEventDispatcher", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "reactEventDispatcher", "Lcom/swmansion/rnscreens/X;", "getHeaderConfig", "()Lcom/swmansion/rnscreens/X;", "headerConfig", "getContentWrapper", "()Lcom/swmansion/rnscreens/w;", "contentWrapper", "c0", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class C2101t extends AbstractC2089g implements C2104w.a, Xb.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private d stackAnimation;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean isGestureEnabled;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private Integer screenOrientation;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private String screenId;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Boolean isStatusBarAnimated;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean isBeingRemoved;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean isSheetGrabberVisible;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean shouldUpdateSheetCornerRadius;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private float sheetCornerRadius;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean sheetExpandsWhenScrolledToEdge;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private List<Double> sheetDetents;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private int sheetLargestUndimmedDetentIndex;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private int sheetInitialDetentIndex;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private boolean sheetClosesOnTouchOutside;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private float sheetElevation;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private boolean shouldTriggerPostponedTransitionAfterLayout;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private C2106y footer;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private String statusBarStyle;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private Boolean isStatusBarHidden;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private Boolean isStatusBarTranslucent;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private Integer statusBarColor;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private Integer navigationBarColor;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private Boolean isNavigationBarTranslucent;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private Boolean isNavigationBarHidden;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    private boolean nativeBackButtonDismissalEnabled;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final D0 reactContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private B fragmentWrapper;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private C2103v container;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private a activityState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isTransitioning;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private e stackPresentation;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private c replaceAnimation;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$a */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/t$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        INACTIVE,
        TRANSITIONING_OR_BELOW_TOP,
        ON_TOP;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30533x = p382yc.a.a(b());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$c */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/swmansion/rnscreens/t$c;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum c {
        PUSH,
        POP;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30537w = p382yc.a.a(b());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$d */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/swmansion/rnscreens/t$d;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "x", "y", "z", "A", "B", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum d {
        DEFAULT,
        NONE,
        FADE,
        SLIDE_FROM_BOTTOM,
        SLIDE_FROM_RIGHT,
        SLIDE_FROM_LEFT,
        FADE_FROM_BOTTOM,
        IOS_FROM_RIGHT,
        IOS_FROM_LEFT;


        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30541D = p382yc.a.a(b());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$e */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/t$e;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum e {
        PUSH,
        MODAL,
        TRANSPARENT_MODAL,
        FORM_SHEET;


        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30554y = p382yc.a.a(b());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$f */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30555a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.TRANSPARENT_MODAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.FORM_SHEET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30555a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$g */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/swmansion/rnscreens/t$g;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "x", "y", "z", "A", "B", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum g {
        ORIENTATION,
        COLOR,
        STYLE,
        TRANSLUCENT,
        HIDDEN,
        ANIMATED,
        NAVIGATION_BAR_COLOR,
        NAVIGATION_BAR_TRANSLUCENT,
        NAVIGATION_BAR_HIDDEN;


        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30559D = p382yc.a.a(b());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.t$h */
    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/swmansion/rnscreens/t$h", "Lcom/facebook/react/bridge/GuardedRunnable;", "Lqc/E;", "runGuarded", "()V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h extends GuardedRunnable {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f30568u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f30569v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(int i10, int i11, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f30568u = i10;
            this.f30569v = i11;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            UIManagerModule uIManagerModule = (UIManagerModule) C2101t.this.getReactContext().getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.updateNodeSize(C2101t.this.getId(), this.f30568u, this.f30569v);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2101t(D0 reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.stackPresentation = e.PUSH;
        this.replaceAnimation = c.POP;
        this.stackAnimation = d.DEFAULT;
        this.isGestureEnabled = true;
        this.sheetExpandsWhenScrolledToEdge = true;
        this.sheetDetents = C3181o.r(Double.valueOf(1.0d));
        this.sheetLargestUndimmedDetentIndex = -1;
        this.sheetClosesOnTouchOutside = true;
        this.sheetElevation = 24.0f;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.nativeBackButtonDismissalEnabled = true;
    }

    private final void c(int width, int height, int offsetY) {
        y(width, height);
    }

    private final void d(int detentIndex, boolean isStable) {
        int iE = J0.e(this.reactContext);
        EventDispatcher reactEventDispatcher = getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.c(new Vb.s(iE, getId(), detentIndex, isStable));
        }
    }

    private final void f(ViewGroup parent) {
        for (View view : C1394l0.a(parent)) {
            parent.endViewTransition(view);
            if (view instanceof X) {
                f(((X) view).getToolbar());
            }
            if (view instanceof ViewGroup) {
                f((ViewGroup) view);
            }
        }
    }

    private final boolean g(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && g((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    private final boolean i() {
        return this.container instanceof M;
    }

    private final void p(int headerHeight) {
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int iE = J0.e(reactContext);
        EventDispatcher eventDispatcherC = J0.c(reactContext, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.d(iE, getId(), headerHeight));
        }
    }

    private final void w(ViewGroup parent) {
        if (parent != null) {
            int childCount = parent.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = parent.getChildAt(i10);
                if ((parent instanceof androidx.swiperefreshlayout.widget.c) && (childAt instanceof ImageView)) {
                    parent.addView(new View(getContext()), i10);
                } else if (childAt != null) {
                    parent.startViewTransition(childAt);
                }
                if (childAt instanceof X) {
                    w(((X) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    w((ViewGroup) childAt);
                }
            }
        }
    }

    private final void x() {
        if (this.shouldTriggerPostponedTransitionAfterLayout) {
            this.shouldTriggerPostponedTransitionAfterLayout = false;
            androidx.fragment.app.i fragment = getFragment();
            if (fragment != null) {
                fragment.i2();
            }
        }
    }

    private final void y(int width, int height) {
        D0 d10 = this.reactContext;
        d10.runOnNativeModulesQueueThread(new h(width, height, d10.getExceptionHandler()));
    }

    @Override // com.swmansion.rnscreens.C2104w.a
    public void a(boolean changed, int left, int top, int right, int bottom) {
        BottomSheetBehavior<C2101t> sheetBehavior;
        int i10 = bottom - top;
        if (Ub.j.d(this)) {
            if (Ub.j.b(this) && (sheetBehavior = getSheetBehavior()) != null) {
                Ub.a.b(sheetBehavior, Integer.valueOf(i10), false, 2, null);
            }
            this.shouldTriggerPostponedTransitionAfterLayout = true;
            ViewGroup viewGroupA = Wb.c.a(this);
            if (viewGroupA == null || viewGroupA.isInLayout()) {
                return;
            }
            viewGroupA.requestLayout();
        }
    }

    public final void b(int mode) {
        C2086d toolbar;
        setImportantForAccessibility(mode);
        X headerConfig = getHeaderConfig();
        if (headerConfig == null || (toolbar = headerConfig.getToolbar()) == null) {
            return;
        }
        toolbar.setImportantForAccessibility(mode);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        kotlin.jvm.internal.l.g(container, "container");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> container) {
        kotlin.jvm.internal.l.g(container, "container");
    }

    public final void e() {
        if (this.isBeingRemoved) {
            this.isBeingRemoved = false;
            f(this);
        }
    }

    public final a getActivityState() {
        return this.activityState;
    }

    @Override // Xb.b
    public androidx.fragment.app.i getAssociatedFragment() {
        return getFragment();
    }

    public final C2103v getContainer() {
        return this.container;
    }

    public final C2104w getContentWrapper() {
        View next;
        Iterator<View> it = C1394l0.a(this).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof C2104w));
        if (next instanceof C2104w) {
            return (C2104w) next;
        }
        return null;
    }

    public final C2106y getFooter() {
        return this.footer;
    }

    public final androidx.fragment.app.i getFragment() {
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            return b10.f();
        }
        return null;
    }

    public final B getFragmentWrapper() {
        return this.fragmentWrapper;
    }

    public final X getHeaderConfig() {
        View next;
        Iterator<View> it = C1394l0.a(this).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof X));
        if (next instanceof X) {
            return (X) next;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.nativeBackButtonDismissalEnabled;
    }

    public final Integer getNavigationBarColor() {
        return this.navigationBarColor;
    }

    public final D0 getReactContext() {
        return this.reactContext;
    }

    public final EventDispatcher getReactEventDispatcher() {
        return J0.c(this.reactContext, getId());
    }

    public final c getReplaceAnimation() {
        return this.replaceAnimation;
    }

    public final String getScreenId() {
        return this.screenId;
    }

    public final Integer getScreenOrientation() {
        return this.screenOrientation;
    }

    public final BottomSheetBehavior<C2101t> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
        CoordinatorLayout.c cVarF = fVar != null ? fVar.f() : null;
        if (cVarF instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVarF;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.sheetClosesOnTouchOutside;
    }

    public final float getSheetCornerRadius() {
        return this.sheetCornerRadius;
    }

    public final List<Double> getSheetDetents() {
        return this.sheetDetents;
    }

    public final float getSheetElevation() {
        return this.sheetElevation;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.sheetExpandsWhenScrolledToEdge;
    }

    public final int getSheetInitialDetentIndex() {
        return this.sheetInitialDetentIndex;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.sheetLargestUndimmedDetentIndex;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.shouldTriggerPostponedTransitionAfterLayout;
    }

    public final d getStackAnimation() {
        return this.stackAnimation;
    }

    public final e getStackPresentation() {
        return this.stackPresentation;
    }

    public final Integer getStatusBarColor() {
        return this.statusBarColor;
    }

    public final String getStatusBarStyle() {
        return this.statusBarStyle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsBeingRemoved() {
        return this.isBeingRemoved;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getIsNavigationBarHidden() {
        return this.isNavigationBarHidden;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getIsNavigationBarTranslucent() {
        return this.isNavigationBarTranslucent;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getIsStatusBarAnimated() {
        return this.isStatusBarAnimated;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getIsStatusBarHidden() {
        return this.isStatusBarHidden;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getIsStatusBarTranslucent() {
        return this.isStatusBarTranslucent;
    }

    public final boolean o() {
        int i10 = f.f30555a[this.stackPresentation.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        androidx.fragment.app.i fragment;
        U uA;
        Ub.h hVarN2;
        super.onAttachedToWindow();
        if (!Ub.j.d(this) || (fragment = getFragment()) == null || (uA = Wb.a.a(fragment)) == null || (hVarN2 = uA.getSheetDelegate()) == null) {
            return;
        }
        C2092j.f30426q.b(hVarN2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        if (changed && i() && !Ub.j.d(this)) {
            c(r10 - l10, b10 - t10, t10);
            p(t10);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        if (Ub.j.d(this)) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    public final void q(boolean coordinatorLayoutDidChange) {
        if (Ub.j.d(this) && i()) {
            if (coordinatorLayoutDidChange) {
                c(getWidth(), getHeight(), getTop());
            }
            C2106y c2106y = this.footer;
            if (c2106y != null) {
                int left = getLeft();
                int top = getTop();
                int right = getRight();
                int bottom = getBottom();
                C2103v c2103v = this.container;
                kotlin.jvm.internal.l.d(c2103v);
                c2106y.w(coordinatorLayoutDidChange, left, top, right, bottom, c2103v.getHeight());
            }
            x();
        }
    }

    public final void r() {
        if (this.shouldUpdateSheetCornerRadius) {
            this.shouldUpdateSheetCornerRadius = false;
            s();
        }
    }

    public final void s() {
        if (this.stackPresentation != e.FORM_SHEET || getBackground() == null) {
            return;
        }
        Drawable background = getBackground();
        J8.g gVar = background instanceof J8.g ? (J8.g) background : null;
        if (gVar != null) {
            float f10 = C1950e0.f(this.sheetCornerRadius);
            J8.k.b bVar = new J8.k.b();
            bVar.y(0, f10);
            bVar.D(0, f10);
            gVar.setShapeAppearanceModel(bVar.m());
        }
    }

    public final void setActivityState(a activityState) {
        kotlin.jvm.internal.l.g(activityState, "activityState");
        a aVar = this.activityState;
        if (activityState == aVar) {
            return;
        }
        if ((this.container instanceof M) && aVar != null) {
            kotlin.jvm.internal.l.d(aVar);
            if (activityState.compareTo(aVar) < 0) {
                throw new IllegalStateException("[RNScreens] activityState can only progress in NativeStack");
            }
        }
        this.activityState = activityState;
        C2103v c2103v = this.container;
        if (c2103v != null) {
            c2103v.q();
        }
    }

    public final void setBeingRemoved(boolean z10) {
        this.isBeingRemoved = z10;
    }

    public final void setContainer(C2103v c2103v) {
        this.container = c2103v;
    }

    public final void setFooter(C2106y c2106y) {
        BottomSheetBehavior<C2101t> sheetBehavior;
        if (c2106y == null && this.footer != null) {
            BottomSheetBehavior<C2101t> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                C2106y c2106y2 = this.footer;
                kotlin.jvm.internal.l.d(c2106y2);
                c2106y2.C(sheetBehavior2);
            }
        } else if (c2106y != null && (sheetBehavior = getSheetBehavior()) != null) {
            c2106y.x(sheetBehavior);
        }
        this.footer = c2106y;
    }

    public final void setFragmentWrapper(B b10) {
        this.fragmentWrapper = b10;
    }

    public final void setGestureEnabled(boolean z10) {
        this.isGestureEnabled = z10;
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z10) {
        this.nativeBackButtonDismissalEnabled = z10;
    }

    public final void setNavigationBarColor(Integer num) {
        if (num != null) {
            e0.f30321a.e();
        }
        this.navigationBarColor = num;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.q(this, b10.e());
        }
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            e0.f30321a.e();
        }
        this.isNavigationBarHidden = bool;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.r(this, b10.e());
        }
    }

    public final void setNavigationBarTranslucent(Boolean bool) {
        if (bool != null) {
            e0.f30321a.e();
        }
        this.isNavigationBarTranslucent = bool;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.s(this, b10.e());
        }
    }

    public final void setReplaceAnimation(c cVar) {
        kotlin.jvm.internal.l.g(cVar, "<set-?>");
        this.replaceAnimation = cVar;
    }

    public final void setScreenId(String str) {
        this.screenId = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    public final void setScreenOrientation(String screenOrientation) {
        int i10;
        if (screenOrientation == null) {
            this.screenOrientation = null;
            return;
        }
        e0 e0Var = e0.f30321a;
        e0Var.f();
        switch (screenOrientation) {
            case "portrait_down":
                i10 = 9;
                break;
            case "all":
                i10 = 10;
                break;
            case "portrait":
                i10 = 7;
                break;
            case "landscape":
                i10 = 6;
                break;
            case "portrait_up":
                i10 = 1;
                break;
            case "landscape_left":
                i10 = 8;
                break;
            case "landscape_right":
                i10 = 0;
                break;
            default:
                i10 = -1;
                break;
        }
        this.screenOrientation = Integer.valueOf(i10);
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0Var.t(this, b10.e());
        }
    }

    public final void setSheetClosesOnTouchOutside(boolean z10) {
        this.sheetClosesOnTouchOutside = z10;
    }

    public final void setSheetCornerRadius(float f10) {
        if (this.sheetCornerRadius == f10) {
            return;
        }
        this.sheetCornerRadius = f10;
        this.shouldUpdateSheetCornerRadius = true;
    }

    public final void setSheetDetents(List<Double> list) {
        kotlin.jvm.internal.l.g(list, "<set-?>");
        this.sheetDetents = list;
    }

    public final void setSheetElevation(float f10) {
        this.sheetElevation = f10;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z10) {
        this.sheetExpandsWhenScrolledToEdge = z10;
    }

    public final void setSheetGrabberVisible(boolean z10) {
        this.isSheetGrabberVisible = z10;
    }

    public final void setSheetInitialDetentIndex(int i10) {
        this.sheetInitialDetentIndex = i10;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i10) {
        this.sheetLargestUndimmedDetentIndex = i10;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z10) {
        this.shouldTriggerPostponedTransitionAfterLayout = z10;
    }

    public final void setStackAnimation(d dVar) {
        kotlin.jvm.internal.l.g(dVar, "<set-?>");
        this.stackAnimation = dVar;
    }

    public final void setStackPresentation(e eVar) {
        kotlin.jvm.internal.l.g(eVar, "<set-?>");
        this.stackPresentation = eVar;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.isStatusBarAnimated = bool;
    }

    public final void setStatusBarColor(Integer num) {
        if (num != null) {
            e0.f30321a.g();
        }
        this.statusBarColor = num;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.m(this, b10.e(), b10.i());
        }
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            e0.f30321a.g();
        }
        this.isStatusBarHidden = bool;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.o(this, b10.e());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            e0.f30321a.g();
        }
        this.statusBarStyle = str;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.v(this, b10.e(), b10.i());
        }
    }

    public final void setStatusBarTranslucent(Boolean bool) {
        if (bool != null) {
            e0.f30321a.g();
        }
        this.isStatusBarTranslucent = bool;
        B b10 = this.fragmentWrapper;
        if (b10 != null) {
            e0.f30321a.w(this, b10.e(), b10.i());
        }
    }

    public final void setTransitioning(boolean transitioning) {
        if (this.isTransitioning == transitioning) {
            return;
        }
        this.isTransitioning = transitioning;
        boolean zG = g(this);
        if (!zG || getLayerType() == 2) {
            super.setLayerType((!transitioning || zG) ? 0 : 2, null);
        }
    }

    public final void t(int detentIndex, boolean isStable) {
        d(detentIndex, isStable);
    }

    public final void u(C2104w wrapper) {
        kotlin.jvm.internal.l.g(wrapper, "wrapper");
        wrapper.setDelegate$react_native_screens_release(this);
    }

    public final void v() {
        if (this.isBeingRemoved) {
            return;
        }
        this.isBeingRemoved = true;
        w(this);
    }

    public static /* synthetic */ void getNavigationBarColor$annotations() {
    }

    public static /* synthetic */ void getStatusBarColor$annotations() {
    }

    @Override // android.view.View
    public void setLayerType(int layerType, Paint paint) {
    }
}
