package j1;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;

/* compiled from: SingleProcessDataStore.kt */
@es.e(c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", f = "SingleProcessDataStore.kt", l = {402}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class z extends es.j implements Function2<g0, cs.a<Object>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f17670a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2<Object, cs.a<Object>, Object> f17671b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17672c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z(Function2<Object, ? super cs.a<Object>, ? extends Object> function2, Object obj, cs.a<? super z> aVar) {
        super(2, aVar);
        this.f17671b = function2;
        this.f17672c = obj;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new z(this.f17671b, this.f17672c, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<Object> aVar) {
        return ((z) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f17670a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            this.f17670a = 1;
            obj = this.f17671b.invoke(this.f17672c, this);
            if (obj == aVar) {
                return aVar;
            }
        }
        return obj;
    }
}
