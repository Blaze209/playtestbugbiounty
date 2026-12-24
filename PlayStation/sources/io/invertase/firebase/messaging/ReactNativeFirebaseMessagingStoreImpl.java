package io.invertase.firebase.messaging;

import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.U;
import io.invertase.firebase.common.UniversalFirebasePreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ReactNativeFirebaseMessagingStoreImpl implements ReactNativeFirebaseMessagingStore {
    private static final int MAX_SIZE_NOTIFICATIONS = 100;
    private static final String S_KEY_ALL_NOTIFICATION_IDS = "all_notification_ids";
    private final String DELIMITER = ",";

    private List<String> convertToArray(String str) {
        return new ArrayList(Arrays.asList(str.split(",")));
    }

    private String removeRemoteMessage(String str, String str2) {
        return str2.replace(str + ",", "");
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    public void clearFirebaseMessage(String str) {
        UniversalFirebasePreferences sharedInstance = UniversalFirebasePreferences.getSharedInstance();
        sharedInstance.remove(str);
        String stringValue = sharedInstance.getStringValue(S_KEY_ALL_NOTIFICATION_IDS, "");
        if (stringValue.isEmpty()) {
            return;
        }
        sharedInstance.setStringValue(S_KEY_ALL_NOTIFICATION_IDS, removeRemoteMessage(str, stringValue));
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    @Deprecated
    public U getFirebaseMessage(String str) {
        WritableMap firebaseMessageMap = getFirebaseMessageMap(str);
        if (firebaseMessageMap != null) {
            return ReactNativeFirebaseMessagingSerializer.remoteMessageFromReadableMap(firebaseMessageMap);
        }
        return null;
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    public WritableMap getFirebaseMessageMap(String str) {
        String stringValue = UniversalFirebasePreferences.getSharedInstance().getStringValue(str, null);
        if (stringValue != null) {
            try {
                WritableMap writableMapJsonToReact = JsonConvert.jsonToReact(new JSONObject(stringValue));
                writableMapJsonToReact.putString("to", str);
                return writableMapJsonToReact;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingStore
    public void storeFirebaseMessage(U u10) {
        try {
            String string = JsonConvert.reactToJSON(ReactNativeFirebaseMessagingSerializer.remoteMessageToWritableMap(u10)).toString();
            UniversalFirebasePreferences sharedInstance = UniversalFirebasePreferences.getSharedInstance();
            sharedInstance.setStringValue(u10.s(), string);
            String strRemoveRemoteMessage = sharedInstance.getStringValue(S_KEY_ALL_NOTIFICATION_IDS, "") + u10.s() + ",";
            List<String> listConvertToArray = convertToArray(strRemoveRemoteMessage);
            if (listConvertToArray.size() > MAX_SIZE_NOTIFICATIONS) {
                String str = listConvertToArray.get(0);
                sharedInstance.remove(str);
                strRemoveRemoteMessage = removeRemoteMessage(str, strRemoveRemoteMessage);
            }
            sharedInstance.setStringValue(S_KEY_ALL_NOTIFICATION_IDS, strRemoveRemoteMessage);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
