package com.bugsnag.android;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class UserDeserializer implements MapDeserializer<User> {
    UserDeserializer() {
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ User deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public User deserialize(Map<String, Object> map) {
        return new User((String) MapUtils.getOrNull(map, "id"), (String) MapUtils.getOrNull(map, "email"), (String) MapUtils.getOrNull(map, "name"));
    }
}
