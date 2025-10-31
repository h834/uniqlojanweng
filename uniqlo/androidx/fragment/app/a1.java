package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FragmentViewLifecycleOwner.java */
/* loaded from: classes.dex */
public final class a1 implements androidx.lifecycle.h, q4.e, androidx.lifecycle.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final Fragment f3342a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.t0 f3343b;

    /* renamed from: c, reason: collision with root package name */
    public r0.b f3344c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.t f3345d = null;

    /* renamed from: e, reason: collision with root package name */
    public q4.d f3346e = null;

    public a1(@NonNull Fragment fragment, @NonNull androidx.lifecycle.t0 t0Var) {
        this.f3342a = fragment;
        this.f3343b = t0Var;
    }

    public final void a(@NonNull k.a aVar) {
        this.f3345d.f(aVar);
    }

    public final void b() {
        if (this.f3345d == null) {
            this.f3345d = new androidx.lifecycle.t(this);
            Intrinsics.checkNotNullParameter(this, "owner");
            q4.d dVar = new q4.d(this);
            this.f3346e = dVar;
            dVar.a();
            androidx.lifecycle.h0.b(this);
        }
    }

    @Override // androidx.lifecycle.h
    @NonNull
    public final w1.a getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f3342a;
        Context applicationContext = fragment.g0().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        w1.b bVar = new w1.b();
        if (application != null) {
            bVar.b(androidx.lifecycle.q0.f3754a, application);
        }
        bVar.b(androidx.lifecycle.h0.f3718a, this);
        bVar.b(androidx.lifecycle.h0.f3719b, this);
        Bundle bundle = fragment.f3302i;
        if (bundle != null) {
            bVar.b(androidx.lifecycle.h0.f3720c, bundle);
        }
        return bVar;
    }

    @Override // androidx.lifecycle.h
    @NonNull
    public final r0.b getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.f3342a;
        r0.b defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.Z)) {
            this.f3344c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f3344c == null) {
            Context applicationContext = fragment.g0().getApplicationContext();
            while (true) {
                if (applicationContext instanceof ContextWrapper) {
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    }
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                } else {
                    application = null;
                    break;
                }
            }
            this.f3344c = new androidx.lifecycle.l0(application, this, fragment.f3302i);
        }
        return this.f3344c;
    }

    @Override // androidx.lifecycle.r
    @NonNull
    public final androidx.lifecycle.k getLifecycle() {
        b();
        return this.f3345d;
    }

    @Override // q4.e
    @NonNull
    public final q4.c getSavedStateRegistry() {
        b();
        return this.f3346e.f28099b;
    }

    @Override // androidx.lifecycle.u0
    @NonNull
    public final androidx.lifecycle.t0 getViewModelStore() {
        b();
        return this.f3343b;
    }
}
