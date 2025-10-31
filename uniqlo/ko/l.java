package ko;

import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListFragment.kt */
@es.e(c = "com.uniqlo.ja.catalogue.view.mobile.productlist.ProductListFragment$onCreateView$28$1", f = "ProductListFragment.kt", l = {944}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class l extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f21682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f21683b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, cs.a<? super l> aVar) {
        super(2, aVar);
        this.f21683b = jVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new l(this.f21683b, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
        return ((l) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        HomeActivity homeActivity;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f21682a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            this.f21682a = 1;
            if (ws.q0.a(100L, this) == aVar) {
                return aVar;
            }
        }
        androidx.fragment.app.v s10 = this.f21683b.s();
        if (s10 instanceof HomeActivity) {
            homeActivity = (HomeActivity) s10;
        } else {
            homeActivity = null;
        }
        if (homeActivity != null) {
            wi.a f10 = homeActivity.f();
            f10.b(f10.f34271d);
        }
        return Unit.f21786a;
    }
}
