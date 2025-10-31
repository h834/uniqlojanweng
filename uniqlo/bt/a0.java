package bt;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.j2;

/* compiled from: ThreadContext.kt */
/* loaded from: classes2.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f6951a = new y("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f6952b = a.f6955a;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f6953c = b.f6956a;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f6954d = c.f6957a;

    /* compiled from: ThreadContext.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function2<Object, CoroutineContext.Element, Object> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6955a = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, CoroutineContext.Element element) {
            Integer num;
            int i10;
            CoroutineContext.Element element2 = element;
            if (element2 instanceof j2) {
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 1;
                }
                if (i10 == 0) {
                    return element2;
                }
                return Integer.valueOf(i10 + 1);
            }
            return obj;
        }
    }

    /* compiled from: ThreadContext.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function2<j2<?>, CoroutineContext.Element, j2<?>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f6956a = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final j2<?> invoke(j2<?> j2Var, CoroutineContext.Element element) {
            j2<?> j2Var2 = j2Var;
            CoroutineContext.Element element2 = element;
            if (j2Var2 == null) {
                if (element2 instanceof j2) {
                    return (j2) element2;
                }
                return null;
            }
            return j2Var2;
        }
    }

    /* compiled from: ThreadContext.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function2<d0, CoroutineContext.Element, d0> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f6957a = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final d0 invoke(d0 d0Var, CoroutineContext.Element element) {
            d0 d0Var2 = d0Var;
            CoroutineContext.Element element2 = element;
            if (element2 instanceof j2) {
                j2<Object> j2Var = (j2) element2;
                String B0 = j2Var.B0(d0Var2.f6964a);
                int i10 = d0Var2.f6967d;
                d0Var2.f6965b[i10] = B0;
                d0Var2.f6967d = i10 + 1;
                d0Var2.f6966c[i10] = j2Var;
            }
            return d0Var2;
        }
    }

    public static final void a(@NotNull CoroutineContext coroutineContext, Object obj) {
        if (obj == f6951a) {
            return;
        }
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            j2<Object>[] j2VarArr = d0Var.f6966c;
            int length = j2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            while (true) {
                int i10 = length - 1;
                j2<Object> j2Var = j2VarArr[length];
                Intrinsics.c(j2Var);
                j2Var.m0(d0Var.f6965b[length]);
                if (i10 >= 0) {
                    length = i10;
                } else {
                    return;
                }
            }
        } else {
            Object fold = coroutineContext.fold(null, f6953c);
            Intrinsics.d(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((j2) fold).m0(obj);
        }
    }

    public static final Object b(@NotNull CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = coroutineContext.fold(0, f6952b);
            Intrinsics.c(obj);
        }
        if (obj == 0) {
            return f6951a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new d0(coroutineContext, ((Number) obj).intValue()), f6954d);
        }
        return ((j2) obj).B0(coroutineContext);
    }
}
