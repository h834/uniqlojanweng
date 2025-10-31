package com.appsflyer.internal;

import com.facebook.stetho.websocket.CloseCodes;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFe1ySDK {
    public static final Pair<Integer, Integer> AFInAppEventParameterName(@NotNull String str) {
        Integer num;
        Integer num2;
        Integer num3;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "");
        kotlin.text.c b9 = new Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").b(str);
        if (b9 != null) {
            c.a aVar = b9.f21836b;
            MatchGroup h = aVar.h(1);
            if (h != null && (str4 = h.f21821a) != null) {
                num = kotlin.text.m.f(str4);
            } else {
                num = null;
            }
            MatchGroup h10 = aVar.h(3);
            if (h10 != null && (str3 = h10.f21821a) != null) {
                num2 = kotlin.text.m.f(str3);
            } else {
                num2 = null;
            }
            MatchGroup h11 = aVar.h(4);
            if (h11 != null && (str2 = h11.f21821a) != null) {
                num3 = kotlin.text.m.f(str2);
            } else {
                num3 = null;
            }
            if (num != null) {
                return new Pair<>(Integer.valueOf(num.intValue() * 1000000), Integer.valueOf(((num.intValue() + 1) * 1000000) - 1));
            }
            if (num2 != null && num3 != null) {
                return new Pair<>(Integer.valueOf((num3.intValue() * CloseCodes.NORMAL_CLOSURE) + (num2.intValue() * 1000000)), Integer.valueOf((((num3.intValue() + 1) * CloseCodes.NORMAL_CLOSURE) + (num2.intValue() * 1000000)) - 1));
            }
        }
        return null;
    }

    public static final Pair<Integer, Integer> AFKeystoreWrapper(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(str, "");
        kotlin.text.c b9 = new Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").b(str);
        if (b9 != null) {
            c.a aVar = b9.f21836b;
            MatchGroup h = aVar.h(1);
            Integer f10 = (h == null || (str7 = h.f21821a) == null) ? null : kotlin.text.m.f(str7);
            MatchGroup h10 = aVar.h(2);
            Integer f11 = (h10 == null || (str6 = h10.f21821a) == null) ? null : kotlin.text.m.f(str6);
            MatchGroup h11 = aVar.h(3);
            Integer f12 = (h11 == null || (str5 = h11.f21821a) == null) ? null : kotlin.text.m.f(str5);
            MatchGroup h12 = aVar.h(4);
            Integer f13 = (h12 == null || (str4 = h12.f21821a) == null) ? null : kotlin.text.m.f(str4);
            MatchGroup h13 = aVar.h(5);
            Integer f14 = (h13 == null || (str3 = h13.f21821a) == null) ? null : kotlin.text.m.f(str3);
            MatchGroup h14 = aVar.h(6);
            Integer f15 = (h14 == null || (str2 = h14.f21821a) == null) ? null : kotlin.text.m.f(str2);
            if (AFKeystoreWrapper(f10, f11, f12, f13, f14, f15)) {
                Intrinsics.c(f10);
                int intValue = f10.intValue() * 1000000;
                Intrinsics.c(f11);
                int intValue2 = (f11.intValue() * CloseCodes.NORMAL_CLOSURE) + intValue;
                Intrinsics.c(f12);
                Integer valueOf = Integer.valueOf(f12.intValue() + intValue2);
                Intrinsics.c(f13);
                int intValue3 = f13.intValue() * 1000000;
                Intrinsics.c(f14);
                int intValue4 = (f14.intValue() * CloseCodes.NORMAL_CLOSURE) + intValue3;
                Intrinsics.c(f15);
                return new Pair<>(valueOf, Integer.valueOf(f15.intValue() + intValue4));
            }
        }
        return null;
    }

    public static final String valueOf(String str, String str2) {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "");
        String str3 = "";
        for (byte b9 : digest) {
            StringBuilder o10 = a0.a.o(str3);
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "");
            o10.append(format);
            str3 = o10.toString();
        }
        return str3;
    }

    private static boolean AFKeystoreWrapper(@NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "");
        return !zr.m.g(null, objArr);
    }
}
