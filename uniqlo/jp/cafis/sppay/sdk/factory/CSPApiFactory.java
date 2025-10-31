package jp.cafis.sppay.sdk.factory;

import jp.cafis.sppay.sdk.api.CSPApi;
import jp.cafis.sppay.sdk.api.CSPApiBase;
import jp.cafis.sppay.sdk.connector.CSPConnectorRestReleaseImpl;
import jp.cafis.sppay.sdk.connector.CSPConnectorRestTestR1Impl;
import jp.cafis.sppay.sdk.connector.CSPConnectorRestTestR2Impl;
import jp.cafis.sppay.sdk.connector.CSPConnectorTestSdkImpl;
import jp.cafis.sppay.sdk.constants.CSPSdkMode;
import jp.cafis.sppay.sdk.data.CSPRepository;

/* loaded from: classes2.dex */
public class CSPApiFactory {
    public static <T extends CSPApi<?, ?>> T getApi(Class<T> cls) {
        try {
            T t7 = (T) Class.forName(cls.getName().concat("Impl")).newInstance();
            CSPSdkMode mode = CSPRepository.getInstance().getMode();
            if (mode == CSPSdkMode.RELEASE) {
                ((CSPApiBase) t7).setConnector(CSPConnectorRestReleaseImpl.getInstance());
            } else if (mode == CSPSdkMode.TEST_R2) {
                ((CSPApiBase) t7).setConnector(CSPConnectorRestTestR2Impl.getInstance());
            } else if (mode == CSPSdkMode.TEST_R1) {
                ((CSPApiBase) t7).setConnector(CSPConnectorRestTestR1Impl.getInstance());
            } else if (mode == CSPSdkMode.TEST_SDK) {
                ((CSPApiBase) t7).setConnector(CSPConnectorTestSdkImpl.getInstance());
            }
            return t7;
        } catch (Exception unused) {
            return null;
        }
    }
}
