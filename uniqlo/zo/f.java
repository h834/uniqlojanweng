package zo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zo.a;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function1<pm.r, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39188a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar) {
        super(1);
        this.f39188a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(pm.r rVar) {
        pm.r rVar2 = rVar;
        Intrinsics.c(rVar2);
        a.C0552a c0552a = a.E0;
        a aVar = this.f39188a;
        a.A0(aVar, rVar2, aVar.C0(rVar2).z());
        return Unit.f21786a;
    }
}
