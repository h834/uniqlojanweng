package com.appsflyer.internal;

import com.facebook.stetho.websocket.CloseCodes;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFc1sSDK {
    public static final int AFInAppEventParameterName(@NotNull String str) {
        int i10;
        int i11;
        String str2;
        Integer f10;
        String str3;
        Integer f11;
        String str4;
        Integer f12;
        Intrinsics.checkNotNullParameter(str, "");
        kotlin.text.c b9 = new Regex("(\\d+).(\\d+).(\\d+).*").b(str);
        if (b9 != null) {
            c.a aVar = b9.f21836b;
            MatchGroup h = aVar.h(1);
            int i12 = 0;
            if (h != null && (str4 = h.f21821a) != null && (f12 = kotlin.text.m.f(str4)) != null) {
                i10 = f12.intValue();
            } else {
                i10 = 0;
            }
            int i13 = i10 * 1000000;
            MatchGroup h10 = aVar.h(2);
            if (h10 != null && (str3 = h10.f21821a) != null && (f11 = kotlin.text.m.f(str3)) != null) {
                i11 = f11.intValue();
            } else {
                i11 = 0;
            }
            int i14 = (i11 * CloseCodes.NORMAL_CLOSURE) + i13;
            MatchGroup h11 = aVar.h(3);
            if (h11 != null && (str2 = h11.f21821a) != null && (f10 = kotlin.text.m.f(str2)) != null) {
                i12 = f10.intValue();
            }
            return i14 + i12;
        }
        return -1;
    }
}
