package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.e0;
import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q4.c;
import w1.a;

/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f3718a = new b();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f3719b = new c();

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f3720c = new a();

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class a implements a.b<Bundle> {
    }

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class b implements a.b<q4.e> {
    }

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class c implements a.b<u0> {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r4.isEmpty() == true) goto L28;
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final e0 a(@NotNull w1.b bVar) {
        j0 j0Var;
        Bundle bundle;
        boolean z10;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        q4.e eVar = (q4.e) bVar.a(f3718a);
        if (eVar != null) {
            u0 u0Var = (u0) bVar.a(f3719b);
            if (u0Var != null) {
                Bundle bundle2 = (Bundle) bVar.a(f3720c);
                String key = (String) bVar.a(s0.f3761a);
                if (key != null) {
                    Intrinsics.checkNotNullParameter(eVar, "<this>");
                    c.b b9 = eVar.getSavedStateRegistry().b();
                    if (b9 instanceof j0) {
                        j0Var = (j0) b9;
                    } else {
                        j0Var = null;
                    }
                    if (j0Var != null) {
                        Intrinsics.checkNotNullParameter(u0Var, "<this>");
                        k0 k0Var = (k0) new r0(u0Var, new i0()).b(k0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
                        e0 e0Var = (e0) k0Var.f3731d.get(key);
                        if (e0Var == null) {
                            Class<? extends Object>[] clsArr = e0.f3708f;
                            Intrinsics.checkNotNullParameter(key, "key");
                            j0Var.b();
                            Bundle bundle3 = j0Var.f3725c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(key);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = j0Var.f3725c;
                            if (bundle4 != null) {
                                bundle4.remove(key);
                            }
                            Bundle bundle5 = j0Var.f3725c;
                            if (bundle5 != null) {
                                z10 = true;
                            }
                            z10 = false;
                            if (z10) {
                                j0Var.f3725c = null;
                            }
                            e0 a10 = e0.a.a(bundle, bundle2);
                            k0Var.f3731d.put(key, a10);
                            return a10;
                        }
                        return e0Var;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends q4.e & u0> void b(@NotNull T t7) {
        boolean z10;
        Intrinsics.checkNotNullParameter(t7, "<this>");
        k.b b9 = t7.getLifecycle().b();
        if (b9 != k.b.INITIALIZED && b9 != k.b.CREATED) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (t7.getSavedStateRegistry().b() == null) {
                j0 j0Var = new j0(t7.getSavedStateRegistry(), t7);
                t7.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", j0Var);
                t7.getLifecycle().a(new f0(j0Var));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
