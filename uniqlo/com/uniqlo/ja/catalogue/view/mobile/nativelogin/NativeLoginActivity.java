package com.uniqlo.ja.catalogue.view.mobile.nativelogin;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: NativeLoginActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class NativeLoginActivity extends c implements kp.a, he0 {

    /* renamed from: a, reason: collision with root package name */
    public wi.a f10974a;

    /* renamed from: b, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10975b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10975b;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10974a;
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
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar = new wi.a(supportFragmentManager, R.id.fragment_container);
        a.f10976k0.getClass();
        aVar.p(o.b(new a()));
        wi.a.k(aVar, bundle);
        this.f10974a = aVar;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
