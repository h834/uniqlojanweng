package an;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyFunction.kt */
/* loaded from: classes2.dex */
public final class y0<T, U> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<U, T> f1863a;

    /* renamed from: b, reason: collision with root package name */
    public U f1864b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f1865c;

    /* compiled from: LazyFunction.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0<T, U> f1866a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0<T, U> y0Var) {
            super(0);
            this.f1866a = y0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            y0<T, U> y0Var = this.f1866a;
            Function1<U, T> function1 = y0Var.f1863a;
            U u = y0Var.f1864b;
            if (u != null) {
                return function1.invoke(u);
            }
            Intrinsics.k("argument");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y0(@NotNull Function1<? super U, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f1863a = initializer;
        this.f1865c = yr.e.a(new a(this));
    }
}
