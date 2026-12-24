package app.notifee.core.model;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.core.app.m;
import androidx.core.app.t;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.text.b;
import app.notifee.core.Logger;
import app.notifee.core.model.NotificationAndroidStyleModel;
import com.google.common.util.concurrent.k;
import com.google.common.util.concurrent.q;
import com.google.common.util.concurrent.s;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class NotificationAndroidStyleModel {
    private static final String TAG = "NotificationAndroidStyle";
    private Bundle mNotificationAndroidStyleBundle;

    private NotificationAndroidStyleModel(Bundle bundle) {
        this.mNotificationAndroidStyleBundle = bundle;
    }

    public static NotificationAndroidStyleModel fromBundle(Bundle bundle) {
        return new NotificationAndroidStyleModel(bundle);
    }

    private q<m.i> getBigPictureStyleTask(s sVar) {
        return sVar.submit(new Callable() { // from class: R2.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7662a.lambda$getBigPictureStyleTask$1();
            }
        });
    }

    private m.c getBigTextStyle() {
        m.c cVar = new m.c();
        if (this.mNotificationAndroidStyleBundle.containsKey("text")) {
            cVar = cVar.m(b.a(this.mNotificationAndroidStyleBundle.getString("text"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            cVar = cVar.n(b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        return this.mNotificationAndroidStyleBundle.containsKey("summary") ? cVar.o(b.a(this.mNotificationAndroidStyleBundle.getString("summary"), 0)) : cVar;
    }

    private m.g getInboxStyle() {
        m.g gVar = new m.g();
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            gVar = gVar.n(b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("summary")) {
            gVar = gVar.o(b.a(this.mNotificationAndroidStyleBundle.getString("summary"), 0));
        }
        ArrayList<String> stringArrayList = this.mNotificationAndroidStyleBundle.getStringArrayList("lines");
        int i10 = 0;
        while (true) {
            Objects.requireNonNull(stringArrayList);
            if (i10 >= stringArrayList.size()) {
                return gVar;
            }
            gVar = gVar.m(b.a(stringArrayList.get(i10), 0));
            i10++;
        }
    }

    private q<m.i> getMessagingStyleTask(final s sVar) {
        return sVar.submit(new Callable() { // from class: R2.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7663a.lambda$getMessagingStyleTask$2(sVar);
            }
        });
    }

    private static q<t> getPerson(s sVar, final Bundle bundle) {
        return sVar.submit(new Callable() { // from class: R2.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NotificationAndroidStyleModel.lambda$getPerson$0(bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m.i lambda$getBigPictureStyleTask$1() throws ExecutionException, InterruptedException, TimeoutException {
        String string;
        Bitmap bitmap;
        m.b bVar = new m.b();
        Bitmap bitmap2 = null;
        if (this.mNotificationAndroidStyleBundle.containsKey("picture")) {
            String string2 = this.mNotificationAndroidStyleBundle.getString("picture");
            Objects.requireNonNull(string2);
            try {
                bitmap = je.s.b(string2).get(10L, TimeUnit.SECONDS);
            } catch (TimeoutException e10) {
                Logger.e(TAG, "Timeout occurred whilst trying to retrieve a big picture style image: " + string2, (Exception) e10);
                bitmap = null;
            } catch (Exception e11) {
                Logger.e(TAG, "An error occurred whilst trying to retrieve a big picture style image: " + string2, e11);
                bitmap = null;
            }
            if (bitmap != null) {
                bVar.n(bitmap);
            }
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("largeIcon")) {
            string = this.mNotificationAndroidStyleBundle.getString("largeIcon");
            if (string == null) {
                bVar.m(null);
            }
        } else {
            string = null;
        }
        if (string != null) {
            try {
                bitmap2 = je.s.b(string).get(10L, TimeUnit.SECONDS);
            } catch (TimeoutException e12) {
                Logger.e(TAG, "Timeout occurred whilst trying to retrieve a big picture style large icon: " + string, (Exception) e12);
            } catch (Exception e13) {
                Logger.e(TAG, "An error occurred whilst trying to retrieve a big picture style large icon: " + string, e13);
            }
            if (bitmap2 != null) {
                bVar.m(bitmap2);
            }
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            bVar = bVar.o(b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        return this.mNotificationAndroidStyleBundle.containsKey("summary") ? bVar.p(b.a(this.mNotificationAndroidStyleBundle.getString("summary"), 0)) : bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m.i lambda$getMessagingStyleTask$2(s sVar) throws ExecutionException, InterruptedException, TimeoutException {
        t tVar;
        Bundle bundle = this.mNotificationAndroidStyleBundle.getBundle("person");
        Objects.requireNonNull(bundle);
        m.h hVar = new m.h(getPerson(sVar, bundle).get(20L, TimeUnit.SECONDS));
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            hVar = hVar.p(b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("group")) {
            hVar = hVar.q(this.mNotificationAndroidStyleBundle.getBoolean("group"));
        }
        ArrayList parcelableArrayList = this.mNotificationAndroidStyleBundle.getParcelableArrayList("messages");
        int i10 = 0;
        while (true) {
            Objects.requireNonNull(parcelableArrayList);
            if (i10 >= parcelableArrayList.size()) {
                return hVar;
            }
            Bundle bundle2 = (Bundle) parcelableArrayList.get(i10);
            long jD = je.q.d(bundle2.get("timestamp"));
            if (bundle2.containsKey("person")) {
                Bundle bundle3 = bundle2.getBundle("person");
                Objects.requireNonNull(bundle3);
                tVar = getPerson(sVar, bundle3).get(20L, TimeUnit.SECONDS);
            } else {
                tVar = null;
            }
            hVar = hVar.n(b.a(bundle2.getString("text"), 0), jD, tVar);
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t lambda$getPerson$0(Bundle bundle) {
        Bitmap bitmap;
        t.b bVar = new t.b();
        bVar.f(bundle.getString("name"));
        if (bundle.containsKey("id")) {
            bVar.e(bundle.getString("id"));
        }
        if (bundle.containsKey("bot")) {
            bVar.b(bundle.getBoolean("bot"));
        }
        if (bundle.containsKey("important")) {
            bVar.d(bundle.getBoolean("important"));
        }
        if (bundle.containsKey("icon")) {
            String string = bundle.getString("icon");
            Objects.requireNonNull(string);
            try {
                bitmap = je.s.b(string).get(10L, TimeUnit.SECONDS);
            } catch (TimeoutException e10) {
                Logger.e(TAG, "Timeout occurred whilst trying to retrieve a person icon: " + string, (Exception) e10);
                bitmap = null;
            } catch (Exception e11) {
                Logger.e(TAG, "An error occurred whilst trying to retrieve a person icon: " + string, e11);
                bitmap = null;
            }
            if (bitmap != null) {
                bVar.c(IconCompat.d(bitmap));
            }
        }
        if (bundle.containsKey("uri")) {
            bVar.g(bundle.getString("uri"));
        }
        return bVar.a();
    }

    public q<m.i> getStyleTask(s sVar) {
        int iA = je.q.a(this.mNotificationAndroidStyleBundle.get("type"));
        if (iA == 0) {
            return getBigPictureStyleTask(sVar);
        }
        if (iA == 1) {
            return k.d(getBigTextStyle());
        }
        if (iA == 2) {
            return k.d(getInboxStyle());
        }
        if (iA != 3) {
            return null;
        }
        return getMessagingStyleTask(sVar);
    }

    public Bundle toBundle() {
        return (Bundle) this.mNotificationAndroidStyleBundle.clone();
    }
}
