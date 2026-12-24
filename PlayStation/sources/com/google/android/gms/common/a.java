package com.google.android.gms.common;

import M7.C0858h;
import M7.C0860j;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends N7.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26476q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f26477u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final PendingIntent f26478v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f26479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f26475x = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new l();

    a(int i10, int i11, PendingIntent pendingIntent, String str) {
        this.f26476q = i10;
        this.f26477u = i11;
        this.f26478v = pendingIntent;
        this.f26479w = str;
    }

    static String x(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "INVALID_ACCOUNT";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "RESOLUTION_REQUIRED";
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return "NETWORK_ERROR";
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return "DEVELOPER_ERROR";
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i10 + ")";
                }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f26477u == aVar.f26477u && C0858h.b(this.f26478v, aVar.f26478v) && C0858h.b(this.f26479w, aVar.f26479w);
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(this.f26477u), this.f26478v, this.f26479w);
    }

    public int i() {
        return this.f26477u;
    }

    public String p() {
        return this.f26479w;
    }

    public PendingIntent r() {
        return this.f26478v;
    }

    public boolean s() {
        return (this.f26477u == 0 || this.f26478v == null) ? false : true;
    }

    public boolean t() {
        return this.f26477u == 0;
    }

    public String toString() {
        C0858h.a aVarD = C0858h.d(this);
        aVarD.a("statusCode", x(this.f26477u));
        aVarD.a("resolution", this.f26478v);
        aVarD.a("message", this.f26479w);
        return aVarD.toString();
    }

    public void w(Activity activity, int i10) throws IntentSender.SendIntentException {
        if (s()) {
            PendingIntent pendingIntent = this.f26478v;
            C0860j.l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26476q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.k(parcel, 2, i());
        N7.c.q(parcel, 3, r(), i10, false);
        N7.c.s(parcel, 4, p(), false);
        N7.c.b(parcel, iA);
    }

    public a(int i10) {
        this(i10, null, null);
    }

    public a(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public a(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str);
    }
}
