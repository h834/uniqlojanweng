package d9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PagingAdapter.kt */
/* loaded from: classes.dex */
public final class e extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp.l f11804a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(gp.l lVar) {
        super(0);
        this.f11804a = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        gp.l lVar = this.f11804a;
        gp.d dVar = lVar.f14972c;
        if (dVar != null) {
            dVar.h(lVar);
            int t7 = lVar.t();
            lVar.f14972c = null;
            int t10 = lVar.t();
            if (t7 > 0) {
                lVar.p(lVar.w(), t7);
            }
            if (t10 > 0) {
                lVar.o(lVar.w(), t10);
            }
        }
        return Unit.f21786a;
    }
}
