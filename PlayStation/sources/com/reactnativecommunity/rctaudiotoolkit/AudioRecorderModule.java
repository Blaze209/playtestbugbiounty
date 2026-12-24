package com.reactnativecommunity.rctaudiotoolkit;

import android.annotation.TargetApi;
import android.content.ContextWrapper;
import android.media.MediaRecorder;
import android.net.Uri;
import android.util.Log;
import android.webkit.URLUtil;
import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class AudioRecorderModule extends ReactContextBaseJavaModule implements MediaRecorder.OnInfoListener, MediaRecorder.OnErrorListener {
    private static final String LOG_TAG = "AudioRecorderModule";
    private ReactApplicationContext context;
    Map<Integer, Boolean> recorderAutoDestroy;
    Map<Integer, MediaRecorder> recorderPool;

    public AudioRecorderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.recorderPool = new HashMap();
        this.recorderAutoDestroy = new HashMap();
        this.context = reactApplicationContext;
    }

    private void emitEvent(Integer num, String str, WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("event", str);
        writableNativeMap.putMap("data", writableMap);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.context.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RCTAudioRecorderEvent:" + num, writableNativeMap);
    }

    private int encoderFromName(String str) {
        str.hashCode();
        switch (str) {
            case "3gp":
            case "aac":
                return 3;
            case "amr":
                return 2;
            case "mp4":
                return 4;
            case "ogg":
            case "webm":
                return 6;
            default:
                Log.e(LOG_TAG, "Encoder with name " + str + " not found.");
                return 0;
        }
    }

    private int encoderFromPath(String str) {
        return encoderFromName(str.substring(str.lastIndexOf(46) + 1));
    }

    private WritableMap errObj(String str, String str2) {
        String string;
        WritableMap writableMapCreateMap = Arguments.createMap();
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int length = stackTrace.length;
            string = "";
            for (int i10 = 0; i10 < length; i10++) {
                StackTraceElement stackTraceElement = stackTrace[i10];
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(stackTraceElement != null ? stackTraceElement.toString() : "null");
                sb2.append("\n");
                string = sb2.toString();
            }
        } catch (Exception unused) {
            string = "Exception occurred while parsing stack trace";
        }
        writableMapCreateMap.putString("err", str);
        writableMapCreateMap.putString("message", str2);
        writableMapCreateMap.putString("stackTrace", string);
        Log.e(LOG_TAG, str2);
        Log.d(LOG_TAG, string);
        return writableMapCreateMap;
    }

    private int formatFromName(String str) {
        str.hashCode();
        switch (str) {
            case "3gp":
                return 1;
            case "aac":
                return 6;
            case "amr":
                return 4;
            case "mp4":
                return 2;
            case "ogg":
            case "webm":
                return 9;
            default:
                Log.e(LOG_TAG, "Format with name " + str + " not found.");
                return 0;
        }
    }

    private int formatFromPath(String str) {
        return formatFromName(str.substring(str.lastIndexOf(46) + 1));
    }

    private Integer getRecorderId(MediaRecorder mediaRecorder) {
        for (Map.Entry<Integer, MediaRecorder> entry : this.recorderPool.entrySet()) {
            if (Objects.equals(mediaRecorder, entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    @TargetApi(24)
    private void pause24(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder == null) {
            callback.invoke(errObj("notfound", "recorderId " + num + "not found."));
            return;
        }
        try {
            mediaRecorder.pause();
            if (this.recorderAutoDestroy.get(num).booleanValue()) {
                Log.d(LOG_TAG, "Autodestroying recorder...");
                destroy(num);
            }
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(errObj("stopfail", e10.toString()));
        }
    }

    private Uri uriFromPath(String str) {
        if (URLUtil.isValidUrl(str)) {
            return Uri.parse(str);
        }
        return Uri.fromFile(new File(new ContextWrapper(this.context).getFilesDir() + "/" + str));
    }

    @ReactMethod
    public void destroy(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder != null) {
            mediaRecorder.release();
            this.recorderPool.remove(num);
            this.recorderAutoDestroy.remove(num);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("message", "Destroyed recorder");
            emitEvent(num, LogEvent.LEVEL_INFO, writableNativeMap);
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTAudioRecorder";
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public void onError(MediaRecorder mediaRecorder, int i10, int i11) {
        Integer recorderId = getRecorderId(mediaRecorder);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("what", i10);
        writableNativeMap.putInt("extra", i11);
        WritableMap writableNativeMap2 = new WritableNativeMap();
        writableNativeMap2.putMap("err", writableNativeMap);
        writableNativeMap2.putString("message", "Android MediaRecorder error");
        emitEvent(recorderId, "error", writableNativeMap2);
        destroy(recorderId);
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public void onInfo(MediaRecorder mediaRecorder, int i10, int i11) {
        Integer recorderId = getRecorderId(mediaRecorder);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("what", i10);
        writableNativeMap.putInt("extra", i11);
        WritableMap writableNativeMap2 = new WritableNativeMap();
        writableNativeMap2.putMap(LogEvent.LEVEL_INFO, writableNativeMap);
        writableNativeMap2.putString("message", "Android MediaRecorder info");
        emitEvent(recorderId, LogEvent.LEVEL_INFO, writableNativeMap2);
    }

    @ReactMethod
    public void pause(Integer num, Callback callback) {
        pause24(num, callback);
    }

    @ReactMethod
    public void prepare(Integer num, String str, ReadableMap readableMap, Callback callback) {
        if (str == null || str.isEmpty()) {
            callback.invoke(errObj("invalidpath", "Provided path was empty"));
            return;
        }
        Log.d(LOG_TAG, "Releasing old recorder...");
        destroy(num);
        Uri uriUriFromPath = uriFromPath(str);
        Log.d(LOG_TAG, uriUriFromPath.getPath());
        MediaRecorder mediaRecorder = new MediaRecorder();
        mediaRecorder.setAudioSource(1);
        int fromPath = formatFromPath(str);
        int iEncoderFromPath = encoderFromPath(str);
        if (readableMap.hasKey("format")) {
            fromPath = formatFromName(readableMap.getString("format"));
        }
        if (readableMap.hasKey("encoder")) {
            iEncoderFromPath = encoderFromName(readableMap.getString("encoder"));
        }
        int i10 = readableMap.hasKey("bitrate") ? readableMap.getInt("bitrate") : 128000;
        int i11 = readableMap.hasKey("channels") ? readableMap.getInt("channels") : 2;
        int i12 = readableMap.hasKey("sampleRate") ? readableMap.getInt("sampleRate") : 44100;
        mediaRecorder.setOutputFormat(fromPath);
        mediaRecorder.setAudioEncoder(iEncoderFromPath);
        mediaRecorder.setAudioEncodingBitRate(i10);
        mediaRecorder.setAudioChannels(i11);
        mediaRecorder.setAudioSamplingRate(i12);
        Log.d(LOG_TAG, "Recorder using options: (format: " + fromPath + ") (encoder: " + iEncoderFromPath + ") (bitrate: " + i10 + ") (channels: " + i11 + ") (sampleRate: " + i12 + ")");
        mediaRecorder.setOutputFile(uriUriFromPath.getPath());
        mediaRecorder.setOnErrorListener(this);
        mediaRecorder.setOnInfoListener(this);
        this.recorderPool.put(num, mediaRecorder);
        this.recorderAutoDestroy.put(num, Boolean.valueOf(readableMap.hasKey("autoDestroy") ? readableMap.getBoolean("autoDestroy") : true));
        try {
            mediaRecorder.prepare();
            callback.invoke(null, uriUriFromPath.getPath());
        } catch (IOException e10) {
            callback.invoke(errObj("preparefail", e10.toString()));
        }
    }

    @ReactMethod
    public void record(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder == null) {
            callback.invoke(errObj("notfound", "recorderId " + num + "not found."));
            return;
        }
        try {
            mediaRecorder.start();
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(errObj("startfail", e10.toString()));
        }
    }

    @ReactMethod
    public void stop(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder == null) {
            callback.invoke(errObj("notfound", "recorderId " + num + "not found."));
            return;
        }
        try {
            mediaRecorder.stop();
            if (this.recorderAutoDestroy.get(num).booleanValue()) {
                Log.d(LOG_TAG, "Autodestroying recorder...");
                destroy(num);
            }
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(errObj("stopfail", e10.toString()));
        }
    }

    private void destroy(Integer num) {
        destroy(num, null);
    }
}
