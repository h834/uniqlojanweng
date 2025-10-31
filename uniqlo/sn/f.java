package sn;

import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.q0;

/* compiled from: HomeActivity.kt */
@es.e(c = "com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity$openHomeIndex$1", f = "HomeActivity.kt", l = {852}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class f extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f31181a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f31182b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(HomeActivity homeActivity, cs.a<? super f> aVar) {
        super(2, aVar);
        this.f31182b = homeActivity;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new f(this.f31182b, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((f) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f31181a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            this.f31181a = 1;
            if (q0.a(100L, this) == aVar) {
                return aVar;
            }
        }
        this.f31182b.x().H(false, null, null, null);
        return Unit.f21786a;
    }
}
