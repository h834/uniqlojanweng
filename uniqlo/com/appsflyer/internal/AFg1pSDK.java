package com.appsflyer.internal;

import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerProperties;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.k0;

/* loaded from: classes.dex */
public final class AFg1pSDK implements AFg1uSDK {

    @NotNull
    private final AFg1oSDK AFInAppEventParameterName;

    @NotNull
    private final AppsFlyerProperties AFKeystoreWrapper;

    @NotNull
    private final AFd1oSDK values;

    public AFg1pSDK(@NotNull AFg1oSDK aFg1oSDK, @NotNull AFd1oSDK aFd1oSDK, @NotNull AppsFlyerProperties appsFlyerProperties) {
        Intrinsics.checkNotNullParameter(aFg1oSDK, "");
        Intrinsics.checkNotNullParameter(aFd1oSDK, "");
        Intrinsics.checkNotNullParameter(appsFlyerProperties, "");
        this.AFInAppEventParameterName = aFg1oSDK;
        this.values = aFd1oSDK;
        this.AFKeystoreWrapper = appsFlyerProperties;
    }

    @Override // com.appsflyer.internal.AFg1uSDK
    public final void valueOf(@NotNull Map<String, Object> map, @NotNull AFf1ySDK aFf1ySDK) {
        boolean z10;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFf1ySDK, "");
        AFg1nSDK valueOf = this.AFInAppEventParameterName.valueOf();
        AppsFlyerConsent appsFlyerConsent = this.values.f7721e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (appsFlyerConsent != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("gdpr_applies", Boolean.valueOf(appsFlyerConsent.isUserSubjectToGDPR()));
            Boolean hasConsentForDataUsage = appsFlyerConsent.getHasConsentForDataUsage();
            if (hasConsentForDataUsage != null) {
                linkedHashMap2.put("ad_user_data_enabled", Boolean.valueOf(hasConsentForDataUsage.booleanValue()));
            }
            Boolean hasConsentForAdsPersonalization = appsFlyerConsent.getHasConsentForAdsPersonalization();
            if (hasConsentForAdsPersonalization != null) {
                linkedHashMap2.put("ad_personalization_enabled", Boolean.valueOf(hasConsentForAdsPersonalization.booleanValue()));
            }
            linkedHashMap.put("manual", linkedHashMap2);
        }
        boolean z11 = false;
        if (valueOf != null) {
            if (appsFlyerConsent != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("policy_version", Integer.valueOf(valueOf.valueOf));
            linkedHashMap3.put("cmp_sdk_id", Integer.valueOf(valueOf.AFKeystoreWrapper));
            linkedHashMap3.put("cmp_sdk_version", Integer.valueOf(valueOf.AFInAppEventType));
            if (z10) {
                linkedHashMap3.put("gdpr_applies", -1);
                linkedHashMap3.put("tcstring", "");
            } else {
                linkedHashMap3.put("gdpr_applies", Integer.valueOf(valueOf.values));
                linkedHashMap3.put("tcstring", valueOf.AFInAppEventParameterName);
            }
            linkedHashMap.put("tcf", linkedHashMap3);
        }
        if (!linkedHashMap.isEmpty()) {
            map.put("consent_data", linkedHashMap);
        }
        if (aFf1ySDK == AFf1ySDK.CONVERSION) {
            z11 = true;
        }
        if (z11 && this.AFKeystoreWrapper.getString(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION) != null) {
            Map<String, Object> AFKeystoreWrapper = AFb1rSDK.AFKeystoreWrapper(map);
            Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
            AFKeystoreWrapper.put("api", k0.b(new Pair(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, this.AFKeystoreWrapper.getString(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION))));
        }
    }
}
