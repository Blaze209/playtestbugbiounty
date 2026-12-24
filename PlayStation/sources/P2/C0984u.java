package P2;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import app.notifee.core.Logger;
import app.notifee.core.Notifee;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: P2.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0984u {
    public static Bundle a(NotificationChannel notificationChannel) {
        String strReplace = null;
        if (notificationChannel == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationChannel.getId());
        bundle.putString("name", notificationChannel.getName().toString());
        bundle.putBoolean("badge", notificationChannel.canShowBadge());
        bundle.putBoolean("bypassDnd", notificationChannel.canBypassDnd());
        if (notificationChannel.getDescription() != null) {
            bundle.putString("description", notificationChannel.getDescription());
        }
        if (notificationChannel.getGroup() != null) {
            bundle.putString("groupId", notificationChannel.getGroup());
        }
        bundle.putInt("importance", notificationChannel.getImportance());
        bundle.putBoolean("lights", notificationChannel.shouldShowLights());
        bundle.putBoolean("vibration", notificationChannel.shouldVibrate());
        bundle.putBoolean("blocked", notificationChannel.getImportance() == 0);
        if (notificationChannel.getSound() != null) {
            bundle.putString("soundURI", notificationChannel.getSound().toString());
            Uri sound = notificationChannel.getSound();
            if (sound != null && sound.toString().contains("android.resource")) {
                String lastPathSegment = sound.getLastPathSegment();
                try {
                    int iIntValue = Integer.valueOf(lastPathSegment).intValue();
                    Logger.e("ResourceUtils", "Loaded sound by resource id. New app builds will fail to play sound. Create a new channel to resolve. Issue #341");
                    if (iIntValue != 0) {
                        TypedValue typedValue = new TypedValue();
                        je.f.f37745a.getResources().getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        if (charSequence != null || charSequence.length() > 0) {
                            strReplace = charSequence.toString().replace("res/raw/", "");
                        }
                    }
                } catch (NumberFormatException unused) {
                    strReplace = lastPathSegment;
                }
            }
            if (strReplace != null) {
                bundle.putString("sound", strReplace);
            }
        }
        if (notificationChannel.getLightColor() != 0) {
            int lightColor = notificationChannel.getLightColor();
            String str = je.e.f37744a.get(Integer.valueOf(lightColor));
            if (str == null) {
                str = "#" + Integer.toHexString(lightColor).substring(2);
            }
            bundle.putString("lightColor", str);
        }
        long[] vibrationPattern = notificationChannel.getVibrationPattern();
        if (vibrationPattern != null && vibrationPattern.length > 0) {
            try {
                int[] iArr = new int[vibrationPattern.length];
                for (int i10 = 0; i10 < vibrationPattern.length; i10++) {
                    iArr[i10] = (int) vibrationPattern[i10];
                }
                bundle.putIntArray("vibrationPattern", iArr);
            } catch (Exception e10) {
                Logger.e("ChannelManager", "Unable to convert Vibration Pattern to Channel Bundle", e10);
            }
        }
        int lockscreenVisibility = notificationChannel.getLockscreenVisibility();
        if (lockscreenVisibility != -1000) {
            bundle.putInt("visibility", lockscreenVisibility);
        }
        return bundle;
    }

    public static Bundle b(NotificationChannelGroup notificationChannelGroup) {
        if (notificationChannelGroup == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationChannelGroup.getId());
        bundle.putString("name", notificationChannelGroup.getName().toString());
        List<NotificationChannel> channels = notificationChannelGroup.getChannels();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(channels.size());
        Iterator<NotificationChannel> it = channels.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        bundle.putParcelableArrayList("channels", arrayList);
        if (Build.VERSION.SDK_INT >= 28) {
            bundle.putBoolean("blocked", notificationChannelGroup.isBlocked());
            bundle.putString("description", notificationChannelGroup.getDescription());
        } else {
            bundle.putBoolean("blocked", false);
        }
        return bundle;
    }

    public static com.google.common.util.concurrent.q<List<Bundle>> c() {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.o();
            }
        });
    }

    public static com.google.common.util.concurrent.q<Bundle> d(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.s(str);
            }
        });
    }

    public static com.google.common.util.concurrent.q<Void> e(final List<je.c> list) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.n(list);
            }
        });
    }

    public static com.google.common.util.concurrent.q<Void> f(final je.c cVar) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.k(cVar);
            }
        });
    }

    public static com.google.common.util.concurrent.q<Void> g(final je.d dVar) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.l(dVar);
            }
        });
    }

    public static com.google.common.util.concurrent.q<List<Bundle>> h() {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.r();
            }
        });
    }

    public static com.google.common.util.concurrent.q<Bundle> i(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.t(str);
            }
        });
    }

    public static com.google.common.util.concurrent.q<Void> j(final List<je.d> list) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.q(list);
            }
        });
    }

    public static Void k(je.c cVar) {
        int i10 = Build.VERSION.SDK_INT;
        String string = cVar.f37742a.getString("id");
        Objects.requireNonNull(string);
        String string2 = cVar.f37742a.getString("name");
        Objects.requireNonNull(string2);
        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup(string, string2);
        if (i10 >= 28 && cVar.f37742a.getString("description") != null) {
            notificationChannelGroup.setDescription(cVar.f37742a.getString("description"));
        }
        androidx.core.app.q.i(je.f.f37745a).f(notificationChannelGroup);
        return null;
    }

    public static Void l(je.d dVar) {
        long[] jArr;
        String string = dVar.f37743a.getString("id");
        Objects.requireNonNull(string);
        String string2 = dVar.f37743a.getString("name");
        Objects.requireNonNull(string2);
        NotificationChannel notificationChannel = new NotificationChannel(string, string2, (dVar.f37743a.containsKey("importance") ? Integer.valueOf(je.q.a(dVar.f37743a.get("importance"))) : 3).intValue());
        notificationChannel.setShowBadge(dVar.f37743a.getBoolean("badge", true));
        notificationChannel.setBypassDnd(dVar.f37743a.getBoolean("bypassDnd", false));
        notificationChannel.setDescription(dVar.f37743a.getString("description"));
        notificationChannel.setGroup(dVar.f37743a.getString("groupId"));
        notificationChannel.enableLights(dVar.f37743a.getBoolean("lights", true));
        if (dVar.a() != null) {
            notificationChannel.setLightColor(dVar.a().intValue());
        }
        notificationChannel.setLockscreenVisibility(dVar.f37743a.containsKey("visibility") ? je.q.a(dVar.f37743a.get("visibility")) : 0);
        notificationChannel.enableVibration(dVar.f37743a.getBoolean("vibration", true));
        if (dVar.f37743a.containsKey("vibrationPattern")) {
            ArrayList parcelableArrayList = dVar.f37743a.getParcelableArrayList("vibrationPattern");
            Objects.requireNonNull(parcelableArrayList);
            long[] jArr2 = new long[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                jArr2[i10] = ((Integer) parcelableArrayList.get(i10)).longValue();
            }
            jArr = jArr2;
        } else {
            jArr = new long[0];
        }
        if (jArr.length > 0) {
            notificationChannel.setVibrationPattern(jArr);
        }
        if ((!dVar.f37743a.containsKey("sound") ? null : dVar.f37743a.getString("sound")) != null) {
            Uri uriE = je.s.e(!dVar.f37743a.containsKey("sound") ? null : dVar.f37743a.getString("sound"));
            if (uriE != null) {
                notificationChannel.setSound(uriE, new AudioAttributes.Builder().setUsage(5).setContentType(4).build());
            } else {
                Logger.w("ChannelManager", "Unable to retrieve sound for channel, sound was specified as: " + notificationChannel.getSound());
            }
        } else {
            notificationChannel.setSound(null, null);
        }
        androidx.core.app.q.i(je.f.f37745a).e(notificationChannel);
        return null;
    }

    public static com.google.common.util.concurrent.q<Boolean> m(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.u(str);
            }
        });
    }

    public static /* synthetic */ Void n(List list) throws ExecutionException, InterruptedException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f((je.c) it.next()).get();
        }
        return null;
    }

    public static List o() {
        List<NotificationChannelGroup> listM = androidx.core.app.q.i(je.f.f37745a).m();
        if (listM.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(listM.size());
        Iterator<NotificationChannelGroup> it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next()));
        }
        return arrayList;
    }

    public static com.google.common.util.concurrent.q<Boolean> p(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: P2.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0984u.v(str);
            }
        });
    }

    public static /* synthetic */ Void q(List list) throws ExecutionException, InterruptedException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g((je.d) it.next()).get();
        }
        return null;
    }

    public static List r() {
        List<NotificationChannel> listN = androidx.core.app.q.i(je.f.f37745a).n();
        if (listN.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(listN.size());
        Iterator<NotificationChannel> it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static Bundle s(String str) {
        return a(androidx.core.app.q.i(je.f.f37745a).k(str));
    }

    public static Bundle t(String str) {
        return b(androidx.core.app.q.i(je.f.f37745a).l(str));
    }

    public static Boolean u(String str) {
        NotificationChannel notificationChannelK = androidx.core.app.q.i(je.f.f37745a).k(str);
        if (notificationChannelK == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(notificationChannelK.getImportance() == 0);
    }

    public static Boolean v(String str) {
        return Boolean.valueOf(androidx.core.app.q.i(je.f.f37745a).k(str) != null);
    }
}
