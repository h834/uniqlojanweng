package zs;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
public final class b<T> extends c<T> {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function2<ys.q<? super T>, cs.a<? super Unit>, Object> f39273e;

    /* compiled from: Builders.kt */
    @es.e(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {334}, m = "collectTo")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public ys.q f39274a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39275b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b<T> f39276c;

        /* renamed from: d, reason: collision with root package name */
        public int f39277d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b<T> bVar, cs.a<? super a> aVar) {
            super(aVar);
            this.f39276c = bVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39275b = obj;
            this.f39277d |= Integer.MIN_VALUE;
            return this.f39276c.b(null, this);
        }
    }

    public b(m5.c cVar) {
        super(cVar, kotlin.coroutines.e.f21798a, -2, ys.a.SUSPEND);
        this.f39273e = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // at.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull ys.q<? super T> qVar, @NotNull cs.a<? super Unit> aVar) {
        a aVar2;
        int i10;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
            int i11 = aVar2.f39277d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f39277d = i11 - Integer.MIN_VALUE;
                Object obj = aVar2.f39275b;
                ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                i10 = aVar2.f39277d;
                if (i10 == 0) {
                    if (i10 == 1) {
                        qVar = aVar2.f39274a;
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    aVar2.f39274a = qVar;
                    aVar2.f39277d = 1;
                    Object invoke = this.f39278d.invoke(qVar, aVar2);
                    if (invoke != aVar3) {
                        invoke = Unit.f21786a;
                    }
                    if (invoke == aVar3) {
                        return aVar3;
                    }
                }
                if (!qVar.m()) {
                    return Unit.f21786a;
                }
                throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
            }
        }
        aVar2 = new a(this, aVar);
        Object obj2 = aVar2.f39275b;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = aVar2.f39277d;
        if (i10 == 0) {
        }
        if (!qVar.m()) {
        }
    }
}
