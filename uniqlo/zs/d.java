package zs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ms.y;
import org.jetbrains.annotations.NotNull;
import zs.i;

/* compiled from: Distinct.kt */
/* loaded from: classes2.dex */
public final class d<T> implements e<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e<T> f39279a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<T, Object> f39280b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function2<Object, Object, Boolean> f39281c;

    /* compiled from: Distinct.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements f {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<T> f39282a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y<Object> f39283b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f<T> f39284c;

        /* compiled from: Distinct.kt */
        @es.e(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {77}, m = "emit")
        /* renamed from: zs.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0556a extends es.c {

            /* renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f39285a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a<T> f39286b;

            /* renamed from: c, reason: collision with root package name */
            public int f39287c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0556a(a<? super T> aVar, cs.a<? super C0556a> aVar2) {
                super(aVar2);
                this.f39286b = aVar;
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f39285a = obj;
                this.f39287c |= Integer.MIN_VALUE;
                return this.f39286b.d(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(d<T> dVar, y<Object> yVar, f<? super T> fVar) {
            this.f39282a = dVar;
            this.f39283b = yVar;
            this.f39284c = fVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        @Override // zs.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object d(T t7, @NotNull cs.a<? super Unit> aVar) {
            C0556a c0556a;
            int i10;
            if (aVar instanceof C0556a) {
                c0556a = (C0556a) aVar;
                int i11 = c0556a.f39287c;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0556a.f39287c = i11 - Integer.MIN_VALUE;
                    Object obj = c0556a.f39285a;
                    ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = c0556a.f39287c;
                    if (i10 == 0) {
                        if (i10 == 1) {
                            yr.i.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        yr.i.b(obj);
                        d<T> dVar = this.f39282a;
                        T t10 = (T) dVar.f39280b.invoke(t7);
                        y<Object> yVar = this.f39283b;
                        Object obj2 = yVar.f23716a;
                        if (obj2 != at.j.f6314a && dVar.f39281c.invoke(obj2, t10).booleanValue()) {
                            return Unit.f21786a;
                        }
                        yVar.f23716a = t10;
                        c0556a.f39287c = 1;
                        if (this.f39284c.d(t7, c0556a) == aVar2) {
                            return aVar2;
                        }
                    }
                    return Unit.f21786a;
                }
            }
            c0556a = new C0556a(this, aVar);
            Object obj3 = c0556a.f39285a;
            ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
            i10 = c0556a.f39287c;
            if (i10 == 0) {
            }
            return Unit.f21786a;
        }
    }

    public d(@NotNull l5.f fVar) {
        i.b bVar = i.f39294a;
        i.a aVar = i.f39295b;
        this.f39279a = fVar;
        this.f39280b = bVar;
        this.f39281c = aVar;
    }

    @Override // zs.e
    public final Object a(@NotNull f<? super T> fVar, @NotNull cs.a<? super Unit> aVar) {
        y yVar = new y();
        yVar.f23716a = (T) at.j.f6314a;
        Object a10 = this.f39279a.a(new a(this, yVar, fVar), aVar);
        if (a10 == ds.a.COROUTINE_SUSPENDED) {
            return a10;
        }
        return Unit.f21786a;
    }
}
