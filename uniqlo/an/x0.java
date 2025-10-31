package an;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyFunction.kt */
/* loaded from: classes2.dex */
public final class x0<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<T> f1811a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final yr.d f1812b;

    /* compiled from: LazyFunction.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x0<T> f1813a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(x0<T> x0Var) {
            super(0);
            this.f1813a = x0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return this.f1813a.f1811a.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x0(@NotNull Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f1811a = initializer;
        this.f1812b = yr.e.a(new a(this));
    }
}
