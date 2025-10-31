package com.appsflyer.internal;

import com.android.billingclient.BuildConfig;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* loaded from: classes.dex */
public final class AFj1tSDK implements AFj1ySDK {
    @Override // com.appsflyer.internal.AFj1ySDK
    @NotNull
    public final String AFInAppEventType() {
        Object a10;
        Object obj;
        try {
            h.a aVar = yr.h.f37737b;
            Field declaredField = BuildConfig.class.getDeclaredField("VERSION_NAME");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            a10 = yr.i.a(th2);
        }
        if (obj != null) {
            a10 = (String) obj;
            if (a10 instanceof h.b) {
                a10 = "";
            }
            return (String) a10;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
