package xm;

import com.facebook.stetho.server.http.HttpStatus;
import com.uniqlo.ja.catalogue.screen.web.ApiCallback;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* compiled from: JsCallback.kt */
/* loaded from: classes2.dex */
public final class h {
    @NotNull
    public static final ApiCallback a(@NotNull String session, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return new ApiCallback(session, g.GET_ACCOUNT_ACCESS_TOKEN, l0.f(new Pair("result_code", Integer.valueOf(HttpStatus.HTTP_OK)), new Pair("accesstoken", accessToken), new Pair("message", ""), new Pair("code", 0)));
    }

    @NotNull
    public static final ApiCallback b(@NotNull String session, @NotNull String osVersion, @NotNull String deviceName, @NotNull String userId, boolean z10) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter("7.25.700", "appVersion");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new ApiCallback(session, g.GET_USER, l0.f(new Pair("app_version", "7.25.700"), new Pair("os_type", 1), new Pair("device_name", deviceName), new Pair("certificate_id", userId), new Pair("linkage_status", Integer.valueOf(z10 ? 1 : 0)), new Pair("os_version", osVersion), new Pair("user_id", userId), new Pair("device_type", 1)));
    }
}
