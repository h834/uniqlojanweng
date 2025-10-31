package com.appsflyer.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import yr.h;
import zr.b0;

/* loaded from: classes.dex */
public final class AFh1hSDK {
    public final AFh1eSDK AFInAppEventParameterName;
    public final AFh1bSDK AFInAppEventType;
    public AFh1dSDK values;

    public AFh1hSDK(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.values = AFKeystoreWrapper(jSONObject);
        this.AFInAppEventParameterName = AFInAppEventParameterName(jSONObject);
        this.AFInAppEventType = valueOf(jSONObject);
    }

    private static AFh1eSDK AFInAppEventParameterName(JSONObject jSONObject) {
        Object a10;
        Object obj = null;
        try {
            h.a aVar = yr.h.f37737b;
            JSONObject AFKeystoreWrapper = AFKeystoreWrapper(jSONObject, "exc_mngr");
            if (AFKeystoreWrapper != null) {
                a10 = new AFh1eSDK(AFKeystoreWrapper.getString("sdk_ver"), AFKeystoreWrapper.optInt("min", -1), AFKeystoreWrapper.optInt("expire", -1), AFKeystoreWrapper.optLong("ttl", -1L));
            } else {
                a10 = null;
            }
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            a10 = yr.i.a(th2);
        }
        if (!(a10 instanceof h.b)) {
            obj = a10;
        }
        return (AFh1eSDK) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static AFh1dSDK AFKeystoreWrapper(JSONObject jSONObject) {
        Object a10;
        b0 b0Var;
        try {
            h.a aVar = yr.h.f37737b;
            JSONObject AFKeystoreWrapper = AFKeystoreWrapper(jSONObject, "r_debugger");
            if (AFKeystoreWrapper != null) {
                long j10 = AFKeystoreWrapper.getLong("ttl");
                int i10 = AFKeystoreWrapper.getInt("counter");
                String optString = AFKeystoreWrapper.optString("app_ver", "");
                String optString2 = AFKeystoreWrapper.optString("sdk_ver", "");
                float optDouble = (float) AFKeystoreWrapper.optDouble("ratio", 1.0d);
                JSONArray optJSONArray = AFKeystoreWrapper.optJSONArray("tags");
                if (optJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(optJSONArray, "");
                    ArrayList arrayList = new ArrayList();
                    int length = optJSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        String string = optJSONArray.getString(i11);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        arrayList.add(string);
                    }
                    b0Var = arrayList;
                } else {
                    b0Var = b0.f39229a;
                }
                Intrinsics.checkNotNullExpressionValue(optString, "");
                Intrinsics.checkNotNullExpressionValue(optString2, "");
                a10 = new AFh1dSDK(j10, optDouble, b0Var, i10, optString, optString2);
            } else {
                a10 = null;
            }
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            a10 = yr.i.a(th2);
        }
        h.a aVar3 = yr.h.f37737b;
        return (AFh1dSDK) (a10 instanceof h.b ? null : a10);
    }

    private static AFh1bSDK valueOf(JSONObject jSONObject) {
        Object a10;
        Object obj = null;
        try {
            h.a aVar = yr.h.f37737b;
            JSONObject AFKeystoreWrapper = AFKeystoreWrapper(jSONObject, "meta_data");
            if (AFKeystoreWrapper != null) {
                a10 = new AFh1bSDK(AFKeystoreWrapper.optDouble("send_rate", 1.0d));
            } else {
                a10 = null;
            }
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            a10 = yr.i.a(th2);
        }
        if (!(a10 instanceof h.b)) {
            obj = a10;
        }
        return (AFh1bSDK) obj;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(AFh1hSDK.class, cls)) {
            return false;
        }
        if (obj != null) {
            AFh1hSDK aFh1hSDK = (AFh1hSDK) obj;
            if (Intrinsics.a(this.AFInAppEventParameterName, aFh1hSDK.AFInAppEventParameterName) && Intrinsics.a(this.AFInAppEventType, aFh1hSDK.AFInAppEventType) && Intrinsics.a(this.values, aFh1hSDK.values)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.appsflyer.internal.model.rc.Features");
    }

    public final int hashCode() {
        int i10;
        int i11;
        AFh1eSDK aFh1eSDK = this.AFInAppEventParameterName;
        int i12 = 0;
        if (aFh1eSDK != null) {
            i10 = aFh1eSDK.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        AFh1bSDK aFh1bSDK = this.AFInAppEventType;
        if (aFh1bSDK != null) {
            i11 = aFh1bSDK.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        AFh1dSDK aFh1dSDK = this.values;
        if (aFh1dSDK != null) {
            i12 = aFh1dSDK.hashCode();
        }
        return i14 + i12;
    }

    private static JSONObject AFKeystoreWrapper(JSONObject jSONObject, String str) {
        JSONObject optJSONObject;
        if (!jSONObject.has(str) || (optJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("v1");
    }
}
