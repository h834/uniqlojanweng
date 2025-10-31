package s4;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r4.c;

/* compiled from: FrameworkSQLiteOpenHelperFactory.kt */
/* loaded from: classes.dex */
public final class f implements c.InterfaceC0399c {
    @Override // r4.c.InterfaceC0399c
    @NotNull
    public final r4.c a(@NotNull c.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new d(configuration.f29006a, configuration.f29007b, configuration.f29008c, configuration.f29009d, configuration.f29010e);
    }
}
