package rk;

import ak.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class q0 extends ms.j implements Function1<d.c, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f29823a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(Integer num) {
        super(1);
        this.f29823a = num;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(d.c cVar) {
        boolean z10;
        d.c it = cVar;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = it.f1160a;
        Integer num = this.f29823a;
        if (num != null && i10 == num.intValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
