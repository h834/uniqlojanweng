package yj;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import zr.z;

/* compiled from: CartViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f37581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f37582b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, l lVar) {
        super(0);
        this.f37581a = kVar;
        this.f37582b = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        k kVar = this.f37581a;
        List<l> F = kVar.f37586q.F();
        l lVar = this.f37582b;
        if (F != null) {
            ArrayList O = z.O(F);
            O.remove(lVar);
            kVar.f37586q.c(O);
        }
        lVar.f37590f.s(false);
        return Unit.f21786a;
    }
}
