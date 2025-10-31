package d1;

import android.content.pm.SigningInfo;
import android.service.credentials.ClearCredentialStateRequest;
import c1.j;
import c1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClearCredentialUtil.kt */
/* loaded from: classes.dex */
public final class c {
    @NotNull
    public static k a(@NotNull ClearCredentialStateRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String packageName = request.getCallingAppInfo().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "request.callingAppInfo.packageName");
        SigningInfo signingInfo = request.getCallingAppInfo().getSigningInfo();
        Intrinsics.checkNotNullExpressionValue(signingInfo, "request.callingAppInfo.signingInfo");
        request.getCallingAppInfo().getOrigin();
        return new k(new j(packageName, signingInfo));
    }
}
