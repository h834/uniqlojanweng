package com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore;

import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.a;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import ij.m;
import java.util.ArrayList;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: PersonalizedStoreActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PersonalizedStoreActivity extends c implements he0, kp.a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11017d = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11018a;

    /* renamed from: b, reason: collision with root package name */
    public m f11019b;

    /* renamed from: c, reason: collision with root package name */
    public wi.a f11020c;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11018a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f11020c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("personalizedStoreFragNavController");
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
        v c10 = g.c(this, R.layout.activity_personalized_store);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        this.f11019b = (m) c10;
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        m mVar = this.f11019b;
        if (mVar != null) {
            wi.a aVar = new wi.a(supportFragmentManager, mVar.C.getId());
            a.C0143a c0143a = a.f11021w0;
            String storeId = getIntent().getStringExtra("store_id");
            String gender = "";
            if (storeId == null) {
                storeId = "";
            }
            boolean booleanExtra = getIntent().getBooleanExtra("floor_map_enabled", false);
            ArrayList<String> floorMapEnabledStores = getIntent().getStringArrayListExtra("floor_map_enabled_stores");
            if (floorMapEnabledStores == null) {
                floorMapEnabledStores = new ArrayList<>();
            }
            String stringExtra = getIntent().getStringExtra("selected_gender");
            if (stringExtra != null) {
                gender = stringExtra;
            }
            c0143a.getClass();
            Intrinsics.checkNotNullParameter(storeId, "storeId");
            Intrinsics.checkNotNullParameter(floorMapEnabledStores, "floorMapEnabledStores");
            Intrinsics.checkNotNullParameter(gender, "gender");
            a aVar2 = new a();
            Bundle bundle2 = new Bundle();
            bundle2.putString("store_id", storeId);
            bundle2.putBoolean("floor_map_enabled", booleanExtra);
            bundle2.putStringArrayList("floor_map_enabled_stores", floorMapEnabledStores);
            bundle2.putString("selected_gender", gender);
            aVar2.k0(bundle2);
            aVar.p(o.b(aVar2));
            wi.a.k(aVar, bundle);
            this.f11020c = aVar;
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
