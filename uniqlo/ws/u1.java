package ws;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import ws.t1;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1 extends ms.i implements ls.n<t1, et.f<?>, Object, Unit> {

    /* renamed from: q, reason: collision with root package name */
    public static final u1 f34997q = new u1();

    public u1() {
        super(3, t1.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // ls.n
    public final Unit a(t1 t1Var, et.f<?> fVar, Object obj) {
        t1 t1Var2 = t1Var;
        et.f<?> fVar2 = fVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f34974a;
        while (true) {
            Object F = t1Var2.F();
            if (!(F instanceof j1)) {
                if (!(F instanceof w)) {
                    F = w1.a(F);
                }
                fVar2.f(F);
            } else if (t1Var2.S(F) >= 0) {
                fVar2.b(t1Var2.invokeOnCompletion(new t1.d(fVar2)));
                break;
            }
        }
        return Unit.f21786a;
    }
}
