package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class AFf1lSDK extends AFf1qSDK<Map<String, String>> {
    public AFa1ySDK AFLogger;
    private final boolean afInfoLog;
    private final UUID afVerboseLog;
    private String force;

    /* renamed from: i, reason: collision with root package name */
    private final AFe1rSDK f7757i;

    /* renamed from: v, reason: collision with root package name */
    private String f7758v;

    /* renamed from: w, reason: collision with root package name */
    private String f7759w;

    /* loaded from: classes.dex */
    public interface AFa1ySDK {
        void AFInAppEventType(String str);

        void AFKeystoreWrapper(Map<String, String> map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1lSDK(@NonNull AFd1fSDK aFd1fSDK, @NonNull UUID uuid, @NonNull Uri uri) {
        super(AFf1ySDK.ONELINK, new AFf1ySDK[]{AFf1ySDK.RC_CDN}, aFd1fSDK, uuid.toString());
        boolean z10 = false;
        this.f7757i = aFd1fSDK.values();
        this.afVerboseLog = uuid;
        try {
            if (!AFc1vSDK.valueOf(uri.getHost()) && !AFc1vSDK.valueOf(uri.getPath())) {
                try {
                    Object[] objArr = {uri, aFd1fSDK.afDebugLog()};
                    Map<Integer, Object> map = AFc1iSDK.afDebugLog;
                    Object obj = map.get(-666463964);
                    if (obj == null) {
                        obj = ((Class) AFc1iSDK.AFInAppEventParameterName(Drawable.resolveOpacity(0, 0), (char) (47215 - TextUtils.lastIndexOf("", '0', 0, 0)), 35 - TextUtils.indexOf((CharSequence) "", '0', 0))).getDeclaredConstructor(Uri.class, AFc1tSDK.class);
                        map.put(-666463964, obj);
                    }
                    Object newInstance = ((Constructor) obj).newInstance(objArr);
                    try {
                        Object obj2 = map.get(1694236656);
                        if (obj2 == null) {
                            obj2 = ((Class) AFc1iSDK.AFInAppEventParameterName(ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 47216), 36 - Color.green(0))).getMethod("valueOf", null);
                            map.put(1694236656, obj2);
                        }
                        Object invoke = ((Method) obj2).invoke(newInstance, null);
                        try {
                            Object obj3 = map.get(1188407966);
                            if (obj3 == null) {
                                obj3 = ((Class) AFc1iSDK.AFInAppEventParameterName((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 36, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 51 - View.resolveSize(0, 0))).getMethod("AFKeystoreWrapper", null);
                                map.put(1188407966, obj3);
                            }
                            boolean booleanValue = ((Boolean) ((Method) obj3).invoke(invoke, null)).booleanValue();
                            try {
                                Object obj4 = map.get(1807258970);
                                if (obj4 == null) {
                                    obj4 = ((Class) AFc1iSDK.AFInAppEventParameterName(36 - TextUtils.indexOf("", "", 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 51 - (ViewConfiguration.getTouchSlop() >> 8))).getMethod("valueOf", null);
                                    map.put(1807258970, obj4);
                                }
                                z10 = ((Boolean) ((Method) obj4).invoke(invoke, null)).booleanValue();
                                String[] split = uri.getPath().split("/");
                                if (booleanValue && split.length == 3) {
                                    this.f7758v = split[1];
                                    this.f7759w = split[2];
                                    this.force = uri.toString();
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            Throwable cause2 = th3.getCause();
                            if (cause2 != null) {
                                throw cause2;
                            }
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        Throwable cause3 = th4.getCause();
                        if (cause3 != null) {
                            throw cause3;
                        }
                        throw th4;
                    }
                } catch (Throwable th5) {
                    Throwable cause4 = th5.getCause();
                    if (cause4 != null) {
                        throw cause4;
                    }
                    throw th5;
                }
            }
        } catch (Exception e10) {
            AFLogger.afErrorLogForExcManagerOnly("OneLinkValidator: reflection init failed", e10);
        }
        this.afInfoLog = z10;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final void AFInAppEventType() {
        ResponseNetwork responseNetwork;
        super.AFInAppEventType();
        AFa1ySDK aFa1ySDK = this.AFLogger;
        if (aFa1ySDK != null) {
            if (this.values == AFe1fSDK.SUCCESS && (responseNetwork = ((AFf1qSDK) this).f7765d) != null) {
                aFa1ySDK.AFKeystoreWrapper((Map) responseNetwork.getBody());
                return;
            }
            Throwable d5 = d();
            String str = "Can't get OneLink data";
            if (d5 instanceof ParsingException) {
                if (((ParsingException) d5).getRawResponse().isSuccessful()) {
                    aFa1ySDK.AFInAppEventType("Can't parse one link data");
                    return;
                }
                String str2 = this.force;
                if (str2 != null) {
                    str = str2;
                }
                aFa1ySDK.AFInAppEventType(str);
                return;
            }
            String str3 = this.force;
            if (str3 != null) {
                str = str3;
            }
            aFa1ySDK.AFInAppEventType(str);
        }
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AFe1uSDK<Map<String, String>> AFKeystoreWrapper(@NonNull String str) {
        return this.f7757i.AFInAppEventParameterName(this.f7758v, this.f7759w, this.afVerboseLog, str);
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean a_() {
        return false;
    }

    public final boolean afInfoLog() {
        return this.afInfoLog;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AppsFlyerRequestListener e() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean force() {
        return false;
    }

    public final boolean v() {
        if (!TextUtils.isEmpty(this.f7758v) && !TextUtils.isEmpty(this.f7759w) && !this.f7758v.equals("app")) {
            return true;
        }
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return 3000L;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }
}
