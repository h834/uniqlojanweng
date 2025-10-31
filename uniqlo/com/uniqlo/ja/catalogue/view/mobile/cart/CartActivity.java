package com.uniqlo.ja.catalogue.view.mobile.cart;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: CartActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CartActivity extends c implements kp.a, he0 {

    /* renamed from: a, reason: collision with root package name */
    public ij.a f10851a;

    /* renamed from: b, reason: collision with root package name */
    public wi.a f10852b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        return a();
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10852b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("cartFragNavController");
        throw null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_cart);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        this.f10851a = (ij.a) c10;
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ij.a aVar = this.f10851a;
        if (aVar != null) {
            wi.a aVar2 = new wi.a(supportFragmentManager, aVar.C.getId());
            a.f10853j0.getClass();
            aVar2.p(o.b(new a()));
            wi.a.k(aVar2, bundle);
            this.f10852b = aVar2;
            return;
        }
        Intrinsics.k("binding");
        throw null;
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
