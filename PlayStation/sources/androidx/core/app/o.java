package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class o implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f16045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.e f16046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f16047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f16048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Bundle> f16049f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f16050g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f16052i;

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Action.Builder e(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i10, charSequence, pendingIntent);
        }

        static String f(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        static Notification.Builder i(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    o(m.e eVar) {
        int i10;
        this.f16046c = eVar;
        Context context = eVar.f15992a;
        this.f16044a = context;
        Notification.Builder builderA = e.a(context, eVar.f15981L);
        this.f16045b = builderA;
        Notification notification = eVar.f15988S;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f16000i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f15996e).setContentText(eVar.f15997f).setContentInfo(eVar.f16002k).setContentIntent(eVar.f15998g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f15999h, (notification.flags & 128) != 0).setNumber(eVar.f16003l).setProgress(eVar.f16012u, eVar.f16013v, eVar.f16014w);
        IconCompat iconCompat = eVar.f16001j;
        c.b(builderA, iconCompat == null ? null : iconCompat.x(context));
        builderA.setSubText(eVar.f16009r).setUsesChronometer(eVar.f16006o).setPriority(eVar.f16004m);
        m.i iVar = eVar.f16008q;
        if (iVar instanceof m.f) {
            Iterator<m.a> it = ((m.f) iVar).m().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        } else {
            Iterator<m.a> it2 = eVar.f15993b.iterator();
            while (it2.hasNext()) {
                b(it2.next());
            }
        }
        Bundle bundle = eVar.f15974E;
        if (bundle != null) {
            this.f16050g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f16047d = eVar.f15978I;
        this.f16048e = eVar.f15979J;
        this.f16045b.setShowWhen(eVar.f16005n);
        a.i(this.f16045b, eVar.f15970A);
        a.g(this.f16045b, eVar.f16015x);
        a.j(this.f16045b, eVar.f16017z);
        a.h(this.f16045b, eVar.f16016y);
        this.f16051h = eVar.f15985P;
        b.b(this.f16045b, eVar.f15973D);
        b.c(this.f16045b, eVar.f15975F);
        b.f(this.f16045b, eVar.f15976G);
        b.d(this.f16045b, eVar.f15977H);
        b.e(this.f16045b, notification.sound, notification.audioAttributes);
        List listE = i11 < 28 ? e(g(eVar.f15994c), eVar.f15991V) : eVar.f15991V;
        if (listE != null && !listE.isEmpty()) {
            Iterator it3 = listE.iterator();
            while (it3.hasNext()) {
                b.a(this.f16045b, (String) it3.next());
            }
        }
        this.f16052i = eVar.f15980K;
        if (eVar.f15995d.size() > 0) {
            Bundle bundle2 = eVar.f().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < eVar.f15995d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), p.a(eVar.f15995d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.f().putBundle("android.car.EXTENSIONS", bundle2);
            this.f16050g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Object obj = eVar.f15990U;
        if (obj != null) {
            c.c(this.f16045b, obj);
        }
        this.f16045b.setExtras(eVar.f15974E);
        d.e(this.f16045b, eVar.f16011t);
        RemoteViews remoteViews = eVar.f15978I;
        if (remoteViews != null) {
            d.c(this.f16045b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f15979J;
        if (remoteViews2 != null) {
            d.b(this.f16045b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f15980K;
        if (remoteViews3 != null) {
            d.d(this.f16045b, remoteViews3);
        }
        e.b(this.f16045b, eVar.f15982M);
        e.e(this.f16045b, eVar.f16010s);
        e.f(this.f16045b, eVar.f15983N);
        e.g(this.f16045b, eVar.f15984O);
        e.d(this.f16045b, eVar.f15985P);
        if (eVar.f15972C) {
            e.c(this.f16045b, eVar.f15971B);
        }
        if (!TextUtils.isEmpty(eVar.f15981L)) {
            this.f16045b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i13 >= 28) {
            Iterator<t> it4 = eVar.f15994c.iterator();
            while (it4.hasNext()) {
                f.a(this.f16045b, it4.next().h());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            g.a(this.f16045b, eVar.f15987R);
            g.b(this.f16045b, m.d.a(null));
        }
        if (i14 >= 31 && (i10 = eVar.f15986Q) != 0) {
            h.b(this.f16045b, i10);
        }
        if (eVar.f15989T) {
            if (this.f16046c.f16016y) {
                this.f16051h = 2;
            } else {
                this.f16051h = 1;
            }
            this.f16045b.setVibrate(null);
            this.f16045b.setSound(null);
            int i15 = notification.defaults & (-4);
            notification.defaults = i15;
            this.f16045b.setDefaults(i15);
            if (TextUtils.isEmpty(this.f16046c.f16015x)) {
                a.g(this.f16045b, "silent");
            }
            e.d(this.f16045b, this.f16051h);
        }
    }

    private void b(m.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builderA = c.a(iconCompatD != null ? iconCompatD.w() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : v.b(aVar.e())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i10 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i10 >= 28) {
            f.b(builderA, aVar.f());
        }
        if (i10 >= 29) {
            g.c(builderA, aVar.j());
        }
        if (i10 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f16045b, a.d(builderA));
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        p145j0.b bVar = new p145j0.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> g(List<t> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<t> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        return arrayList;
    }

    @Override // androidx.core.app.l
    public Notification.Builder a() {
        return this.f16045b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsK;
        RemoteViews remoteViewsI;
        m.i iVar = this.f16046c.f16008q;
        if (iVar != null) {
            iVar.b(this);
        }
        RemoteViews remoteViewsJ = iVar != null ? iVar.j(this) : null;
        Notification notificationD = d();
        if (remoteViewsJ != null) {
            notificationD.contentView = remoteViewsJ;
        } else {
            RemoteViews remoteViews = this.f16046c.f15978I;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (iVar != null && (remoteViewsI = iVar.i(this)) != null) {
            notificationD.bigContentView = remoteViewsI;
        }
        if (iVar != null && (remoteViewsK = this.f16046c.f16008q.k(this)) != null) {
            notificationD.headsUpContentView = remoteViewsK;
        }
        if (iVar != null && (bundleA = m.a(notificationD)) != null) {
            iVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        return this.f16045b.build();
    }

    Context f() {
        return this.f16044a;
    }
}
