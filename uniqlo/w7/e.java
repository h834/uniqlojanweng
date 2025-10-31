package w7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultCacheAdapter.kt */
/* loaded from: classes.dex */
public final class e<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<T> f34075a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final jh.h f34076b;

    public e(@NotNull Class<T> clazz, @NotNull jh.h gson) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f34075a = clazz;
        this.f34076b = gson;
    }

    @Override // w7.d
    public final T a(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return (T) this.f34076b.d(this.f34075a, data);
    }

    @Override // w7.d
    @NotNull
    public final String b(T t7) {
        String j10 = this.f34076b.j(t7);
        Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
        return j10;
    }
}
