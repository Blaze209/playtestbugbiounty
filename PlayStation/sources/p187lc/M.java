package p187lc;

/* JADX INFO: compiled from: SharingHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public enum M {
    FACEBOOK("com.facebook.katana"),
    FACEBOOK_MESSENGER("com.facebook.orca"),
    TWITTER("com.twitter.android"),
    MESSAGE(".mms"),
    EMAIL("com.google.android.email"),
    FLICKR("com.yahoo.mobile.client.android.flickr"),
    GOOGLE_DOC("com.google.android.apps.docs"),
    WHATS_APP("com.whatsapp"),
    PINTEREST("com.pinterest"),
    HANGOUT("com.google.android.talk"),
    INSTAGRAM("com.instagram.android"),
    WECHAT("jom.tencent.mm"),
    SNAPCHAT("com.snapchat.android"),
    GMAIL("com.google.android.gm");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f39341q;

    M(String str) {
        this.f39341q = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39341q;
    }
}
