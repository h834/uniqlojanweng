package g9;

import ir.k;
import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CafisPittHelper.kt */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static g f14691b;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final tr.b<Exception> f14692a = androidx.activity.b.l("create(...)");

    public static String a(String str, CSPResultDtoBase cSPResultDtoBase) {
        StringBuilder o10 = a0.f.o("API: ", str, ", resultDto.statusCode: ");
        o10.append(cSPResultDtoBase.getStatusCode());
        o10.append(", resultDto.errorMessage: ");
        o10.append(cSPResultDtoBase.getErrorMessage());
        o10.append(", resultDto.developmentMessage: ");
        o10.append(cSPResultDtoBase.getDevelopmentMessage());
        o10.append(" resultDto.moreInfo: ");
        o10.append(cSPResultDtoBase.getMoreInfo());
        return o10.toString();
    }

    @NotNull
    public final k b(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        k kVar = new k(new e(0, token, this));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }
}
