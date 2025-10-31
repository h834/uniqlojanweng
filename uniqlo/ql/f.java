package ql;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import rl.l;

/* compiled from: OrderStatusViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends j implements Function1<List<? extends l>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f28539a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(1);
        this.f28539a = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends l> list) {
        List<? extends l> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f28539a.u.c(it);
        return Unit.f21786a;
    }
}
