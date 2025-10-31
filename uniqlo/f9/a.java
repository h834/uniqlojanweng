package f9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConvertibleDelegates.kt */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public T f13628a;

    public a(T t7) {
        this.f13628a = t7;
    }

    public final T a(Object obj, @NotNull ts.h<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f13628a;
    }

    public final void b(Object obj, @NotNull ts.h property) {
        Intrinsics.checkNotNullParameter(property, "property");
        e eVar = (e) this;
        this.f13628a = (T) eVar.f13638b.invoke(obj);
        Intrinsics.checkNotNullParameter(property, "property");
        eVar.f13639c.invalidate();
    }
}
