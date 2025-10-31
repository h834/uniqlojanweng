package d1;

import android.content.pm.SigningInfo;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.CallingAppInfo;
import androidx.credentials.internal.FrameworkClassParsingException;
import c1.c;
import c1.d;
import c1.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BeginCreateCredentialUtil.kt */
/* loaded from: classes.dex */
public final class a {
    @NotNull
    public static c1.a a(@NotNull BeginCreateCredentialRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            String type = request.getType();
            int hashCode = type.hashCode();
            if (hashCode != -543568185) {
                if (hashCode == -95037569 && type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    Bundle data = request.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "request.data");
                    CallingAppInfo callingAppInfo = request.getCallingAppInfo();
                    if (callingAppInfo != null) {
                        String packageName = callingAppInfo.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
                        SigningInfo signingInfo = callingAppInfo.getSigningInfo();
                        Intrinsics.checkNotNullExpressionValue(signingInfo, "it.signingInfo");
                        callingAppInfo.getOrigin();
                        new j(packageName, signingInfo);
                    }
                    return d.a.a(data);
                }
            } else if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                Bundle data2 = request.getData();
                Intrinsics.checkNotNullExpressionValue(data2, "request.data");
                CallingAppInfo callingAppInfo2 = request.getCallingAppInfo();
                if (callingAppInfo2 != null) {
                    String packageName2 = callingAppInfo2.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName2, "it.packageName");
                    SigningInfo signingInfo2 = callingAppInfo2.getSigningInfo();
                    Intrinsics.checkNotNullExpressionValue(signingInfo2, "it.signingInfo");
                    callingAppInfo2.getOrigin();
                    new j(packageName2, signingInfo2);
                }
                return c.a.a(data2);
            }
            String type2 = request.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "request.type");
            Bundle data3 = request.getData();
            Intrinsics.checkNotNullExpressionValue(data3, "request.data");
            CallingAppInfo callingAppInfo3 = request.getCallingAppInfo();
            if (callingAppInfo3 != null) {
                String packageName3 = callingAppInfo3.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName3, "it.packageName");
                SigningInfo signingInfo3 = callingAppInfo3.getSigningInfo();
                Intrinsics.checkNotNullExpressionValue(signingInfo3, "it.signingInfo");
                callingAppInfo3.getOrigin();
                new j(packageName3, signingInfo3);
            }
            return new c1.b(type2, data3);
        } catch (FrameworkClassParsingException unused) {
            String type3 = request.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "request.type");
            Bundle data4 = request.getData();
            Intrinsics.checkNotNullExpressionValue(data4, "request.data");
            CallingAppInfo callingAppInfo4 = request.getCallingAppInfo();
            if (callingAppInfo4 != null) {
                String packageName4 = callingAppInfo4.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName4, "it.packageName");
                SigningInfo signingInfo4 = callingAppInfo4.getSigningInfo();
                Intrinsics.checkNotNullExpressionValue(signingInfo4, "it.signingInfo");
                callingAppInfo4.getOrigin();
                new j(packageName4, signingInfo4);
            }
            return new c1.b(type3, data4);
        }
    }
}
