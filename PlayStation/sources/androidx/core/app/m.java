package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f15942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f15943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v[] f15944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v[] f15945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f15947f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f15948g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f15949h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f15950i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f15951j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f15952k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f15953l;

        /* JADX INFO: renamed from: androidx.core.app.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class C0199a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f15954a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f15955b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f15956c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f15957d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f15958e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList<v> f15959f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f15960g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f15961h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f15962i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f15963j;

            public C0199a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void c() {
                if (this.f15962i && this.f15956c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0199a a(v vVar) {
                if (this.f15959f == null) {
                    this.f15959f = new ArrayList<>();
                }
                if (vVar != null) {
                    this.f15959f.add(vVar);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<v> arrayList3 = this.f15959f;
                if (arrayList3 != null) {
                    for (v vVar : arrayList3) {
                        if (vVar.k()) {
                            arrayList.add(vVar);
                        } else {
                            arrayList2.add(vVar);
                        }
                    }
                }
                return new a(this.f15954a, this.f15955b, this.f15956c, this.f15958e, arrayList2.isEmpty() ? null : (v[]) arrayList2.toArray(new v[arrayList2.size()]), arrayList.isEmpty() ? null : (v[]) arrayList.toArray(new v[arrayList.size()]), this.f15957d, this.f15960g, this.f15961h, this.f15962i, this.f15963j);
            }

            public C0199a d(boolean z10) {
                this.f15957d = z10;
                return this;
            }

            private C0199a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, v[] vVarArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f15957d = true;
                this.f15961h = true;
                this.f15954a = iconCompat;
                this.f15955b = e.i(charSequence);
                this.f15956c = pendingIntent;
                this.f15958e = bundle;
                this.f15959f = vVarArr == null ? null : new ArrayList<>(Arrays.asList(vVarArr));
                this.f15957d = z10;
                this.f15960g = i10;
                this.f15961h = z11;
                this.f15962i = z12;
                this.f15963j = z13;
            }
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.k(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f15952k;
        }

        public boolean b() {
            return this.f15946e;
        }

        public Bundle c() {
            return this.f15942a;
        }

        public IconCompat d() {
            int i10;
            if (this.f15943b == null && (i10 = this.f15950i) != 0) {
                this.f15943b = IconCompat.k(null, "", i10);
            }
            return this.f15943b;
        }

        public v[] e() {
            return this.f15944c;
        }

        public int f() {
            return this.f15948g;
        }

        public boolean g() {
            return this.f15947f;
        }

        public CharSequence h() {
            return this.f15951j;
        }

        public boolean i() {
            return this.f15953l;
        }

        public boolean j() {
            return this.f15949h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, v[] vVarArr, v[] vVarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f15947f = true;
            this.f15943b = iconCompat;
            if (iconCompat != null && iconCompat.p() == 2) {
                this.f15950i = iconCompat.m();
            }
            this.f15951j = e.i(charSequence);
            this.f15952k = pendingIntent;
            this.f15942a = bundle == null ? new Bundle() : bundle;
            this.f15944c = vVarArr;
            this.f15945d = vVarArr2;
            this.f15946e = z10;
            this.f15948g = i10;
            this.f15947f = z11;
            this.f15949h = z12;
            this.f15953l = z13;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IconCompat f15964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f15965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f15966g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f15967h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f15968i;

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class C0200b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // androidx.core.app.m.i
        public void b(l lVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.f16041b);
            IconCompat iconCompat = this.f15964e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0200b.a(bigContentTitle, this.f15964e.x(lVar instanceof o ? ((o) lVar).f() : null));
                } else if (iconCompat.p() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f15964e.l());
                }
            }
            if (this.f15966g) {
                if (this.f15965f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f15965f.x(lVar instanceof o ? ((o) lVar).f() : null));
                }
            }
            if (this.f16043d) {
                bigContentTitle.setSummaryText(this.f16042c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0200b.c(bigContentTitle, this.f15968i);
                C0200b.b(bigContentTitle, this.f15967h);
            }
        }

        @Override // androidx.core.app.m.i
        protected String h() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b m(Bitmap bitmap) {
            this.f15965f = bitmap == null ? null : IconCompat.g(bitmap);
            this.f15966g = true;
            return this;
        }

        public b n(Bitmap bitmap) {
            this.f15964e = bitmap == null ? null : IconCompat.g(bitmap);
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f16041b = e.i(charSequence);
            return this;
        }

        public b p(CharSequence charSequence) {
            this.f16042c = e.i(charSequence);
            this.f16043d = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f15969e;

        @Override // androidx.core.app.m.i
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.m.i
        public void b(l lVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.f16041b).bigText(this.f15969e);
            if (this.f16043d) {
                bigTextStyleBigText.setSummaryText(this.f16042c);
            }
        }

        @Override // androidx.core.app.m.i
        protected String h() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c m(CharSequence charSequence) {
            this.f15969e = e.i(charSequence);
            return this;
        }

        public c n(CharSequence charSequence) {
            this.f16041b = e.i(charSequence);
            return this;
        }

        public c o(CharSequence charSequence) {
            this.f16042c = e.i(charSequence);
            this.f16043d = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class g extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<CharSequence> f16028e = new ArrayList<>();

        @Override // androidx.core.app.m.i
        public void b(l lVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(lVar.a()).setBigContentTitle(this.f16041b);
            if (this.f16043d) {
                bigContentTitle.setSummaryText(this.f16042c);
            }
            Iterator<CharSequence> it = this.f16028e.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine(it.next());
            }
        }

        @Override // androidx.core.app.m.i
        protected String h() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public g m(CharSequence charSequence) {
            if (charSequence != null) {
                this.f16028e.add(e.i(charSequence));
            }
            return this;
        }

        public g n(CharSequence charSequence) {
            this.f16041b = e.i(charSequence);
            return this;
        }

        public g o(CharSequence charSequence) {
            this.f16042c = e.i(charSequence);
            this.f16043d = true;
            return this;
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static boolean b(Notification notification) {
        return (notification.flags & 512) != 0;
    }

    public static Bitmap c(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(p265r0.c.f45443b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(p265r0.c.f45442a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class h extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<d> f16029e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<d> f16030f = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private t f16031g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f16032h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Boolean f16033i;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            static Notification.MessagingStyle b(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            static Notification.MessagingStyle c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class b {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class c {
            static Notification.MessagingStyle a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z10) {
                return messagingStyle.setGroupConversation(z10);
            }
        }

        public h(t tVar) {
            if (TextUtils.isEmpty(tVar.c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.f16031g = tVar;
        }

        @Override // androidx.core.app.m.i
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f16031g.c());
            bundle.putBundle("android.messagingStyleUser", this.f16031g.i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f16032h);
            if (this.f16032h != null && this.f16033i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f16032h);
            }
            if (!this.f16029e.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f16029e));
            }
            if (!this.f16030f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f16030f));
            }
            Boolean bool = this.f16033i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.m.i
        public void b(l lVar) {
            q(o());
            Notification.MessagingStyle messagingStyleA = Build.VERSION.SDK_INT >= 28 ? c.a(this.f16031g.h()) : a.b(this.f16031g.c());
            Iterator<d> it = this.f16029e.iterator();
            while (it.hasNext()) {
                a.a(messagingStyleA, it.next().g());
            }
            Iterator<d> it2 = this.f16030f.iterator();
            while (it2.hasNext()) {
                b.a(messagingStyleA, it2.next().g());
            }
            if (this.f16033i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                a.c(messagingStyleA, this.f16032h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                c.b(messagingStyleA, this.f16033i.booleanValue());
            }
            messagingStyleA.setBuilder(lVar.a());
        }

        @Override // androidx.core.app.m.i
        protected String h() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        public h m(d dVar) {
            if (dVar != null) {
                this.f16029e.add(dVar);
                if (this.f16029e.size() > 25) {
                    this.f16029e.remove(0);
                }
            }
            return this;
        }

        public h n(CharSequence charSequence, long j10, t tVar) {
            m(new d(charSequence, j10, tVar));
            return this;
        }

        public boolean o() {
            e eVar = this.f16040a;
            if (eVar != null && eVar.f15992a.getApplicationInfo().targetSdkVersion < 28 && this.f16033i == null) {
                return this.f16032h != null;
            }
            Boolean bool = this.f16033i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public h p(CharSequence charSequence) {
            this.f16032h = charSequence;
            return this;
        }

        public h q(boolean z10) {
            this.f16033i = Boolean.valueOf(z10);
            return this;
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f16034a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f16035b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final t f16036c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f16037d = new Bundle();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f16038e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Uri f16039f;

            /* JADX INFO: compiled from: NotificationCompat.java */
            static class a {
                static Notification.MessagingStyle.Message a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, charSequence2);
                }

                static Notification.MessagingStyle.Message b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            public d(CharSequence charSequence, long j10, t tVar) {
                this.f16034a = charSequence;
                this.f16035b = j10;
                this.f16036c = tVar;
            }

            static Bundle[] a(List<d> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = list.get(i10).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f16034a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f16035b);
                t tVar = this.f16036c;
                if (tVar != null) {
                    bundle.putCharSequence("sender", tVar.c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.a(this.f16036c.h()));
                    } else {
                        bundle.putBundle("person", this.f16036c.i());
                    }
                }
                String str = this.f16038e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f16039f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f16037d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f16038e;
            }

            public Uri c() {
                return this.f16039f;
            }

            public t d() {
                return this.f16036c;
            }

            public CharSequence e() {
                return this.f16034a;
            }

            public long f() {
                return this.f16035b;
            }

            Notification.MessagingStyle.Message g() {
                Notification.MessagingStyle.Message messageA;
                t tVarD = d();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageA = b.b(e(), f(), tVarD != null ? tVarD.h() : null);
                } else {
                    messageA = a.a(e(), f(), tVarD != null ? tVarD.c() : null);
                }
                if (b() != null) {
                    a.b(messageA, b(), c());
                }
                return messageA;
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            static class b {
                static Notification.MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, person);
                }

                static Parcelable a(Person person) {
                    return person;
                }
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class e {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        boolean f15970A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f15971B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f15972C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        String f15973D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Bundle f15974E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        int f15975F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        int f15976G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        Notification f15977H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        RemoteViews f15978I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        RemoteViews f15979J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        RemoteViews f15980K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        String f15981L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        int f15982M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        String f15983N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        long f15984O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        int f15985P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        int f15986Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        boolean f15987R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        Notification f15988S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        boolean f15989T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        Object f15990U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        @Deprecated
        public ArrayList<String> f15991V;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f15992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f15993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<t> f15994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<a> f15995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f15996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f15997f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f15998g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f15999h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f16000i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f16001j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f16002k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f16003l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f16004m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f16005n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f16006o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f16007p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f16008q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f16009r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence f16010s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        CharSequence[] f16011t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16012u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f16013v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f16014w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f16015x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f16016y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f16017z;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setLegacyStreamType(i10);
            }

            static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public e(Context context, String str) {
            this.f15993b = new ArrayList<>();
            this.f15994c = new ArrayList<>();
            this.f15995d = new ArrayList<>();
            this.f16005n = true;
            this.f15970A = false;
            this.f15975F = 0;
            this.f15976G = 0;
            this.f15982M = 0;
            this.f15985P = 0;
            this.f15986Q = 0;
            Notification notification = new Notification();
            this.f15988S = notification;
            this.f15992a = context;
            this.f15981L = str;
            notification.when = System.currentTimeMillis();
            this.f15988S.audioStreamType = -1;
            this.f16004m = 0;
            this.f15991V = new ArrayList<>();
            this.f15987R = true;
        }

        protected static CharSequence i(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void w(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.f15988S;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.f15988S;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        public e A(int i10) {
            this.f15985P = i10;
            return this;
        }

        public e B(boolean z10) {
            this.f16016y = z10;
            return this;
        }

        public e C(Bitmap bitmap) {
            this.f16001j = bitmap == null ? null : IconCompat.g(m.c(this.f15992a, bitmap));
            return this;
        }

        public e D(int i10, int i11, int i12) {
            Notification notification = this.f15988S;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e E(boolean z10) {
            this.f15970A = z10;
            return this;
        }

        public e F(int i10) {
            this.f16003l = i10;
            return this;
        }

        public e G(boolean z10) {
            w(2, z10);
            return this;
        }

        public e H(boolean z10) {
            w(8, z10);
            return this;
        }

        public e I(int i10) {
            this.f16004m = i10;
            return this;
        }

        public e J(int i10, int i11, boolean z10) {
            this.f16012u = i10;
            this.f16013v = i11;
            this.f16014w = z10;
            return this;
        }

        public e K(CharSequence[] charSequenceArr) {
            this.f16011t = charSequenceArr;
            return this;
        }

        public e L(String str) {
            this.f15983N = str;
            return this;
        }

        public e M(boolean z10) {
            this.f16005n = z10;
            return this;
        }

        public e N(int i10) {
            this.f15988S.icon = i10;
            return this;
        }

        public e O(int i10, int i11) {
            Notification notification = this.f15988S;
            notification.icon = i10;
            notification.iconLevel = i11;
            return this;
        }

        public e P(String str) {
            this.f16017z = str;
            return this;
        }

        public e Q(Uri uri) {
            Notification notification = this.f15988S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderE = a.e(a.c(a.b(), 4), 5);
            this.f15988S.audioAttributes = a.a(builderE);
            return this;
        }

        public e R(i iVar) {
            if (this.f16008q != iVar) {
                this.f16008q = iVar;
                if (iVar != null) {
                    iVar.l(this);
                }
            }
            return this;
        }

        public e S(CharSequence charSequence) {
            this.f16009r = i(charSequence);
            return this;
        }

        public e T(CharSequence charSequence) {
            this.f15988S.tickerText = i(charSequence);
            return this;
        }

        public e U(long j10) {
            this.f15984O = j10;
            return this;
        }

        public e V(boolean z10) {
            this.f16006o = z10;
            return this;
        }

        public e W(long[] jArr) {
            this.f15988S.vibrate = jArr;
            return this;
        }

        public e X(int i10) {
            this.f15976G = i10;
            return this;
        }

        public e Y(long j10) {
            this.f15988S.when = j10;
            return this;
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f15993b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f15993b.add(aVar);
            }
            return this;
        }

        public e c(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.f15974E;
                if (bundle2 == null) {
                    this.f15974E = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        public Notification d() {
            return new o(this).c();
        }

        public int e() {
            return this.f15975F;
        }

        public Bundle f() {
            if (this.f15974E == null) {
                this.f15974E = new Bundle();
            }
            return this.f15974E;
        }

        public int g() {
            return this.f16004m;
        }

        public long h() {
            if (this.f16005n) {
                return this.f15988S.when;
            }
            return 0L;
        }

        public e j(boolean z10) {
            w(16, z10);
            return this;
        }

        public e k(int i10) {
            this.f15982M = i10;
            return this;
        }

        public e l(String str) {
            this.f15973D = str;
            return this;
        }

        public e m(String str) {
            this.f15981L = str;
            return this;
        }

        public e n(boolean z10) {
            this.f16007p = z10;
            f().putBoolean("android.chronometerCountDown", z10);
            return this;
        }

        public e o(int i10) {
            this.f15975F = i10;
            return this;
        }

        public e p(boolean z10) {
            this.f15971B = z10;
            this.f15972C = true;
            return this;
        }

        public e q(PendingIntent pendingIntent) {
            this.f15998g = pendingIntent;
            return this;
        }

        public e r(CharSequence charSequence) {
            this.f15997f = i(charSequence);
            return this;
        }

        public e s(CharSequence charSequence) {
            this.f15996e = i(charSequence);
            return this;
        }

        public e t(int i10) {
            Notification notification = this.f15988S;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e u(PendingIntent pendingIntent) {
            this.f15988S.deleteIntent = pendingIntent;
            return this;
        }

        public e v(Bundle bundle) {
            this.f15974E = bundle;
            return this;
        }

        public e x(int i10) {
            this.f15986Q = i10;
            return this;
        }

        public e y(PendingIntent pendingIntent, boolean z10) {
            this.f15999h = pendingIntent;
            w(128, z10);
            return this;
        }

        public e z(String str) {
            this.f16015x = str;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class f extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16018e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t f16019f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private PendingIntent f16020g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private PendingIntent f16021h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private PendingIntent f16022i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f16023j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f16024k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f16025l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private IconCompat f16026m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private CharSequence f16027n;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static Notification.Builder a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            static Notification.Builder b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class d {
            static Notification.CallStyle a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification.CallStyle c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle d(Notification.CallStyle callStyle, int i10) {
                return callStyle.setAnswerButtonColorHint(i10);
            }

            static Notification.Action.Builder e(Notification.Action.Builder builder, boolean z10) {
                return builder.setAuthenticationRequired(z10);
            }

            static Notification.CallStyle f(Notification.CallStyle callStyle, int i10) {
                return callStyle.setDeclineButtonColorHint(i10);
            }

            static Notification.CallStyle g(Notification.CallStyle callStyle, boolean z10) {
                return callStyle.setIsVideo(z10);
            }

            static Notification.CallStyle h(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle i(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        private String n() {
            int i10 = this.f16018e;
            if (i10 == 1) {
                return this.f16040a.f15992a.getResources().getString(p265r0.g.f45515e);
            }
            if (i10 == 2) {
                return this.f16040a.f15992a.getResources().getString(p265r0.g.f45516f);
            }
            if (i10 != 3) {
                return null;
            }
            return this.f16040a.f15992a.getResources().getString(p265r0.g.f45517g);
        }

        private boolean o(a aVar) {
            return aVar != null && aVar.c().getBoolean("key_action_priority");
        }

        private a p(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(androidx.core.content.b.c(this.f16040a.f15992a, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f16040a.f15992a.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarB = new a.C0199a(IconCompat.j(this.f16040a.f15992a, i10), spannableStringBuilder, pendingIntent).b();
            aVarB.c().putBoolean("key_action_priority", true);
            return aVarB;
        }

        private a q() {
            int i10 = p265r0.d.f45451b;
            int i11 = p265r0.d.f45450a;
            PendingIntent pendingIntent = this.f16020g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z10 = this.f16023j;
            return p(z10 ? i10 : i11, z10 ? p265r0.g.f45512b : p265r0.g.f45511a, this.f16024k, p265r0.b.f45440a, pendingIntent);
        }

        private a r() {
            int i10 = p265r0.d.f45452c;
            PendingIntent pendingIntent = this.f16021h;
            return pendingIntent == null ? p(i10, p265r0.g.f45514d, this.f16025l, p265r0.b.f45441b, this.f16022i) : p(i10, p265r0.g.f45513c, this.f16025l, p265r0.b.f45441b, pendingIntent);
        }

        @Override // androidx.core.app.m.i
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putInt("android.callType", this.f16018e);
            bundle.putBoolean("android.callIsVideo", this.f16023j);
            t tVar = this.f16019f;
            if (tVar != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", c.b(tVar.h()));
                } else {
                    bundle.putParcelable("android.callPersonCompat", tVar.i());
                }
            }
            IconCompat iconCompat = this.f16026m;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.a(iconCompat.x(this.f16040a.f15992a)));
            }
            bundle.putCharSequence("android.verificationText", this.f16027n);
            bundle.putParcelable("android.answerIntent", this.f16020g);
            bundle.putParcelable("android.declineIntent", this.f16021h);
            bundle.putParcelable("android.hangUpIntent", this.f16022i);
            Integer num = this.f16024k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f16025l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.m.i
        public void b(l lVar) {
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequenceN = null;
            callStyleA = null;
            Notification.CallStyle callStyleA = null;
            charSequenceN = null;
            if (i10 < 31) {
                Notification.Builder builderA = lVar.a();
                t tVar = this.f16019f;
                builderA.setContentTitle(tVar != null ? tVar.c() : null);
                Bundle bundle = this.f16040a.f15974E;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceN = this.f16040a.f15974E.getCharSequence("android.text");
                }
                if (charSequenceN == null) {
                    charSequenceN = n();
                }
                builderA.setContentText(charSequenceN);
                t tVar2 = this.f16019f;
                if (tVar2 != null) {
                    if (tVar2.a() != null) {
                        b.c(builderA, this.f16019f.a().x(this.f16040a.f15992a));
                    }
                    if (i10 >= 28) {
                        c.a(builderA, this.f16019f.h());
                    } else {
                        a.a(builderA, this.f16019f.d());
                    }
                }
                a.b(builderA, "call");
                return;
            }
            int i11 = this.f16018e;
            if (i11 == 1) {
                callStyleA = d.a(this.f16019f.h(), this.f16021h, this.f16020g);
            } else if (i11 == 2) {
                callStyleA = d.b(this.f16019f.h(), this.f16022i);
            } else if (i11 == 3) {
                callStyleA = d.c(this.f16019f.h(), this.f16022i, this.f16020g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f16018e));
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(lVar.a());
                Integer num = this.f16024k;
                if (num != null) {
                    d.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f16025l;
                if (num2 != null) {
                    d.f(callStyleA, num2.intValue());
                }
                d.i(callStyleA, this.f16027n);
                IconCompat iconCompat = this.f16026m;
                if (iconCompat != null) {
                    d.h(callStyleA, iconCompat.x(this.f16040a.f15992a));
                }
                d.g(callStyleA, this.f16023j);
            }
        }

        @Override // androidx.core.app.m.i
        protected String h() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        public ArrayList<a> m() {
            a aVarR = r();
            a aVarQ = q();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarR);
            ArrayList<a> arrayList2 = this.f16040a.f15993b;
            int i10 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.j()) {
                        arrayList.add(aVar);
                    } else if (!o(aVar) && i10 > 1) {
                        arrayList.add(aVar);
                        i10--;
                    }
                    if (aVarQ != null && i10 == 1) {
                        arrayList.add(aVarQ);
                        i10--;
                    }
                }
            }
            if (aVarQ != null && i10 >= 1) {
                arrayList.add(aVarQ);
            }
            return arrayList;
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class b {
            static Notification.Action.Builder b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            static void c(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }

            static Parcelable a(Icon icon) {
                return icon;
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class c {
            static Notification.Builder a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            static Parcelable b(Person person) {
                return person;
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f16040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f16041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f16042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16043d = false;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static void a(RemoteViews remoteViews, int i10, boolean z10) {
                remoteViews.setChronometerCountDown(i10, z10);
            }
        }

        private Bitmap d(int i10, int i11, int i12) {
            return f(IconCompat.j(this.f16040a.f15992a, i10), i11, i12);
        }

        private Bitmap f(IconCompat iconCompat, int i10, int i11) {
            Drawable drawableS = iconCompat.s(this.f16040a.f15992a);
            int intrinsicWidth = i11 == 0 ? drawableS.getIntrinsicWidth() : i11;
            if (i11 == 0) {
                i11 = drawableS.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i11, Bitmap.Config.ARGB_8888);
            drawableS.setBounds(0, 0, intrinsicWidth, i11);
            if (i10 != 0) {
                drawableS.mutate().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
            }
            drawableS.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        private Bitmap g(int i10, int i11, int i12, int i13) {
            int i14 = p265r0.d.f45453d;
            if (i13 == 0) {
                i13 = 0;
            }
            Bitmap bitmapD = d(i14, i13, i11);
            Canvas canvas = new Canvas(bitmapD);
            Drawable drawableMutate = this.f16040a.f15992a.getResources().getDrawable(i10).mutate();
            drawableMutate.setFilterBitmap(true);
            int i15 = (i11 - i12) / 2;
            int i16 = i12 + i15;
            drawableMutate.setBounds(i15, i15, i16, i16);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapD;
        }

        public void a(Bundle bundle) {
            if (this.f16043d) {
                bundle.putCharSequence("android.summaryText", this.f16042c);
            }
            CharSequence charSequence = this.f16041b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strH = h();
            if (strH != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strH);
            }
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0108  */
        /* JADX WARN: Code duplicated, block: B:36:0x0113  */
        /* JADX WARN: Code duplicated, block: B:38:0x011f  */
        /* JADX WARN: Code duplicated, block: B:40:0x0136  */
        /* JADX WARN: Code duplicated, block: B:43:0x0147  */
        /* JADX WARN: Code duplicated, block: B:45:0x014d  */
        /* JADX WARN: Code duplicated, block: B:47:0x0176  */
        /* JADX WARN: Code duplicated, block: B:48:0x017c  */
        /* JADX WARN: Code duplicated, block: B:49:0x018f  */
        /* JADX WARN: Code duplicated, block: B:52:0x0194  */
        /* JADX WARN: Code duplicated, block: B:53:0x0196  */
        /* JADX WARN: Code duplicated, block: B:57:0x019f  */
        public RemoteViews c(boolean z10, int i10, boolean z11) {
            boolean z12;
            boolean z13;
            CharSequence charSequence;
            int i11;
            boolean z14;
            CharSequence charSequence2;
            Resources resources = this.f16040a.f15992a.getResources();
            RemoteViews remoteViews = new RemoteViews(this.f16040a.f15992a.getPackageName(), i10);
            this.f16040a.g();
            e eVar = this.f16040a;
            if (eVar.f16001j != null) {
                remoteViews.setViewVisibility(p265r0.e.f45462I, 0);
                remoteViews.setImageViewBitmap(p265r0.e.f45462I, e(this.f16040a.f16001j, 0));
                if (z10 && this.f16040a.f15988S.icon != 0) {
                    int dimensionPixelSize = resources.getDimensionPixelSize(p265r0.c.f45446e);
                    int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(p265r0.c.f45447f) * 2);
                    e eVar2 = this.f16040a;
                    remoteViews.setImageViewBitmap(p265r0.e.f45466M, g(eVar2.f15988S.icon, dimensionPixelSize, dimensionPixelSize2, eVar2.e()));
                    remoteViews.setViewVisibility(p265r0.e.f45466M, 0);
                }
            } else if (z10 && eVar.f15988S.icon != 0) {
                remoteViews.setViewVisibility(p265r0.e.f45462I, 0);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(p265r0.c.f45445d) - resources.getDimensionPixelSize(p265r0.c.f45444c);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(p265r0.c.f45448g);
                e eVar3 = this.f16040a;
                remoteViews.setImageViewBitmap(p265r0.e.f45462I, g(eVar3.f15988S.icon, dimensionPixelSize3, dimensionPixelSize4, eVar3.e()));
            }
            CharSequence charSequence3 = this.f16040a.f15996e;
            if (charSequence3 != null) {
                remoteViews.setTextViewText(p265r0.e.f45487d0, charSequence3);
            }
            CharSequence charSequence4 = this.f16040a.f15997f;
            boolean z15 = true;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(p265r0.e.f45481a0, charSequence4);
                z12 = true;
            } else {
                z12 = false;
            }
            e eVar4 = this.f16040a;
            CharSequence charSequence5 = eVar4.f16002k;
            if (charSequence5 == null) {
                if (eVar4.f16003l > 0) {
                    if (this.f16040a.f16003l > resources.getInteger(p265r0.f.f45510a)) {
                        remoteViews.setTextViewText(p265r0.e.f45463J, resources.getString(p265r0.g.f45518h));
                    } else {
                        remoteViews.setTextViewText(p265r0.e.f45463J, NumberFormat.getIntegerInstance().format(this.f16040a.f16003l));
                    }
                    remoteViews.setViewVisibility(p265r0.e.f45463J, 0);
                } else {
                    remoteViews.setViewVisibility(p265r0.e.f45463J, 8);
                    z13 = false;
                }
                charSequence = this.f16040a.f16009r;
                if (charSequence != null) {
                    remoteViews.setTextViewText(p265r0.e.f45481a0, charSequence);
                    charSequence2 = this.f16040a.f15997f;
                    if (charSequence2 != null) {
                        remoteViews.setTextViewText(p265r0.e.f45483b0, charSequence2);
                        remoteViews.setViewVisibility(p265r0.e.f45483b0, 0);
                        if (z11) {
                            remoteViews.setTextViewTextSize(p265r0.e.f45481a0, 0, resources.getDimensionPixelSize(p265r0.c.f45449h));
                        }
                        remoteViews.setViewPadding(p265r0.e.f45464K, 0, 0, 0, 0);
                    } else {
                        remoteViews.setViewVisibility(p265r0.e.f45483b0, 8);
                    }
                }
                if (this.f16040a.h() != 0) {
                    z15 = z13;
                } else if (this.f16040a.f16006o) {
                    remoteViews.setViewVisibility(p265r0.e.f45461H, 0);
                    remoteViews.setLong(p265r0.e.f45461H, "setBase", this.f16040a.h() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                    remoteViews.setBoolean(p265r0.e.f45461H, "setStarted", true);
                    z14 = this.f16040a.f16007p;
                    if (z14) {
                        a.a(remoteViews, p265r0.e.f45461H, z14);
                    }
                } else {
                    remoteViews.setViewVisibility(p265r0.e.f45485c0, 0);
                    remoteViews.setLong(p265r0.e.f45485c0, "setTime", this.f16040a.h());
                }
                int i12 = p265r0.e.f45467N;
                if (z15) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                remoteViews.setViewVisibility(i12, i11);
                remoteViews.setViewVisibility(p265r0.e.f45465L, z12 ? 0 : 8);
                return remoteViews;
            }
            remoteViews.setTextViewText(p265r0.e.f45463J, charSequence5);
            remoteViews.setViewVisibility(p265r0.e.f45463J, 0);
            z12 = true;
            z13 = true;
            charSequence = this.f16040a.f16009r;
            if (charSequence != null) {
                remoteViews.setTextViewText(p265r0.e.f45481a0, charSequence);
                charSequence2 = this.f16040a.f15997f;
                if (charSequence2 != null) {
                    remoteViews.setTextViewText(p265r0.e.f45483b0, charSequence2);
                    remoteViews.setViewVisibility(p265r0.e.f45483b0, 0);
                    if (z11) {
                        remoteViews.setTextViewTextSize(p265r0.e.f45481a0, 0, resources.getDimensionPixelSize(p265r0.c.f45449h));
                    }
                    remoteViews.setViewPadding(p265r0.e.f45464K, 0, 0, 0, 0);
                } else {
                    remoteViews.setViewVisibility(p265r0.e.f45483b0, 8);
                }
            }
            if (this.f16040a.h() != 0) {
                z15 = z13;
            } else if (this.f16040a.f16006o) {
                remoteViews.setViewVisibility(p265r0.e.f45461H, 0);
                remoteViews.setLong(p265r0.e.f45461H, "setBase", this.f16040a.h() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                remoteViews.setBoolean(p265r0.e.f45461H, "setStarted", true);
                z14 = this.f16040a.f16007p;
                if (z14) {
                    a.a(remoteViews, p265r0.e.f45461H, z14);
                }
            } else {
                remoteViews.setViewVisibility(p265r0.e.f45485c0, 0);
                remoteViews.setLong(p265r0.e.f45485c0, "setTime", this.f16040a.h());
            }
            int i13 = p265r0.e.f45467N;
            if (z15) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            remoteViews.setViewVisibility(i13, i11);
            remoteViews.setViewVisibility(p265r0.e.f45465L, z12 ? 0 : 8);
            return remoteViews;
        }

        Bitmap e(IconCompat iconCompat, int i10) {
            return f(iconCompat, i10, 0);
        }

        protected String h() {
            return null;
        }

        public RemoteViews i(l lVar) {
            return null;
        }

        public RemoteViews j(l lVar) {
            return null;
        }

        public RemoteViews k(l lVar) {
            return null;
        }

        public void l(e eVar) {
            if (this.f16040a != eVar) {
                this.f16040a = eVar;
                if (eVar != null) {
                    eVar.R(this);
                }
            }
        }

        public void b(l lVar) {
        }
    }
}
