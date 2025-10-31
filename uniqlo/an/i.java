package an;

import an.j;
import androidx.fragment.app.Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoClearedValue.kt */
/* loaded from: classes2.dex */
public final class i<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Fragment f1509a;

    /* renamed from: b, reason: collision with root package name */
    public T f1510b;

    /* compiled from: AutoClearedValue.kt */
    /* loaded from: classes2.dex */
    public static final class a implements androidx.lifecycle.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i<T> f1511a;

        /* compiled from: AutoClearedValue.kt */
        /* renamed from: an.i$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0020a extends ms.j implements Function1<androidx.lifecycle.r, Unit> {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ i<T> f1512a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0020a(i<T> iVar) {
                super(1);
                this.f1512a = iVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(androidx.lifecycle.r rVar) {
                androidx.lifecycle.k lifecycle;
                androidx.lifecycle.r rVar2 = rVar;
                if (rVar2 != null && (lifecycle = rVar2.getLifecycle()) != null) {
                    lifecycle.a(new h(this.f1512a));
                }
                return Unit.f21786a;
            }
        }

        public a(i<T> iVar) {
            this.f1511a = iVar;
        }

        @Override // androidx.lifecycle.d
        public final void c(@NotNull androidx.lifecycle.r owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            i<T> iVar = this.f1511a;
            Fragment fragment = iVar.f1509a;
            fragment.Y.d(fragment, new j.a(new C0020a(iVar)));
        }
    }

    public i(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f1509a = fragment;
        fragment.W.a(new a(this));
    }

    @NotNull
    public final T a(@NotNull Fragment thisRef, @NotNull ts.h<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T t7 = this.f1510b;
        if (t7 != null) {
            return t7;
        }
        throw new IllegalStateException("should never call auto-cleared-value get when it might not be available");
    }

    public final void b(@NotNull Fragment thisRef, @NotNull ts.h<?> property, @NotNull T value) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f1510b = value;
    }
}
