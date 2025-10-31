package yr;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LazyJVM.kt */
@Metadata
/* loaded from: classes2.dex */
public final class k<T> implements d<T>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public Function0<? extends T> f37744a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f37745b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f37746c;

    public k(Function0 initializer, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        obj = (i10 & 2) != 0 ? null : obj;
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f37744a = initializer;
        this.f37745b = o.f37751a;
        this.f37746c = obj == null ? this : obj;
    }

    @Override // yr.d
    public final boolean b() {
        if (this.f37745b != o.f37751a) {
            return true;
        }
        return false;
    }

    @Override // yr.d
    public final T getValue() {
        T t7;
        T t10 = (T) this.f37745b;
        o oVar = o.f37751a;
        if (t10 != oVar) {
            return t10;
        }
        synchronized (this.f37746c) {
            t7 = (T) this.f37745b;
            if (t7 == oVar) {
                Function0<? extends T> function0 = this.f37744a;
                Intrinsics.c(function0);
                t7 = function0.invoke();
                this.f37745b = t7;
                this.f37744a = null;
            }
        }
        return t7;
    }

    @NotNull
    public final String toString() {
        if (b()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
