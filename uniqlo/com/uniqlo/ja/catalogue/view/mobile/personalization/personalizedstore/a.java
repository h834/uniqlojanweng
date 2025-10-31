package com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore;

import an.d0;
import an.i;
import an.j;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import i.c;
import ij.kn;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.l;
import ms.r;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: PersonalizedStoreFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends wn.a {

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public static final C0143a f11021w0;

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f11022x0;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final i f11023s0 = j.a(this);

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final d0 f11024t0 = new d0("store_id", "");

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final d0 f11025u0 = new d0("floor_map_enabled", Boolean.FALSE);

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final d0 f11026v0 = new d0("selected_gender", "");

    /* compiled from: PersonalizedStoreFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0143a {
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentPersonalizedStoreBinding;");
        z.f23717a.getClass();
        f11022x0 = new h[]{lVar, new r(a.class, "storeId", "getStoreId()Ljava/lang/String;"), new r(a.class, "floorMapEnabled", "getFloorMapEnabled()Z"), new r(a.class, "selectedGender", "getSelectedGender()Ljava/lang/String;")};
        f11021w0 = new C0143a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        ArrayList<String> floorMapEnabledStores;
        super.K(bundle);
        if (bundle == null) {
            h0 t7 = t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            h<?>[] hVarArr = f11022x0;
            String storeId = (String) this.f11024t0.a(this, hVarArr[1]);
            ((Boolean) this.f11025u0.a(this, hVarArr[2])).booleanValue();
            Bundle bundle2 = this.f3302i;
            if (bundle2 != null) {
                floorMapEnabledStores = bundle2.getStringArrayList("floor_map_enabled_stores");
            } else {
                floorMapEnabledStores = null;
            }
            if (floorMapEnabledStores == null) {
                floorMapEnabledStores = new ArrayList<>();
            }
            String gender = (String) this.f11026v0.a(this, hVarArr[3]);
            Intrinsics.checkNotNullParameter(storeId, "storeId");
            Intrinsics.checkNotNullParameter(floorMapEnabledStores, "floorMapEnabledStores");
            Intrinsics.checkNotNullParameter(gender, "gender");
            e10.e(R.id.flutter_view_container, new eo.a(), null);
            e10.c(null);
            e10.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = kn.D;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        kn knVar = (kn) v.Y(inflater, R.layout.fragment_personalized_store, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(knVar, "inflate(...)");
        h<?>[] hVarArr = f11022x0;
        h<?> hVar = hVarArr[0];
        i iVar = this.f11023s0;
        iVar.b(this, hVar, knVar);
        c f10 = o.f(this);
        f10.setSupportActionBar(((kn) iVar.a(this, hVarArr[0])).C);
        ((kn) iVar.a(this, hVarArr[0])).C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        i.a supportActionBar = f10.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.p(f10.getString(R.string.text_personalization_frequently_visited_store_reccommend_infomation_title));
        }
        View view = ((kn) iVar.a(this, hVarArr[0])).f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "";
    }

    @Override // wn.a
    public final void y0() {
    }
}
