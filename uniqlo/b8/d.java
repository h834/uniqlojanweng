package b8;

import cr.k;
import hr.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l7.q;
import ms.j;
import org.jetbrains.annotations.NotNull;
import yq.e;

/* compiled from: ObservableExt.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final te.c f6664a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f6665b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f6666c;

    /* compiled from: ObservableExt.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6667a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f21786a;
        }
    }

    /* compiled from: ObservableExt.kt */
    /* loaded from: classes.dex */
    public static final class b extends j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f6668a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            d.f6664a.c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ObservableExt.kt */
    /* loaded from: classes.dex */
    public static final class c extends j implements Function1<Object, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f6669a = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: ObservableExt.kt */
    /* renamed from: b8.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0073d implements e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f6670a;

        public C0073d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f6670a = function;
        }

        @Override // yq.e
        public final /* synthetic */ void accept(Object obj) {
            this.f6670a.invoke(obj);
        }
    }

    static {
        te.c a10 = te.c.a();
        Intrinsics.checkNotNullExpressionValue(a10, "getInstance(...)");
        f6664a = a10;
        c cVar = c.f6669a;
        f6665b = b.f6668a;
        f6666c = a.f6667a;
    }

    public static k a(h0 h0Var, String className, Function1 onNext) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter("setupSubscriber", "methodName");
        b onError = f6665b;
        Intrinsics.checkNotNullParameter(onError, "onError");
        a onComplete = f6666c;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        te.c cVar = f6664a;
        cVar.d("className", className);
        cVar.d("methodName", "setupSubscriber");
        xq.b v4 = h0Var.v(new C0073d(onNext), new C0073d(onError), new q(onComplete, 2));
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        return (k) v4;
    }
}
