package k9;

import jp.cafis.sppay.sdk.dto.account.token.CSPAccountOTATokenRequestResultDto;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CafisApiOneTimeAccessTokenResult.kt */
/* loaded from: classes.dex */
public final class i extends j {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f20686f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(boolean z10, @NotNull CSPAccountOTATokenRequestResultDto resultDto) {
        super(z10, resultDto);
        Intrinsics.checkNotNullParameter(resultDto, "resultDto");
        String token = resultDto.getToken();
        this.f20686f = token == null ? "" : token;
    }
}
