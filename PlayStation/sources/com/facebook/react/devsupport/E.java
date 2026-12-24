package com.facebook.react.devsupport;

/* JADX INFO: compiled from: IInspectorPackagerConnection.java */
/* JADX INFO: loaded from: classes2.dex */
interface E {
    void closeQuietly();

    void connect();

    void sendEventToAllConnections(String str);
}
