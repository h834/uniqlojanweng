package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public final class AFe1bSDK {

    /* renamed from: e, reason: collision with root package name */
    private static AFe1kSDK f7725e;

    @NotNull
    private final AFd1sSDK AFKeystoreWrapper;

    @NotNull
    private final yr.d unregisterClient;

    @NotNull
    private final AFd1pSDK valueOf;

    @NotNull
    public final yr.d values;

    @NotNull
    public static final AFa1ySDK AFa1ySDK = new AFa1ySDK(null);

    @NotNull
    public static String AFInAppEventParameterName = "https://%scdn-%ssettings.%s/android/v1/%s/settings";

    @NotNull
    public static String AFInAppEventType = "https://%scdn-%stestsettings.%s/android/v1/%s/settings";

    @NotNull
    private static final List<String> registerClient = zr.p.e("googleplay", "playstore", "googleplaystore");

    @Metadata
    /* renamed from: com.appsflyer.internal.AFe1bSDK$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends ms.j implements Function0<String> {
        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String packageName = AFe1bSDK.this.AFKeystoreWrapper.valueOf.AFKeystoreWrapper.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "");
            return AFe1bSDK.values(packageName, AFe1bSDK.AFInAppEventParameterName(AFe1bSDK.this));
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFe1bSDK$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends ms.j implements Function0<String> {
        public AnonymousClass5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            boolean z10;
            String AFInAppEventType = AFb1rSDK.AFInAppEventType(AFe1bSDK.this.valueOf, AFe1bSDK.this.AFKeystoreWrapper.AFLogger());
            if (AFInAppEventType != null && !kotlin.text.n.k(AFInAppEventType)) {
                z10 = false;
            } else {
                z10 = true;
            }
            String str = "";
            if (!z10) {
                String obj = r.S(AFInAppEventType).toString();
                List<String> values = AFa1ySDK.values();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "");
                String lowerCase = obj.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                if (!values.contains(lowerCase)) {
                    AFInAppEventType = "-".concat(obj);
                } else {
                    String format = String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{obj}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "");
                    AFLogger.afWarnLog(format);
                    AFInAppEventType = "";
                }
            }
            if (AFInAppEventType != null) {
                str = AFInAppEventType;
            }
            return r.S(str).toString();
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] valueOf;

        static {
            int[] iArr = new int[AFe1cSDK.values().length];
            iArr[AFe1cSDK.DEFAULT.ordinal()] = 1;
            iArr[AFe1cSDK.API.ordinal()] = 2;
            iArr[AFe1cSDK.RC.ordinal()] = 3;
            valueOf = iArr;
        }
    }

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1ySDK {
        private AFa1ySDK() {
        }

        public /* synthetic */ AFa1ySDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void AFInAppEventType(AFe1kSDK aFe1kSDK) {
            AFe1bSDK.f7725e = aFe1kSDK;
        }

        @NotNull
        public static List<String> values() {
            return AFe1bSDK.registerClient;
        }
    }

    public AFe1bSDK(@NotNull AFd1sSDK aFd1sSDK, @NotNull AFd1pSDK aFd1pSDK) {
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        this.AFKeystoreWrapper = aFd1sSDK;
        this.valueOf = aFd1pSDK;
        this.unregisterClient = yr.e.a(new AnonymousClass5());
        this.values = yr.e.a(new AnonymousClass2());
    }

    public static final /* synthetic */ String AFInAppEventParameterName(AFe1bSDK aFe1bSDK) {
        return (String) aFe1bSDK.unregisterClient.getValue();
    }

    public static final void valueOf(AFe1kSDK aFe1kSDK) {
        AFa1ySDK.AFInAppEventType(aFe1kSDK);
    }

    public static final /* synthetic */ String values(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(str2);
        String obj = sb3.toString();
        Intrinsics.checkNotNullParameter(obj, "");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = obj.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "");
        String encodeToString = Base64.encodeToString(digest, 2);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "");
        String lowerCase = encodeToString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String substring = new Regex("[^\\w]+").replace(lowerCase, "").substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(substring, "");
        sb2.append(substring);
        sb2.append('-');
        return sb2.toString();
    }

    @NotNull
    public final String AFInAppEventType() {
        AFe1cSDK aFe1cSDK;
        if (valueOf()) {
            aFe1cSDK = AFe1cSDK.DEFAULT;
        } else {
            aFe1cSDK = AFe1cSDK.API;
        }
        int i10 = AFa1tSDK.valueOf[aFe1cSDK.ordinal()];
        if (i10 == 1) {
            return "appsflyersdk.com";
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        AFe1kSDK aFe1kSDK = f7725e;
        String str = aFe1kSDK != null ? aFe1kSDK.values : null;
        return str == null ? "" : str;
    }

    @NotNull
    public final String AFKeystoreWrapper() {
        AFe1cSDK aFe1cSDK;
        if (valueOf()) {
            aFe1cSDK = AFe1cSDK.DEFAULT;
        } else {
            aFe1cSDK = AFe1cSDK.API;
        }
        int i10 = AFa1tSDK.valueOf[aFe1cSDK.ordinal()];
        if (i10 == 1) {
            return (String) this.values.getValue();
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        AFe1kSDK aFe1kSDK = f7725e;
        String str = aFe1kSDK != null ? aFe1kSDK.AFInAppEventType : null;
        return str == null ? "" : str;
    }

    public static boolean valueOf() {
        return f7725e == null;
    }
}
