package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.internal.components.queue.exceptions.CreateHttpCallException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class AFf1qSDK<Result> extends AFf1xSDK<AFe1jSDK<Result>> {
    private AFb1tSDK AFLogger;

    /* renamed from: d, reason: collision with root package name */
    public AFe1jSDK<Result> f7765d;

    /* renamed from: e, reason: collision with root package name */
    protected final AFe1rSDK f7766e;
    private String force;
    protected final AFb1aSDK registerClient;
    public final AFg1wSDK unregisterClient;

    private AFf1qSDK(@NonNull AFf1ySDK aFf1ySDK, @NonNull AFf1ySDK[] aFf1ySDKArr, @NonNull AFe1rSDK aFe1rSDK, @NonNull AFg1wSDK aFg1wSDK, @NonNull AFb1aSDK aFb1aSDK, @NonNull AFb1tSDK aFb1tSDK, String str) {
        super(aFf1ySDK, aFf1ySDKArr, str);
        this.f7766e = aFe1rSDK;
        this.unregisterClient = aFg1wSDK;
        this.registerClient = aFb1aSDK;
        this.AFLogger = aFb1tSDK;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    @NonNull
    public AFe1fSDK AFInAppEventParameterName() {
        if (a_() && this.unregisterClient.valueOf()) {
            AppsFlyerRequestListener e10 = e();
            if (e10 != null) {
                e10.onError(11, "Skipping event because 'isStopped' is true");
            }
            throw new AFf1vSDK();
        }
        String str = this.unregisterClient.AFLogger;
        if (str != null && !str.trim().isEmpty()) {
            AFe1uSDK<Result> AFKeystoreWrapper = AFKeystoreWrapper(str);
            if (AFKeystoreWrapper == null) {
                AFLogger.afErrorLogForExcManagerOnly("Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"));
                return AFe1fSDK.FAILURE;
            }
            if (force()) {
                values(AFKeystoreWrapper.AFKeystoreWrapper);
            }
            AFe1jSDK<Result> AFKeystoreWrapper2 = AFKeystoreWrapper.AFKeystoreWrapper();
            this.f7765d = AFKeystoreWrapper2;
            this.registerClient.AFKeystoreWrapper(AFKeystoreWrapper.AFKeystoreWrapper.AFKeystoreWrapper, AFKeystoreWrapper2.getStatusCode(), AFKeystoreWrapper2.getBody().toString());
            AppsFlyerRequestListener e11 = e();
            if (e11 != null) {
                if (AFKeystoreWrapper2.isSuccessful()) {
                    e11.onSuccess();
                } else {
                    StringBuilder sb2 = new StringBuilder("Status code failure ");
                    sb2.append(AFKeystoreWrapper2.getStatusCode());
                    e11.onError(50, sb2.toString());
                }
            }
            if (AFKeystoreWrapper2.isSuccessful()) {
                return AFe1fSDK.SUCCESS;
            }
            return AFe1fSDK.FAILURE;
        }
        AppsFlyerRequestListener e12 = e();
        if (e12 != null) {
            e12.onError(41, "No dev key");
        }
        throw new AFf1zSDK();
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public void AFInAppEventType() {
        String str;
        if (this.values == AFe1fSDK.SUCCESS) {
            String str2 = this.force;
            if (str2 != null) {
                this.AFLogger.valueOf(str2);
                return;
            }
            return;
        }
        if (!values() && (str = this.force) != null) {
            this.AFLogger.valueOf(str);
        }
    }

    public abstract AFe1uSDK<Result> AFKeystoreWrapper(@NonNull String str);

    @Override // com.appsflyer.internal.AFf1xSDK
    public final void AFKeystoreWrapper() {
        String str;
        super.AFKeystoreWrapper();
        if (!force() || (str = this.unregisterClient.AFLogger) == null || str.trim().isEmpty()) {
            return;
        }
        AFe1uSDK<Result> AFKeystoreWrapper = AFKeystoreWrapper(str);
        if (AFKeystoreWrapper != null) {
            values(AFKeystoreWrapper.AFKeystoreWrapper);
        } else {
            AFLogger.afErrorLogForExcManagerOnly("Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"));
        }
    }

    public boolean a_() {
        return true;
    }

    public abstract AppsFlyerRequestListener e();

    public abstract boolean force();

    @Override // com.appsflyer.internal.AFf1xSDK
    public long valueOf() {
        return 60000L;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public boolean values() {
        if (d() instanceof AFf1vSDK) {
            return false;
        }
        if (this.values == AFe1fSDK.TIMEOUT) {
            return true;
        }
        Throwable d5 = d();
        return (d5 instanceof IOException) && !(d5 instanceof ParsingException);
    }

    public AFf1qSDK(@NonNull AFf1ySDK aFf1ySDK, @NonNull AFf1ySDK[] aFf1ySDKArr, @NonNull AFd1fSDK aFd1fSDK, String str) {
        this(aFf1ySDK, aFf1ySDKArr, aFd1fSDK.values(), aFd1fSDK.v(), aFd1fSDK.i(), aFd1fSDK.afWarnLog(), str);
    }

    private void values(AFe1hSDK aFe1hSDK) {
        String str = this.force;
        this.force = this.AFLogger.AFInAppEventType(new AFb1qSDK(aFe1hSDK.AFKeystoreWrapper, aFe1hSDK.values(), "6.14.2", this.AFKeystoreWrapper));
        if (str != null) {
            this.AFLogger.valueOf(str);
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final void AFKeystoreWrapper(Throwable th2) {
        boolean z10 = !(th2 instanceof HttpException);
        if (th2 instanceof AFf1vSDK) {
            AFLogger.INSTANCE.e(AFg1bSDK.HTTP_CLIENT, "AppsFlyer SDK is stopped: the request was not sent to the server", th2, true, false);
        } else {
            AFLogger.INSTANCE.e(AFg1bSDK.HTTP_CLIENT, "Error while sending request to server: ".concat(String.valueOf(th2)), th2, true, true, z10);
        }
        AppsFlyerRequestListener e10 = e();
        if (e10 != null) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            e10.onError(40, message);
        }
    }

    public AFf1qSDK(@NonNull AFf1ySDK aFf1ySDK, @NonNull AFf1ySDK[] aFf1ySDKArr, @NonNull AFd1fSDK aFd1fSDK, String str, String str2) {
        this(aFf1ySDK, aFf1ySDKArr, aFd1fSDK.values(), aFd1fSDK.v(), aFd1fSDK.i(), aFd1fSDK.afWarnLog(), str);
        this.force = str2;
    }
}
