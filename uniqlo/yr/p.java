package yr;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Lazy.kt */
/* loaded from: classes2.dex */
public final class p<T> implements d<T>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public Function0<? extends T> f37752a;

    /* renamed from: b, reason: collision with root package name */
    public Object f37753b;

    public p(@NotNull Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f37752a = initializer;
        this.f37753b = o.f37751a;
    }

    @Override // yr.d
    public final boolean b() {
        if (this.f37753b != o.f37751a) {
            return true;
        }
        return false;
    }

    @Override // yr.d
    public final T getValue() {
        if (this.f37753b == o.f37751a) {
            Function0<? extends T> function0 = this.f37752a;
            Intrinsics.c(function0);
            this.f37753b = function0.invoke();
            this.f37752a = null;
        }
        return (T) this.f37753b;
    }

    @NotNull
    public final String toString() {
        if (b()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
