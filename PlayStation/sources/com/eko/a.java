package com.eko;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: Downloader.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DownloadManager f23454b;

    public a(Context context) {
        this.f23453a = context;
        this.f23454b = (DownloadManager) context.getSystemService("download");
    }

    public void a(long j10) {
        Intent intent = new Intent("android.intent.action.DOWNLOAD_COMPLETE");
        intent.putExtra("extra_download_id", j10);
        this.f23453a.sendBroadcast(intent);
    }

    public int b(long j10) {
        return this.f23454b.remove(j10);
    }

    public WritableMap c(long j10) {
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(j10);
        WritableMap writableMapCreateMap = Arguments.createMap();
        try {
            Cursor cursorQuery = this.f23454b.query(query);
            try {
                if (cursorQuery.moveToFirst()) {
                    writableMapCreateMap = e(cursorQuery);
                } else {
                    writableMapCreateMap.putString("downloadId", String.valueOf(j10));
                    writableMapCreateMap.putInt("status", 16);
                    writableMapCreateMap.putInt("reason", -1);
                    writableMapCreateMap.putString("reasonText", "COULD_NOT_FIND");
                }
                cursorQuery.close();
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            Log.e("RNBackgroundDownloader", "Downloader: " + Log.getStackTraceString(e10));
        }
        return writableMapCreateMap;
    }

    public long d(DownloadManager.Request request) {
        return this.f23454b.enqueue(request);
    }

    public WritableMap e(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndexOrThrow("_id"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("local_uri"));
        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("bytes_so_far"));
        String string4 = cursor.getString(cursor.getColumnIndexOrThrow("total_size"));
        int i10 = cursor.getInt(cursor.getColumnIndexOrThrow("status"));
        int i11 = cursor.getInt(cursor.getColumnIndexOrThrow("reason"));
        if (string2 != null) {
            string2 = string2.replace("file://", "");
        }
        String strF = (i10 == 4 || i10 == 16) ? f(i10, i11) : "";
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("downloadId", string);
        writableMapCreateMap.putInt("status", i10);
        writableMapCreateMap.putInt("reason", i11);
        writableMapCreateMap.putString("reasonText", strF);
        writableMapCreateMap.putDouble("bytesDownloaded", Long.parseLong(string3));
        writableMapCreateMap.putDouble("bytesTotal", Long.parseLong(string4));
        writableMapCreateMap.putString("localUri", string2);
        return writableMapCreateMap;
    }

    public String f(int i10, int i11) {
        if (i10 == 4) {
            if (i11 == 1) {
                return "PAUSED_WAITING_TO_RETRY";
            }
            if (i11 == 2) {
                return "PAUSED_WAITING_FOR_NETWORK";
            }
            if (i11 != 3) {
                return i11 != 4 ? "UNKNOWN" : "PAUSED_UNKNOWN";
            }
            return "PAUSED_QUEUED_FOR_WIFI";
        }
        if (i10 != 16) {
            return "UNKNOWN";
        }
        switch (i11) {
            case 1001:
                return "ERROR_FILE_ERROR";
            case 1002:
                return "ERROR_UNHANDLED_HTTP_CODE";
            case 1003:
            default:
                return "ERROR_UNKNOWN";
            case 1004:
                return "ERROR_HTTP_DATA_ERROR";
            case 1005:
                return "ERROR_TOO_MANY_REDIRECTS";
            case 1006:
                return "ERROR_INSUFFICIENT_SPACE";
            case 1007:
                return "ERROR_DEVICE_NOT_FOUND";
            case 1008:
                return "ERROR_CANNOT_RESUME";
            case 1009:
                return "ERROR_FILE_ALREADY_EXISTS";
        }
    }

    public void g(long j10) {
    }

    public void h(long j10) {
    }
}
