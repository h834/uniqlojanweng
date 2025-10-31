package an;

import an.i;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoClearedValue.kt */
/* loaded from: classes2.dex */
public final class j {

    /* compiled from: AutoClearedValue.kt */
    /* loaded from: classes2.dex */
    public static final class a implements androidx.lifecycle.y, ms.f {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f1520a;

        public a(i.a.C0020a function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f1520a = function;
        }

        @Override // ms.f
        @NotNull
        public final Function1 a() {
            return this.f1520a;
        }

        @Override // androidx.lifecycle.y
        public final /* synthetic */ void b(Object obj) {
            this.f1520a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.y) && (obj instanceof ms.f)) {
                return Intrinsics.a(this.f1520a, ((ms.f) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return this.f1520a.hashCode();
        }
    }

    @NotNull
    public static final <T> i<T> a(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return new i<>(fragment);
    }
}
