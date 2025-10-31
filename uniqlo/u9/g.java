package u9;

import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class g extends ms.j implements Function1<CSPAccountInstantInputInformationQueryResultDto, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32399a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i0 i0Var) {
        super(1);
        this.f32399a = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto) {
        CSPAccountInstantInputInformationQueryResultDto it = cSPAccountInstantInputInformationQueryResultDto;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f32399a.f32408t.s(it);
        return Unit.f21786a;
    }
}
