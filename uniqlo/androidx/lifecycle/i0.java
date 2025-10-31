package androidx.lifecycle;

import androidx.lifecycle.r0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class i0 implements r0.b {
    @Override // androidx.lifecycle.r0.b
    @NotNull
    public final p0 b(@NotNull Class modelClass, @NotNull w1.b extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new k0();
    }
}
