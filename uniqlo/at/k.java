package at;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ls.n;
import org.jetbrains.annotations.NotNull;
import ws.r1;

/* compiled from: SafeCollector.kt */
/* loaded from: classes2.dex */
public final class k<T> extends es.c implements zs.f<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final zs.f<T> f6316a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f6317b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6318c;

    /* renamed from: d, reason: collision with root package name */
    public CoroutineContext f6319d;

    /* renamed from: e, reason: collision with root package name */
    public cs.a<? super Unit> f6320e;

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function2<Integer, CoroutineContext.Element, Integer> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6321a = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Integer invoke(Integer num, CoroutineContext.Element element) {
            return Integer.valueOf(num.intValue() + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull zs.f<? super T> fVar, @NotNull CoroutineContext coroutineContext) {
        super(i.f6312a, kotlin.coroutines.e.f21798a);
        this.f6316a = fVar;
        this.f6317b = coroutineContext;
        this.f6318c = ((Number) coroutineContext.fold(0, a.f6321a)).intValue();
    }

    @Override // zs.f
    public final Object d(T t7, @NotNull cs.a<? super Unit> frame) {
        try {
            Object e10 = e(frame, t7);
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            if (e10 == aVar) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            if (e10 == aVar) {
                return e10;
            }
            return Unit.f21786a;
        } catch (Throwable th2) {
            this.f6319d = new g(frame.getContext(), th2);
            throw th2;
        }
    }

    public final Object e(cs.a<? super Unit> aVar, T t7) {
        CoroutineContext context = aVar.getContext();
        r1.c(context);
        CoroutineContext coroutineContext = this.f6319d;
        if (coroutineContext != context) {
            if (!(coroutineContext instanceof g)) {
                if (((Number) context.fold(0, new m(this))).intValue() == this.f6318c) {
                    this.f6319d = context;
                } else {
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f6317b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
                }
            } else {
                throw new IllegalStateException(kotlin.text.g.b("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((g) coroutineContext).f6310a + ", but then emission attempt of value '" + t7 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
        }
        this.f6320e = aVar;
        n<zs.f<Object>, Object, cs.a<? super Unit>, Object> nVar = l.f6322a;
        zs.f<T> fVar = this.f6316a;
        Intrinsics.d(fVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object a10 = nVar.a(fVar, t7, this);
        if (!Intrinsics.a(a10, ds.a.COROUTINE_SUSPENDED)) {
            this.f6320e = null;
        }
        return a10;
    }

    @Override // es.a, es.d
    public final es.d getCallerFrame() {
        cs.a<? super Unit> aVar = this.f6320e;
        if (aVar instanceof es.d) {
            return (es.d) aVar;
        }
        return null;
    }

    @Override // es.c, cs.a
    @NotNull
    public final CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.f6319d;
        if (coroutineContext == null) {
            return kotlin.coroutines.e.f21798a;
        }
        return coroutineContext;
    }

    @Override // es.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // es.a
    @NotNull
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable a10 = yr.h.a(obj);
        if (a10 != null) {
            this.f6319d = new g(getContext(), a10);
        }
        cs.a<? super Unit> aVar = this.f6320e;
        if (aVar != null) {
            aVar.resumeWith(obj);
        }
        return ds.a.COROUTINE_SUSPENDED;
    }

    @Override // es.c, es.a
    public final void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
