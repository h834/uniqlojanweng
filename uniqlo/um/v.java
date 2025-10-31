package um;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class v extends ms.j implements Function1<qm.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f32749a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar) {
        super(1);
        this.f32749a = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(qm.f fVar) {
        qm.f businessModel = fVar;
        Intrinsics.checkNotNullParameter(businessModel, "businessModel");
        ArrayList a10 = businessModel.a();
        if (a10 != null) {
            z zVar = this.f32749a;
            zVar.B.c(zVar.z(a10));
        }
        return Unit.f21786a;
    }
}
