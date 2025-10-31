package com.uniqlo.ja.catalogue.view.mobile.startup;

import an.a0;
import an.e1;
import an.j1;
import android.animation.Animator;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import i.c;
import ij.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.v;
import zr.p;

/* compiled from: StartupActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class StartupActivity extends c implements kp.a {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final List<String> f11061f = p.e("membership", "itemSearch", "orderHistory", "storeLocator");

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11062a;

    /* renamed from: b, reason: collision with root package name */
    public fn.a f11063b;

    /* renamed from: c, reason: collision with root package name */
    public a0 f11064c;

    /* renamed from: d, reason: collision with root package name */
    public u f11065d;

    /* renamed from: e, reason: collision with root package name */
    public v f11066e;

    /* compiled from: StartupActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            StartupActivity startupActivity = StartupActivity.this;
            u uVar = startupActivity.f11065d;
            if (uVar != null) {
                uVar.C.f7660p.f32081c.removeAllListeners();
                fn.a aVar = startupActivity.f11063b;
                if (aVar != null) {
                    fn.a.j(aVar, null, false, startupActivity.getIntent(), 3);
                    startupActivity.finish();
                    return;
                } else {
                    Intrinsics.k("navigator");
                    throw null;
                }
            }
            Intrinsics.k("binding");
            throw null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
        }
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11062a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a0 a0Var = this.f11064c;
        if (a0Var != null) {
            if (a0Var instanceof j1) {
                fn.a aVar = this.f11063b;
                if (aVar != null) {
                    fn.a.j(aVar, null, false, getIntent(), 3);
                    finish();
                } else {
                    Intrinsics.k("navigator");
                    throw null;
                }
            } else {
                h1.v c10 = g.c(this, R.layout.activity_startup);
                Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
                u uVar = (u) c10;
                this.f11065d = uVar;
                if (uVar != null) {
                    uVar.C.f7660p.f32081c.addListener(new a());
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            String string = getString(R.string.text_contextual_menu_membership_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.text_contextual_menu_item_search_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int i10 = 1;
            String string3 = getString(R.string.text_contextual_menu_order_history_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = getString(R.string.text_contextual_menu_store_locator_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            List e10 = p.e(string, string2, string3, string4);
            List e11 = p.e(Integer.valueOf(R.drawable.ic_contextual_membership), Integer.valueOf(R.drawable.ic_contextual_search), Integer.valueOf(R.drawable.ic_contextual_order_history), Integer.valueOf(R.drawable.ic_contextual_store_locator));
            ArrayList arrayList = new ArrayList();
            Object systemService = getSystemService((Class<Object>) ShortcutManager.class);
            Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
            ShortcutManager shortcutManager = (ShortcutManager) systemService;
            List<String> list = f11061f;
            int size = list.size();
            int i11 = 0;
            while (i11 < size) {
                ShortcutInfo.Builder icon = new ShortcutInfo.Builder(this, list.get(i11)).setShortLabel((CharSequence) e10.get(i11)).setLongLabel((CharSequence) e10.get(i11)).setIcon(Icon.createWithResource(this, ((Number) e11.get(i11)).intValue()));
                Intent[] intentArr = new Intent[i10];
                intentArr[0] = new Intent(this, (Class<?>) HomeActivity.class).setAction(getPackageName() + "." + ((Object) list.get(i11)));
                ShortcutInfo build = icon.setIntents(intentArr).build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                arrayList.add(build);
                i11++;
                i10 = 1;
            }
            shortcutManager.setDynamicShortcuts(arrayList);
            v vVar = this.f11066e;
            if (vVar != null) {
                vVar.x0(e1.HOME.getIndex());
                return;
            } else {
                Intrinsics.k("commonPreferences");
                throw null;
            }
        }
        Intrinsics.k("featureFlagsConfiguration");
        throw null;
    }
}
