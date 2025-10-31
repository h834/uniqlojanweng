package c8;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteAllLiocalImpl.kt */
/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f7225a;

    public b(@NotNull c defaultSharedPreference) {
        Intrinsics.checkNotNullParameter(defaultSharedPreference, "defaultSharedPreference");
        this.f7225a = defaultSharedPreference;
    }

    @Override // c8.a
    @NotNull
    public final List<String> a() {
        return this.f7225a.a();
    }

    @Override // c8.a
    public final void b() {
        this.f7225a.b();
    }

    @Override // c8.a
    public final void c(@NotNull ArrayList l2Ids) {
        Intrinsics.checkNotNullParameter(l2Ids, "l2Ids");
        this.f7225a.c(l2Ids);
    }

    @Override // c8.a
    public final void d(@NotNull ArrayList l2Ids) {
        Intrinsics.checkNotNullParameter(l2Ids, "l2Ids");
        this.f7225a.d(l2Ids);
    }
}
