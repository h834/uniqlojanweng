package androidx.lifecycle;

import androidx.lifecycle.r0;
import org.jetbrains.annotations.NotNull;
import w1.a;

/* compiled from: HasDefaultViewModelProviderFactory.kt */
/* loaded from: classes.dex */
public interface h {
    @NotNull
    default w1.a getDefaultViewModelCreationExtras() {
        return a.C0489a.f33728b;
    }

    @NotNull
    r0.b getDefaultViewModelProviderFactory();
}
