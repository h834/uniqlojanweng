package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* loaded from: classes.dex */
public final class AFf1bSDK {
    private static /* synthetic */ boolean AFInAppEventType(AFf1bSDK aFf1bSDK, String str) {
        return AFInAppEventType(str, TimeUnit.HOURS, 1L);
    }

    public final boolean AFKeystoreWrapper(String str) {
        return AFInAppEventType(this, str);
    }

    private static boolean AFInAppEventType(String str, @NotNull TimeUnit timeUnit, long j10) {
        Long g4;
        Object a10;
        Intrinsics.checkNotNullParameter(timeUnit, "");
        if (str != null && (g4 = kotlin.text.m.g(str)) != null) {
            try {
                h.a aVar = yr.h.f37737b;
                a10 = Boolean.valueOf(Math.abs(g4.longValue() - TimeUnit.MILLISECONDS.toSeconds(AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().AFLogger().AFInAppEventType())) < timeUnit.toSeconds(1L));
            } catch (Throwable th2) {
                h.a aVar2 = yr.h.f37737b;
                a10 = yr.i.a(th2);
            }
            Throwable a11 = yr.h.a(a10);
            if (a11 != null) {
                StringBuilder sb2 = new StringBuilder("Could not convert ");
                sb2.append(str);
                sb2.append(" to TS");
                AFLogger.afErrorLog(sb2.toString(), a11);
            }
            if (a10 instanceof h.b) {
                a10 = null;
            }
            Boolean bool = (Boolean) a10;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }
}
