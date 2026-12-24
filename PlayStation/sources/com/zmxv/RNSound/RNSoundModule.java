package com.zmxv.RNSound;

import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RNSoundModule extends ReactContextBaseJavaModule implements AudioManager.OnAudioFocusChangeListener {
    static final Object NULL = null;
    String category;
    ReactApplicationContext context;
    Double focusedPlayerKey;
    Boolean mixWithOthers;
    Map<Double, MediaPlayer> playerPool;
    Boolean wasPlayingBeforeFocusChange;

    class a implements MediaPlayer.OnPreparedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f30675a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f30676b;

        a(Callback callback) {
            this.f30676b = callback;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public synchronized void onPrepared(MediaPlayer mediaPlayer) {
            try {
                if (this.f30675a) {
                    return;
                }
                this.f30675a = true;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putDouble("duration", ((double) mediaPlayer.getDuration()) * 0.001d);
                try {
                    this.f30676b.invoke(RNSoundModule.NULL, writableMapCreateMap);
                } catch (RuntimeException e10) {
                    Log.e("RNSoundModule", "Exception", e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    class b implements MediaPlayer.OnErrorListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f30678q = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Callback f30679u;

        b(Callback callback) {
            this.f30679u = callback;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public synchronized boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            if (this.f30678q) {
                return true;
            }
            this.f30678q = true;
            try {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("what", i10);
                writableMapCreateMap.putInt("extra", i11);
                this.f30679u.invoke(writableMapCreateMap, RNSoundModule.NULL);
            } catch (RuntimeException e10) {
                Log.e("RNSoundModule", "Exception", e10);
            }
            return true;
        }
    }

    class c implements MediaPlayer.OnCompletionListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f30681q = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Double f30682u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Callback f30683v;

        c(Double d10, Callback callback) {
            this.f30682u = d10;
            this.f30683v = callback;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public synchronized void onCompletion(MediaPlayer mediaPlayer) {
            if (!mediaPlayer.isLooping()) {
                RNSoundModule.this.setOnPlay(false, this.f30682u);
                if (this.f30681q) {
                    return;
                }
                this.f30681q = true;
                try {
                    this.f30683v.invoke(Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    class d implements MediaPlayer.OnErrorListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f30685q = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Double f30686u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Callback f30687v;

        d(Double d10, Callback callback) {
            this.f30686u = d10;
            this.f30687v = callback;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public synchronized boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            RNSoundModule.this.setOnPlay(false, this.f30686u);
            if (this.f30685q) {
                return true;
            }
            this.f30685q = true;
            try {
                this.f30687v.invoke(Boolean.TRUE);
            } catch (Exception unused) {
            }
            return true;
        }
    }

    public RNSoundModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.playerPool = new HashMap();
        this.mixWithOthers = Boolean.TRUE;
        this.wasPlayingBeforeFocusChange = Boolean.FALSE;
        this.context = reactApplicationContext;
        this.category = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPlay(boolean z10, Double d10) {
        ReactApplicationContext reactApplicationContext = this.context;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isPlaying", z10);
        writableMapCreateMap.putDouble("playerKey", d10.doubleValue());
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onPlayChange", writableMapCreateMap);
    }

    protected MediaPlayer createMediaPlayer(String str) {
        int identifier = this.context.getResources().getIdentifier(str, "raw", this.context.getPackageName());
        MediaPlayer mediaPlayer = new MediaPlayer();
        if (identifier != 0) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.context.getResources().openRawResourceFd(identifier);
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                return mediaPlayer;
            } catch (IOException e10) {
                Log.e("RNSoundModule", "Exception", e10);
                return null;
            }
        }
        if (str.startsWith("http://") || str.startsWith("https://")) {
            mediaPlayer.setAudioStreamType(3);
            Log.i("RNSoundModule", str);
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException e11) {
                Log.e("RNSoundModule", "Exception", e11);
                return null;
            }
        }
        if (str.startsWith("asset:/")) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.context.getAssets().openFd(str.replace("asset:/", ""));
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                assetFileDescriptorOpenFd.close();
                return mediaPlayer;
            } catch (IOException e12) {
                Log.e("RNSoundModule", "Exception", e12);
                return null;
            }
        }
        if (str.startsWith("file:/")) {
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException e13) {
                Log.e("RNSoundModule", "Exception", e13);
                return null;
            }
        }
        if (new File(str).exists()) {
            mediaPlayer.setAudioStreamType(3);
            Log.i("RNSoundModule", str);
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException e14) {
                Log.e("RNSoundModule", "Exception", e14);
            }
        }
        return null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("IsAndroid", Boolean.TRUE);
        return map;
    }

    @ReactMethod
    public void getCurrentTime(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer == null) {
            callback.invoke(-1, Boolean.FALSE);
        } else {
            callback.invoke(Double.valueOf(((double) mediaPlayer.getCurrentPosition()) * 0.001d), Boolean.valueOf(mediaPlayer.isPlaying()));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @ReactMethod
    public void getSystemVolume(Callback callback) {
        try {
            AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
            callback.invoke(Float.valueOf(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)));
        } catch (Exception e10) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -1);
            writableMapCreateMap.putString("message", e10.getMessage());
            callback.invoke(writableMapCreateMap);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i10) {
        MediaPlayer mediaPlayer;
        if (this.mixWithOthers.booleanValue() || (mediaPlayer = this.playerPool.get(this.focusedPlayerKey)) == null) {
            return;
        }
        if (i10 > 0) {
            if (this.wasPlayingBeforeFocusChange.booleanValue()) {
                play(this.focusedPlayerKey, null);
                this.wasPlayingBeforeFocusChange = Boolean.FALSE;
                return;
            }
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(mediaPlayer.isPlaying());
        this.wasPlayingBeforeFocusChange = boolValueOf;
        if (boolValueOf.booleanValue()) {
            pause(this.focusedPlayerKey, null);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        Iterator<Map.Entry<Double, MediaPlayer>> it = this.playerPool.entrySet().iterator();
        while (it.hasNext()) {
            MediaPlayer value = it.next().getValue();
            if (value != null) {
                value.reset();
                value.release();
            }
            it.remove();
        }
    }

    @ReactMethod
    public void pause(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    @ReactMethod
    public void play(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer == null) {
            setOnPlay(false, d10);
            if (callback != null) {
                callback.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (mediaPlayer.isPlaying()) {
            return;
        }
        if (!this.mixWithOthers.booleanValue()) {
            ((AudioManager) this.context.getSystemService("audio")).requestAudioFocus(this, 3, 1);
            this.focusedPlayerKey = d10;
        }
        mediaPlayer.setOnCompletionListener(new c(d10, callback));
        mediaPlayer.setOnErrorListener(new d(d10, callback));
        mediaPlayer.start();
        setOnPlay(true, d10);
    }

    @ReactMethod
    public void prepare(String str, Double d10, ReadableMap readableMap, Callback callback) {
        Integer num;
        MediaPlayer mediaPlayerCreateMediaPlayer = createMediaPlayer(str);
        if (readableMap.hasKey("speed")) {
            mediaPlayerCreateMediaPlayer.setPlaybackParams(mediaPlayerCreateMediaPlayer.getPlaybackParams().setSpeed((float) readableMap.getDouble("speed")));
        }
        if (mediaPlayerCreateMediaPlayer == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -1);
            writableMapCreateMap.putString("message", "resource not found");
            callback.invoke(writableMapCreateMap, NULL);
            return;
        }
        this.playerPool.put(d10, mediaPlayerCreateMediaPlayer);
        String str2 = this.category;
        if (str2 != null) {
            str2.hashCode();
            switch (str2) {
                case "System":
                    num = 1;
                    break;
                case "Ring":
                    num = 2;
                    break;
                case "Alarm":
                    num = 4;
                    break;
                case "Voice":
                    num = 0;
                    break;
                case "Ambient":
                    num = 5;
                    break;
                case "Playback":
                    num = 3;
                    break;
                default:
                    Log.e("RNSoundModule", String.format("Unrecognised category %s", this.category));
                    num = null;
                    break;
            }
            if (num != null) {
                mediaPlayerCreateMediaPlayer.setAudioStreamType(num.intValue());
            }
        }
        mediaPlayerCreateMediaPlayer.setOnPreparedListener(new a(callback));
        mediaPlayerCreateMediaPlayer.setOnErrorListener(new b(callback));
        try {
            if (readableMap.hasKey("loadSync") && readableMap.getBoolean("loadSync")) {
                mediaPlayerCreateMediaPlayer.prepare();
            } else {
                mediaPlayerCreateMediaPlayer.prepareAsync();
            }
        } catch (Exception e10) {
            Log.e("RNSoundModule", "Exception", e10);
        }
    }

    @ReactMethod
    public void release(Double d10) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            mediaPlayer.release();
            this.playerPool.remove(d10);
            if (this.mixWithOthers.booleanValue() || d10 != this.focusedPlayerKey) {
                return;
            }
            ((AudioManager) this.context.getSystemService("audio")).abandonAudioFocus(this);
        }
    }

    @ReactMethod
    public void reset(Double d10) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
    }

    @ReactMethod
    public void setCategory(String str, Boolean bool) {
        this.category = str;
        this.mixWithOthers = bool;
    }

    @ReactMethod
    public void setCurrentTime(Double d10, Float f10) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(Math.round(f10.floatValue() * 1000.0f));
        }
    }

    @ReactMethod
    public void setLooping(Double d10, Boolean bool) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(bool.booleanValue());
        }
    }

    @ReactMethod
    public void setPitch(Double d10, Float f10) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setPitch(f10.floatValue()));
        }
    }

    @ReactMethod
    public void setSpeakerphoneOn(Double d10, Boolean bool) {
        if (this.playerPool.get(d10) != null) {
            AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
            if (bool.booleanValue()) {
                audioManager.setMode(3);
            } else {
                audioManager.setMode(0);
            }
            audioManager.setSpeakerphoneOn(bool.booleanValue());
        }
    }

    @ReactMethod
    public void setSpeed(Double d10, Float f10) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f10.floatValue()));
        }
    }

    @ReactMethod
    public void setSystemVolume(Float f10) {
        AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
        audioManager.setStreamVolume(3, Math.round(audioManager.getStreamMaxVolume(3) * f10.floatValue()), 0);
    }

    @ReactMethod
    public void setVolume(Double d10, Float f10, Float f11) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f10.floatValue(), f11.floatValue());
        }
    }

    @ReactMethod
    public void stop(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d10);
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            mediaPlayer.seekTo(0);
        }
        if (!this.mixWithOthers.booleanValue() && d10 == this.focusedPlayerKey) {
            ((AudioManager) this.context.getSystemService("audio")).abandonAudioFocus(this);
        }
        callback.invoke(new Object[0]);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void enable(Boolean bool) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
