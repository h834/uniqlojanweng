package com.fastretailing.data.remoteconfig.entity;

import a0.a;
import a0.f;
import ag.x;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteConfigEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class RemoteConfigEntity {
    private final boolean appLinksForPdpEnable;
    private final boolean balloonToolTipHomeEnabled;
    private final boolean balloonToolTipMembershipEnabled;
    private final boolean balloonToolTipNavigationEnabled;
    private final boolean balloonToolTipWishlistEnabled;
    private final boolean cartBadgeEnabled;

    @NotNull
    private final String cartIqBubbleText;

    @NotNull
    private final String checkoutIqBubbleText;
    private final boolean couponPromotionEnabled;
    private final boolean enableConditionalAppSessionIdSaving;
    private final boolean extendSession;

    @NotNull
    private final String externalAppUrl;

    @NotNull
    private final String externalBankUrls;
    private final boolean fisRecommendEnabled;
    private final boolean floormap_enabled;
    private final String floormap_enabled_stores;
    private final int forceUpdateAppVersionCode;

    @NotNull
    private final String forceUpdatePlaystoreUrl;

    @NotNull
    private final String forceUpdateText;
    private final boolean hideCouponRedeemButton;
    private final boolean hideWishlistPriceInfo;
    private final boolean iqChatBubbleEnabled;
    private final boolean iqIconEnabled;
    private final boolean isCategoryMenuEnabled;
    private final boolean isMaintenanceMode;
    private final boolean isPdpMySizeAssistEnabled;
    private final boolean isPdpSizeChartEnabled;

    @NotNull
    private final String l2IqBubbleText;
    private final boolean l3BannerEnabled;

    @NotNull
    private final String l3IqBubbleText;

    @NotNull
    private final String l4IqBubbleText;

    @NotNull
    private final String loginIqBubbleText;
    private final int maintenanceDisabledAppVersion;

    @NotNull
    private final String maintenanceText;

    @NotNull
    private final String maintenanceUrl;
    private final boolean mySizeAssistTooltipEnabled;

    @NotNull
    private final String newAccountCompleteUrl;
    private final boolean nextModelEnabled;

    @NotNull
    private final String orderDetailIqBubbleText;
    private final boolean pdpBisFeatureEnable;
    private final boolean pdpOrderAndPickEnable;
    private final boolean pdpShowProductIdAtBottomOnImage;
    private final boolean pdpVideoEnabled;
    private final boolean personalizedForYouEnabled;
    private final boolean personalizedStorePageEnabled;

    @NotNull
    private final String productImageRatioKey;
    private final int recommendMaxStoreNumber;
    private final int stalenessDaysForFlexibleUpdate;

    @NotNull
    private final String storeInformationPromotionBannerCampaignName;

    @NotNull
    private final String storeInformationPromotionBannerCampaignUrl;

    @NotNull
    private final String storeInformationPromotionBannerEnabledStoreId;

    @NotNull
    private final String storeInformationPromotionBannerImageUrl;
    private final boolean storeInformationPromotionBannerOnBanner;
    private final boolean storeModeEnabled;

    @NotNull
    private final String storeModeMaintenanceMessage;
    private final int storeReviewEnableAppVersion;
    private final int typeaheadCategoriesLimit;
    private final int typeaheadFeaturesLimit;
    private final int typeaheadKeywordsLimit;

    @NotNull
    private final String vpRoomRestrictionMessageText;

    public RemoteConfigEntity(int i10, @NotNull String forceUpdatePlaystoreUrl, @NotNull String forceUpdateText, boolean z10, @NotNull String maintenanceUrl, @NotNull String maintenanceText, @NotNull String newAccountCompleteUrl, int i11, int i12, boolean z11, boolean z12, int i13, int i14, boolean z13, boolean z14, @NotNull String storeModeMaintenanceMessage, boolean z15, boolean z16, boolean z17, int i15, int i16, int i17, boolean z18, boolean z19, @NotNull String l2IqBubbleText, @NotNull String l3IqBubbleText, @NotNull String l4IqBubbleText, @NotNull String cartIqBubbleText, @NotNull String loginIqBubbleText, @NotNull String checkoutIqBubbleText, @NotNull String orderDetailIqBubbleText, boolean z20, boolean z21, boolean z22, String str, @NotNull String storeInformationPromotionBannerEnabledStoreId, boolean z23, @NotNull String storeInformationPromotionBannerCampaignName, @NotNull String storeInformationPromotionBannerImageUrl, @NotNull String storeInformationPromotionBannerCampaignUrl, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, @NotNull String externalAppUrl, boolean z30, boolean z31, @NotNull String externalBankUrls, boolean z32, @NotNull String vpRoomRestrictionMessageText, boolean z33, @NotNull String productImageRatioKey, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38, boolean z39) {
        Intrinsics.checkNotNullParameter(forceUpdatePlaystoreUrl, "forceUpdatePlaystoreUrl");
        Intrinsics.checkNotNullParameter(forceUpdateText, "forceUpdateText");
        Intrinsics.checkNotNullParameter(maintenanceUrl, "maintenanceUrl");
        Intrinsics.checkNotNullParameter(maintenanceText, "maintenanceText");
        Intrinsics.checkNotNullParameter(newAccountCompleteUrl, "newAccountCompleteUrl");
        Intrinsics.checkNotNullParameter(storeModeMaintenanceMessage, "storeModeMaintenanceMessage");
        Intrinsics.checkNotNullParameter(l2IqBubbleText, "l2IqBubbleText");
        Intrinsics.checkNotNullParameter(l3IqBubbleText, "l3IqBubbleText");
        Intrinsics.checkNotNullParameter(l4IqBubbleText, "l4IqBubbleText");
        Intrinsics.checkNotNullParameter(cartIqBubbleText, "cartIqBubbleText");
        Intrinsics.checkNotNullParameter(loginIqBubbleText, "loginIqBubbleText");
        Intrinsics.checkNotNullParameter(checkoutIqBubbleText, "checkoutIqBubbleText");
        Intrinsics.checkNotNullParameter(orderDetailIqBubbleText, "orderDetailIqBubbleText");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerEnabledStoreId, "storeInformationPromotionBannerEnabledStoreId");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerCampaignName, "storeInformationPromotionBannerCampaignName");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerImageUrl, "storeInformationPromotionBannerImageUrl");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerCampaignUrl, "storeInformationPromotionBannerCampaignUrl");
        Intrinsics.checkNotNullParameter(externalAppUrl, "externalAppUrl");
        Intrinsics.checkNotNullParameter(externalBankUrls, "externalBankUrls");
        Intrinsics.checkNotNullParameter(vpRoomRestrictionMessageText, "vpRoomRestrictionMessageText");
        Intrinsics.checkNotNullParameter(productImageRatioKey, "productImageRatioKey");
        this.forceUpdateAppVersionCode = i10;
        this.forceUpdatePlaystoreUrl = forceUpdatePlaystoreUrl;
        this.forceUpdateText = forceUpdateText;
        this.isMaintenanceMode = z10;
        this.maintenanceUrl = maintenanceUrl;
        this.maintenanceText = maintenanceText;
        this.newAccountCompleteUrl = newAccountCompleteUrl;
        this.maintenanceDisabledAppVersion = i11;
        this.storeReviewEnableAppVersion = i12;
        this.pdpVideoEnabled = z11;
        this.pdpShowProductIdAtBottomOnImage = z12;
        this.recommendMaxStoreNumber = i13;
        this.stalenessDaysForFlexibleUpdate = i14;
        this.fisRecommendEnabled = z13;
        this.storeModeEnabled = z14;
        this.storeModeMaintenanceMessage = storeModeMaintenanceMessage;
        this.mySizeAssistTooltipEnabled = z15;
        this.l3BannerEnabled = z16;
        this.appLinksForPdpEnable = z17;
        this.typeaheadKeywordsLimit = i15;
        this.typeaheadCategoriesLimit = i16;
        this.typeaheadFeaturesLimit = i17;
        this.pdpOrderAndPickEnable = z18;
        this.extendSession = z19;
        this.l2IqBubbleText = l2IqBubbleText;
        this.l3IqBubbleText = l3IqBubbleText;
        this.l4IqBubbleText = l4IqBubbleText;
        this.cartIqBubbleText = cartIqBubbleText;
        this.loginIqBubbleText = loginIqBubbleText;
        this.checkoutIqBubbleText = checkoutIqBubbleText;
        this.orderDetailIqBubbleText = orderDetailIqBubbleText;
        this.iqIconEnabled = z20;
        this.iqChatBubbleEnabled = z21;
        this.floormap_enabled = z22;
        this.floormap_enabled_stores = str;
        this.storeInformationPromotionBannerEnabledStoreId = storeInformationPromotionBannerEnabledStoreId;
        this.storeInformationPromotionBannerOnBanner = z23;
        this.storeInformationPromotionBannerCampaignName = storeInformationPromotionBannerCampaignName;
        this.storeInformationPromotionBannerImageUrl = storeInformationPromotionBannerImageUrl;
        this.storeInformationPromotionBannerCampaignUrl = storeInformationPromotionBannerCampaignUrl;
        this.cartBadgeEnabled = z24;
        this.couponPromotionEnabled = z25;
        this.nextModelEnabled = z26;
        this.isCategoryMenuEnabled = z27;
        this.personalizedStorePageEnabled = z28;
        this.personalizedForYouEnabled = z29;
        this.externalAppUrl = externalAppUrl;
        this.enableConditionalAppSessionIdSaving = z30;
        this.isPdpSizeChartEnabled = z31;
        this.externalBankUrls = externalBankUrls;
        this.isPdpMySizeAssistEnabled = z32;
        this.vpRoomRestrictionMessageText = vpRoomRestrictionMessageText;
        this.hideWishlistPriceInfo = z33;
        this.productImageRatioKey = productImageRatioKey;
        this.pdpBisFeatureEnable = z34;
        this.hideCouponRedeemButton = z35;
        this.balloonToolTipHomeEnabled = z36;
        this.balloonToolTipNavigationEnabled = z37;
        this.balloonToolTipMembershipEnabled = z38;
        this.balloonToolTipWishlistEnabled = z39;
    }

    public final int component1() {
        return this.forceUpdateAppVersionCode;
    }

    public final boolean component10() {
        return this.pdpVideoEnabled;
    }

    public final boolean component11() {
        return this.pdpShowProductIdAtBottomOnImage;
    }

    public final int component12() {
        return this.recommendMaxStoreNumber;
    }

    public final int component13() {
        return this.stalenessDaysForFlexibleUpdate;
    }

    public final boolean component14() {
        return this.fisRecommendEnabled;
    }

    public final boolean component15() {
        return this.storeModeEnabled;
    }

    @NotNull
    public final String component16() {
        return this.storeModeMaintenanceMessage;
    }

    public final boolean component17() {
        return this.mySizeAssistTooltipEnabled;
    }

    public final boolean component18() {
        return this.l3BannerEnabled;
    }

    public final boolean component19() {
        return this.appLinksForPdpEnable;
    }

    @NotNull
    public final String component2() {
        return this.forceUpdatePlaystoreUrl;
    }

    public final int component20() {
        return this.typeaheadKeywordsLimit;
    }

    public final int component21() {
        return this.typeaheadCategoriesLimit;
    }

    public final int component22() {
        return this.typeaheadFeaturesLimit;
    }

    public final boolean component23() {
        return this.pdpOrderAndPickEnable;
    }

    public final boolean component24() {
        return this.extendSession;
    }

    @NotNull
    public final String component25() {
        return this.l2IqBubbleText;
    }

    @NotNull
    public final String component26() {
        return this.l3IqBubbleText;
    }

    @NotNull
    public final String component27() {
        return this.l4IqBubbleText;
    }

    @NotNull
    public final String component28() {
        return this.cartIqBubbleText;
    }

    @NotNull
    public final String component29() {
        return this.loginIqBubbleText;
    }

    @NotNull
    public final String component3() {
        return this.forceUpdateText;
    }

    @NotNull
    public final String component30() {
        return this.checkoutIqBubbleText;
    }

    @NotNull
    public final String component31() {
        return this.orderDetailIqBubbleText;
    }

    public final boolean component32() {
        return this.iqIconEnabled;
    }

    public final boolean component33() {
        return this.iqChatBubbleEnabled;
    }

    public final boolean component34() {
        return this.floormap_enabled;
    }

    public final String component35() {
        return this.floormap_enabled_stores;
    }

    @NotNull
    public final String component36() {
        return this.storeInformationPromotionBannerEnabledStoreId;
    }

    public final boolean component37() {
        return this.storeInformationPromotionBannerOnBanner;
    }

    @NotNull
    public final String component38() {
        return this.storeInformationPromotionBannerCampaignName;
    }

    @NotNull
    public final String component39() {
        return this.storeInformationPromotionBannerImageUrl;
    }

    public final boolean component4() {
        return this.isMaintenanceMode;
    }

    @NotNull
    public final String component40() {
        return this.storeInformationPromotionBannerCampaignUrl;
    }

    public final boolean component41() {
        return this.cartBadgeEnabled;
    }

    public final boolean component42() {
        return this.couponPromotionEnabled;
    }

    public final boolean component43() {
        return this.nextModelEnabled;
    }

    public final boolean component44() {
        return this.isCategoryMenuEnabled;
    }

    public final boolean component45() {
        return this.personalizedStorePageEnabled;
    }

    public final boolean component46() {
        return this.personalizedForYouEnabled;
    }

    @NotNull
    public final String component47() {
        return this.externalAppUrl;
    }

    public final boolean component48() {
        return this.enableConditionalAppSessionIdSaving;
    }

    public final boolean component49() {
        return this.isPdpSizeChartEnabled;
    }

    @NotNull
    public final String component5() {
        return this.maintenanceUrl;
    }

    @NotNull
    public final String component50() {
        return this.externalBankUrls;
    }

    public final boolean component51() {
        return this.isPdpMySizeAssistEnabled;
    }

    @NotNull
    public final String component52() {
        return this.vpRoomRestrictionMessageText;
    }

    public final boolean component53() {
        return this.hideWishlistPriceInfo;
    }

    @NotNull
    public final String component54() {
        return this.productImageRatioKey;
    }

    public final boolean component55() {
        return this.pdpBisFeatureEnable;
    }

    public final boolean component56() {
        return this.hideCouponRedeemButton;
    }

    public final boolean component57() {
        return this.balloonToolTipHomeEnabled;
    }

    public final boolean component58() {
        return this.balloonToolTipNavigationEnabled;
    }

    public final boolean component59() {
        return this.balloonToolTipMembershipEnabled;
    }

    @NotNull
    public final String component6() {
        return this.maintenanceText;
    }

    public final boolean component60() {
        return this.balloonToolTipWishlistEnabled;
    }

    @NotNull
    public final String component7() {
        return this.newAccountCompleteUrl;
    }

    public final int component8() {
        return this.maintenanceDisabledAppVersion;
    }

    public final int component9() {
        return this.storeReviewEnableAppVersion;
    }

    @NotNull
    public final RemoteConfigEntity copy(int i10, @NotNull String forceUpdatePlaystoreUrl, @NotNull String forceUpdateText, boolean z10, @NotNull String maintenanceUrl, @NotNull String maintenanceText, @NotNull String newAccountCompleteUrl, int i11, int i12, boolean z11, boolean z12, int i13, int i14, boolean z13, boolean z14, @NotNull String storeModeMaintenanceMessage, boolean z15, boolean z16, boolean z17, int i15, int i16, int i17, boolean z18, boolean z19, @NotNull String l2IqBubbleText, @NotNull String l3IqBubbleText, @NotNull String l4IqBubbleText, @NotNull String cartIqBubbleText, @NotNull String loginIqBubbleText, @NotNull String checkoutIqBubbleText, @NotNull String orderDetailIqBubbleText, boolean z20, boolean z21, boolean z22, String str, @NotNull String storeInformationPromotionBannerEnabledStoreId, boolean z23, @NotNull String storeInformationPromotionBannerCampaignName, @NotNull String storeInformationPromotionBannerImageUrl, @NotNull String storeInformationPromotionBannerCampaignUrl, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, @NotNull String externalAppUrl, boolean z30, boolean z31, @NotNull String externalBankUrls, boolean z32, @NotNull String vpRoomRestrictionMessageText, boolean z33, @NotNull String productImageRatioKey, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38, boolean z39) {
        Intrinsics.checkNotNullParameter(forceUpdatePlaystoreUrl, "forceUpdatePlaystoreUrl");
        Intrinsics.checkNotNullParameter(forceUpdateText, "forceUpdateText");
        Intrinsics.checkNotNullParameter(maintenanceUrl, "maintenanceUrl");
        Intrinsics.checkNotNullParameter(maintenanceText, "maintenanceText");
        Intrinsics.checkNotNullParameter(newAccountCompleteUrl, "newAccountCompleteUrl");
        Intrinsics.checkNotNullParameter(storeModeMaintenanceMessage, "storeModeMaintenanceMessage");
        Intrinsics.checkNotNullParameter(l2IqBubbleText, "l2IqBubbleText");
        Intrinsics.checkNotNullParameter(l3IqBubbleText, "l3IqBubbleText");
        Intrinsics.checkNotNullParameter(l4IqBubbleText, "l4IqBubbleText");
        Intrinsics.checkNotNullParameter(cartIqBubbleText, "cartIqBubbleText");
        Intrinsics.checkNotNullParameter(loginIqBubbleText, "loginIqBubbleText");
        Intrinsics.checkNotNullParameter(checkoutIqBubbleText, "checkoutIqBubbleText");
        Intrinsics.checkNotNullParameter(orderDetailIqBubbleText, "orderDetailIqBubbleText");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerEnabledStoreId, "storeInformationPromotionBannerEnabledStoreId");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerCampaignName, "storeInformationPromotionBannerCampaignName");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerImageUrl, "storeInformationPromotionBannerImageUrl");
        Intrinsics.checkNotNullParameter(storeInformationPromotionBannerCampaignUrl, "storeInformationPromotionBannerCampaignUrl");
        Intrinsics.checkNotNullParameter(externalAppUrl, "externalAppUrl");
        Intrinsics.checkNotNullParameter(externalBankUrls, "externalBankUrls");
        Intrinsics.checkNotNullParameter(vpRoomRestrictionMessageText, "vpRoomRestrictionMessageText");
        Intrinsics.checkNotNullParameter(productImageRatioKey, "productImageRatioKey");
        return new RemoteConfigEntity(i10, forceUpdatePlaystoreUrl, forceUpdateText, z10, maintenanceUrl, maintenanceText, newAccountCompleteUrl, i11, i12, z11, z12, i13, i14, z13, z14, storeModeMaintenanceMessage, z15, z16, z17, i15, i16, i17, z18, z19, l2IqBubbleText, l3IqBubbleText, l4IqBubbleText, cartIqBubbleText, loginIqBubbleText, checkoutIqBubbleText, orderDetailIqBubbleText, z20, z21, z22, str, storeInformationPromotionBannerEnabledStoreId, z23, storeInformationPromotionBannerCampaignName, storeInformationPromotionBannerImageUrl, storeInformationPromotionBannerCampaignUrl, z24, z25, z26, z27, z28, z29, externalAppUrl, z30, z31, externalBankUrls, z32, vpRoomRestrictionMessageText, z33, productImageRatioKey, z34, z35, z36, z37, z38, z39);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteConfigEntity)) {
            return false;
        }
        RemoteConfigEntity remoteConfigEntity = (RemoteConfigEntity) obj;
        if (this.forceUpdateAppVersionCode == remoteConfigEntity.forceUpdateAppVersionCode && Intrinsics.a(this.forceUpdatePlaystoreUrl, remoteConfigEntity.forceUpdatePlaystoreUrl) && Intrinsics.a(this.forceUpdateText, remoteConfigEntity.forceUpdateText) && this.isMaintenanceMode == remoteConfigEntity.isMaintenanceMode && Intrinsics.a(this.maintenanceUrl, remoteConfigEntity.maintenanceUrl) && Intrinsics.a(this.maintenanceText, remoteConfigEntity.maintenanceText) && Intrinsics.a(this.newAccountCompleteUrl, remoteConfigEntity.newAccountCompleteUrl) && this.maintenanceDisabledAppVersion == remoteConfigEntity.maintenanceDisabledAppVersion && this.storeReviewEnableAppVersion == remoteConfigEntity.storeReviewEnableAppVersion && this.pdpVideoEnabled == remoteConfigEntity.pdpVideoEnabled && this.pdpShowProductIdAtBottomOnImage == remoteConfigEntity.pdpShowProductIdAtBottomOnImage && this.recommendMaxStoreNumber == remoteConfigEntity.recommendMaxStoreNumber && this.stalenessDaysForFlexibleUpdate == remoteConfigEntity.stalenessDaysForFlexibleUpdate && this.fisRecommendEnabled == remoteConfigEntity.fisRecommendEnabled && this.storeModeEnabled == remoteConfigEntity.storeModeEnabled && Intrinsics.a(this.storeModeMaintenanceMessage, remoteConfigEntity.storeModeMaintenanceMessage) && this.mySizeAssistTooltipEnabled == remoteConfigEntity.mySizeAssistTooltipEnabled && this.l3BannerEnabled == remoteConfigEntity.l3BannerEnabled && this.appLinksForPdpEnable == remoteConfigEntity.appLinksForPdpEnable && this.typeaheadKeywordsLimit == remoteConfigEntity.typeaheadKeywordsLimit && this.typeaheadCategoriesLimit == remoteConfigEntity.typeaheadCategoriesLimit && this.typeaheadFeaturesLimit == remoteConfigEntity.typeaheadFeaturesLimit && this.pdpOrderAndPickEnable == remoteConfigEntity.pdpOrderAndPickEnable && this.extendSession == remoteConfigEntity.extendSession && Intrinsics.a(this.l2IqBubbleText, remoteConfigEntity.l2IqBubbleText) && Intrinsics.a(this.l3IqBubbleText, remoteConfigEntity.l3IqBubbleText) && Intrinsics.a(this.l4IqBubbleText, remoteConfigEntity.l4IqBubbleText) && Intrinsics.a(this.cartIqBubbleText, remoteConfigEntity.cartIqBubbleText) && Intrinsics.a(this.loginIqBubbleText, remoteConfigEntity.loginIqBubbleText) && Intrinsics.a(this.checkoutIqBubbleText, remoteConfigEntity.checkoutIqBubbleText) && Intrinsics.a(this.orderDetailIqBubbleText, remoteConfigEntity.orderDetailIqBubbleText) && this.iqIconEnabled == remoteConfigEntity.iqIconEnabled && this.iqChatBubbleEnabled == remoteConfigEntity.iqChatBubbleEnabled && this.floormap_enabled == remoteConfigEntity.floormap_enabled && Intrinsics.a(this.floormap_enabled_stores, remoteConfigEntity.floormap_enabled_stores) && Intrinsics.a(this.storeInformationPromotionBannerEnabledStoreId, remoteConfigEntity.storeInformationPromotionBannerEnabledStoreId) && this.storeInformationPromotionBannerOnBanner == remoteConfigEntity.storeInformationPromotionBannerOnBanner && Intrinsics.a(this.storeInformationPromotionBannerCampaignName, remoteConfigEntity.storeInformationPromotionBannerCampaignName) && Intrinsics.a(this.storeInformationPromotionBannerImageUrl, remoteConfigEntity.storeInformationPromotionBannerImageUrl) && Intrinsics.a(this.storeInformationPromotionBannerCampaignUrl, remoteConfigEntity.storeInformationPromotionBannerCampaignUrl) && this.cartBadgeEnabled == remoteConfigEntity.cartBadgeEnabled && this.couponPromotionEnabled == remoteConfigEntity.couponPromotionEnabled && this.nextModelEnabled == remoteConfigEntity.nextModelEnabled && this.isCategoryMenuEnabled == remoteConfigEntity.isCategoryMenuEnabled && this.personalizedStorePageEnabled == remoteConfigEntity.personalizedStorePageEnabled && this.personalizedForYouEnabled == remoteConfigEntity.personalizedForYouEnabled && Intrinsics.a(this.externalAppUrl, remoteConfigEntity.externalAppUrl) && this.enableConditionalAppSessionIdSaving == remoteConfigEntity.enableConditionalAppSessionIdSaving && this.isPdpSizeChartEnabled == remoteConfigEntity.isPdpSizeChartEnabled && Intrinsics.a(this.externalBankUrls, remoteConfigEntity.externalBankUrls) && this.isPdpMySizeAssistEnabled == remoteConfigEntity.isPdpMySizeAssistEnabled && Intrinsics.a(this.vpRoomRestrictionMessageText, remoteConfigEntity.vpRoomRestrictionMessageText) && this.hideWishlistPriceInfo == remoteConfigEntity.hideWishlistPriceInfo && Intrinsics.a(this.productImageRatioKey, remoteConfigEntity.productImageRatioKey) && this.pdpBisFeatureEnable == remoteConfigEntity.pdpBisFeatureEnable && this.hideCouponRedeemButton == remoteConfigEntity.hideCouponRedeemButton && this.balloonToolTipHomeEnabled == remoteConfigEntity.balloonToolTipHomeEnabled && this.balloonToolTipNavigationEnabled == remoteConfigEntity.balloonToolTipNavigationEnabled && this.balloonToolTipMembershipEnabled == remoteConfigEntity.balloonToolTipMembershipEnabled && this.balloonToolTipWishlistEnabled == remoteConfigEntity.balloonToolTipWishlistEnabled) {
            return true;
        }
        return false;
    }

    public final boolean getAppLinksForPdpEnable() {
        return this.appLinksForPdpEnable;
    }

    public final boolean getBalloonToolTipHomeEnabled() {
        return this.balloonToolTipHomeEnabled;
    }

    public final boolean getBalloonToolTipMembershipEnabled() {
        return this.balloonToolTipMembershipEnabled;
    }

    public final boolean getBalloonToolTipNavigationEnabled() {
        return this.balloonToolTipNavigationEnabled;
    }

    public final boolean getBalloonToolTipWishlistEnabled() {
        return this.balloonToolTipWishlistEnabled;
    }

    public final boolean getCartBadgeEnabled() {
        return this.cartBadgeEnabled;
    }

    @NotNull
    public final String getCartIqBubbleText() {
        return this.cartIqBubbleText;
    }

    @NotNull
    public final String getCheckoutIqBubbleText() {
        return this.checkoutIqBubbleText;
    }

    public final boolean getCouponPromotionEnabled() {
        return this.couponPromotionEnabled;
    }

    public final boolean getEnableConditionalAppSessionIdSaving() {
        return this.enableConditionalAppSessionIdSaving;
    }

    public final boolean getExtendSession() {
        return this.extendSession;
    }

    @NotNull
    public final String getExternalAppUrl() {
        return this.externalAppUrl;
    }

    @NotNull
    public final String getExternalBankUrls() {
        return this.externalBankUrls;
    }

    public final boolean getFisRecommendEnabled() {
        return this.fisRecommendEnabled;
    }

    public final boolean getFloormap_enabled() {
        return this.floormap_enabled;
    }

    public final String getFloormap_enabled_stores() {
        return this.floormap_enabled_stores;
    }

    public final int getForceUpdateAppVersionCode() {
        return this.forceUpdateAppVersionCode;
    }

    @NotNull
    public final String getForceUpdatePlaystoreUrl() {
        return this.forceUpdatePlaystoreUrl;
    }

    @NotNull
    public final String getForceUpdateText() {
        return this.forceUpdateText;
    }

    public final boolean getHideCouponRedeemButton() {
        return this.hideCouponRedeemButton;
    }

    public final boolean getHideWishlistPriceInfo() {
        return this.hideWishlistPriceInfo;
    }

    public final boolean getIqChatBubbleEnabled() {
        return this.iqChatBubbleEnabled;
    }

    public final boolean getIqIconEnabled() {
        return this.iqIconEnabled;
    }

    @NotNull
    public final String getL2IqBubbleText() {
        return this.l2IqBubbleText;
    }

    public final boolean getL3BannerEnabled() {
        return this.l3BannerEnabled;
    }

    @NotNull
    public final String getL3IqBubbleText() {
        return this.l3IqBubbleText;
    }

    @NotNull
    public final String getL4IqBubbleText() {
        return this.l4IqBubbleText;
    }

    @NotNull
    public final String getLoginIqBubbleText() {
        return this.loginIqBubbleText;
    }

    public final int getMaintenanceDisabledAppVersion() {
        return this.maintenanceDisabledAppVersion;
    }

    @NotNull
    public final String getMaintenanceText() {
        return this.maintenanceText;
    }

    @NotNull
    public final String getMaintenanceUrl() {
        return this.maintenanceUrl;
    }

    public final boolean getMySizeAssistTooltipEnabled() {
        return this.mySizeAssistTooltipEnabled;
    }

    @NotNull
    public final String getNewAccountCompleteUrl() {
        return this.newAccountCompleteUrl;
    }

    public final boolean getNextModelEnabled() {
        return this.nextModelEnabled;
    }

    @NotNull
    public final String getOrderDetailIqBubbleText() {
        return this.orderDetailIqBubbleText;
    }

    public final boolean getPdpBisFeatureEnable() {
        return this.pdpBisFeatureEnable;
    }

    public final boolean getPdpOrderAndPickEnable() {
        return this.pdpOrderAndPickEnable;
    }

    public final boolean getPdpShowProductIdAtBottomOnImage() {
        return this.pdpShowProductIdAtBottomOnImage;
    }

    public final boolean getPdpVideoEnabled() {
        return this.pdpVideoEnabled;
    }

    public final boolean getPersonalizedForYouEnabled() {
        return this.personalizedForYouEnabled;
    }

    public final boolean getPersonalizedStorePageEnabled() {
        return this.personalizedStorePageEnabled;
    }

    @NotNull
    public final String getProductImageRatioKey() {
        return this.productImageRatioKey;
    }

    public final int getRecommendMaxStoreNumber() {
        return this.recommendMaxStoreNumber;
    }

    public final int getStalenessDaysForFlexibleUpdate() {
        return this.stalenessDaysForFlexibleUpdate;
    }

    @NotNull
    public final String getStoreInformationPromotionBannerCampaignName() {
        return this.storeInformationPromotionBannerCampaignName;
    }

    @NotNull
    public final String getStoreInformationPromotionBannerCampaignUrl() {
        return this.storeInformationPromotionBannerCampaignUrl;
    }

    @NotNull
    public final String getStoreInformationPromotionBannerEnabledStoreId() {
        return this.storeInformationPromotionBannerEnabledStoreId;
    }

    @NotNull
    public final String getStoreInformationPromotionBannerImageUrl() {
        return this.storeInformationPromotionBannerImageUrl;
    }

    public final boolean getStoreInformationPromotionBannerOnBanner() {
        return this.storeInformationPromotionBannerOnBanner;
    }

    public final boolean getStoreModeEnabled() {
        return this.storeModeEnabled;
    }

    @NotNull
    public final String getStoreModeMaintenanceMessage() {
        return this.storeModeMaintenanceMessage;
    }

    public final int getStoreReviewEnableAppVersion() {
        return this.storeReviewEnableAppVersion;
    }

    public final int getTypeaheadCategoriesLimit() {
        return this.typeaheadCategoriesLimit;
    }

    public final int getTypeaheadFeaturesLimit() {
        return this.typeaheadFeaturesLimit;
    }

    public final int getTypeaheadKeywordsLimit() {
        return this.typeaheadKeywordsLimit;
    }

    @NotNull
    public final String getVpRoomRestrictionMessageText() {
        return this.vpRoomRestrictionMessageText;
    }

    public int hashCode() {
        int hashCode;
        int d5 = f.d(this.floormap_enabled, f.d(this.iqChatBubbleEnabled, f.d(this.iqIconEnabled, a.d(this.orderDetailIqBubbleText, a.d(this.checkoutIqBubbleText, a.d(this.loginIqBubbleText, a.d(this.cartIqBubbleText, a.d(this.l4IqBubbleText, a.d(this.l3IqBubbleText, a.d(this.l2IqBubbleText, f.d(this.extendSession, f.d(this.pdpOrderAndPickEnable, x.c(this.typeaheadFeaturesLimit, x.c(this.typeaheadCategoriesLimit, x.c(this.typeaheadKeywordsLimit, f.d(this.appLinksForPdpEnable, f.d(this.l3BannerEnabled, f.d(this.mySizeAssistTooltipEnabled, a.d(this.storeModeMaintenanceMessage, f.d(this.storeModeEnabled, f.d(this.fisRecommendEnabled, x.c(this.stalenessDaysForFlexibleUpdate, x.c(this.recommendMaxStoreNumber, f.d(this.pdpShowProductIdAtBottomOnImage, f.d(this.pdpVideoEnabled, x.c(this.storeReviewEnableAppVersion, x.c(this.maintenanceDisabledAppVersion, a.d(this.newAccountCompleteUrl, a.d(this.maintenanceText, a.d(this.maintenanceUrl, f.d(this.isMaintenanceMode, a.d(this.forceUpdateText, a.d(this.forceUpdatePlaystoreUrl, Integer.hashCode(this.forceUpdateAppVersionCode) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.floormap_enabled_stores;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Boolean.hashCode(this.balloonToolTipWishlistEnabled) + f.d(this.balloonToolTipMembershipEnabled, f.d(this.balloonToolTipNavigationEnabled, f.d(this.balloonToolTipHomeEnabled, f.d(this.hideCouponRedeemButton, f.d(this.pdpBisFeatureEnable, a.d(this.productImageRatioKey, f.d(this.hideWishlistPriceInfo, a.d(this.vpRoomRestrictionMessageText, f.d(this.isPdpMySizeAssistEnabled, a.d(this.externalBankUrls, f.d(this.isPdpSizeChartEnabled, f.d(this.enableConditionalAppSessionIdSaving, a.d(this.externalAppUrl, f.d(this.personalizedForYouEnabled, f.d(this.personalizedStorePageEnabled, f.d(this.isCategoryMenuEnabled, f.d(this.nextModelEnabled, f.d(this.couponPromotionEnabled, f.d(this.cartBadgeEnabled, a.d(this.storeInformationPromotionBannerCampaignUrl, a.d(this.storeInformationPromotionBannerImageUrl, a.d(this.storeInformationPromotionBannerCampaignName, f.d(this.storeInformationPromotionBannerOnBanner, a.d(this.storeInformationPromotionBannerEnabledStoreId, (d5 + hashCode) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean isCategoryMenuEnabled() {
        return this.isCategoryMenuEnabled;
    }

    public final boolean isMaintenanceMode() {
        return this.isMaintenanceMode;
    }

    public final boolean isPdpMySizeAssistEnabled() {
        return this.isPdpMySizeAssistEnabled;
    }

    public final boolean isPdpSizeChartEnabled() {
        return this.isPdpSizeChartEnabled;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("forceUpdateAppVersionCode: Int = ");
        sb2.append(this.forceUpdateAppVersionCode);
        sb2.append("\nforceUpdatePlaystoreUrl: String = ");
        sb2.append(this.forceUpdatePlaystoreUrl);
        sb2.append("\nforceUpdateText: String = ");
        sb2.append(this.forceUpdateText);
        sb2.append("\nisMaintenanceMode: Boolean = ");
        sb2.append(this.isMaintenanceMode);
        sb2.append("\nmaintenanceUrl: String = ");
        sb2.append(this.maintenanceUrl);
        sb2.append("\nmaintenanceText: String = ");
        sb2.append(this.maintenanceText);
        sb2.append("\nnewAccountCompleteUrl: String = ");
        sb2.append(this.newAccountCompleteUrl);
        sb2.append("\nmaintenanceDisabledAppVersion: Int = ");
        sb2.append(this.maintenanceDisabledAppVersion);
        sb2.append("\nstoreReviewEnableAppVersion: Int = ");
        sb2.append(this.storeReviewEnableAppVersion);
        sb2.append("\npdpVideoEnabled: Boolean = ");
        sb2.append(this.pdpVideoEnabled);
        sb2.append("\npdpShowProductIdAtBottomOnImage: Boolean = ");
        sb2.append(this.pdpShowProductIdAtBottomOnImage);
        sb2.append("\nrecommendMaxStoreNumber: Int = ");
        sb2.append(this.recommendMaxStoreNumber);
        sb2.append("\nstalenessDaysForFlexibleUpdate: Int = ");
        sb2.append(this.stalenessDaysForFlexibleUpdate);
        sb2.append("\nfisRecommendEnabled: Boolean = ");
        sb2.append(this.fisRecommendEnabled);
        sb2.append("\nstoreModeEnabled: Boolean = ");
        sb2.append(this.storeModeEnabled);
        sb2.append("\nstoreModeMaintenanceMessage: String= ");
        sb2.append(this.storeModeMaintenanceMessage);
        sb2.append("\nmySizeAssistTooltipEnabled: Boolean= ");
        sb2.append(this.mySizeAssistTooltipEnabled);
        sb2.append("\nl3BannerEnabled: Boolean = ");
        sb2.append(this.l3BannerEnabled);
        sb2.append("\nappLinksForPdpEnable: Boolean = ");
        sb2.append(this.appLinksForPdpEnable);
        sb2.append("\ntypeaheadKeywordsLimit: Int = ");
        sb2.append(this.typeaheadKeywordsLimit);
        sb2.append(",\ntypeaheadCategoriesLimit: Int = ");
        sb2.append(this.typeaheadCategoriesLimit);
        sb2.append(",\ntypeaheadFeaturesLimit: Int = ");
        sb2.append(this.typeaheadFeaturesLimit);
        sb2.append(",\npdpOrderAndPickEnable: Boolean = ");
        sb2.append(this.pdpOrderAndPickEnable);
        sb2.append(",\nextendSession: Boolean = ");
        sb2.append(this.extendSession);
        sb2.append(",\nl2IqBubbleText: String = ");
        sb2.append(this.l2IqBubbleText);
        sb2.append(",\nl3IqBubbleText: String = ");
        sb2.append(this.l3IqBubbleText);
        sb2.append(",\nl4IqBubbleText: String = ");
        sb2.append(this.l4IqBubbleText);
        sb2.append(",\ncartIqBubbleText: String = ");
        sb2.append(this.cartIqBubbleText);
        sb2.append(",\nloginIqBubbleText: String = ");
        sb2.append(this.loginIqBubbleText);
        sb2.append(",\ncheckoutIqBubbleText: String = ");
        sb2.append(this.checkoutIqBubbleText);
        sb2.append(",\norderDetailIqBubbleText: String = ");
        sb2.append(this.orderDetailIqBubbleText);
        sb2.append(",\niqIconEnabled: Boolean = ");
        sb2.append(this.iqIconEnabled);
        sb2.append(",\niqChatBubbleEnabled: Boolean = ");
        sb2.append(this.iqChatBubbleEnabled);
        sb2.append(",\nfloormap_enabled: Boolean = false = ");
        sb2.append(this.floormap_enabled);
        sb2.append(",\nfloormap_enabled_stores: String? = null = ");
        sb2.append(this.floormap_enabled_stores);
        sb2.append(",\nstoreInformationPromotionBannerEnabledStoreId: String = ");
        sb2.append(this.storeInformationPromotionBannerEnabledStoreId);
        sb2.append(",\nstoreInformationPromotionBannerOnBanner: Boolean = ");
        sb2.append(this.storeInformationPromotionBannerOnBanner);
        sb2.append(",\nstoreInformationPromotionBannerCampaignName: String = ");
        sb2.append(this.storeInformationPromotionBannerCampaignName);
        sb2.append(",\nstoreInformationPromotionBannerImageUrl: String = ");
        sb2.append(this.storeInformationPromotionBannerImageUrl);
        sb2.append(",\nstoreInformationPromotionBannerCampaignUrl: String = ");
        sb2.append(this.storeInformationPromotionBannerCampaignUrl);
        sb2.append(",\ncartBadgeEnabled: Boolean = ");
        sb2.append(this.cartBadgeEnabled);
        sb2.append(",\ncouponPromotionEnabled: Boolean = ");
        sb2.append(this.couponPromotionEnabled);
        sb2.append(",\nnextModelEnabled: Boolean = ");
        sb2.append(this.nextModelEnabled);
        sb2.append(",\nisCategoryMenuEnabled: Boolean = ");
        sb2.append(this.isCategoryMenuEnabled);
        sb2.append(",\npersonalizedStorePageEnabled: Boolean = ");
        sb2.append(this.personalizedStorePageEnabled);
        sb2.append(",\npersonalizedForYouEnabled: Boolean = ");
        sb2.append(this.personalizedForYouEnabled);
        sb2.append(",\nexternalAppUrl: String = ");
        sb2.append(this.externalAppUrl);
        sb2.append(",\nisPdpSizeChartEnabled: Boolean = ");
        sb2.append(this.isPdpSizeChartEnabled);
        sb2.append("\nexternalBankUrls: String = ");
        sb2.append(this.externalBankUrls);
        sb2.append(",\nisPdpMySizeAssistEnabled: Boolean = ");
        sb2.append(this.isPdpMySizeAssistEnabled);
        sb2.append(",\nvpRoomRestrictionMessageText: String = ");
        sb2.append(this.vpRoomRestrictionMessageText);
        sb2.append(",\nhideWishlistPriceInfo: Boolean = ");
        sb2.append(this.hideWishlistPriceInfo);
        sb2.append(",\nproductImageRatioKey: String = ");
        sb2.append(this.productImageRatioKey);
        sb2.append(",\npdpBisFeatureEnable: Boolean = ");
        sb2.append(this.pdpBisFeatureEnable);
        sb2.append(",\nhideCouponRedeemButton: Boolean = ");
        sb2.append(this.hideCouponRedeemButton);
        sb2.append("\nballoonToolTipHomeEnabled: Boolean = ");
        sb2.append(this.balloonToolTipHomeEnabled);
        sb2.append(",\nballoonToolTipNavigationEnabled: Boolean = ");
        sb2.append(this.balloonToolTipNavigationEnabled);
        sb2.append("\nballoonToolTipMembershipEnabled: Boolean = ");
        sb2.append(this.balloonToolTipMembershipEnabled);
        sb2.append(",\nballoonToolTipWishlistEnabled: Boolean = ");
        return f.l(sb2, this.balloonToolTipWishlistEnabled, '\n');
    }

    public /* synthetic */ RemoteConfigEntity(int i10, String str, String str2, boolean z10, String str3, String str4, String str5, int i11, int i12, boolean z11, boolean z12, int i13, int i14, boolean z13, boolean z14, String str6, boolean z15, boolean z16, boolean z17, int i15, int i16, int i17, boolean z18, boolean z19, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z20, boolean z21, boolean z22, String str14, String str15, boolean z23, String str16, String str17, String str18, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, String str19, boolean z30, boolean z31, String str20, boolean z32, String str21, boolean z33, String str22, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38, boolean z39, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, z10, str3, str4, str5, i11, i12, z11, z12, i13, i14, z13, z14, str6, z15, z16, (i18 & 262144) != 0 ? true : z17, i15, i16, i17, (i18 & 4194304) != 0 ? true : z18, (i18 & 8388608) != 0 ? true : z19, str7, str8, str9, str10, str11, str12, str13, z20, z21, (i19 & 2) != 0 ? false : z22, (i19 & 4) != 0 ? null : str14, str15, z23, str16, str17, str18, (i19 & 256) != 0 ? false : z24, (i19 & 512) != 0 ? false : z25, z26, (i19 & 2048) != 0 ? false : z27, z28, (i19 & 8192) != 0 ? false : z29, str19, z30, z31, str20, z32, str21, z33, str22, z34, z35, z36, z37, z38, z39);
    }
}
