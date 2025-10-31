package com.appsflyer.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFa1rSDK;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFc1bSDK implements AFc1fSDK {

    @NotNull
    private final AFd1nSDK AFInAppEventParameterName;
    Map<String, Object> AFKeystoreWrapper;
    private boolean values;

    public AFc1bSDK(@NotNull AFd1nSDK aFd1nSDK) {
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        this.AFInAppEventParameterName = aFd1nSDK;
    }

    private boolean AFKeystoreWrapper() {
        return this.values;
    }

    @Override // com.appsflyer.internal.AFc1fSDK
    public final void AFInAppEventParameterName(boolean z10) {
        this.values = z10;
    }

    @Override // com.appsflyer.internal.AFc1fSDK
    public final Map<String, Object> AFInAppEventType() {
        return this.AFKeystoreWrapper;
    }

    @Override // com.appsflyer.internal.AFc1fSDK
    public final boolean values() {
        boolean z10;
        if (AFKeystoreWrapper()) {
            Map<String, Object> map = this.AFKeystoreWrapper;
            if (map != null && !map.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // com.appsflyer.internal.AFc1fSDK
    public final void AFInAppEventParameterName() {
        Context context;
        if (AFKeystoreWrapper() && (context = this.AFInAppEventParameterName.AFKeystoreWrapper) != null) {
            this.AFKeystoreWrapper = new LinkedHashMap();
            AFa1zSDK aFa1zSDK = new AFa1zSDK(System.currentTimeMillis());
            try {
                Class.forName("com.facebook.FacebookSdk").getMethod("sdkInitialize", Context.class).invoke(null, context);
                Class<?> cls = Class.forName("com.facebook.applinks.AppLinkData");
                Class<?> cls2 = Class.forName("com.facebook.applinks.AppLinkData$CompletionHandler");
                Method method = cls.getMethod("fetchDeferredAppLinkData", Context.class, String.class, cls2);
                Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.appsflyer.internal.AFa1rSDK.4
                    private /* synthetic */ AFa1ySDK AFInAppEventType;
                    private /* synthetic */ Class valueOf;

                    public AnonymousClass4(Class cls3, AFa1ySDK aFa1zSDK2) {
                        r1 = cls3;
                        r2 = aFa1zSDK2;
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method2, Object[] objArr) {
                        String str;
                        String str2;
                        String str3;
                        Bundle bundle;
                        if (method2.getName().equals("onDeferredAppLinkDataFetched")) {
                            Object obj2 = objArr[0];
                            if (obj2 != null) {
                                Bundle bundle2 = (Bundle) Bundle.class.cast(r1.getMethod("getArgumentBundle", new Class[0]).invoke(r1.cast(obj2), new Object[0]));
                                if (bundle2 != null) {
                                    str2 = bundle2.getString("com.facebook.platform.APPLINK_NATIVE_URL");
                                    str3 = bundle2.getString("target_url");
                                    Bundle bundle3 = bundle2.getBundle("extras");
                                    if (bundle3 != null && (bundle = bundle3.getBundle("deeplink_context")) != null) {
                                        str = bundle.getString("promo_code");
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                    str2 = null;
                                    str3 = null;
                                }
                                AFa1ySDK aFa1ySDK = r2;
                                if (aFa1ySDK != null) {
                                    aFa1ySDK.values(str2, str3, str);
                                }
                            } else {
                                AFa1ySDK aFa1ySDK2 = r2;
                                if (aFa1ySDK2 != null) {
                                    aFa1ySDK2.values(null, null, null);
                                }
                            }
                            return null;
                        }
                        AFa1ySDK aFa1ySDK3 = r2;
                        if (aFa1ySDK3 != null) {
                            aFa1ySDK3.values("onDeferredAppLinkDataFetched invocation failed");
                        }
                        return null;
                    }
                });
                String string = context.getString(context.getResources().getIdentifier("facebook_app_id", "string", context.getPackageName()));
                if (TextUtils.isEmpty(string)) {
                    aFa1zSDK2.values("Facebook app id not defined in resources");
                } else {
                    method.invoke(null, context, string, newProxyInstance);
                }
            } catch (ClassNotFoundException e10) {
                AFLogger.afErrorLogForExcManagerOnly("FB class missing error", e10);
                aFa1zSDK2.values(e10.toString());
            } catch (IllegalAccessException e11) {
                AFLogger.afErrorLogForExcManagerOnly("FB illegal access", e11);
                aFa1zSDK2.values(e11.toString());
            } catch (NoSuchMethodException e12) {
                AFLogger.afErrorLogForExcManagerOnly("FB method missing error", e12);
                aFa1zSDK2.values(e12.toString());
            } catch (InvocationTargetException e13) {
                AFLogger.afErrorLogForExcManagerOnly("FB invocation error", e13);
                aFa1zSDK2.values(e13.toString());
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class AFa1zSDK implements AFa1rSDK.AFa1ySDK {
        private /* synthetic */ long AFInAppEventParameterName;

        public AFa1zSDK(long j10) {
            this.AFInAppEventParameterName = j10;
        }

        @Override // com.appsflyer.internal.AFa1rSDK.AFa1ySDK
        public final void values(String str, String str2, String str3) {
            Map<String, Object> map;
            if (str != null) {
                AFLogger.afInfoLog("Facebook Deferred AppLink data received: ".concat(str));
                Map<String, Object> map2 = AFc1bSDK.this.AFKeystoreWrapper;
                if (map2 != null) {
                    map2.put("link", str);
                }
                if (str2 != null && (map = AFc1bSDK.this.AFKeystoreWrapper) != null) {
                    map.put("target_url", str2);
                }
                if (str3 != null) {
                    AFc1bSDK aFc1bSDK = AFc1bSDK.this;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("promo_code", str3);
                    linkedHashMap.put("deeplink_context", linkedHashMap2);
                    Map<String, Object> map3 = aFc1bSDK.AFKeystoreWrapper;
                    if (map3 != null) {
                        map3.put("extras", linkedHashMap);
                    }
                }
            } else {
                Map<String, Object> map4 = AFc1bSDK.this.AFKeystoreWrapper;
                if (map4 != null) {
                    map4.put("link", "");
                }
            }
            String valueOf = String.valueOf(System.currentTimeMillis() - this.AFInAppEventParameterName);
            Map<String, Object> map5 = AFc1bSDK.this.AFKeystoreWrapper;
            if (map5 != null) {
                map5.put("ttr", valueOf);
            }
        }

        @Override // com.appsflyer.internal.AFa1rSDK.AFa1ySDK
        public final void values(String str) {
            Map<String, Object> map = AFc1bSDK.this.AFKeystoreWrapper;
            if (map != null) {
                map.put("error", str);
            }
        }
    }
}
