package lk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkViewModel.kt */
/* loaded from: classes2.dex */
public final class c extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final lk.a f22557p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f22558q;

    /* compiled from: DeeplinkViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function1<Throwable, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            c.this.f22558q.c(Boolean.TRUE);
            return Unit.f21786a;
        }
    }

    /* compiled from: DeeplinkViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function1<zm.a, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(zm.a aVar) {
            zm.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            c.this.f22558q.c(Boolean.valueOf(it.f39066r));
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull lk.a useCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f22557p = useCase;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f22558q = D;
        or.a.a(or.c.h(useCase.h3(), new a(), null, new b(), 2), this.f29715i);
    }
}
