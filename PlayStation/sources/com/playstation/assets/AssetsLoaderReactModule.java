package com.playstation.assets;

import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes2.dex */
public class AssetsLoaderReactModule extends ReactContextBaseJavaModule {
    private static final String TAG = "AssetsLoaderReactModule";

    public AssetsLoaderReactModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099 A[Catch: IOException -> 0x0095, TRY_LEAVE, TryCatch #2 {IOException -> 0x0095, blocks: (B:36:0x0091, B:40:0x0099), top: B:45:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private String getAsset(String str) throws Throwable {
        BufferedReader bufferedReader;
        IOException e10;
        InputStream inputStreamOpenRawResource;
        StringBuilder sb2 = new StringBuilder();
        InputStream inputStream = null;
        try {
            try {
                inputStreamOpenRawResource = getReactApplicationContext().getResources().openRawResource(getReactApplicationContext().getResources().getIdentifier(str, "raw", getReactApplicationContext().getPackageName()));
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource));
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line + "\n");
                            } catch (IOException e11) {
                                e10 = e11;
                                Log.d(TAG, e10.getMessage());
                                if (inputStreamOpenRawResource != null) {
                                    inputStreamOpenRawResource.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamOpenRawResource;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (IOException e12) {
                                    Log.d(TAG, e12.getMessage());
                                    throw th;
                                }
                            } else if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    }
                    if (inputStreamOpenRawResource != null) {
                        inputStreamOpenRawResource.close();
                    }
                    bufferedReader.close();
                } catch (IOException e13) {
                    bufferedReader = null;
                    e10 = e13;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                    inputStream = inputStreamOpenRawResource;
                    if (inputStream != null) {
                        inputStream.close();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    } else if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (IOException e14) {
                Log.d(TAG, e14.getMessage());
            }
        } catch (IOException e15) {
            bufferedReader = null;
            e10 = e15;
            inputStreamOpenRawResource = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (inputStream != null) {
                inputStream.close();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } else if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th;
        }
        return sb2.toString();
    }

    @ReactMethod
    public void getAssets(ReadableArray readableArray, Promise promise) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            writableArrayCreateArray.pushString(getAsset(readableArray.getString(i10)));
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putArray("data", writableArrayCreateArray);
        promise.resolve(writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AssetsLoader";
    }
}
