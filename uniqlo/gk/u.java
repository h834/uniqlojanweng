package gk;

import android.content.res.Resources;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResourceProviderImpl.kt */
/* loaded from: classes2.dex */
public final class u implements t {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Resources f14868a;

    public u(@NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f14868a = resources;
    }

    @Override // gk.t
    public final String a(int i10, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return this.f14868a.getString(i10, Arrays.copyOf(args, args.length));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // gk.t
    @NotNull
    public final String getString(int i10) {
        String string = this.f14868a.getString(i10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
