package zs;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Flow.kt */
/* loaded from: classes2.dex */
public abstract class a<T> implements e<T> {

    /* compiled from: Flow.kt */
    @es.e(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {230}, m = "collect")
    /* renamed from: zs.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0555a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public at.k f39269a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39270b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a<T> f39271c;

        /* renamed from: d, reason: collision with root package name */
        public int f39272d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0555a(a<T> aVar, cs.a<? super C0555a> aVar2) {
            super(aVar2);
            this.f39271c = aVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39270b = obj;
            this.f39272d |= Integer.MIN_VALUE;
            return this.f39271c.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // zs.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull f<? super T> fVar, @NotNull cs.a<? super Unit> aVar) {
        C0555a c0555a;
        int i10;
        Throwable th2;
        at.k kVar;
        if (aVar instanceof C0555a) {
            c0555a = (C0555a) aVar;
            int i11 = c0555a.f39272d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0555a.f39272d = i11 - Integer.MIN_VALUE;
                Object obj = c0555a.f39270b;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = c0555a.f39272d;
                if (i10 == 0) {
                    if (i10 == 1) {
                        kVar = c0555a.f39269a;
                        try {
                            yr.i.b(obj);
                        } catch (Throwable th3) {
                            th2 = th3;
                            kVar.releaseIntercepted();
                            throw th2;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    at.k kVar2 = new at.k(fVar, c0555a.getContext());
                    try {
                        c0555a.f39269a = kVar2;
                        c0555a.f39272d = 1;
                        Object invoke = ((q) this).f39327a.invoke(kVar2, c0555a);
                        if (invoke != aVar2) {
                            invoke = Unit.f21786a;
                        }
                        if (invoke == aVar2) {
                            return aVar2;
                        }
                        kVar = kVar2;
                    } catch (Throwable th4) {
                        th2 = th4;
                        kVar = kVar2;
                        kVar.releaseIntercepted();
                        throw th2;
                    }
                }
                kVar.releaseIntercepted();
                return Unit.f21786a;
            }
        }
        c0555a = new C0555a(this, aVar);
        Object obj2 = c0555a.f39270b;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = c0555a.f39272d;
        if (i10 == 0) {
        }
        kVar.releaseIntercepted();
        return Unit.f21786a;
    }
}
