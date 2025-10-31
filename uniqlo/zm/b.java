package zm;

import com.fastretailing.data.remoteconfig.entity.RemoteConfigEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: RemoteConfigMapper.kt */
/* loaded from: classes2.dex */
public final class b implements x<a, RemoteConfigEntity> {
    @NotNull
    public static a d(@NotNull RemoteConfigEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        int forceUpdateAppVersionCode = entity.getForceUpdateAppVersionCode();
        String forceUpdatePlaystoreUrl = entity.getForceUpdatePlaystoreUrl();
        String forceUpdateText = entity.getForceUpdateText();
        String maintenanceUrl = entity.getMaintenanceUrl();
        String maintenanceText = entity.getMaintenanceText();
        boolean isMaintenanceMode = entity.isMaintenanceMode();
        int maintenanceDisabledAppVersion = entity.getMaintenanceDisabledAppVersion();
        int storeReviewEnableAppVersion = entity.getStoreReviewEnableAppVersion();
        boolean pdpVideoEnabled = entity.getPdpVideoEnabled();
        boolean pdpShowProductIdAtBottomOnImage = entity.getPdpShowProductIdAtBottomOnImage();
        int recommendMaxStoreNumber = entity.getRecommendMaxStoreNumber();
        int stalenessDaysForFlexibleUpdate = entity.getStalenessDaysForFlexibleUpdate();
        boolean fisRecommendEnabled = entity.getFisRecommendEnabled();
        boolean storeModeEnabled = entity.getStoreModeEnabled();
        String storeModeMaintenanceMessage = entity.getStoreModeMaintenanceMessage();
        boolean mySizeAssistTooltipEnabled = entity.getMySizeAssistTooltipEnabled();
        boolean l3BannerEnabled = entity.getL3BannerEnabled();
        boolean appLinksForPdpEnable = entity.getAppLinksForPdpEnable();
        int typeaheadKeywordsLimit = entity.getTypeaheadKeywordsLimit();
        int typeaheadCategoriesLimit = entity.getTypeaheadCategoriesLimit();
        int typeaheadFeaturesLimit = entity.getTypeaheadFeaturesLimit();
        boolean pdpOrderAndPickEnable = entity.getPdpOrderAndPickEnable();
        boolean extendSession = entity.getExtendSession();
        return new a(forceUpdateAppVersionCode, forceUpdatePlaystoreUrl, forceUpdateText, maintenanceUrl, maintenanceText, isMaintenanceMode, maintenanceDisabledAppVersion, storeReviewEnableAppVersion, pdpVideoEnabled, pdpShowProductIdAtBottomOnImage, recommendMaxStoreNumber, stalenessDaysForFlexibleUpdate, fisRecommendEnabled, storeModeEnabled, storeModeMaintenanceMessage, mySizeAssistTooltipEnabled, l3BannerEnabled, appLinksForPdpEnable, entity.getIqIconEnabled(), entity.getIqChatBubbleEnabled(), typeaheadKeywordsLimit, typeaheadCategoriesLimit, typeaheadFeaturesLimit, pdpOrderAndPickEnable, extendSession, entity.getFloormap_enabled(), entity.getFloormap_enabled_stores(), entity.getStoreInformationPromotionBannerEnabledStoreId(), entity.getStoreInformationPromotionBannerOnBanner(), entity.getStoreInformationPromotionBannerCampaignName(), entity.getStoreInformationPromotionBannerImageUrl(), entity.getStoreInformationPromotionBannerCampaignUrl(), entity.getCartBadgeEnabled(), entity.getNextModelEnabled(), entity.getCouponPromotionEnabled(), entity.isCategoryMenuEnabled(), entity.getPersonalizedStorePageEnabled(), entity.getPersonalizedForYouEnabled(), entity.getExternalAppUrl(), entity.getEnableConditionalAppSessionIdSaving(), entity.isPdpSizeChartEnabled(), entity.getExternalBankUrls(), entity.isPdpMySizeAssistEnabled(), entity.getVpRoomRestrictionMessageText(), entity.getHideWishlistPriceInfo(), entity.getProductImageRatioKey(), entity.getPdpBisFeatureEnable(), entity.getHideCouponRedeemButton(), entity.getBalloonToolTipHomeEnabled(), entity.getBalloonToolTipNavigationEnabled(), entity.getBalloonToolTipMembershipEnabled(), entity.getBalloonToolTipWishlistEnabled());
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ a a(RemoteConfigEntity remoteConfigEntity) {
        return d(remoteConfigEntity);
    }

    @Override // w7.x
    @NotNull
    public final List<a> b(@NotNull List<? extends RemoteConfigEntity> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends RemoteConfigEntity> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((RemoteConfigEntity) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        RemoteConfigEntity entity = (RemoteConfigEntity) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(d(entity));
    }
}
