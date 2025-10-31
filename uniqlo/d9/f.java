package d9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PagingAdapter.kt */
/* loaded from: classes.dex */
public final class f extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp.l f11805a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(gp.l lVar) {
        super(0);
        this.f11805a = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        gp.l lVar = this.f11805a;
        if (lVar.h && lVar.f14973d != null) {
            lVar.h = false;
            lVar.p(lVar.v(), lVar.f14973d.i());
        }
        lVar.f14973d = null;
        return Unit.f21786a;
    }
}
