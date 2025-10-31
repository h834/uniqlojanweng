package com.uniqlo.ja.catalogue.view.mobile.login;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import dp.m;
import fo.g2;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import org.jetbrains.annotations.NotNull;
import wi.d;
import zr.o;

/* compiled from: NewWebLoginActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class NewWebLoginActivity extends c implements a, he0 {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10958c = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10959a;

    /* renamed from: b, reason: collision with root package name */
    public wi.a f10960b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10959a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10960b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("fragNavController");
        throw null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        if (getOnBackPressedDispatcher().h) {
            super.onBackPressed();
        } else {
            if (f().l()) {
                super.onBackPressed();
                return;
            }
            wi.a f10 = f();
            f10.f34280n.d(f10.f34271d);
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login);
        String string = getResources().getString(R.string.login);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        d.a aVar = new d.a();
        aVar.f34288c = true;
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar2 = new wi.a(supportFragmentManager, R.id.fragment_container);
        aVar2.f34271d = new d(aVar);
        int i10 = m.X0;
        aVar2.p(o.b(m.a.b(null, string)));
        wi.a.k(aVar2, bundle);
        this.f10960b = aVar2;
    }

    public final void t() {
        wi.a aVar = this.f10960b;
        if (aVar != null) {
            if (aVar.f() instanceof g2) {
                wi.a aVar2 = this.f10960b;
                if (aVar2 != null) {
                    Fragment f10 = aVar2.f();
                    Intrinsics.d(f10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.product.ProductParentFragment");
                    wi.a aVar3 = ((g2) f10).f14081f0;
                    if (aVar3 != null) {
                        try {
                            aVar3.f34280n.d(aVar3.f34271d);
                            return;
                        } catch (Exception unused) {
                            wi.a aVar4 = this.f10960b;
                            if (aVar4 != null) {
                                if (!aVar4.l()) {
                                    wi.a aVar5 = this.f10960b;
                                    if (aVar5 != null) {
                                        aVar5.f34280n.d(aVar5.f34271d);
                                        return;
                                    } else {
                                        Intrinsics.k("fragNavController");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            Intrinsics.k("fragNavController");
                            throw null;
                        }
                    }
                    return;
                }
                Intrinsics.k("fragNavController");
                throw null;
            }
            return;
        }
        Intrinsics.k("fragNavController");
        throw null;
    }
}
