package jp.cafis.sppay.sdk.connector;

/* loaded from: classes2.dex */
public class CSPConnectorRestTestR1Impl extends CSPConnectorRestBase {

    /* loaded from: classes2.dex */
    public static class CSPConnectorRestTestR1ImplHolder {
        private static final CSPConnectorRestTestR1Impl INSTANCE = new CSPConnectorRestTestR1Impl();

        private CSPConnectorRestTestR1ImplHolder() {
        }
    }

    public static CSPConnector getInstance() {
        return CSPConnectorRestTestR1ImplHolder.INSTANCE;
    }

    @Override // jp.cafis.sppay.sdk.connector.CSPConnectorRestBase
    public void setUriIdSuffix() {
        this.uriIdSuffix = "_test_r1";
    }

    private CSPConnectorRestTestR1Impl() {
        setUriIdSuffix();
    }
}
