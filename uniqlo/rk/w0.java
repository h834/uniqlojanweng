package rk;

import an.o1;
import com.fastretailing.data.preferences.entity.StoreMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScanActionMenuViewModel.kt */
/* loaded from: classes2.dex */
public final class w0 extends ms.j implements Function1<StoreMode, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f29882a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var) {
        super(1);
        this.f29882a = x0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(StoreMode storeMode) {
        StoreMode it = storeMode;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getStartTime();
        x0 x0Var = this.f29882a;
        x0Var.getClass();
        x0Var.f29885e.c(o1.f1589a);
        return Unit.f21786a;
    }
}
