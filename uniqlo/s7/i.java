package s7;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsLocal.kt */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final File f30561a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final jh.h f30562b;

    public i(@NotNull File homeFile, @NotNull jh.h gson) {
        Intrinsics.checkNotNullParameter(homeFile, "homeFile");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f30561a = homeFile;
        this.f30562b = gson;
    }
}
