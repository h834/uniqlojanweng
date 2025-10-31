package ps;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: ObservableProperty.kt */
/* loaded from: classes2.dex */
public abstract class a<V> {

    /* renamed from: a, reason: collision with root package name */
    public V f27965a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Number number) {
        this.f27965a = number;
    }

    public abstract void a(@NotNull h hVar);

    public final V b(Object obj, @NotNull h<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f27965a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Object obj, @NotNull h property) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(property, "property");
        this.f27965a = obj;
        a(property);
    }

    @NotNull
    public final String toString() {
        return "ObservableProperty(value=" + this.f27965a + ')';
    }
}
