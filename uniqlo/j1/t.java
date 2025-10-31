package j1;

import j1.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
@es.e(c = "androidx.datastore.core.SingleProcessDataStore$data$1", f = "SingleProcessDataStore.kt", l = {117}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class t extends es.j implements Function2<zs.f<Object>, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f17640a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f17641b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<Object> f17642c;

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", f = "SingleProcessDataStore.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends es.j implements Function2<a0<Object>, cs.a<? super Boolean>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f17643a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a0<Object> f17644b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(a0<Object> a0Var, cs.a<? super a> aVar) {
            super(2, aVar);
            this.f17644b = a0Var;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            a aVar2 = new a(this.f17644b, aVar);
            aVar2.f17643a = obj;
            return aVar2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(a0<Object> a0Var, cs.a<? super Boolean> aVar) {
            return ((a) create(a0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            yr.i.b(obj);
            a0<Object> a0Var = (a0) this.f17643a;
            a0<Object> a0Var2 = this.f17644b;
            boolean z10 = false;
            if (!(a0Var2 instanceof b) && !(a0Var2 instanceof i) && a0Var == a0Var2) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(p<Object> pVar, cs.a<? super t> aVar) {
        super(2, aVar);
        this.f17642c = pVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        t tVar = new t(this.f17642c, aVar);
        tVar.f17641b = obj;
        return tVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(zs.f<Object> fVar, cs.a<? super Unit> aVar) {
        return ((t) create(fVar, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f17640a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            zs.f fVar = (zs.f) this.f17641b;
            p<Object> pVar = this.f17642c;
            a0 a0Var = (a0) pVar.h.b();
            if (!(a0Var instanceof b)) {
                pVar.f17590j.a(new p.a.C0250a(a0Var));
            }
            a aVar2 = new a(a0Var, null);
            this.f17640a = 1;
            if (!(fVar instanceof zs.x)) {
                Object a10 = pVar.h.a(new zs.m(new ms.v(), new u(fVar), aVar2), this);
                if (a10 != aVar) {
                    a10 = Unit.f21786a;
                }
                if (a10 != aVar) {
                    a10 = Unit.f21786a;
                }
                if (a10 != aVar) {
                    a10 = Unit.f21786a;
                }
                if (a10 == aVar) {
                    return aVar;
                }
            } else {
                ((zs.x) fVar).getClass();
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
