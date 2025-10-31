package k9;

import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CafisApiResult.kt */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f20687a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f20688b;

    /* renamed from: c, reason: collision with root package name */
    public final String f20689c;

    /* renamed from: d, reason: collision with root package name */
    public final String f20690d;

    /* renamed from: e, reason: collision with root package name */
    public final String f20691e;

    public j(boolean z10, @NotNull CSPResultDtoBase resultDto) {
        Intrinsics.checkNotNullParameter(resultDto, "resultDto");
        boolean z11 = !z10;
        this.f20687a = z11;
        Integer statusCode = resultDto.getStatusCode();
        this.f20688b = statusCode;
        String developmentMessage = resultDto.getDevelopmentMessage();
        this.f20689c = developmentMessage;
        String errorMessage = resultDto.getErrorMessage();
        this.f20690d = errorMessage;
        this.f20691e = resultDto.getMoreInfo();
        if (z11) {
            vt.a.f33658a.g("CAFIS Api Error, statusCode = " + statusCode + ", developmentMessage = " + developmentMessage + ", errorMessage = " + errorMessage, new Object[0]);
        }
    }
}
