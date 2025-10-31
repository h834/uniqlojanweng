package com.uniqlo.ja.catalogue.view.mobile.store;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import ap.g;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.d0;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import xl.g1;
import xl.y;
import yo.j;
import zr.b0;
import zr.o;

/* compiled from: StoreActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class StoreActivity extends c implements he0, kp.a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11091d = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11092a;

    /* renamed from: b, reason: collision with root package name */
    public wi.a f11093b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final xq.a f11094c = new xq.a();

    /* compiled from: StoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static Intent a(@NotNull Activity context, y yVar, g1 g1Var, @NotNull y8.c value) {
            String str;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "storeSelectionScenario");
            boolean z10 = false;
            if (yVar != null) {
                Intent putExtra = new Intent(context, (Class<?>) StoreActivity.class).putExtra("store_selection", true);
                String str4 = yVar.f36182k;
                if (str4 == null || str4.length() == 0) {
                    z10 = true;
                }
                Intent putExtra2 = putExtra.putExtra("finish activity", z10).putExtra("product_id", str4).putExtra("product_name", yVar.h);
                ArrayList<String> arrayList = null;
                if (g1Var != null) {
                    str = g1Var.f35901n;
                } else {
                    str = null;
                }
                Intent putExtra3 = putExtra2.putExtra("l2id", str);
                if (g1Var != null) {
                    str2 = g1Var.f35900m;
                } else {
                    str2 = null;
                }
                Intent putExtra4 = putExtra3.putExtra("product_selected_skuCode", str2);
                if (g1Var != null) {
                    str3 = g1Var.f35902o;
                } else {
                    str3 = null;
                }
                Intent putExtra5 = putExtra4.putExtra("priceGroupSequence", str3);
                if (g1Var != null) {
                    arrayList = g1Var.f35898k;
                }
                Intent putStringArrayListExtra = putExtra5.putStringArrayListExtra("sku_filters", arrayList);
                Intrinsics.checkNotNullExpressionValue(putStringArrayListExtra, "putStringArrayListExtra(...)");
                Map<Integer, String> map = d0.f22509a;
                Intrinsics.checkNotNullParameter(putStringArrayListExtra, "<this>");
                Intrinsics.checkNotNullParameter("scenario", "key");
                Intrinsics.checkNotNullParameter(value, "value");
                Intent putExtra6 = putStringArrayListExtra.putExtra("scenario", (Parcelable) value);
                Intrinsics.checkNotNullExpressionValue(putExtra6, "putExtra(...)");
                return putExtra6;
            }
            Intent putExtra7 = new Intent(context, (Class<?>) StoreActivity.class).putExtra("store_selection", true).putExtra("finish activity", false);
            Intrinsics.checkNotNullExpressionValue(putExtra7, "putExtra(...)");
            Map<Integer, String> map2 = d0.f22509a;
            Intrinsics.checkNotNullParameter(putExtra7, "<this>");
            Intrinsics.checkNotNullParameter("scenario", "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Intent putExtra8 = putExtra7.putExtra("scenario", (Parcelable) value);
            Intrinsics.checkNotNullExpressionValue(putExtra8, "putExtra(...)");
            return putExtra8;
        }
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11092a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    editText.clearFocus();
                    lj.a.a(this);
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f11093b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("storeFragNavController");
        throw null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        setResult(-1);
        if (getOnBackPressedDispatcher().h) {
            super.onBackPressed();
        } else {
            if (!f().l()) {
                wi.a f10 = f();
                f10.f34280n.d(f10.f34271d);
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        wi.a aVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Fragment fragment;
        String[] strArr;
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_fragment_container);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        if (getIntent().getBooleanExtra("finish activity", false)) {
            finish();
        }
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar2 = new wi.a(supportFragmentManager, R.id.fragment_body_container);
        String str9 = "";
        if (getIntent().getBooleanExtra("store_selection", false)) {
            g.a aVar3 = ap.g.f6163s0;
            String stringExtra = getIntent().getStringExtra("product_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = getIntent().getStringExtra("product_name");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = getIntent().getStringExtra("l2id");
            if (stringExtra3 != null) {
                str9 = stringExtra3;
            }
            String stringExtra4 = getIntent().getStringExtra("product_selected_skuCode");
            String stringExtra5 = getIntent().getStringExtra("priceGroupSequence");
            Collection stringArrayListExtra = getIntent().getStringArrayListExtra("sku_filters");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = b0.f39229a;
            }
            y8.c selectionScenario = (y8.c) getIntent().getParcelableExtra("scenario");
            if (selectionScenario == null) {
                selectionScenario = y8.c.O2O;
            }
            aVar3.getClass();
            Intrinsics.checkNotNullParameter(selectionScenario, "selectionScenario");
            if (o0.f(stringExtra)) {
                fragment = new ap.g();
                aVar = aVar2;
                Bundle bundle2 = new Bundle();
                bundle2.putString("product_id", stringExtra);
                bundle2.putString("product_name", stringExtra2);
                bundle2.putString("l2id", str9);
                bundle2.putString("product_selected_skuCode", stringExtra4);
                bundle2.putString("priceGroupSequence", stringExtra5);
                if (stringArrayListExtra != null) {
                    strArr = (String[]) stringArrayListExtra.toArray(new String[0]);
                } else {
                    strArr = null;
                }
                bundle2.putStringArray("sku_filters", strArr);
                bundle2.putParcelable("scenario", selectionScenario);
                fragment.k0(bundle2);
            } else {
                aVar = aVar2;
                fragment = new ap.g();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("scenario", selectionScenario);
                fragment.k0(bundle3);
            }
        } else {
            aVar = aVar2;
            j.a aVar4 = j.A0;
            String productId = getIntent().getStringExtra("product_id");
            if (productId == null) {
                productId = "";
            }
            String productName = getIntent().getStringExtra("product_name");
            if (productName == null) {
                productName = "";
            }
            String colorName = getIntent().getStringExtra("color_name");
            if (colorName == null) {
                colorName = "";
            }
            String sizeName = getIntent().getStringExtra("size_name");
            if (sizeName == null) {
                sizeName = "";
            }
            String pldName = getIntent().getStringExtra("pld_name");
            if (pldName == null) {
                pldName = "";
                str = pldName;
            } else {
                str = "";
            }
            String stringExtra6 = getIntent().getStringExtra("color_code");
            if (stringExtra6 == null) {
                str2 = str;
            } else {
                str2 = stringExtra6;
            }
            String stringExtra7 = getIntent().getStringExtra("size_code");
            if (stringExtra7 == null) {
                str3 = str;
            } else {
                str3 = stringExtra7;
            }
            String stringExtra8 = getIntent().getStringExtra("pld_code");
            if (stringExtra8 == null) {
                str4 = str;
            } else {
                str4 = stringExtra8;
            }
            String stringExtra9 = getIntent().getStringExtra("color_display_code");
            if (stringExtra9 == null) {
                str5 = str;
            } else {
                str5 = stringExtra9;
            }
            String stringExtra10 = getIntent().getStringExtra("size_display_code");
            if (stringExtra10 == null) {
                str6 = str;
            } else {
                str6 = stringExtra10;
            }
            String stringExtra11 = getIntent().getStringExtra("pld_display_code");
            if (stringExtra11 == null) {
                str7 = str;
            } else {
                str7 = stringExtra11;
            }
            Collection skuFilters = getIntent().getStringArrayListExtra("sku_filters");
            if (skuFilters == null) {
                skuFilters = b0.f39229a;
            }
            String stringExtra12 = getIntent().getStringExtra("item_name");
            if (stringExtra12 == null) {
                str8 = str;
            } else {
                str8 = stringExtra12;
            }
            double doubleExtra = getIntent().getDoubleExtra("product_price", 0.0d);
            String l1Id = getIntent().getStringExtra("l1id");
            if (l1Id == null) {
                l1Id = str;
            }
            String l2Id = getIntent().getStringExtra("l2id");
            if (l2Id == null) {
                l2Id = str;
            }
            String stringExtra13 = getIntent().getStringExtra("product_selected_skuCode");
            String stringExtra14 = getIntent().getStringExtra("priceGroupSequence");
            aVar4.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productName, "productName");
            Intrinsics.checkNotNullParameter(colorName, "colorName");
            Intrinsics.checkNotNullParameter(sizeName, "sizeName");
            Intrinsics.checkNotNullParameter(pldName, "pldName");
            Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
            Intrinsics.checkNotNullParameter(l1Id, "l1Id");
            Intrinsics.checkNotNullParameter(l2Id, "l2Id");
            Fragment jVar = new j();
            Bundle bundle4 = new Bundle();
            bundle4.putString("product_id", productId);
            bundle4.putString("product_name", productName);
            bundle4.putString("color_name", colorName);
            bundle4.putString("size_name", sizeName);
            bundle4.putString("pld_name", pldName);
            bundle4.putString("color_code", str2);
            bundle4.putString("size_code", str3);
            bundle4.putString("pld_code", str4);
            bundle4.putString("color_display_code", str5);
            bundle4.putString("size_display_code", str6);
            bundle4.putString("pld_display_code", str7);
            bundle4.putStringArray("sku_filters", (String[]) skuFilters.toArray(new String[0]));
            bundle4.putString("item_name", str8);
            bundle4.putDouble("product_price", doubleExtra);
            bundle4.putString("l2id", l2Id);
            bundle4.putString("l1id", l1Id);
            bundle4.putString("product_selected_skuCode", stringExtra13);
            bundle4.putString("priceGroupSequence", stringExtra14);
            jVar.k0(bundle4);
            fragment = jVar;
        }
        wi.a aVar5 = aVar;
        aVar5.p(o.b(fragment));
        wi.a.k(aVar5, bundle);
        this.f11093b = aVar5;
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

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onStop() {
        this.f11094c.d();
        super.onStop();
    }
}
