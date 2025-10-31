package androidx.lifecycle;

import androidx.lifecycle.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.r1;

/* compiled from: Lifecycle.kt */
@es.e(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class m extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f3738b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, cs.a<? super m> aVar) {
        super(2, aVar);
        this.f3738b = nVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        m mVar = new m(this.f3738b, aVar);
        mVar.f3737a = obj;
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
        return ((m) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        yr.i.b(obj);
        ws.g0 g0Var = (ws.g0) this.f3737a;
        n nVar = this.f3738b;
        if (nVar.f3741a.b().compareTo(k.b.INITIALIZED) >= 0) {
            nVar.f3741a.a(nVar);
        } else {
            r1.b(g0Var.i(), null);
        }
        return Unit.f21786a;
    }
}
