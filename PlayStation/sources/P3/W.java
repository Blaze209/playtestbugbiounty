package P3;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: VideoEventEmitter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010$\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ+\u0010\u000f\u001a\u00020\u00072\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u008a\u0001\u0010.\u001aj\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\u0004j\b\u0012\u0004\u0012\u00020\n`\r\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\u001a0%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R>\u00108\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\b\u0012\u000600j\u0002`1\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0/8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R@\u0010A\u001a \u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u001a098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@RB\u0010E\u001a\"\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\u001a098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R4\u0010N\u001a\u0014\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u001a0F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR4\u0010R\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001a0F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR(\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bS\u0010\u001f\u001a\u0004\bT\u0010!\"\u0004\bU\u0010#R(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010\u001f\u001a\u0004\bX\u0010!\"\u0004\bY\u0010#R(\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b[\u0010\u001f\u001a\u0004\b\\\u0010!\"\u0004\b]\u0010#R(\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010\u001f\u001a\u0004\b`\u0010!\"\u0004\ba\u0010#R(\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bc\u0010\u001f\u001a\u0004\bd\u0010!\"\u0004\be\u0010#R(\u0010j\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bg\u0010\u001f\u001a\u0004\bh\u0010!\"\u0004\bi\u0010#R.\u0010r\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR.\u0010v\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bs\u0010m\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR(\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bw\u0010\u001f\u001a\u0004\bx\u0010!\"\u0004\by\u0010#R>\u0010\u007f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020{0\u0004j\b\u0012\u0004\u0012\u00020{`\r\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b|\u0010m\u001a\u0004\b}\u0010o\"\u0004\b~\u0010qR,\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010\u001f\u001a\u0005\b\u0081\u0001\u0010!\"\u0005\b\u0082\u0001\u0010#R2\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010m\u001a\u0005\b\u0085\u0001\u0010o\"\u0005\b\u0086\u0001\u0010qR3\u0010\u008c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010m\u001a\u0005\b\u008a\u0001\u0010o\"\u0005\b\u008b\u0001\u0010qR3\u0010\u0090\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010m\u001a\u0005\b\u008e\u0001\u0010o\"\u0005\b\u008f\u0001\u0010qRF\u0010\u0094\u0001\u001a\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\r\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010m\u001a\u0005\b\u0092\u0001\u0010o\"\u0005\b\u0093\u0001\u0010qRF\u0010\u0098\u0001\u001a\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\r\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010m\u001a\u0005\b\u0096\u0001\u0010o\"\u0005\b\u0097\u0001\u0010qRF\u0010\u009c\u0001\u001a\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\r\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010m\u001a\u0005\b\u009a\u0001\u0010o\"\u0005\b\u009b\u0001\u0010qR2\u0010 \u0001\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010m\u001a\u0005\b\u009e\u0001\u0010o\"\u0005\b\u009f\u0001\u0010qRK\u0010¥\u0001\u001a'\u0012\u0004\u0012\u00020'\u0012\u0017\u0012\u0015\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010¡\u0001\u0012\u0004\u0012\u00020\u001a0F8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b¢\u0001\u0010I\u001a\u0005\b£\u0001\u0010K\"\u0005\b¤\u0001\u0010MR2\u0010©\u0001\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u001a0k8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b¦\u0001\u0010m\u001a\u0005\b§\u0001\u0010o\"\u0005\b¨\u0001\u0010q¨\u0006ª\u0001"}, d2 = {"LP3/W;", "", "<init>", "()V", "Ljava/util/ArrayList;", "LO3/l;", "audioTracks", "Lcom/facebook/react/bridge/WritableArray;", "O0", "(Ljava/util/ArrayList;)Lcom/facebook/react/bridge/WritableArray;", "LO3/m;", "videoTracks", "r1", "Lkotlin/collections/ArrayList;", "textTracks", "q1", "", "videoWidth", "videoHeight", "Lcom/facebook/react/bridge/WritableMap;", "N0", "(II)Lcom/facebook/react/bridge/WritableMap;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "Lcom/brentvatne/exoplayer/P;", "view", "Lqc/E;", "T", "(Lcom/facebook/react/uimanager/D0;Lcom/brentvatne/exoplayer/P;)V", "Lkotlin/Function0;", "a", "LFc/a;", "getOnVideoLoadStart", "()LFc/a;", "k1", "(LFc/a;)V", "onVideoLoadStart", "Lkotlin/Function8;", "", "", "b", "LFc/u;", "getOnVideoLoad", "()LFc/u;", "j1", "(LFc/u;)V", "onVideoLoad", "Lkotlin/Function3;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "c", "LFc/p;", "getOnVideoError", "()LFc/p;", "d1", "(LFc/p;)V", "onVideoError", "Lkotlin/Function4;", "", "d", "LFc/q;", "getOnVideoProgress", "()LFc/q;", "m1", "(LFc/q;)V", "onVideoProgress", "e", "getOnVideoBandwidthUpdate", "a1", "onVideoBandwidthUpdate", "Lkotlin/Function2;", "", "f", "LFc/o;", "getOnVideoPlaybackStateChanged", "()LFc/o;", "l1", "(LFc/o;)V", "onVideoPlaybackStateChanged", "g", "getOnVideoSeek", "n1", "onVideoSeek", "h", "getOnVideoEnd", "c1", "onVideoEnd", "i", "getOnVideoFullscreenPlayerWillPresent", "h1", "onVideoFullscreenPlayerWillPresent", "j", "getOnVideoFullscreenPlayerDidPresent", "f1", "onVideoFullscreenPlayerDidPresent", "k", "getOnVideoFullscreenPlayerWillDismiss", "g1", "onVideoFullscreenPlayerWillDismiss", "l", "getOnVideoFullscreenPlayerDidDismiss", "e1", "onVideoFullscreenPlayerDidDismiss", "m", "getOnReadyForDisplay", "U0", "onReadyForDisplay", "Lkotlin/Function1;", "n", "Lkotlin/jvm/functions/Function1;", "getOnVideoBuffer", "()Lkotlin/jvm/functions/Function1;", "b1", "(Lkotlin/jvm/functions/Function1;)V", "onVideoBuffer", "o", "getOnControlsVisibilityChange", "R0", "onControlsVisibilityChange", "p", "getOnVideoIdle", "i1", "onVideoIdle", "LO3/k;", "q", "getOnTimedMetadata", "Y0", "onTimedMetadata", "r", "getOnVideoAudioBecomingNoisy", "Z0", "onVideoAudioBecomingNoisy", "s", "getOnAudioFocusChanged", "P0", "onAudioFocusChanged", "", "t", "getOnPlaybackRateChange", "T0", "onPlaybackRateChange", "u", "getOnVolumeChange", "p1", "onVolumeChange", "v", "getOnAudioTracks", "Q0", "onAudioTracks", "w", "getOnTextTracks", "X0", "onTextTracks", "x", "getOnVideoTracks", "o1", "onVideoTracks", "y", "getOnTextTrackDataChanged", "W0", "onTextTrackDataChanged", "", "z", "getOnReceiveAdEvent", "V0", "onReceiveAdEvent", "A", "getOnPictureInPictureStatusChanged", "S0", "onPictureInPictureStatusChanged", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class W {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Boolean, p262qc.E> onPictureInPictureStatusChanged;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoLoadStart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Fc.u<? super Long, ? super Long, ? super Integer, ? super Integer, ? super ArrayList<O3.l>, ? super ArrayList<O3.l>, ? super ArrayList<O3.m>, ? super String, p262qc.E> onVideoLoad;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Fc.p<? super String, ? super Exception, ? super String, p262qc.E> onVideoError;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Fc.q<? super Long, ? super Long, ? super Long, ? super Double, p262qc.E> onVideoProgress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Fc.q<? super Long, ? super Integer, ? super Integer, ? super String, p262qc.E> onVideoBandwidthUpdate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Fc.o<? super Boolean, ? super Boolean, p262qc.E> onVideoPlaybackStateChanged;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Fc.o<? super Long, ? super Long, p262qc.E> onVideoSeek;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoEnd;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoFullscreenPlayerWillPresent;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoFullscreenPlayerDidPresent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoFullscreenPlayerWillDismiss;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoFullscreenPlayerDidDismiss;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onReadyForDisplay;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Boolean, p262qc.E> onVideoBuffer;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Boolean, p262qc.E> onControlsVisibilityChange;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoIdle;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public Function1<? super ArrayList<O3.k>, p262qc.E> onTimedMetadata;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public Fc.a<p262qc.E> onVideoAudioBecomingNoisy;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Boolean, p262qc.E> onAudioFocusChanged;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Float, p262qc.E> onPlaybackRateChange;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Float, p262qc.E> onVolumeChange;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public Function1<? super ArrayList<O3.l>, p262qc.E> onAudioTracks;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public Function1<? super ArrayList<O3.l>, p262qc.E> onTextTracks;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public Function1<? super ArrayList<O3.m>, p262qc.E> onVideoTracks;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Function1<? super String, p262qc.E> onTextTrackDataChanged;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public Fc.o<? super String, ? super Map<String, String>, p262qc.E> onReceiveAdEvent;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VideoEventEmitter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LP3/W$a;", "", "", "surfaceId", "viewId", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "dispatcher", "<init>", "(IILcom/facebook/react/uimanager/events/EventDispatcher;)V", "LP3/a;", "event", "Lkotlin/Function1;", "Lcom/facebook/react/bridge/WritableMap;", "Lqc/E;", "paramsSetter", "a", "(LP3/a;Lkotlin/jvm/functions/Function1;)V", "I", "b", "c", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int surfaceId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int viewId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final EventDispatcher dispatcher;

        /* JADX INFO: renamed from: P3.W$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VideoEventEmitter.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"P3/W$a$a", "Lcom/facebook/react/uimanager/events/d;", "", "getEventName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/WritableMap;", "kotlin.jvm.PlatformType", "getEventData", "()Lcom/facebook/react/bridge/WritableMap;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0098a extends com.facebook.react.uimanager.events.d<com.facebook.react.uimanager.events.d<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ EnumC0987a f7039a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<WritableMap, p262qc.E> f7040b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0098a(EnumC0987a enumC0987a, Function1<? super WritableMap, p262qc.E> function1, int i10, int i11) {
                super(i10, i11);
                this.f7039a = enumC0987a;
                this.f7040b = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final p262qc.E c(WritableMap writableMap) {
                kotlin.jvm.internal.l.g(writableMap, "<this>");
                return p262qc.E.f45250a;
            }

            @Override // com.facebook.react.uimanager.events.d
            /* JADX INFO: renamed from: getEventData */
            protected WritableMap getData() {
                WritableMap writableMapCreateMap = Arguments.createMap();
                Function1<WritableMap, p262qc.E> function1 = this.f7040b;
                if (function1 == null) {
                    function1 = new Function1() { // from class: P3.V
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return W.a.C0098a.c((WritableMap) obj);
                        }
                    };
                }
                function1.invoke(writableMapCreateMap);
                return writableMapCreateMap;
            }

            @Override // com.facebook.react.uimanager.events.d
            public String getEventName() {
                return "top" + Zd.l.q0(this.f7039a.getEventName(), "on");
            }
        }

        public a(int i10, int i11, EventDispatcher dispatcher) {
            kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
            this.surfaceId = i10;
            this.viewId = i11;
            this.dispatcher = dispatcher;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a aVar, EnumC0987a enumC0987a, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = null;
            }
            aVar.a(enumC0987a, function1);
        }

        public final void a(EnumC0987a event, Function1<? super WritableMap, p262qc.E> paramsSetter) {
            kotlin.jvm.internal.l.g(event, "event");
            this.dispatcher.c(new C0098a(event, paramsSetter, this.surfaceId, this.viewId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E A0(W w10, ArrayList arrayList, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putArray("textTracks", w10.q1(arrayList));
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E B0(a aVar, final W w10, final ArrayList arrayList) {
        aVar.a(EnumC0987a.EVENT_VIDEO_TRACKS, new Function1() { // from class: P3.L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.C0(this.f6991q, arrayList, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E C0(W w10, ArrayList arrayList, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putArray("videoTracks", w10.r1(arrayList));
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E D0(a aVar, final String textTrackData) {
        kotlin.jvm.internal.l.g(textTrackData, "textTrackData");
        aVar.a(EnumC0987a.EVENT_TEXT_TRACK_DATA_CHANGED, new Function1() { // from class: P3.J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.E0(textTrackData, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E E0(String str, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putString("subtitleTracks", str);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E F0(a aVar, final String adEvent, final Map map) {
        kotlin.jvm.internal.l.g(adEvent, "adEvent");
        aVar.a(EnumC0987a.EVENT_ON_RECEIVE_AD_EVENT, new Function1() { // from class: P3.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.G0(adEvent, map, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E G0(String str, Map map, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putString("event", str);
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                kotlin.jvm.internal.l.d(str2);
                writableMapCreateMap.putString(str2, str3);
            }
        }
        p262qc.E e10 = p262qc.E.f45250a;
        dispatch.putMap("data", writableMapCreateMap);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E H0(a aVar, final boolean z10) {
        aVar.a(EnumC0987a.EVENT_PICTURE_IN_PICTURE_STATUS_CHANGED, new Function1() { // from class: P3.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.I0(z10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E I0(boolean z10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isActive", z10);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E J0(a aVar, final String errorString, final Exception exception, final String errorCode) {
        kotlin.jvm.internal.l.g(errorString, "errorString");
        kotlin.jvm.internal.l.g(exception, "exception");
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        aVar.a(EnumC0987a.EVENT_ERROR, new Function1() { // from class: P3.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.K0(exception, errorString, errorCode, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E K0(Exception exc, String str, String str2, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        WritableMap writableMapCreateMap = Arguments.createMap();
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        writableMapCreateMap.putString("errorString", str);
        writableMapCreateMap.putString("errorException", exc.toString());
        writableMapCreateMap.putString("errorCode", str2);
        writableMapCreateMap.putString("errorStackTrace", string);
        p262qc.E e10 = p262qc.E.f45250a;
        dispatch.putMap("error", writableMapCreateMap);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E L0(a aVar, final long j10, final long j11, final long j12, final double d10) {
        aVar.a(EnumC0987a.EVENT_PROGRESS, new Function1() { // from class: P3.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.M0(j10, j11, j12, d10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E M0(long j10, long j11, long j12, double d10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putDouble("currentTime", j10 / 1000.0d);
        dispatch.putDouble("playableDuration", j11 / 1000.0d);
        dispatch.putDouble("seekableDuration", j12 / 1000.0d);
        dispatch.putDouble("currentPlaybackTime", d10);
        return p262qc.E.f45250a;
    }

    private final WritableMap N0(int videoWidth, int videoHeight) {
        String str;
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (videoWidth > 0) {
            writableMapCreateMap.putInt(Snapshot.WIDTH, videoWidth);
        }
        if (videoHeight > 0) {
            writableMapCreateMap.putInt(Snapshot.HEIGHT, videoHeight);
        }
        if (videoWidth > videoHeight) {
            str = "landscape";
        } else {
            str = videoWidth < videoHeight ? "portrait" : "square";
        }
        writableMapCreateMap.putString("orientation", str);
        kotlin.jvm.internal.l.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }

    private final WritableArray O0(ArrayList<O3.l> audioTracks) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (audioTracks != null) {
            int i10 = 0;
            for (Object obj : audioTracks) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                O3.l lVar = (O3.l) obj;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("index", i10);
                writableMapCreateMap.putString("title", lVar.getTitle());
                String mimeType = lVar.getMimeType();
                if (mimeType != null) {
                    writableMapCreateMap.putString("type", mimeType);
                }
                String language = lVar.getLanguage();
                if (language != null) {
                    writableMapCreateMap.putString("language", language);
                }
                if (lVar.getBitrate() > 0) {
                    writableMapCreateMap.putInt("bitrate", lVar.getBitrate());
                }
                writableMapCreateMap.putBoolean("selected", lVar.getIsSelected());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                i10 = i11;
            }
        }
        kotlin.jvm.internal.l.f(writableArrayCreateArray, "apply(...)");
        return writableArrayCreateArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E U(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_LOAD_START, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E V(a aVar, final long j10, final int i10, final int i11, final String str) {
        aVar.a(EnumC0987a.EVENT_BANDWIDTH, new Function1() { // from class: P3.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.W(j10, i11, i10, str, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E W(long j10, int i10, int i11, String str, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putDouble("bitrate", j10);
        if (i10 > 0) {
            dispatch.putInt(Snapshot.WIDTH, i10);
        }
        if (i11 > 0) {
            dispatch.putInt(Snapshot.HEIGHT, i11);
        }
        if (str != null) {
            dispatch.putString("trackId", str);
        }
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E X(a aVar, final boolean z10, final boolean z11) {
        aVar.a(EnumC0987a.EVENT_PLAYBACK_STATE_CHANGED, new Function1() { // from class: P3.E
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.Y(z10, z11, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E Y(boolean z10, boolean z11, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isPlaying", z10);
        dispatch.putBoolean("isSeeking", z11);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E Z(a aVar, final long j10, final long j11) {
        aVar.a(EnumC0987a.EVENT_SEEK, new Function1() { // from class: P3.G
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.a0(j10, j11, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E a0(long j10, long j11, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putDouble("currentTime", j10 / 1000.0d);
        dispatch.putDouble("seekTime", j11 / 1000.0d);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E b0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_END, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E c0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_FULLSCREEN_WILL_PRESENT, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E d0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_FULLSCREEN_DID_PRESENT, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E e0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_FULLSCREEN_WILL_DISMISS, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E f0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_FULLSCREEN_DID_DISMISS, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E g0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_READY, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E h0(a aVar, final boolean z10) {
        aVar.a(EnumC0987a.EVENT_BUFFER, new Function1() { // from class: P3.K
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.i0(z10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E i0(boolean z10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isBuffering", z10);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E j0(a aVar, final boolean z10) {
        aVar.a(EnumC0987a.EVENT_CONTROLS_VISIBILITY_CHANGE, new Function1() { // from class: P3.H
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.k0(z10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E k0(boolean z10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isVisible", z10);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E l0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_IDLE, null, 2, null);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E m0(a aVar, final W w10, final long j10, final long j11, final int i10, final int i11, final ArrayList audioTracks, final ArrayList textTracks, final ArrayList videoTracks, final String str) {
        kotlin.jvm.internal.l.g(audioTracks, "audioTracks");
        kotlin.jvm.internal.l.g(textTracks, "textTracks");
        kotlin.jvm.internal.l.g(videoTracks, "videoTracks");
        aVar.a(EnumC0987a.EVENT_LOAD, new Function1() { // from class: P3.N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.n0(j10, j11, w10, i10, i11, str, videoTracks, audioTracks, textTracks, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E n0(long j10, long j11, W w10, int i10, int i11, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putDouble("duration", j10 / 1000.0d);
        dispatch.putDouble("currentTime", j11 / 1000.0d);
        dispatch.putMap("naturalSize", w10.N0(i10, i11));
        if (str != null) {
            dispatch.putString("trackId", str);
        }
        dispatch.putArray("videoTracks", w10.r1(arrayList));
        dispatch.putArray("audioTracks", w10.O0(arrayList2));
        dispatch.putArray("textTracks", w10.q1(arrayList3));
        dispatch.putBoolean("canPlayFastForward", true);
        dispatch.putBoolean("canPlaySlowForward", true);
        dispatch.putBoolean("canPlaySlowReverse", true);
        dispatch.putBoolean("canPlayReverse", true);
        dispatch.putBoolean("canPlayFastForward", true);
        dispatch.putBoolean("canStepBackward", true);
        dispatch.putBoolean("canStepForward", true);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E o0(a aVar, final ArrayList metadataArrayList) {
        kotlin.jvm.internal.l.g(metadataArrayList, "metadataArrayList");
        if (metadataArrayList.size() == 0) {
            return p262qc.E.f45250a;
        }
        aVar.a(EnumC0987a.EVENT_TIMED_METADATA, new Function1() { // from class: P3.F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.p0(metadataArrayList, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E p0(ArrayList arrayList, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            O3.k kVar = (O3.k) obj;
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("identifier", kVar.getIdentifier());
            writableMapCreateMap.putString("value", kVar.getValue());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i10 = i11;
        }
        p262qc.E e10 = p262qc.E.f45250a;
        dispatch.putArray("metadata", writableArrayCreateArray);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E q0(a aVar) {
        a.b(aVar, EnumC0987a.EVENT_AUDIO_BECOMING_NOISY, null, 2, null);
        return p262qc.E.f45250a;
    }

    private final WritableArray q1(ArrayList<O3.l> textTracks) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (textTracks != null) {
            int i10 = 0;
            for (Object obj : textTracks) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                O3.l lVar = (O3.l) obj;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("index", i10);
                writableMapCreateMap.putString("title", lVar.getTitle());
                writableMapCreateMap.putString("type", lVar.getMimeType());
                writableMapCreateMap.putString("language", lVar.getLanguage());
                writableMapCreateMap.putBoolean("selected", lVar.getIsSelected());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                i10 = i11;
            }
        }
        kotlin.jvm.internal.l.f(writableArrayCreateArray, "apply(...)");
        return writableArrayCreateArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E r0(a aVar, final boolean z10) {
        aVar.a(EnumC0987a.EVENT_AUDIO_FOCUS_CHANGE, new Function1() { // from class: P3.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.s0(z10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    private final WritableArray r1(ArrayList<O3.m> videoTracks) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (videoTracks != null) {
            int i10 = 0;
            for (Object obj : videoTracks) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                O3.m mVar = (O3.m) obj;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt(Snapshot.WIDTH, mVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String());
                writableMapCreateMap.putInt(Snapshot.HEIGHT, mVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String());
                writableMapCreateMap.putInt("bitrate", mVar.getBitrate());
                writableMapCreateMap.putString("codecs", mVar.getCodecs());
                writableMapCreateMap.putString("trackId", mVar.getTrackId());
                writableMapCreateMap.putInt("index", mVar.getIndex());
                writableMapCreateMap.putBoolean("selected", mVar.getIsSelected());
                writableMapCreateMap.putInt("rotation", mVar.getRotation());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                i10 = i11;
            }
        }
        kotlin.jvm.internal.l.f(writableArrayCreateArray, "apply(...)");
        return writableArrayCreateArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E s0(boolean z10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("hasAudioFocus", z10);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E t0(a aVar, final float f10) {
        aVar.a(EnumC0987a.EVENT_PLAYBACK_RATE_CHANGE, new Function1() { // from class: P3.C
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.u0(f10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E u0(float f10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putDouble("playbackRate", f10);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E v0(a aVar, final float f10) {
        aVar.a(EnumC0987a.EVENT_VOLUME_CHANGE, new Function1() { // from class: P3.M
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.w0(f10, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E w0(float f10, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putDouble("volume", f10);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E x0(a aVar, final W w10, final ArrayList arrayList) {
        aVar.a(EnumC0987a.EVENT_AUDIO_TRACKS, new Function1() { // from class: P3.B
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.y0(this.f6977q, arrayList, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E y0(W w10, ArrayList arrayList, WritableMap dispatch) {
        kotlin.jvm.internal.l.g(dispatch, "$this$dispatch");
        dispatch.putArray("audioTracks", w10.O0(arrayList));
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E z0(a aVar, final W w10, final ArrayList arrayList) {
        aVar.a(EnumC0987a.EVENT_TEXT_TRACKS, new Function1() { // from class: P3.D
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W.A0(this.f6980q, arrayList, (WritableMap) obj);
            }
        });
        return p262qc.E.f45250a;
    }

    public final void P0(Function1<? super Boolean, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onAudioFocusChanged = function1;
    }

    public final void Q0(Function1<? super ArrayList<O3.l>, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onAudioTracks = function1;
    }

    public final void R0(Function1<? super Boolean, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onControlsVisibilityChange = function1;
    }

    public final void S0(Function1<? super Boolean, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onPictureInPictureStatusChanged = function1;
    }

    public final void T(D0 reactContext, com.brentvatne.exoplayer.P view) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        kotlin.jvm.internal.l.g(view, "view");
        EventDispatcher eventDispatcherC = J0.c(reactContext, view.getId());
        int iE = J0.e(reactContext);
        if (eventDispatcherC != null) {
            final a aVar = new a(iE, view.getId(), eventDispatcherC);
            k1(new Fc.a() { // from class: P3.b
                @Override // Fc.a
                public final Object invoke() {
                    return W.U(aVar);
                }
            });
            j1(new Fc.u() { // from class: P3.d
                @Override // Fc.u
                public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                    return W.m0(aVar, this, ((Long) obj).longValue(), ((Long) obj2).longValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (ArrayList) obj5, (ArrayList) obj6, (ArrayList) obj7, (String) obj8);
                }
            });
            d1(new Fc.p() { // from class: P3.l
                @Override // Fc.p
                public final Object j(Object obj, Object obj2, Object obj3) {
                    return W.J0(aVar, (String) obj, (Exception) obj2, (String) obj3);
                }
            });
            m1(new Fc.q() { // from class: P3.n
                @Override // Fc.q
                public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
                    return W.L0(aVar, ((Long) obj).longValue(), ((Long) obj2).longValue(), ((Long) obj3).longValue(), ((Double) obj4).doubleValue());
                }
            });
            a1(new Fc.q() { // from class: P3.o
                @Override // Fc.q
                public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
                    return W.V(aVar, ((Long) obj).longValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (String) obj4);
                }
            });
            l1(new Fc.o() { // from class: P3.p
                @Override // Fc.o
                public final Object invoke(Object obj, Object obj2) {
                    return W.X(aVar, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                }
            });
            n1(new Fc.o() { // from class: P3.q
                @Override // Fc.o
                public final Object invoke(Object obj, Object obj2) {
                    return W.Z(aVar, ((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            });
            c1(new Fc.a() { // from class: P3.r
                @Override // Fc.a
                public final Object invoke() {
                    return W.b0(aVar);
                }
            });
            h1(new Fc.a() { // from class: P3.s
                @Override // Fc.a
                public final Object invoke() {
                    return W.c0(aVar);
                }
            });
            f1(new Fc.a() { // from class: P3.t
                @Override // Fc.a
                public final Object invoke() {
                    return W.d0(aVar);
                }
            });
            g1(new Fc.a() { // from class: P3.m
                @Override // Fc.a
                public final Object invoke() {
                    return W.e0(aVar);
                }
            });
            e1(new Fc.a() { // from class: P3.x
                @Override // Fc.a
                public final Object invoke() {
                    return W.f0(aVar);
                }
            });
            U0(new Fc.a() { // from class: P3.I
                @Override // Fc.a
                public final Object invoke() {
                    return W.g0(aVar);
                }
            });
            b1(new Function1() { // from class: P3.O
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.h0(aVar, ((Boolean) obj).booleanValue());
                }
            });
            R0(new Function1() { // from class: P3.P
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.j0(aVar, ((Boolean) obj).booleanValue());
                }
            });
            i1(new Fc.a() { // from class: P3.Q
                @Override // Fc.a
                public final Object invoke() {
                    return W.l0(aVar);
                }
            });
            Y0(new Function1() { // from class: P3.S
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.o0(aVar, (ArrayList) obj);
                }
            });
            Z0(new Fc.a() { // from class: P3.T
                @Override // Fc.a
                public final Object invoke() {
                    return W.q0(aVar);
                }
            });
            P0(new Function1() { // from class: P3.U
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.r0(aVar, ((Boolean) obj).booleanValue());
                }
            });
            T0(new Function1() { // from class: P3.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.t0(aVar, ((Float) obj).floatValue());
                }
            });
            p1(new Function1() { // from class: P3.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.v0(aVar, ((Float) obj).floatValue());
                }
            });
            Q0(new Function1() { // from class: P3.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.x0(aVar, this, (ArrayList) obj);
                }
            });
            X0(new Function1() { // from class: P3.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.z0(aVar, this, (ArrayList) obj);
                }
            });
            o1(new Function1() { // from class: P3.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.B0(aVar, this, (ArrayList) obj);
                }
            });
            W0(new Function1() { // from class: P3.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.D0(aVar, (String) obj);
                }
            });
            V0(new Fc.o() { // from class: P3.j
                @Override // Fc.o
                public final Object invoke(Object obj, Object obj2) {
                    return W.F0(aVar, (String) obj, (Map) obj2);
                }
            });
            S0(new Function1() { // from class: P3.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W.H0(aVar, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final void T0(Function1<? super Float, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onPlaybackRateChange = function1;
    }

    public final void U0(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onReadyForDisplay = aVar;
    }

    public final void V0(Fc.o<? super String, ? super Map<String, String>, p262qc.E> oVar) {
        kotlin.jvm.internal.l.g(oVar, "<set-?>");
        this.onReceiveAdEvent = oVar;
    }

    public final void W0(Function1<? super String, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onTextTrackDataChanged = function1;
    }

    public final void X0(Function1<? super ArrayList<O3.l>, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onTextTracks = function1;
    }

    public final void Y0(Function1<? super ArrayList<O3.k>, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onTimedMetadata = function1;
    }

    public final void Z0(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoAudioBecomingNoisy = aVar;
    }

    public final void a1(Fc.q<? super Long, ? super Integer, ? super Integer, ? super String, p262qc.E> qVar) {
        kotlin.jvm.internal.l.g(qVar, "<set-?>");
        this.onVideoBandwidthUpdate = qVar;
    }

    public final void b1(Function1<? super Boolean, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onVideoBuffer = function1;
    }

    public final void c1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoEnd = aVar;
    }

    public final void d1(Fc.p<? super String, ? super Exception, ? super String, p262qc.E> pVar) {
        kotlin.jvm.internal.l.g(pVar, "<set-?>");
        this.onVideoError = pVar;
    }

    public final void e1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoFullscreenPlayerDidDismiss = aVar;
    }

    public final void f1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoFullscreenPlayerDidPresent = aVar;
    }

    public final void g1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoFullscreenPlayerWillDismiss = aVar;
    }

    public final void h1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoFullscreenPlayerWillPresent = aVar;
    }

    public final void i1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoIdle = aVar;
    }

    public final void j1(Fc.u<? super Long, ? super Long, ? super Integer, ? super Integer, ? super ArrayList<O3.l>, ? super ArrayList<O3.l>, ? super ArrayList<O3.m>, ? super String, p262qc.E> uVar) {
        kotlin.jvm.internal.l.g(uVar, "<set-?>");
        this.onVideoLoad = uVar;
    }

    public final void k1(Fc.a<p262qc.E> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.onVideoLoadStart = aVar;
    }

    public final void l1(Fc.o<? super Boolean, ? super Boolean, p262qc.E> oVar) {
        kotlin.jvm.internal.l.g(oVar, "<set-?>");
        this.onVideoPlaybackStateChanged = oVar;
    }

    public final void m1(Fc.q<? super Long, ? super Long, ? super Long, ? super Double, p262qc.E> qVar) {
        kotlin.jvm.internal.l.g(qVar, "<set-?>");
        this.onVideoProgress = qVar;
    }

    public final void n1(Fc.o<? super Long, ? super Long, p262qc.E> oVar) {
        kotlin.jvm.internal.l.g(oVar, "<set-?>");
        this.onVideoSeek = oVar;
    }

    public final void o1(Function1<? super ArrayList<O3.m>, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onVideoTracks = function1;
    }

    public final void p1(Function1<? super Float, p262qc.E> function1) {
        kotlin.jvm.internal.l.g(function1, "<set-?>");
        this.onVolumeChange = function1;
    }
}
