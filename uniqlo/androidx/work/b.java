package androidx.work;

import androidx.work.d;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* compiled from: CoroutineWorker.kt */
@es.e(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class b extends j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f5987a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f5988b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CoroutineWorker coroutineWorker, cs.a<? super b> aVar) {
        super(2, aVar);
        this.f5988b = coroutineWorker;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new b(this.f5988b, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((b) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f5987a;
        CoroutineWorker coroutineWorker = this.f5988b;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                i.b(obj);
                this.f5987a = 1;
                obj = coroutineWorker.f();
                if (obj == aVar) {
                    return aVar;
                }
            }
            coroutineWorker.f5959f.i((d.a) obj);
        } catch (Throwable th2) {
            coroutineWorker.f5959f.j(th2);
        }
        return Unit.f21786a;
    }
}
