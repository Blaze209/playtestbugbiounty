package com.bugsnag.android;

import android.content.Context;
import app.notifee.core.event.BlockStateEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;

/* JADX INFO: compiled from: ConfigInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 é\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002é\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J-\u0010&\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00052\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\n0$H\u0016¢\u0006\u0004\b&\u0010'J)\u0010&\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b&\u0010)J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\bJ\u001f\u0010*\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010-J!\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010.J\u0017\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\bJ!\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b0\u0010+J\u001d\u00105\u001a\u00020\u00102\f\u00104\u001a\b\u0012\u0004\u0012\u00020302H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\bJ\u000f\u00108\u001a\u00020\u0010H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J-\u0010?\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u00052\b\u0010>\u001a\u0004\u0018\u00010\u00052\b\u0010/\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00102\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0$¢\u0006\u0004\bE\u0010FR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\bR\u0016\u0010K\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bT\u0010UR$\u0010V\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010G\u001a\u0004\bW\u0010I\"\u0004\bX\u0010\bR$\u0010Z\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010`\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010G\u001a\u0004\ba\u0010I\"\u0004\bb\u0010\bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010q\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010l\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010{\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010l\u001a\u0004\b|\u0010n\"\u0004\b}\u0010pR#\u0010~\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010l\u001a\u0004\b\u007f\u0010n\"\u0005\b\u0080\u0001\u0010pR*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010\u0088\u0001\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010l\u001a\u0005\b\u0089\u0001\u0010n\"\u0005\b\u008a\u0001\u0010pR(\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010G\u001a\u0005\b\u008c\u0001\u0010I\"\u0005\b\u008d\u0001\u0010\bR7\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00012\t\u0010%\u001a\u0005\u0018\u00010\u008e\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R)\u0010£\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R)\u0010©\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010¤\u0001\u001a\u0006\bª\u0001\u0010¦\u0001\"\u0006\b«\u0001\u0010¨\u0001R)\u0010¬\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010¤\u0001\u001a\u0006\b\u00ad\u0001\u0010¦\u0001\"\u0006\b®\u0001\u0010¨\u0001R)\u0010¯\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010¤\u0001\u001a\u0006\b°\u0001\u0010¦\u0001\"\u0006\b±\u0001\u0010¨\u0001R&\u0010²\u0001\u001a\u00020t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010v\u001a\u0005\b³\u0001\u0010x\"\u0005\b´\u0001\u0010zR)\u0010µ\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010¤\u0001\u001a\u0006\b¶\u0001\u0010¦\u0001\"\u0006\b·\u0001\u0010¨\u0001R(\u0010¸\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010G\u001a\u0005\b¹\u0001\u0010I\"\u0005\bº\u0001\u0010\bR1\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R2\u0010Ã\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010¾\u0001\u001a\u0006\bÄ\u0001\u0010À\u0001\"\u0006\bÅ\u0001\u0010Â\u0001R3\u0010Ç\u0001\u001a\f\u0012\u0005\u0012\u00030Æ\u0001\u0018\u00010»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010¾\u0001\u001a\u0006\bÈ\u0001\u0010À\u0001\"\u0006\bÉ\u0001\u0010Â\u0001R1\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010¾\u0001\u001a\u0006\bÌ\u0001\u0010À\u0001\"\u0006\bÍ\u0001\u0010Â\u0001R0\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010¾\u0001\u001a\u0006\bÏ\u0001\u0010À\u0001\"\u0006\bÐ\u0001\u0010Â\u0001R,\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R&\u0010Ø\u0001\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010l\u001a\u0005\bÙ\u0001\u0010n\"\u0005\bÚ\u0001\u0010pR\u001d\u0010Ü\u0001\u001a\u00030Û\u00018\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R1\u0010â\u0001\u001a\u0014\u0012\u0004\u0012\u00020A0à\u0001j\t\u0012\u0004\u0012\u00020A`á\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R9\u0010è\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\u000e\u0010%\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bæ\u0001\u0010À\u0001\"\u0006\bç\u0001\u0010Â\u0001¨\u0006ê\u0001"}, d2 = {"Lcom/bugsnag/android/ConfigInternal;", "Lcom/bugsnag/android/CallbackAware;", "Lcom/bugsnag/android/MetadataAware;", "Lcom/bugsnag/android/UserAware;", "Lcom/bugsnag/android/FeatureFlagAware;", "", "apiKey", "<init>", "(Ljava/lang/String;)V", "", "", "coll", "toCommaSeparated", "(Ljava/util/Collection;)Ljava/lang/String;", "Lcom/bugsnag/android/OnErrorCallback;", "onError", "Lqc/E;", "addOnError", "(Lcom/bugsnag/android/OnErrorCallback;)V", "removeOnError", "Lcom/bugsnag/android/OnBreadcrumbCallback;", "onBreadcrumb", "addOnBreadcrumb", "(Lcom/bugsnag/android/OnBreadcrumbCallback;)V", "removeOnBreadcrumb", "Lcom/bugsnag/android/OnSessionCallback;", "onSession", "addOnSession", "(Lcom/bugsnag/android/OnSessionCallback;)V", "removeOnSession", "Lcom/bugsnag/android/OnSendCallback;", "onSend", "addOnSend", "(Lcom/bugsnag/android/OnSendCallback;)V", "removeOnSend", "section", "", "value", "addMetadata", "(Ljava/lang/String;Ljava/util/Map;)V", "key", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "clearMetadata", "(Ljava/lang/String;Ljava/lang/String;)V", "getMetadata", "(Ljava/lang/String;)Ljava/util/Map;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "name", "addFeatureFlag", "variant", "", "Lcom/bugsnag/android/FeatureFlag;", "featureFlags", "addFeatureFlags", "(Ljava/lang/Iterable;)V", "clearFeatureFlag", "clearFeatureFlags", "()V", "Lcom/bugsnag/android/User;", "getUser", "()Lcom/bugsnag/android/User;", "id", "email", "setUser", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/bugsnag/android/Plugin;", "plugin", "addPlugin", "(Lcom/bugsnag/android/Plugin;)V", "getConfigDifferences", "()Ljava/util/Map;", "Ljava/lang/String;", "getApiKey", "()Ljava/lang/String;", "setApiKey", "user", "Lcom/bugsnag/android/User;", "Lcom/bugsnag/android/CallbackState;", "callbackState", "Lcom/bugsnag/android/CallbackState;", "Lcom/bugsnag/android/MetadataState;", "metadataState", "Lcom/bugsnag/android/MetadataState;", "Lcom/bugsnag/android/FeatureFlagState;", "featureFlagState", "Lcom/bugsnag/android/FeatureFlagState;", "appVersion", "getAppVersion", "setAppVersion", "", "versionCode", "Ljava/lang/Integer;", "getVersionCode", "()Ljava/lang/Integer;", "setVersionCode", "(Ljava/lang/Integer;)V", "releaseStage", "getReleaseStage", "setReleaseStage", "Lcom/bugsnag/android/ThreadSendPolicy;", "sendThreads", "Lcom/bugsnag/android/ThreadSendPolicy;", "getSendThreads", "()Lcom/bugsnag/android/ThreadSendPolicy;", "setSendThreads", "(Lcom/bugsnag/android/ThreadSendPolicy;)V", "", "persistUser", "Z", "getPersistUser", "()Z", "setPersistUser", "(Z)V", "generateAnonymousId", "getGenerateAnonymousId", "setGenerateAnonymousId", "", "launchDurationMillis", "J", "getLaunchDurationMillis", "()J", "setLaunchDurationMillis", "(J)V", "autoTrackSessions", "getAutoTrackSessions", "setAutoTrackSessions", "sendLaunchCrashesSynchronously", "getSendLaunchCrashesSynchronously", "setSendLaunchCrashesSynchronously", "Lcom/bugsnag/android/ErrorTypes;", "enabledErrorTypes", "Lcom/bugsnag/android/ErrorTypes;", "getEnabledErrorTypes", "()Lcom/bugsnag/android/ErrorTypes;", "setEnabledErrorTypes", "(Lcom/bugsnag/android/ErrorTypes;)V", "autoDetectErrors", "getAutoDetectErrors", "setAutoDetectErrors", "appType", "getAppType", "setAppType", "Lcom/bugsnag/android/Logger;", "logger", "Lcom/bugsnag/android/Logger;", "getLogger", "()Lcom/bugsnag/android/Logger;", "setLogger", "(Lcom/bugsnag/android/Logger;)V", "Lcom/bugsnag/android/Delivery;", "delivery", "Lcom/bugsnag/android/Delivery;", "getDelivery", "()Lcom/bugsnag/android/Delivery;", "setDelivery", "(Lcom/bugsnag/android/Delivery;)V", "Lcom/bugsnag/android/EndpointConfiguration;", "endpoints", "Lcom/bugsnag/android/EndpointConfiguration;", "getEndpoints", "()Lcom/bugsnag/android/EndpointConfiguration;", "setEndpoints", "(Lcom/bugsnag/android/EndpointConfiguration;)V", "maxBreadcrumbs", "I", "getMaxBreadcrumbs", "()I", "setMaxBreadcrumbs", "(I)V", "maxPersistedEvents", "getMaxPersistedEvents", "setMaxPersistedEvents", "maxPersistedSessions", "getMaxPersistedSessions", "setMaxPersistedSessions", "maxReportedThreads", "getMaxReportedThreads", "setMaxReportedThreads", "threadCollectionTimeLimitMillis", "getThreadCollectionTimeLimitMillis", "setThreadCollectionTimeLimitMillis", "maxStringValueLength", "getMaxStringValueLength", "setMaxStringValueLength", "context", "getContext", "setContext", "", "Ljava/util/regex/Pattern;", "discardClasses", "Ljava/util/Set;", "getDiscardClasses", "()Ljava/util/Set;", "setDiscardClasses", "(Ljava/util/Set;)V", "enabledReleaseStages", "getEnabledReleaseStages", "setEnabledReleaseStages", "Lcom/bugsnag/android/BreadcrumbType;", "enabledBreadcrumbTypes", "getEnabledBreadcrumbTypes", "setEnabledBreadcrumbTypes", "Lcom/bugsnag/android/Telemetry;", "telemetry", "getTelemetry", "setTelemetry", "projectPackages", "getProjectPackages", "setProjectPackages", "Ljava/io/File;", "persistenceDirectory", "Ljava/io/File;", "getPersistenceDirectory", "()Ljava/io/File;", "setPersistenceDirectory", "(Ljava/io/File;)V", "attemptDeliveryOnCrash", "getAttemptDeliveryOnCrash", "setAttemptDeliveryOnCrash", "Lcom/bugsnag/android/Notifier;", "notifier", "Lcom/bugsnag/android/Notifier;", "getNotifier", "()Lcom/bugsnag/android/Notifier;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "plugins", "Ljava/util/HashSet;", "getPlugins", "()Ljava/util/HashSet;", "getRedactedKeys", "setRedactedKeys", "redactedKeys", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ConfigInternal implements CallbackAware, MetadataAware, UserAware, FeatureFlagAware {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long DEFAULT_LAUNCH_CRASH_THRESHOLD_MS = 5000;
    private static final int DEFAULT_MAX_BREADCRUMBS = 100;
    private static final int DEFAULT_MAX_PERSISTED_EVENTS = 32;
    private static final int DEFAULT_MAX_PERSISTED_SESSIONS = 128;
    private static final int DEFAULT_MAX_REPORTED_THREADS = 200;
    private static final int DEFAULT_MAX_STRING_VALUE_LENGTH = 10000;
    private static final long DEFAULT_THREAD_COLLECTION_TIME_LIMIT_MS = 5000;
    private String apiKey;
    private String appVersion;
    private boolean attemptDeliveryOnCrash;
    private String context;
    private Delivery delivery;
    private Set<? extends BreadcrumbType> enabledBreadcrumbTypes;
    private Set<String> enabledReleaseStages;
    private File persistenceDirectory;
    private String releaseStage;
    private User user = new User(null, null, null, 7, null);
    public final CallbackState callbackState = new CallbackState(null, null, null, null, 15, null);
    public final MetadataState metadataState = new MetadataState(null, 1, null);
    public final FeatureFlagState featureFlagState = new FeatureFlagState(null, 1, null);
    private Integer versionCode = 0;
    private ThreadSendPolicy sendThreads = ThreadSendPolicy.ALWAYS;
    private boolean persistUser = true;
    private boolean generateAnonymousId = true;
    private long launchDurationMillis = 5000;
    private boolean autoTrackSessions = true;
    private boolean sendLaunchCrashesSynchronously = true;
    private ErrorTypes enabledErrorTypes = new ErrorTypes(false, false, false, false, 15, null);
    private boolean autoDetectErrors = true;
    private String appType = "android";
    private Logger logger = DebugLogger.INSTANCE;
    private EndpointConfiguration endpoints = new EndpointConfiguration(null, null, 3, null);
    private int maxBreadcrumbs = DEFAULT_MAX_BREADCRUMBS;
    private int maxPersistedEvents = 32;
    private int maxPersistedSessions = DEFAULT_MAX_PERSISTED_SESSIONS;
    private int maxReportedThreads = DEFAULT_MAX_REPORTED_THREADS;
    private long threadCollectionTimeLimitMillis = 5000;
    private int maxStringValueLength = DEFAULT_MAX_STRING_VALUE_LENGTH;
    private Set<Pattern> discardClasses = Q.d();
    private Set<? extends Telemetry> telemetry = EnumSet.of(Telemetry.INTERNAL_ERRORS, Telemetry.USAGE);
    private Set<String> projectPackages = Q.d();
    private final Notifier notifier = new Notifier(null, null, null, 7, null);
    private final HashSet<Plugin> plugins = new HashSet<>();

    /* JADX INFO: compiled from: ConfigInternal.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0005R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/ConfigInternal$Companion;", "", "()V", "DEFAULT_LAUNCH_CRASH_THRESHOLD_MS", "", "DEFAULT_MAX_BREADCRUMBS", "", "DEFAULT_MAX_PERSISTED_EVENTS", "DEFAULT_MAX_PERSISTED_SESSIONS", "DEFAULT_MAX_REPORTED_THREADS", "DEFAULT_MAX_STRING_VALUE_LENGTH", "DEFAULT_THREAD_COLLECTION_TIME_LIMIT_MS", "load", "Lcom/bugsnag/android/Configuration;", "context", "Landroid/content/Context;", "apiKey", "", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Configuration load(Context context) {
            return ConfigInternal.load(context, null);
        }

        private Companion() {
        }

        protected final Configuration load(Context context, String apiKey) {
            return new ManifestConfigLoader().load(context, apiKey);
        }
    }

    public ConfigInternal(String str) {
        this.apiKey = str;
    }

    public static final Configuration load(Context context) {
        return INSTANCE.load(context);
    }

    private final String toCommaSeparated(Collection<? extends Object> coll) {
        List listI0;
        String strP0;
        if (coll == null) {
            listI0 = null;
        } else {
            ArrayList arrayList = new ArrayList(C3181o.w(coll, 10));
            Iterator<T> it = coll.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            listI0 = C3181o.I0(arrayList);
        }
        List list = listI0;
        return (list == null || (strP0 = C3181o.p0(list, ",", null, null, 0, null, null, 62, null)) == null) ? "" : strP0;
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name) {
        this.featureFlagState.addFeatureFlag(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlags(Iterable<FeatureFlag> featureFlags) {
        this.featureFlagState.addFeatureFlags(featureFlags);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String section, Map<String, ? extends Object> value) {
        this.metadataState.addMetadata(section, value);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb) {
        this.callbackState.addOnBreadcrumb(onBreadcrumb);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnError(OnErrorCallback onError) {
        this.callbackState.addOnError(onError);
    }

    public final void addOnSend(OnSendCallback onSend) {
        this.callbackState.addOnSend(onSend);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnSession(OnSessionCallback onSession) {
        this.callbackState.addOnSession(onSession);
    }

    public final void addPlugin(Plugin plugin) {
        this.plugins.add(plugin);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlag(String name) {
        this.featureFlagState.clearFeatureFlag(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlags() {
        this.featureFlagState.clearFeatureFlags();
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String section) {
        this.metadataState.clearMetadata(section);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getAppType() {
        return this.appType;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final boolean getAttemptDeliveryOnCrash() {
        return this.attemptDeliveryOnCrash;
    }

    public final boolean getAutoDetectErrors() {
        return this.autoDetectErrors;
    }

    public final boolean getAutoTrackSessions() {
        return this.autoTrackSessions;
    }

    public final Map<String, Object> getConfigDifferences() {
        p262qc.n nVarA;
        ConfigInternal configInternal = new ConfigInternal("");
        p262qc.n nVarA2 = this.plugins.size() > 0 ? p262qc.t.a("pluginCount", Integer.valueOf(this.plugins.size())) : null;
        boolean z10 = this.autoDetectErrors;
        p262qc.n nVarA3 = z10 != configInternal.autoDetectErrors ? p262qc.t.a("autoDetectErrors", Boolean.valueOf(z10)) : null;
        boolean z11 = this.autoTrackSessions;
        p262qc.n nVarA4 = z11 != configInternal.autoTrackSessions ? p262qc.t.a("autoTrackSessions", Boolean.valueOf(z11)) : null;
        p262qc.n nVarA5 = this.discardClasses.size() > 0 ? p262qc.t.a("discardClassesCount", Integer.valueOf(this.discardClasses.size())) : null;
        p262qc.n nVarA6 = !kotlin.jvm.internal.l.c(this.enabledBreadcrumbTypes, configInternal.enabledBreadcrumbTypes) ? p262qc.t.a("enabledBreadcrumbTypes", toCommaSeparated(this.enabledBreadcrumbTypes)) : null;
        if (kotlin.jvm.internal.l.c(this.enabledErrorTypes, configInternal.enabledErrorTypes)) {
            nVarA = null;
        } else {
            nVarA = p262qc.t.a("enabledErrorTypes", toCommaSeparated(C3181o.q(this.enabledErrorTypes.getAnrs() ? "anrs" : null, this.enabledErrorTypes.getNdkCrashes() ? "ndkCrashes" : null, this.enabledErrorTypes.getUnhandledExceptions() ? "unhandledExceptions" : null, this.enabledErrorTypes.getUnhandledRejections() ? "unhandledRejections" : null)));
        }
        long j10 = this.launchDurationMillis;
        p262qc.n nVarA7 = j10 != 0 ? p262qc.t.a("launchDurationMillis", Long.valueOf(j10)) : null;
        p262qc.n nVarA8 = !kotlin.jvm.internal.l.c(this.logger, NoopLogger.INSTANCE) ? p262qc.t.a("logger", Boolean.TRUE) : null;
        int i10 = this.maxBreadcrumbs;
        p262qc.n nVarA9 = i10 != configInternal.maxBreadcrumbs ? p262qc.t.a("maxBreadcrumbs", Integer.valueOf(i10)) : null;
        int i11 = this.maxPersistedEvents;
        p262qc.n nVarA10 = i11 != configInternal.maxPersistedEvents ? p262qc.t.a("maxPersistedEvents", Integer.valueOf(i11)) : null;
        int i12 = this.maxPersistedSessions;
        p262qc.n nVarA11 = i12 != configInternal.maxPersistedSessions ? p262qc.t.a("maxPersistedSessions", Integer.valueOf(i12)) : null;
        int i13 = this.maxReportedThreads;
        p262qc.n nVarA12 = i13 != configInternal.maxReportedThreads ? p262qc.t.a("maxReportedThreads", Integer.valueOf(i13)) : null;
        long j11 = this.threadCollectionTimeLimitMillis;
        p262qc.n nVar = nVarA11;
        p262qc.n nVar2 = nVarA12;
        p262qc.n nVarA13 = j11 != configInternal.threadCollectionTimeLimitMillis ? p262qc.t.a("threadCollectionTimeLimitMillis", Long.valueOf(j11)) : null;
        p262qc.n nVarA14 = this.persistenceDirectory != null ? p262qc.t.a("persistenceDirectorySet", Boolean.TRUE) : null;
        ThreadSendPolicy threadSendPolicy = this.sendThreads;
        p262qc.n nVarA15 = threadSendPolicy != configInternal.sendThreads ? p262qc.t.a("sendThreads", threadSendPolicy) : null;
        boolean z12 = this.attemptDeliveryOnCrash;
        return I.s(C3181o.q(nVarA2, nVarA3, nVarA4, nVarA5, nVarA6, nVarA, nVarA7, nVarA8, nVarA9, nVarA10, nVar, nVar2, nVarA13, nVarA14, nVarA15, z12 != configInternal.attemptDeliveryOnCrash ? p262qc.t.a("attemptDeliveryOnCrash", Boolean.valueOf(z12)) : null));
    }

    public final String getContext() {
        return this.context;
    }

    public final Delivery getDelivery() {
        return this.delivery;
    }

    public final Set<Pattern> getDiscardClasses() {
        return this.discardClasses;
    }

    public final Set<BreadcrumbType> getEnabledBreadcrumbTypes() {
        return this.enabledBreadcrumbTypes;
    }

    public final ErrorTypes getEnabledErrorTypes() {
        return this.enabledErrorTypes;
    }

    public final Set<String> getEnabledReleaseStages() {
        return this.enabledReleaseStages;
    }

    public final EndpointConfiguration getEndpoints() {
        return this.endpoints;
    }

    public final boolean getGenerateAnonymousId() {
        return this.generateAnonymousId;
    }

    public final long getLaunchDurationMillis() {
        return this.launchDurationMillis;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public final int getMaxPersistedEvents() {
        return this.maxPersistedEvents;
    }

    public final int getMaxPersistedSessions() {
        return this.maxPersistedSessions;
    }

    public final int getMaxReportedThreads() {
        return this.maxReportedThreads;
    }

    public final int getMaxStringValueLength() {
        return this.maxStringValueLength;
    }

    @Override // com.bugsnag.android.MetadataAware
    public Map<String, Object> getMetadata(String section) {
        return this.metadataState.getMetadata(section);
    }

    public final Notifier getNotifier() {
        return this.notifier;
    }

    public final boolean getPersistUser() {
        return this.persistUser;
    }

    public final File getPersistenceDirectory() {
        return this.persistenceDirectory;
    }

    protected final HashSet<Plugin> getPlugins() {
        return this.plugins;
    }

    public final Set<String> getProjectPackages() {
        return this.projectPackages;
    }

    public final Set<Pattern> getRedactedKeys() {
        return this.metadataState.getMetadata().getRedactedKeys();
    }

    public final String getReleaseStage() {
        return this.releaseStage;
    }

    public final boolean getSendLaunchCrashesSynchronously() {
        return this.sendLaunchCrashesSynchronously;
    }

    public final ThreadSendPolicy getSendThreads() {
        return this.sendThreads;
    }

    public final Set<Telemetry> getTelemetry() {
        return this.telemetry;
    }

    public final long getThreadCollectionTimeLimitMillis() {
        return this.threadCollectionTimeLimitMillis;
    }

    @Override // com.bugsnag.android.UserAware
    public User getUser() {
        return this.user;
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb) {
        this.callbackState.removeOnBreadcrumb(onBreadcrumb);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnError(OnErrorCallback onError) {
        this.callbackState.removeOnError(onError);
    }

    public final void removeOnSend(OnSendCallback onSend) {
        this.callbackState.removeOnSend(onSend);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnSession(OnSessionCallback onSession) {
        this.callbackState.removeOnSession(onSession);
    }

    public final void setApiKey(String str) {
        this.apiKey = str;
    }

    public final void setAppType(String str) {
        this.appType = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setAttemptDeliveryOnCrash(boolean z10) {
        this.attemptDeliveryOnCrash = z10;
    }

    public final void setAutoDetectErrors(boolean z10) {
        this.autoDetectErrors = z10;
    }

    public final void setAutoTrackSessions(boolean z10) {
        this.autoTrackSessions = z10;
    }

    public final void setContext(String str) {
        this.context = str;
    }

    public final void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    public final void setDiscardClasses(Set<Pattern> set) {
        this.discardClasses = set;
    }

    public final void setEnabledBreadcrumbTypes(Set<? extends BreadcrumbType> set) {
        this.enabledBreadcrumbTypes = set;
    }

    public final void setEnabledErrorTypes(ErrorTypes errorTypes) {
        this.enabledErrorTypes = errorTypes;
    }

    public final void setEnabledReleaseStages(Set<String> set) {
        this.enabledReleaseStages = set;
    }

    public final void setEndpoints(EndpointConfiguration endpointConfiguration) {
        this.endpoints = endpointConfiguration;
    }

    public final void setGenerateAnonymousId(boolean z10) {
        this.generateAnonymousId = z10;
    }

    public final void setLaunchDurationMillis(long j10) {
        this.launchDurationMillis = j10;
    }

    public final void setLogger(Logger logger) {
        if (logger == null) {
            logger = NoopLogger.INSTANCE;
        }
        this.logger = logger;
    }

    public final void setMaxBreadcrumbs(int i10) {
        this.maxBreadcrumbs = i10;
    }

    public final void setMaxPersistedEvents(int i10) {
        this.maxPersistedEvents = i10;
    }

    public final void setMaxPersistedSessions(int i10) {
        this.maxPersistedSessions = i10;
    }

    public final void setMaxReportedThreads(int i10) {
        this.maxReportedThreads = i10;
    }

    public final void setMaxStringValueLength(int i10) {
        this.maxStringValueLength = i10;
    }

    public final void setPersistUser(boolean z10) {
        this.persistUser = z10;
    }

    public final void setPersistenceDirectory(File file) {
        this.persistenceDirectory = file;
    }

    public final void setProjectPackages(Set<String> set) {
        this.projectPackages = set;
    }

    public final void setRedactedKeys(Set<Pattern> set) {
        this.metadataState.getMetadata().setRedactedKeys(set);
    }

    public final void setReleaseStage(String str) {
        this.releaseStage = str;
    }

    public final void setSendLaunchCrashesSynchronously(boolean z10) {
        this.sendLaunchCrashesSynchronously = z10;
    }

    public final void setSendThreads(ThreadSendPolicy threadSendPolicy) {
        this.sendThreads = threadSendPolicy;
    }

    public final void setTelemetry(Set<? extends Telemetry> set) {
        this.telemetry = set;
    }

    public final void setThreadCollectionTimeLimitMillis(long j10) {
        this.threadCollectionTimeLimitMillis = j10;
    }

    @Override // com.bugsnag.android.UserAware
    public void setUser(String id2, String email, String name) {
        this.user = new User(id2, email, name);
    }

    public final void setVersionCode(Integer num) {
        this.versionCode = num;
    }

    protected static final Configuration load(Context context, String str) {
        return INSTANCE.load(context, str);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name, String variant) {
        this.featureFlagState.addFeatureFlag(name, variant);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String section, String key, Object value) {
        this.metadataState.addMetadata(section, key, value);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String section, String key) {
        this.metadataState.clearMetadata(section, key);
    }

    @Override // com.bugsnag.android.MetadataAware
    public Object getMetadata(String section, String key) {
        return this.metadataState.getMetadata(section, key);
    }
}
