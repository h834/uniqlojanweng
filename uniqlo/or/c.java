package or;

import ar.a;
import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import cr.f;
import cr.g;
import cr.k;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import wq.p;

/* compiled from: subscribers.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a */
    public static final C0354c f26908a = C0354c.f26913a;

    /* renamed from: b */
    public static final b f26909b = b.f26912a;

    /* renamed from: c */
    public static final a f26910c = a.f26911a;

    /* compiled from: subscribers.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Unit> {

        /* renamed from: a */
        public static final a f26911a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f21786a;
        }
    }

    /* compiled from: subscribers.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function1<Throwable, Unit> {

        /* renamed from: a */
        public static final b f26912a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: subscribers.kt */
    /* renamed from: or.c$c */
    /* loaded from: classes2.dex */
    public static final class C0354c extends j implements Function1<Object, Unit> {

        /* renamed from: a */
        public static final C0354c f26913a = new C0354c();

        public C0354c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [or.e] */
    public static final <T> yq.e<T> a(Function1<? super T, Unit> function1) {
        if (function1 == f26908a) {
            a.i iVar = ar.a.f6229d;
            Intrinsics.checkNotNullExpressionValue(iVar, "Functions.emptyConsumer()");
            return iVar;
        }
        if (function1 != null) {
            function1 = new e(function1);
        }
        return (yq.e) function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [or.d] */
    public static final yq.a b(Function0<Unit> function0) {
        if (function0 == f26910c) {
            a.h hVar = ar.a.f6228c;
            Intrinsics.checkNotNullExpressionValue(hVar, "Functions.EMPTY_ACTION");
            return hVar;
        }
        if (function0 != null) {
            function0 = new d(function0);
        }
        return (yq.a) function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [or.e] */
    public static final yq.e<Throwable> c(Function1<? super Throwable, Unit> function1) {
        if (function1 == f26909b) {
            a.m mVar = ar.a.f6230e;
            Intrinsics.checkNotNullExpressionValue(mVar, "Functions.ON_ERROR_MISSING");
            return mVar;
        }
        if (function1 != null) {
            function1 = new e(function1);
        }
        return (yq.e) function1;
    }

    @NotNull
    public static final g d(@NotNull p subscribeBy, @NotNull Function1 onError, @NotNull Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(subscribeBy, "$this$subscribeBy");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        g h = subscribeBy.h(a(onSuccess), c(onError));
        Intrinsics.checkNotNullExpressionValue(h, "subscribe(onSuccess.asCo…rror.asOnErrorConsumer())");
        return h;
    }

    @NotNull
    public static final k e(@NotNull wq.j subscribeBy, @NotNull Function1 onError, @NotNull Function0 onComplete, @NotNull Function1 onNext) {
        Intrinsics.checkNotNullParameter(subscribeBy, "$this$subscribeBy");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        xq.b v4 = subscribeBy.v(a(onNext), c(onError), b(onComplete));
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(onNext.asConsu…ete.asOnCompleteAction())");
        return (k) v4;
    }

    @NotNull
    public static final xq.b f(@NotNull wq.b subscribeBy, @NotNull Function1<? super Throwable, Unit> onError, @NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(subscribeBy, "$this$subscribeBy");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        b bVar = f26909b;
        if (onError == bVar && onComplete == f26910c) {
            xq.b m4 = subscribeBy.m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe()");
            return m4;
        }
        if (onError == bVar) {
            d dVar = new d(onComplete);
            subscribeBy.getClass();
            f fVar = new f(dVar);
            subscribeBy.b(fVar);
            Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(onComplete)");
            return fVar;
        }
        yq.a b9 = b(onComplete);
        e eVar = new e(onError);
        subscribeBy.getClass();
        Objects.requireNonNull(b9, "onComplete is null");
        f fVar2 = new f(b9, eVar);
        subscribeBy.b(fVar2);
        Intrinsics.checkNotNullExpressionValue(fVar2, "subscribe(onComplete.asO…ion(), Consumer(onError))");
        return fVar2;
    }

    public static /* synthetic */ k h(wq.j jVar, Function1 function1, PaymentCardFragment.g gVar, Function1 function12, int i10) {
        if ((i10 & 1) != 0) {
            function1 = f26909b;
        }
        Function0 function0 = gVar;
        if ((i10 & 2) != 0) {
            function0 = f26910c;
        }
        if ((i10 & 4) != 0) {
            function12 = f26908a;
        }
        return e(jVar, function1, function0, function12);
    }

    public static fr.b i(wq.g subscribeBy, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(subscribeBy, "$this$subscribeBy");
        b onError = f26909b;
        Intrinsics.checkNotNullParameter(onError, "onError");
        a onComplete = f26910c;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        xq.b d5 = subscribeBy.d(a(onSuccess), c(onError), b(onComplete));
        Intrinsics.checkNotNullExpressionValue(d5, "subscribe(onSuccess.asCo…ete.asOnCompleteAction())");
        return (fr.b) d5;
    }

    public static /* synthetic */ xq.b j(wq.b bVar, Function1 function1, Function0 function0, int i10) {
        if ((i10 & 1) != 0) {
            function1 = f26909b;
        }
        if ((i10 & 2) != 0) {
            function0 = f26910c;
        }
        return f(bVar, function1, function0);
    }
}
