package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.e0;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedStateViewModelFactory.kt */
/* loaded from: classes.dex */
public final class l0 extends r0.d implements r0.b {

    /* renamed from: a, reason: collision with root package name */
    public final Application f3732a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final r0.a f3733b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f3734c;

    /* renamed from: d, reason: collision with root package name */
    public final k f3735d;

    /* renamed from: e, reason: collision with root package name */
    public final q4.c f3736e;

    public l0(Application application, @NotNull q4.e owner, Bundle bundle) {
        r0.a aVar;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f3736e = owner.getSavedStateRegistry();
        this.f3735d = owner.getLifecycle();
        this.f3734c = bundle;
        this.f3732a = application;
        if (application != null) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (r0.a.f3758c == null) {
                Intrinsics.checkNotNullParameter(application, "application");
                r0.a.f3758c = new r0.a(application);
            }
            aVar = r0.a.f3758c;
            Intrinsics.c(aVar);
        } else {
            aVar = new r0.a(null);
        }
        this.f3733b = aVar;
    }

    @Override // androidx.lifecycle.r0.b
    @NotNull
    public final <T extends p0> T a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) d(modelClass, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.r0.b
    @NotNull
    public final p0 b(@NotNull Class modelClass, @NotNull w1.b extras) {
        Constructor a10;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.a(s0.f3761a);
        if (str != null) {
            if (extras.a(h0.f3718a) != null && extras.a(h0.f3719b) != null) {
                Application application = (Application) extras.a(q0.f3754a);
                boolean isAssignableFrom = a.class.isAssignableFrom(modelClass);
                if (isAssignableFrom && application != null) {
                    a10 = m0.a(m0.f3739a, modelClass);
                } else {
                    a10 = m0.a(m0.f3740b, modelClass);
                }
                if (a10 == null) {
                    return this.f3733b.b(modelClass, extras);
                }
                if (isAssignableFrom && application != null) {
                    return m0.b(modelClass, a10, application, h0.a(extras));
                }
                return m0.b(modelClass, a10, h0.a(extras));
            }
            if (this.f3735d != null) {
                return d(modelClass, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.r0.d
    public final void c(@NotNull p0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        k kVar = this.f3735d;
        if (kVar != null) {
            q4.c cVar = this.f3736e;
            Intrinsics.c(cVar);
            i.a(viewModel, cVar, kVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final p0 d(@NotNull Class modelClass, @NotNull String key) {
        Constructor a10;
        p0 b9;
        Object obj;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        k lifecycle = this.f3735d;
        if (lifecycle != null) {
            boolean isAssignableFrom = a.class.isAssignableFrom(modelClass);
            if (isAssignableFrom && this.f3732a != null) {
                a10 = m0.a(m0.f3739a, modelClass);
            } else {
                a10 = m0.a(m0.f3740b, modelClass);
            }
            if (a10 == null) {
                if (this.f3732a != null) {
                    return this.f3733b.a(modelClass);
                }
                if (r0.c.f3760a == null) {
                    r0.c.f3760a = new r0.c();
                }
                r0.c cVar = r0.c.f3760a;
                Intrinsics.c(cVar);
                return cVar.a(modelClass);
            }
            q4.c registry = this.f3736e;
            Intrinsics.c(registry);
            Bundle bundle = this.f3734c;
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Bundle a11 = registry.a(key);
            Class<? extends Object>[] clsArr = e0.f3708f;
            g0 g0Var = new g0(key, e0.a.a(a11, bundle));
            g0Var.a(lifecycle, registry);
            k.b b10 = lifecycle.b();
            if (b10 != k.b.INITIALIZED && !b10.isAtLeast(k.b.STARTED)) {
                lifecycle.a(new j(lifecycle, registry));
            } else {
                registry.d();
            }
            if (isAssignableFrom && (application = this.f3732a) != null) {
                b9 = m0.b(modelClass, a10, application, g0Var.f3716b);
            } else {
                b9 = m0.b(modelClass, a10, g0Var.f3716b);
            }
            synchronized (b9.f3751a) {
                obj = b9.f3751a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == 0) {
                    b9.f3751a.put("androidx.lifecycle.savedstate.vm.tag", g0Var);
                }
            }
            if (obj != 0) {
                g0Var = obj;
            }
            if (b9.f3753c) {
                p0.q(g0Var);
            }
            return b9;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
