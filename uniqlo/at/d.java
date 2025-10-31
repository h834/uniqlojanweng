package at;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ys.q;

/* compiled from: ChannelFlow.kt */
@es.e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {60}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class d extends es.j implements Function2<q<Object>, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f6284a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6285b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e<Object> f6286c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e<Object> eVar, cs.a<? super d> aVar) {
        super(2, aVar);
        this.f6286c = eVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        d dVar = new d(this.f6286c, aVar);
        dVar.f6285b = obj;
        return dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(q<Object> qVar, cs.a<? super Unit> aVar) {
        return ((d) create(qVar, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f6284a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            q<? super Object> qVar = (q) this.f6285b;
            this.f6284a = 1;
            if (this.f6286c.b(qVar, this) == aVar) {
                return aVar;
            }
        }
        return Unit.f21786a;
    }
}
