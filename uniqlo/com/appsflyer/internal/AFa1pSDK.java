package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class AFa1pSDK {
    public AppsFlyerRequestListener AFInAppEventParameterName;
    public String AFInAppEventType;
    protected final Map<String, Object> AFKeystoreWrapper;
    public String AFLogger;
    private final boolean afInfoLog;

    /* renamed from: d, reason: collision with root package name */
    public String f7692d;

    /* renamed from: e, reason: collision with root package name */
    public String f7693e;

    /* renamed from: i, reason: collision with root package name */
    private byte[] f7694i;
    public int registerClient;
    public String unregisterClient;
    public Map<String, Object> valueOf;
    public String values;

    public AFa1pSDK() {
        this(null, null, null);
    }

    public final boolean AFInAppEventParameterName() {
        if (this.f7693e == null && this.AFInAppEventType == null) {
            return true;
        }
        return false;
    }

    public AFa1pSDK AFInAppEventType(String str) {
        this.unregisterClient = str;
        return this;
    }

    public final AFa1pSDK AFKeystoreWrapper(int i10) {
        this.registerClient = i10;
        synchronized (this.AFKeystoreWrapper) {
            if (this.AFKeystoreWrapper.containsKey("counter")) {
                this.AFKeystoreWrapper.put("counter", Integer.toString(i10));
            }
            if (this.AFKeystoreWrapper.containsKey("launch_counter")) {
                this.AFKeystoreWrapper.put("launch_counter", Integer.toString(i10));
            }
        }
        return this;
    }

    public boolean AFLogger() {
        return false;
    }

    public boolean e() {
        return true;
    }

    public boolean registerClient() {
        return true;
    }

    public boolean unregisterClient() {
        return true;
    }

    public final boolean valueOf() {
        return this.afInfoLog;
    }

    public final AFa1pSDK values(String str, Object obj) {
        synchronized (this.AFKeystoreWrapper) {
            this.AFKeystoreWrapper.put(str, obj);
        }
        return this;
    }

    public abstract AFf1ySDK values();

    public AFa1pSDK(String str, String str2, Boolean bool) {
        this.AFKeystoreWrapper = new HashMap();
        this.f7693e = str;
        this.unregisterClient = str2;
        this.afInfoLog = bool != null ? bool.booleanValue() : true;
    }

    @NonNull
    public static String valueOf(String str) {
        String AFLogger = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().valueOf().AFLogger();
        return AFLogger != null ? Uri.parse(str).buildUpon().appendQueryParameter(AppsFlyerProperties.CHANNEL, AFLogger).build().toString() : str;
    }

    public final AFa1pSDK AFInAppEventType(Map<String, ?> map) {
        synchronized (map) {
            this.AFKeystoreWrapper.putAll(map);
        }
        return this;
    }

    public final Map<String, Object> AFInAppEventType() {
        return this.AFKeystoreWrapper;
    }

    public final AFa1pSDK AFKeystoreWrapper(byte[] bArr) {
        this.f7694i = bArr;
        return this;
    }

    public final byte[] AFKeystoreWrapper() {
        return this.f7694i;
    }

    public static boolean AFKeystoreWrapper(double d5) {
        if (d5 < 0.0d || d5 >= 1.0d) {
            return false;
        }
        if (d5 == 0.0d) {
            return true;
        }
        int i10 = (int) (1.0d / d5);
        int i11 = i10 + 1;
        if (i11 > 0) {
            return ((int) ((Math.random() * ((double) (i11 - 1))) + 1.0d)) != i10;
        }
        throw new IllegalArgumentException("Unsupported max value");
    }
}
