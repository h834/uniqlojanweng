package sj;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: AccountMenuGroup.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a> f30843a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<a> f30844b;

    public b(@NotNull ArrayList setting, @NotNull ArrayList logout) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(logout, "logout");
        this.f30843a = setting;
        this.f30844b = logout;
        z.D(logout, setting);
    }
}
