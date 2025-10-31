package yo;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: StoreListFragment.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f37716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar) {
        super(0);
        this.f37716a = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        lj.o.f(this.f37716a).onBackPressed();
        return Unit.f21786a;
    }
}
