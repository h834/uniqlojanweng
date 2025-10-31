package m5;

import es.j;
import g5.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l5.b;
import org.jetbrains.annotations.NotNull;
import ys.o;
import ys.q;

/* compiled from: ContraintControllers.kt */
@es.e(c = "androidx.work.impl.constraints.controllers.ConstraintController$track$1", f = "ContraintControllers.kt", l = {55}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class c extends j implements Function2<q<? super l5.b>, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f23106a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23107b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d<Object> f23108c;

    /* compiled from: ContraintControllers.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<Object> f23109a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f23110b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, b bVar) {
            super(0);
            this.f23109a = dVar;
            this.f23110b = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            n5.f<Object> fVar = this.f23109a.f23113a;
            b listener = this.f23110b;
            fVar.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            synchronized (fVar.f24088c) {
                if (fVar.f24089d.remove(listener) && fVar.f24089d.isEmpty()) {
                    fVar.d();
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ContraintControllers.kt */
    /* loaded from: classes.dex */
    public static final class b implements l5.a<Object> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<Object> f23111a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q<l5.b> f23112b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(d<Object> dVar, q<? super l5.b> qVar) {
            this.f23111a = dVar;
            this.f23112b = qVar;
        }

        @Override // l5.a
        public final void a(Object obj) {
            Object obj2;
            d<Object> dVar = this.f23111a;
            if (dVar.c(obj)) {
                obj2 = new b.C0287b(dVar.a());
            } else {
                obj2 = b.a.f22176a;
            }
            this.f23112b.d().l(obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d<Object> dVar, cs.a<? super c> aVar) {
        super(2, aVar);
        this.f23108c = dVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        c cVar = new c(this.f23108c, aVar);
        cVar.f23107b = obj;
        return cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(q<? super l5.b> qVar, cs.a<? super Unit> aVar) {
        return ((c) create(qVar, aVar)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f23106a;
        if (i10 != 0) {
            if (i10 == 1) {
                yr.i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            yr.i.b(obj);
            q qVar = (q) this.f23107b;
            d<Object> dVar = this.f23108c;
            b listener = new b(dVar, qVar);
            n5.f<Object> fVar = dVar.f23113a;
            fVar.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            synchronized (fVar.f24088c) {
                if (fVar.f24089d.add(listener)) {
                    if (fVar.f24089d.size() == 1) {
                        fVar.f24090e = fVar.a();
                        l.d().a(n5.g.f24091a, fVar.getClass().getSimpleName() + ": initial state = " + fVar.f24090e);
                        fVar.c();
                    }
                    listener.a(fVar.f24090e);
                }
                Unit unit = Unit.f21786a;
            }
            a aVar2 = new a(this.f23108c, listener);
            this.f23106a = 1;
            if (o.a(qVar, aVar2, this) == aVar) {
                return aVar;
            }
        }
        return Unit.f21786a;
    }
}
