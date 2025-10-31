package j1;

import j1.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
@es.e(c = "androidx.datastore.core.SingleProcessDataStore$actor$3", f = "SingleProcessDataStore.kt", l = {239, 242}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class s extends es.j implements Function2<p.a<Object>, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f17637a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f17638b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<Object> f17639c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(p<Object> pVar, cs.a<? super s> aVar) {
        super(2, aVar);
        this.f17639c = pVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        s sVar = new s(this.f17639c, aVar);
        sVar.f17638b = obj;
        return sVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p.a<Object> aVar, cs.a<? super Unit> aVar2) {
        return ((s) create(aVar, aVar2)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Object obj3 = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f17637a;
        if (i10 != 0) {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yr.i.b(obj);
        } else {
            yr.i.b(obj);
            p.a aVar = (p.a) this.f17638b;
            boolean z10 = aVar instanceof p.a.C0250a;
            p<Object> pVar = this.f17639c;
            if (z10) {
                p.a.C0250a c0250a = (p.a.C0250a) aVar;
                this.f17637a = 1;
                a0 a0Var = (a0) pVar.h.b();
                if (!(a0Var instanceof b)) {
                    if (a0Var instanceof k) {
                        if (a0Var == c0250a.f17591a) {
                            obj2 = pVar.g(this);
                            if (obj2 != obj3) {
                                obj2 = Unit.f21786a;
                            }
                            if (obj2 == obj3) {
                                return obj3;
                            }
                        }
                    } else if (Intrinsics.a(a0Var, b0.f17549a)) {
                        obj2 = pVar.g(this);
                        if (obj2 != obj3) {
                            obj2 = Unit.f21786a;
                        }
                        if (obj2 == obj3) {
                        }
                    } else if (a0Var instanceof i) {
                        throw new IllegalStateException("Can't read in final state.".toString());
                    }
                }
                obj2 = Unit.f21786a;
                if (obj2 == obj3) {
                }
            } else if (aVar instanceof p.a.b) {
                this.f17637a = 2;
                if (p.c(pVar, (p.a.b) aVar, this) == obj3) {
                    return obj3;
                }
            }
        }
        return Unit.f21786a;
    }
}
