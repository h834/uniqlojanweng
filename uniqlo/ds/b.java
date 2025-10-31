package ds;

import es.h;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ms.c0;
import org.jetbrains.annotations.NotNull;
import yr.i;

/* compiled from: IntrinsicsJvm.kt */
/* loaded from: classes2.dex */
public class b {

    /* compiled from: IntrinsicsJvm.kt */
    /* loaded from: classes2.dex */
    public static final class a extends h {

        /* renamed from: a, reason: collision with root package name */
        public int f12330a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f12331b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1 function1, cs.a aVar) {
            super(aVar);
            this.f12331b = function1;
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f12330a;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f12330a = 2;
                    i.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f12330a = 1;
            i.b(obj);
            Function1 function1 = this.f12331b;
            Intrinsics.d(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            c0.b(1, function1);
            return function1.invoke(this);
        }
    }

    /* compiled from: IntrinsicsJvm.kt */
    /* renamed from: ds.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0168b extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public int f12332a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f12333b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0168b(cs.a aVar, CoroutineContext coroutineContext, Function1 function1) {
            super(aVar, coroutineContext);
            this.f12333b = function1;
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f12332a;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f12332a = 2;
                    i.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f12332a = 1;
            i.b(obj);
            Function1 function1 = this.f12333b;
            Intrinsics.d(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            c0.b(1, function1);
            return function1.invoke(this);
        }
    }

    /* compiled from: IntrinsicsJvm.kt */
    /* loaded from: classes2.dex */
    public static final class c extends h {

        /* renamed from: a, reason: collision with root package name */
        public int f12334a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function2 f12335b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f12336c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function2 function2, Object obj, cs.a aVar) {
            super(aVar);
            this.f12335b = function2;
            this.f12336c = obj;
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f12334a;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f12334a = 2;
                    i.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f12334a = 1;
            i.b(obj);
            Function2 function2 = this.f12335b;
            Intrinsics.d(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            c0.b(2, function2);
            return function2.invoke(this.f12336c, this);
        }
    }

    /* compiled from: IntrinsicsJvm.kt */
    /* loaded from: classes2.dex */
    public static final class d extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public int f12337a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function2 f12338b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f12339c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(cs.a aVar, CoroutineContext coroutineContext, Function2 function2, Object obj) {
            super(aVar, coroutineContext);
            this.f12338b = function2;
            this.f12339c = obj;
            Intrinsics.d(aVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f12337a;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f12337a = 2;
                    i.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f12337a = 1;
            i.b(obj);
            Function2 function2 = this.f12338b;
            Intrinsics.d(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            c0.b(2, function2);
            return function2.invoke(this.f12339c, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> cs.a<Unit> a(@NotNull Function1<? super cs.a<? super T>, ? extends Object> function1, @NotNull cs.a<? super T> completion) {
        Intrinsics.checkNotNullParameter(function1, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (function1 instanceof es.a) {
            return ((es.a) function1).create(completion);
        }
        CoroutineContext context = completion.getContext();
        if (context == e.f21798a) {
            return new a(function1, completion);
        }
        return new C0168b(completion, context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <R, T> cs.a<Unit> b(@NotNull Function2<? super R, ? super cs.a<? super T>, ? extends Object> function2, R r10, @NotNull cs.a<? super T> completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (function2 instanceof es.a) {
            return ((es.a) function2).create(r10, completion);
        }
        CoroutineContext context = completion.getContext();
        if (context == e.f21798a) {
            return new c(function2, r10, completion);
        }
        return new d(completion, context, function2, r10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> cs.a<T> c(@NotNull cs.a<? super T> aVar) {
        es.c cVar;
        cs.a<T> aVar2;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar instanceof es.c) {
            cVar = (es.c) aVar;
        } else {
            cVar = null;
        }
        if (cVar != null && (aVar2 = (cs.a<T>) cVar.intercepted()) != null) {
            return aVar2;
        }
        return aVar;
    }
}
