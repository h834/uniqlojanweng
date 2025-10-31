package androidx.lifecycle;

import androidx.lifecycle.k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q4.c;

/* compiled from: LegacySavedStateHandleController.kt */
/* loaded from: classes.dex */
public final class i {

    /* compiled from: LegacySavedStateHandleController.kt */
    /* loaded from: classes.dex */
    public static final class a implements c.a {
        @Override // q4.c.a
        public final void a(@NotNull q4.e owner) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (owner instanceof u0) {
                t0 viewModelStore = ((u0) owner).getViewModelStore();
                q4.c savedStateRegistry = owner.getSavedStateRegistry();
                viewModelStore.getClass();
                Iterator it = new HashSet(viewModelStore.f3772a.keySet()).iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    linkedHashMap = viewModelStore.f3772a;
                    if (!hasNext) {
                        break;
                    }
                    String key = (String) it.next();
                    Intrinsics.checkNotNullParameter(key, "key");
                    p0 p0Var = (p0) linkedHashMap.get(key);
                    Intrinsics.c(p0Var);
                    i.a(p0Var, savedStateRegistry, owner.getLifecycle());
                }
                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                    savedStateRegistry.d();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
        }
    }

    public static final void a(@NotNull p0 viewModel, @NotNull q4.c registry, @NotNull k lifecycle) {
        Object obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        HashMap hashMap = viewModel.f3751a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = viewModel.f3751a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        g0 g0Var = (g0) obj;
        if (g0Var != null && !g0Var.f3717c) {
            g0Var.a(lifecycle, registry);
            k.b b9 = lifecycle.b();
            if (b9 != k.b.INITIALIZED && !b9.isAtLeast(k.b.STARTED)) {
                lifecycle.a(new j(lifecycle, registry));
            } else {
                registry.d();
            }
        }
    }
}
