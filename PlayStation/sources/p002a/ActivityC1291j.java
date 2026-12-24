package p002a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.app.j;
import androidx.core.app.r;
import androidx.core.app.s;
import androidx.core.app.u;
import androidx.core.view.B;
import androidx.core.view.C;
import androidx.core.view.F;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.C1430V;
import androidx.p018lifecycle.C1445o;
import androidx.p018lifecycle.I;
import androidx.p018lifecycle.InterfaceC1438h;
import androidx.p018lifecycle.InterfaceC1442l;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.L;
import androidx.p018lifecycle.Q;
import androidx.p018lifecycle.S;
import androidx.p018lifecycle.T;
import app.notifee.core.event.NotificationEvent;
import io.branch.rnbranch.RNBranchModule;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.E;

/* JADX INFO: renamed from: a.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComponentActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 Ñ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\u00022\u00020\t2\u00020\n2\u00020\u00022\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u000e:\u0006|gÒ\u0001EvB\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\"\u0010!J\u0019\u0010%\u001a\u00020\u00112\b\b\u0001\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010%\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b%\u0010)J#\u0010%\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b%\u0010,J#\u0010-\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u0011H\u0017¢\u0006\u0004\b.\u0010\u0010J\u0015\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J)\u00107\u001a\u0002062\u0006\u00103\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u0002062\u0006\u00103\u001a\u00020#2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u0002062\u0006\u00103\u001a\u00020#2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u00112\u0006\u00103\u001a\u00020#2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00112\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00112\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u0011H\u0016¢\u0006\u0004\bF\u0010\u0010J\u000f\u0010G\u001a\u00020\u0011H\u0017¢\u0006\u0004\bG\u0010\u0010J\u001f\u0010K\u001a\u00020\u00112\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020#H\u0017¢\u0006\u0004\bK\u0010LJ)\u0010K\u001a\u00020\u00112\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020#2\b\u0010M\u001a\u0004\u0018\u00010\u001aH\u0017¢\u0006\u0004\bK\u0010NJA\u0010T\u001a\u00020\u00112\u0006\u0010I\u001a\u00020O2\u0006\u0010J\u001a\u00020#2\b\u0010P\u001a\u0004\u0018\u00010H2\u0006\u0010Q\u001a\u00020#2\u0006\u0010R\u001a\u00020#2\u0006\u0010S\u001a\u00020#H\u0017¢\u0006\u0004\bT\u0010UJK\u0010T\u001a\u00020\u00112\u0006\u0010I\u001a\u00020O2\u0006\u0010J\u001a\u00020#2\b\u0010P\u001a\u0004\u0018\u00010H2\u0006\u0010Q\u001a\u00020#2\u0006\u0010R\u001a\u00020#2\u0006\u0010S\u001a\u00020#2\b\u0010M\u001a\u0004\u0018\u00010\u001aH\u0017¢\u0006\u0004\bT\u0010VJ)\u0010Y\u001a\u00020\u00112\u0006\u0010J\u001a\u00020#2\u0006\u0010W\u001a\u00020#2\b\u0010X\u001a\u0004\u0018\u00010HH\u0015¢\u0006\u0004\bY\u0010ZJ-\u0010`\u001a\u00020\u00112\u0006\u0010J\u001a\u00020#2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010_\u001a\u00020^H\u0017¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00112\u0006\u0010c\u001a\u00020bH\u0017¢\u0006\u0004\bd\u0010eJ\u001b\u0010g\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020b0f¢\u0006\u0004\bg\u0010hJ\u001b\u0010i\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020b0f¢\u0006\u0004\bi\u0010hJ\u0017\u0010k\u001a\u00020\u00112\u0006\u0010j\u001a\u00020#H\u0017¢\u0006\u0004\bk\u0010&J\u001b\u0010l\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020#0f¢\u0006\u0004\bl\u0010hJ\u001b\u0010m\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020#0f¢\u0006\u0004\bm\u0010hJ\u0017\u0010n\u001a\u00020\u00112\u0006\u0010I\u001a\u00020HH\u0015¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020H0f¢\u0006\u0004\bp\u0010hJ\u0017\u0010r\u001a\u00020\u00112\u0006\u0010q\u001a\u000206H\u0017¢\u0006\u0004\br\u0010sJ\u001f\u0010r\u001a\u00020\u00112\u0006\u0010q\u001a\u0002062\u0006\u0010c\u001a\u00020bH\u0017¢\u0006\u0004\br\u0010tJ\u001b\u0010v\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020u0f¢\u0006\u0004\bv\u0010hJ\u001b\u0010w\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020u0f¢\u0006\u0004\bw\u0010hJ\u0017\u0010y\u001a\u00020\u00112\u0006\u0010x\u001a\u000206H\u0017¢\u0006\u0004\by\u0010sJ\u001f\u0010y\u001a\u00020\u00112\u0006\u0010x\u001a\u0002062\u0006\u0010c\u001a\u00020bH\u0017¢\u0006\u0004\by\u0010tJ\u001b\u0010{\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020z0f¢\u0006\u0004\b{\u0010hJ\u001b\u0010|\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020z0f¢\u0006\u0004\b|\u0010hJ\u000f\u0010}\u001a\u00020\u0011H\u0015¢\u0006\u0004\b}\u0010\u0010J\u0016\u0010\u007f\u001a\u00020\u00112\u0006\u00100\u001a\u00020~¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0018\u0010\u0081\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020~¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u0010R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u0088\u0001R\u001f\u0010\u008e\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u0012\u0005\b\u008d\u0001\u0010\u0010R\u001b\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bw\u0010\u0090\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R!\u0010\u009a\u0001\u001a\u00030\u0095\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0019\u0010\u009d\u0001\u001a\u00020#8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001d\u0010§\u0001\u001a\u00030¢\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R$\u0010«\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0f0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R$\u0010\u00ad\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0f0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010ª\u0001R$\u0010¯\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0f0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010ª\u0001R$\u0010±\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0f0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010ª\u0001R$\u0010²\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0f0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010ª\u0001R\u001e\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020~0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010ª\u0001R\u0018\u0010¶\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bµ\u0001\u0010FR\u0018\u0010¸\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010FR!\u0010½\u0001\u001a\u00030¹\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0001\u0010\u0097\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R'\u0010Â\u0001\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\u0017\n\u0006\b¾\u0001\u0010\u0097\u0001\u0012\u0005\bÁ\u0001\u0010\u0010\u001a\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010É\u0001\u001a\u00030\u008f\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Í\u0001\u001a\u00030Ê\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001R\u0015\u0010Ð\u0001\u001a\u00030Î\u00018F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010Ï\u0001¨\u0006Ó\u0001"}, d2 = {"La/j;", "Landroidx/core/app/i;", "", "Landroidx/lifecycle/n;", "Landroidx/lifecycle/T;", "Landroidx/lifecycle/h;", "Lw2/f;", "La/I;", "Lc/e;", "Landroidx/core/content/d;", "Landroidx/core/content/e;", "Landroidx/core/app/r;", "Landroidx/core/app/s;", "Landroidx/core/view/B;", "La/E;", "<init>", "()V", "Lqc/E;", "W", "La/G;", "dispatcher", "Q", "(La/G;)V", "La/j$e;", "V", "()La/j$e;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "b0", "", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "Y", "Lb/b;", "listener", "S", "(Lb/b;)V", "featureId", "Landroid/view/Menu;", "menu", "", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "Landroidx/core/view/F;", "provider", "w", "(Landroidx/core/view/F;)V", "e", "Z", "onBackPressed", "Landroid/content/Intent;", "intent", "requestCode", "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lw0/a;", "c", "(Lw0/a;)V", "r", "level", "onTrimMemory", "g", "u", "onNewIntent", "(Landroid/content/Intent;)V", "T", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "Landroidx/core/app/j;", "f", "y", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Landroidx/core/app/u;", "i", "b", "onUserLeaveHint", "Ljava/lang/Runnable;", "U", "(Ljava/lang/Runnable;)V", "c0", "reportFullyDrawn", "Lb/a;", "v", "Lb/a;", "contextAwareHelper", "Landroidx/core/view/C;", "Landroidx/core/view/C;", "menuHostHelper", "Lw2/e;", "x", "Lw2/e;", "getSavedStateRegistryController$annotations", "savedStateRegistryController", "Landroidx/lifecycle/S;", "Landroidx/lifecycle/S;", "_viewModelStore", "z", "La/j$e;", "reportFullyDrawnExecutor", "La/D;", "A", "Lkotlin/Lazy;", "X", "()La/D;", "fullyDrawnReporter", "B", "I", "contentLayoutId", "Ljava/util/concurrent/atomic/AtomicInteger;", "C", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Lc/d;", "D", "Lc/d;", "m", "()Lc/d;", "activityResultRegistry", "Ljava/util/concurrent/CopyOnWriteArrayList;", "E", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "F", "onTrimMemoryListeners", "G", "onNewIntentListeners", "H", "onMultiWindowModeChangedListeners", "onPictureInPictureModeChangedListeners", "J", "onUserLeaveHintListeners", "K", "dispatchingOnMultiWindowModeChanged", "L", "dispatchingOnPictureInPictureModeChanged", "Landroidx/lifecycle/Q$c;", "M", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/Q$c;", "defaultViewModelProviderFactory", "N", "t", "()La/G;", "getOnBackPressedDispatcher$annotations", "onBackPressedDispatcher", "Landroidx/lifecycle/j;", "p", "()Landroidx/lifecycle/j;", "lifecycle", "o", "()Landroidx/lifecycle/S;", "viewModelStore", "LU0/a;", "k", "()LU0/a;", "defaultViewModelCreationExtras", "Lw2/d;", "()Lw2/d;", "savedStateRegistry", "O", "d", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public class ActivityC1291j extends androidx.core.app.i implements InterfaceC1444n, T, InterfaceC1438h, p342w2.f, I, p035c.e, androidx.core.content.d, androidx.core.content.e, r, s, B, E {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final c f12912O = new c(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Lazy fullyDrawnReporter;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private int contentLayoutId;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final AtomicInteger nextLocalRequestCode;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final p035c.d activityResultRegistry;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<p340w0.a<Configuration>> onConfigurationChangedListeners;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<p340w0.a<Integer>> onTrimMemoryListeners;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<p340w0.a<Intent>> onNewIntentListeners;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<p340w0.a<j>> onMultiWindowModeChangedListeners;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<p340w0.a<u>> onPictureInPictureModeChangedListeners;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private boolean dispatchingOnMultiWindowModeChanged;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private boolean dispatchingOnPictureInPictureModeChanged;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final Lazy defaultViewModelProviderFactory;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private final Lazy onBackPressedDispatcher;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final p019b.a contextAwareHelper = new p019b.a();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final C menuHostHelper = new C(new Runnable() { // from class: a.d
        @Override // java.lang.Runnable
        public final void run() {
            ActivityC1291j.a0(this.f12905q);
        }
    });

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final p342w2.e savedStateRegistryController;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private S _viewModelStore;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final e reportFullyDrawnExecutor;

    /* JADX INFO: renamed from: a.j$a */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"a/j$a", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a implements InterfaceC1442l {
        a() {
        }

        @Override // androidx.p018lifecycle.InterfaceC1442l
        public void p(InterfaceC1444n source, AbstractC1440j.a event) {
            l.g(source, "source");
            l.g(event, "event");
            ActivityC1291j.this.W();
            ActivityC1291j.this.p().c(this);
        }
    }

    /* JADX INFO: renamed from: a.j$b */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"La/j$b;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/window/OnBackInvokedDispatcher;", "a", "(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f12933a = new b();

        private b() {
        }

        public final OnBackInvokedDispatcher a(Activity activity) {
            l.g(activity, "activity");
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            l.f(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: renamed from: a.j$c */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"La/j$c;", "", "<init>", "()V", "", "ACTIVITY_RESULT_TAG", "Ljava/lang/String;", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: a.j$d */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\u0004\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"La/j$d;", "", "<init>", "()V", "a", "Ljava/lang/Object;", "getCustom", "()Ljava/lang/Object;", "b", "(Ljava/lang/Object;)V", "custom", "Landroidx/lifecycle/S;", "Landroidx/lifecycle/S;", "()Landroidx/lifecycle/S;", "c", "(Landroidx/lifecycle/S;)V", "viewModelStore", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Object custom;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private S viewModelStore;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final S getViewModelStore() {
            return this.viewModelStore;
        }

        public final void b(Object obj) {
            this.custom = obj;
        }

        public final void c(S s10) {
            this.viewModelStore = s10;
        }
    }

    /* JADX INFO: renamed from: a.j$e */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bb\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"La/j$e;", "Ljava/util/concurrent/Executor;", "Landroid/view/View;", "view", "Lqc/E;", "Y0", "(Landroid/view/View;)V", "p", "()V", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private interface e extends Executor {
        void Y0(View view);

        void p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a.j$f */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000fR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"La/j$f;", "La/j$e;", "Landroid/view/ViewTreeObserver$OnDrawListener;", "Ljava/lang/Runnable;", "<init>", "(La/j;)V", "Landroid/view/View;", "view", "Lqc/E;", "Y0", "(Landroid/view/View;)V", "p", "()V", "runnable", "execute", "(Ljava/lang/Runnable;)V", "onDraw", "run", "", "q", "J", "getEndWatchTimeMillis", "()J", "endWatchTimeMillis", "u", "Ljava/lang/Runnable;", "getCurrentRunnable", "()Ljava/lang/Runnable;", "setCurrentRunnable", "currentRunnable", "", "v", "Z", "getOnDrawScheduled", "()Z", "setOnDrawScheduled", "(Z)V", "onDrawScheduled", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    final class f implements e, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final long endWatchTimeMillis = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private Runnable currentRunnable;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private boolean onDrawScheduled;

        public f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(f this$0) {
            l.g(this$0, "this$0");
            Runnable runnable = this$0.currentRunnable;
            if (runnable != null) {
                l.d(runnable);
                runnable.run();
                this$0.currentRunnable = null;
            }
        }

        @Override // p002a.ActivityC1291j.e
        public void Y0(View view) {
            l.g(view, "view");
            if (this.onDrawScheduled) {
                return;
            }
            this.onDrawScheduled = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            l.g(runnable, "runnable");
            this.currentRunnable = runnable;
            View decorView = ActivityC1291j.this.getWindow().getDecorView();
            l.f(decorView, "window.decorView");
            if (!this.onDrawScheduled) {
                decorView.postOnAnimation(new Runnable() { // from class: a.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC1291j.f.b(this.f12945q);
                    }
                });
            } else if (l.c(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.currentRunnable;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.endWatchTimeMillis) {
                    this.onDrawScheduled = false;
                    ActivityC1291j.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.currentRunnable = null;
            if (ActivityC1291j.this.X().c()) {
                this.onDrawScheduled = false;
                ActivityC1291j.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // p002a.ActivityC1291j.e
        public void p() {
            ActivityC1291j.this.getWindow().getDecorView().removeCallbacks(this);
            ActivityC1291j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityC1291j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: renamed from: a.j$g */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"a/j$g", "Lc/d;", "I", "O", "", "requestCode", "Ld/a;", "contract", "input", "Landroidx/core/app/c;", "options", "Lqc/E;", "h", "(ILd/a;Ljava/lang/Object;Landroidx/core/app/c;)V", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class g extends p035c.d {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(g this$0, int i10, p051d.a.C0372a c0372a) {
            l.g(this$0, "this$0");
            this$0.e(i10, c0372a.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(g this$0, int i10, IntentSender.SendIntentException e10) {
            l.g(this$0, "this$0");
            l.g(e10, "$e");
            this$0.d(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", e10));
        }

        @Override // p035c.d
        public <I, O> void h(final int requestCode, p051d.a<I, O> contract, I input, androidx.core.app.c options) {
            Bundle bundle;
            l.g(contract, "contract");
            ActivityC1291j activityC1291j = ActivityC1291j.this;
            final p051d.a.C0372a<O> c0372aB = contract.b(activityC1291j, input);
            if (c0372aB != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: a.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC1291j.g.p(this.f12946q, requestCode, c0372aB);
                    }
                });
                return;
            }
            Intent intentA = contract.a(activityC1291j, input);
            if (intentA.getExtras() != null) {
                Bundle extras = intentA.getExtras();
                l.d(extras);
                if (extras.getClassLoader() == null) {
                    intentA.setExtrasClassLoader(activityC1291j.getClassLoader());
                }
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                bundle = bundleExtra;
            } else {
                bundle = null;
            }
            if (l.c("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                androidx.core.app.b.v(activityC1291j, stringArrayExtra, requestCode);
                return;
            }
            if (!l.c("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentA.getAction())) {
                androidx.core.app.b.w(activityC1291j, intentA, requestCode, bundle);
                return;
            }
            p035c.f fVar = (p035c.f) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                l.d(fVar);
                androidx.core.app.b.x(activityC1291j, fVar.getIntentSender(), requestCode, fVar.getFillInIntent(), fVar.getFlagsMask(), fVar.getFlagsValues(), 0, bundle);
            } catch (IntentSender.SendIntentException e10) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: a.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC1291j.g.q(this.f12949q, requestCode, e10);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a.j$h */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/L;", "a", "()Landroidx/lifecycle/L;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class h extends n implements Fc.a<L> {
        h() {
            super(0);
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final L invoke() {
            Application application = ActivityC1291j.this.getApplication();
            ActivityC1291j activityC1291j = ActivityC1291j.this;
            return new L(application, activityC1291j, activityC1291j.getIntent() != null ? ActivityC1291j.this.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: renamed from: a.j$i */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"La/D;", "a", "()La/D;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class i extends n implements Fc.a<D> {

        /* JADX INFO: renamed from: a.j$i$a */
        /* JADX INFO: compiled from: ComponentActivity.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
        static final class a extends n implements Fc.a<E> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ ActivityC1291j f12943q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ActivityC1291j activityC1291j) {
                super(0);
                this.f12943q = activityC1291j;
            }

            @Override // Fc.a
            public /* bridge */ /* synthetic */ E invoke() {
                invoke2();
                return E.f45250a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f12943q.reportFullyDrawn();
            }
        }

        i() {
            super(0);
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final D invoke() {
            return new D(ActivityC1291j.this.reportFullyDrawnExecutor, new a(ActivityC1291j.this));
        }
    }

    /* JADX INFO: renamed from: a.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"La/G;", "c", "()La/G;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class C0178j extends n implements Fc.a<G> {
        C0178j() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(ActivityC1291j this$0) {
            l.g(this$0, "this$0");
            try {
                ActivityC1291j.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!l.c(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            } catch (NullPointerException e11) {
                if (!l.c(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e11;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(ActivityC1291j this$0, G dispatcher) {
            l.g(this$0, "this$0");
            l.g(dispatcher, "$dispatcher");
            this$0.Q(dispatcher);
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final G invoke() {
            final ActivityC1291j activityC1291j = ActivityC1291j.this;
            final G g10 = new G(new Runnable() { // from class: a.n
                @Override // java.lang.Runnable
                public final void run() {
                    ActivityC1291j.C0178j.d(activityC1291j);
                }
            });
            final ActivityC1291j activityC1291j2 = ActivityC1291j.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (l.c(Looper.myLooper(), Looper.getMainLooper())) {
                    activityC1291j2.Q(g10);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: a.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityC1291j.C0178j.h(activityC1291j2, g10);
                        }
                    });
                }
            }
            return g10;
        }
    }

    public ActivityC1291j() {
        p342w2.e eVarA = p342w2.e.INSTANCE.a(this);
        this.savedStateRegistryController = eVarA;
        this.reportFullyDrawnExecutor = V();
        this.fullyDrawnReporter = p262qc.h.a(new i());
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new g();
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (p() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        p().a(new InterfaceC1442l() { // from class: a.e
            @Override // androidx.p018lifecycle.InterfaceC1442l
            public final void p(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar) {
                ActivityC1291j.I(this.f12906q, interfaceC1444n, aVar);
            }
        });
        p().a(new InterfaceC1442l() { // from class: a.f
            @Override // androidx.p018lifecycle.InterfaceC1442l
            public final void p(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar) {
                ActivityC1291j.J(this.f12907q, interfaceC1444n, aVar);
            }
        });
        p().a(new a());
        eVarA.c();
        I.c(this);
        A().h("android:support:activity-result", new w2.d.c() { // from class: a.g
            @Override // w2.d.c
            public final Bundle a() {
                return ActivityC1291j.K(this.f12908a);
            }
        });
        S(new p019b.b() { // from class: a.h
            @Override // p019b.b
            public final void a(Context context) {
                ActivityC1291j.L(this.f12909a, context);
            }
        });
        this.defaultViewModelProviderFactory = p262qc.h.a(new h());
        this.onBackPressedDispatcher = p262qc.h.a(new C0178j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(ActivityC1291j this$0, InterfaceC1444n interfaceC1444n, AbstractC1440j.a event) {
        Window window;
        View viewPeekDecorView;
        l.g(this$0, "this$0");
        l.g(interfaceC1444n, "<anonymous parameter 0>");
        l.g(event, "event");
        if (event != AbstractC1440j.a.ON_STOP || (window = this$0.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ActivityC1291j this$0, InterfaceC1444n interfaceC1444n, AbstractC1440j.a event) {
        l.g(this$0, "this$0");
        l.g(interfaceC1444n, "<anonymous parameter 0>");
        l.g(event, "event");
        if (event == AbstractC1440j.a.ON_DESTROY) {
            this$0.contextAwareHelper.b();
            if (!this$0.isChangingConfigurations()) {
                this$0.o().a();
            }
            this$0.reportFullyDrawnExecutor.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle K(ActivityC1291j this$0) {
        l.g(this$0, "this$0");
        Bundle bundle = new Bundle();
        this$0.activityResultRegistry.j(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(ActivityC1291j this$0, Context it) {
        l.g(this$0, "this$0");
        l.g(it, "it");
        Bundle bundleB = this$0.A().b("android:support:activity-result");
        if (bundleB != null) {
            this$0.activityResultRegistry.i(bundleB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(final G dispatcher) {
        p().a(new InterfaceC1442l() { // from class: a.i
            @Override // androidx.p018lifecycle.InterfaceC1442l
            public final void p(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar) {
                ActivityC1291j.R(dispatcher, this, interfaceC1444n, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(G dispatcher, ActivityC1291j this$0, InterfaceC1444n interfaceC1444n, AbstractC1440j.a event) {
        l.g(dispatcher, "$dispatcher");
        l.g(this$0, "this$0");
        l.g(interfaceC1444n, "<anonymous parameter 0>");
        l.g(event, "event");
        if (event == AbstractC1440j.a.ON_CREATE) {
            dispatcher.n(b.f12933a.a(this$0));
        }
    }

    private final e V() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W() {
        if (this._viewModelStore == null) {
            d dVar = (d) getLastNonConfigurationInstance();
            if (dVar != null) {
                this._viewModelStore = dVar.getViewModelStore();
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new S();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(ActivityC1291j this$0) {
        l.g(this$0, "this$0");
        this$0.Z();
    }

    @Override // p342w2.f
    public final p342w2.d A() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    public final void S(p019b.b listener) {
        l.g(listener, "listener");
        this.contextAwareHelper.a(listener);
    }

    public final void T(p340w0.a<Intent> listener) {
        l.g(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    public final void U(Runnable listener) {
        l.g(listener, "listener");
        this.onUserLeaveHintListeners.add(listener);
    }

    public D X() {
        return (D) this.fullyDrawnReporter.getValue();
    }

    public void Y() {
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        androidx.p018lifecycle.View.a(decorView, this);
        View decorView2 = getWindow().getDecorView();
        l.f(decorView2, "window.decorView");
        C1430V.a(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        l.f(decorView3, "window.decorView");
        p342w2.g.a(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        l.f(decorView4, "window.decorView");
        M.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        l.f(decorView5, "window.decorView");
        L.a(decorView5, this);
    }

    public void Z() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams params) {
        Y();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        eVar.Y0(decorView);
        super.addContentView(view, params);
    }

    @Override // androidx.core.app.s
    public final void b(p340w0.a<u> listener) {
        l.g(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    public Object b0() {
        return null;
    }

    @Override // androidx.core.content.d
    public final void c(p340w0.a<Configuration> listener) {
        l.g(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void c0(Runnable listener) {
        l.g(listener, "listener");
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // androidx.core.view.B
    public void e(F provider) {
        l.g(provider, "provider");
        this.menuHostHelper.f(provider);
    }

    @Override // androidx.core.app.r
    public final void f(p340w0.a<j> listener) {
        l.g(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    @Override // androidx.core.content.e
    public final void g(p340w0.a<Integer> listener) {
        l.g(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    @Override // androidx.core.app.s
    public final void i(p340w0.a<u> listener) {
        l.g(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // androidx.p018lifecycle.InterfaceC1438h
    public U0.a k() {
        U0.b bVar = new U0.b(null, 1, null);
        if (getApplication() != null) {
            U0.a.b<Application> bVar2 = Q.a.f17177h;
            Application application = getApplication();
            l.f(application, "application");
            bVar.c(bVar2, application);
        }
        bVar.c(I.f17148a, this);
        bVar.c(I.f17149b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            bVar.c(I.f17150c, extras);
        }
        return bVar;
    }

    @Override // p035c.e
    /* JADX INFO: renamed from: m, reason: from getter */
    public final p035c.d getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.p018lifecycle.T
    public S o() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        W();
        S s10 = this._viewModelStore;
        l.d(s10);
        return s10;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.activityResultRegistry.d(requestCode, resultCode, data)) {
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        l.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<p340w0.a<Configuration>> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // androidx.core.app.i, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        this.savedStateRegistryController.d(savedInstanceState);
        this.contextAwareHelper.c(this);
        super.onCreate(savedInstanceState);
        androidx.p018lifecycle.C.INSTANCE.c(this);
        int i10 = this.contentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int featureId, Menu menu) {
        l.g(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onCreatePanelMenu(featureId, menu);
        this.menuHostHelper.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        l.g(item, "item");
        if (super.onMenuItemSelected(featureId, item)) {
            return true;
        }
        if (featureId == 0) {
            return this.menuHostHelper.d(item);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<p340w0.a<j>> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new j(isInMultiWindowMode));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        l.g(intent, "intent");
        super.onNewIntent(intent);
        Iterator<p340w0.a<Intent>> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int featureId, Menu menu) {
        l.g(menu, "menu");
        this.menuHostHelper.c(menu);
        super.onPanelClosed(featureId, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<p340w0.a<u>> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new u(isInPictureInPictureMode));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int featureId, View view, Menu menu) {
        l.g(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onPreparePanel(featureId, view, menu);
        this.menuHostHelper.e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        l.g(permissions, "permissions");
        l.g(grantResults, "grantResults");
        if (this.activityResultRegistry.d(requestCode, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        d dVar;
        Object objB0 = b0();
        S viewModelStore = this._viewModelStore;
        if (viewModelStore == null && (dVar = (d) getLastNonConfigurationInstance()) != null) {
            viewModelStore = dVar.getViewModelStore();
        }
        if (viewModelStore == null && objB0 == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.b(objB0);
        dVar2.c(viewModelStore);
        return dVar2;
    }

    @Override // androidx.core.app.i, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        l.g(outState, "outState");
        if (p() instanceof C1445o) {
            AbstractC1440j abstractC1440jP = p();
            l.e(abstractC1440jP, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C1445o) abstractC1440jP).m(AbstractC1440j.b.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.e(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Iterator<p340w0.a<Integer>> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(level));
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Override // androidx.core.app.i, androidx.p018lifecycle.InterfaceC1444n
    public AbstractC1440j p() {
        return super.p();
    }

    @Override // androidx.core.content.d
    public final void r(p340w0.a<Configuration> listener) {
        l.g(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C2.a.h()) {
                C2.a.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            X().b();
        } finally {
            C2.a.f();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        Y();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        eVar.Y0(decorView);
        super.setContentView(layoutResID);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        l.g(intent, "intent");
        super.startActivityForResult(intent, requestCode);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        l.g(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
    }

    @Override // p002a.I
    /* JADX INFO: renamed from: t */
    public final G getOnBackPressedDispatcher() {
        return (G) this.onBackPressedDispatcher.getValue();
    }

    @Override // androidx.core.content.e
    public final void u(p340w0.a<Integer> listener) {
        l.g(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    @Override // androidx.core.view.B
    public void w(F provider) {
        l.g(provider, "provider");
        this.menuHostHelper.a(provider);
    }

    @Override // androidx.core.app.r
    public final void y(p340w0.a<j> listener) {
        l.g(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode, Bundle options) {
        l.g(intent, "intent");
        super.startActivityForResult(intent, requestCode, options);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, Bundle options) throws IntentSender.SendIntentException {
        l.g(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
        l.g(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<p340w0.a<j>> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new j(isInMultiWindowMode, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        l.g(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<p340w0.a<u>> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new u(isInPictureInPictureMode, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        Y();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        eVar.Y0(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        Y();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        eVar.Y0(decorView);
        super.setContentView(view, params);
    }
}
