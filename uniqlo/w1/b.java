package w1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w1.a;

/* compiled from: CreationExtras.kt */
/* loaded from: classes.dex */
public final class b extends a {
    public b() {
        this(a.C0489a.f33728b);
    }

    public final <T> T a(@NotNull a.b<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f33727a.get(key);
    }

    public final <T> void b(@NotNull a.b<T> key, T t7) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f33727a.put(key, t7);
    }

    public b(@NotNull a initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        this.f33727a.putAll(initialExtras.f33727a);
    }
}
