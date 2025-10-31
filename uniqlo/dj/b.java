package dj;

import dj.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: ViewProperty.kt */
/* loaded from: classes2.dex */
public final class b<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f11980a;

    /* renamed from: b, reason: collision with root package name */
    public T f11981b;

    /* JADX WARN: Multi-variable type inference failed */
    public b(Object obj, @NotNull c.a invalidator) {
        Intrinsics.checkNotNullParameter(invalidator, "invalidator");
        this.f11980a = invalidator;
        this.f11981b = obj;
    }

    public final T a(Object obj, @NotNull h<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f11981b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Object obj, @NotNull h property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (!Intrinsics.a(this.f11981b, obj)) {
            this.f11981b = obj;
            this.f11980a.invoke();
        }
    }
}
