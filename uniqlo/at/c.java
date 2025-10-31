package at;

import aj.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.b0;
import ws.g0;
import ws.i0;
import ys.p;

/* compiled from: ChannelFlow.kt */
@es.e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {123}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class c extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f6280a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zs.f<Object> f6282c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e<Object> f6283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(cs.a aVar, zs.f fVar, e eVar) {
        super(2, aVar);
        this.f6282c = fVar;
        this.f6283d = eVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        c cVar = new c(aVar, this.f6282c, this.f6283d);
        cVar.f6281b = obj;
        return cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((c) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2 = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f6280a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            g0 g0Var = (g0) this.f6281b;
            e<Object> eVar = this.f6283d;
            int i11 = eVar.f6288b;
            if (i11 == -3) {
                i11 = -2;
            }
            i0 i0Var = i0.ATOMIC;
            d dVar = new d(eVar, null);
            p pVar = new p(b0.b(g0Var, eVar.f6287a), ys.i.a(i11, eVar.f6289c, 4));
            i0Var.invoke(dVar, pVar, pVar);
            this.f6280a = 1;
            Object J = t.J(this.f6282c, pVar, true, this);
            if (J != obj2) {
                J = Unit.f21786a;
            }
            if (J == obj2) {
                return obj2;
            }
        }
        return Unit.f21786a;
    }
}
