package j1;

import j1.g;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataMigrationInitializer.kt */
@es.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class d extends es.j implements Function2<j<Object>, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f17550a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f17551b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<c<Object>> f17552c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(List<? extends c<Object>> list, cs.a<? super d> aVar) {
        super(2, aVar);
        this.f17552c = list;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        d dVar = new d(this.f17552c, aVar);
        dVar.f17551b = obj;
        return dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(j<Object> jVar, cs.a<? super Unit> aVar) {
        return ((d) create(jVar, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f17550a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            j jVar = (j) this.f17551b;
            g.a aVar2 = g.f17567a;
            this.f17550a = 1;
            if (g.a.a(aVar2, this.f17552c, jVar, this) == aVar) {
                return aVar;
            }
        }
        return Unit.f21786a;
    }
}
