package jp.cafis.sppay.sdk.api;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import jp.cafis.sppay.sdk.common.CSPContextManager;
import jp.cafis.sppay.sdk.connector.CSPConnector;
import jp.cafis.sppay.sdk.constants.CSPSdkMode;
import jp.cafis.sppay.sdk.data.CSPRepository;
import jp.cafis.sppay.sdk.dto.CSPDto;
import jp.cafis.sppay.sdk.dto.CSPDtoUtilities;
import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;
import jp.cafis.sppay.sdk.validator.CSPValidator;

/* loaded from: classes2.dex */
public abstract class CSPApiBase<I extends CSPDto, O extends CSPResultDtoBase> implements CSPApi<I, O> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected I mCspDto = null;
    protected O mCspResultDto = null;
    protected CSPConnector mConnector = null;
    protected CSPValidator<I, O> mCspValidator = null;
    protected String mApiKey = null;

    private boolean checkNetWorkCapabilitiesLow(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean hasCustomerAccessToken() {
        if (CSPRepository.getInstance().readAccessToken() != null) {
            return true;
        }
        return false;
    }

    private boolean isNetworkReachability() {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (CSPContextManager.getInstance().getContext() == null || (activeNetwork = (connectivityManager = (ConnectivityManager) CSPContextManager.getInstance().getContext().getSystemService("connectivity")).getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0))) {
            return false;
        }
        return true;
    }

    private boolean isSdkInitialized() {
        if (CSPRepository.getInstance().readApplicationId() != null && CSPRepository.getInstance().getMode() != CSPSdkMode.NONE) {
            return true;
        }
        return false;
    }

    public boolean exchange() {
        return this.mConnector.exchange(this.mApiKey, this.mCspDto, this.mCspResultDto);
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApi
    public final boolean execute() {
        initResultDto();
        if (!isInnerSdkCheck() || !validateDto()) {
            return false;
        }
        return exchange();
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApi
    public final I getDto() {
        return this.mCspDto;
    }

    @Override // jp.cafis.sppay.sdk.api.CSPApi
    public final O getResultDto() {
        return this.mCspResultDto;
    }

    public abstract void initResultDto();

    public final boolean isConnectionApiInnerSdkCheck() {
        if (!isSdkInitialized()) {
            CSPDtoUtilities.setErrorSdkUnInitialized(this.mCspResultDto);
            return false;
        }
        if (!CSPSdkMode.TEST_SDK.equals(CSPRepository.getInstance().getMode()) && !isNetworkReachability()) {
            CSPDtoUtilities.setErrorNetworkUnConnected(this.mCspResultDto);
            return false;
        }
        if (!hasCustomerAccessToken()) {
            CSPDtoUtilities.setErrorAccessTokenUnSet(this.mCspResultDto);
            return false;
        }
        return true;
    }

    public final boolean isConnectionLessApiInnerSdkCheck() {
        if (!isSdkInitialized()) {
            CSPDtoUtilities.setErrorSdkUnInitialized(this.mCspResultDto);
            return false;
        }
        return true;
    }

    public abstract boolean isInnerSdkCheck();

    public final void setConnector(CSPConnector cSPConnector) {
        this.mConnector = cSPConnector;
    }

    public boolean validateDto() {
        return this.mCspValidator.validate(this.mCspDto, this.mCspResultDto);
    }
}
