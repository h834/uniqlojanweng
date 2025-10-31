package com.uniqlo.ja.catalogue.view.mobile.onboarding;

import an.p;
import an.r;
import an.s;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.lifecycle.r0;
import androidx.viewpager2.widget.ViewPager2;
import ar.a;
import b8.d;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import hr.h0;
import hr.l;
import hr.w0;
import ij.i;
import ir.m;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.n;
import ms.j;
import ol.e;
import org.jetbrains.annotations.NotNull;
import zn.f;
import zn.k;

/* compiled from: NewOnboardingActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class NewOnboardingActivity extends i.c implements kp.a, je0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f10989r = 0;

    /* renamed from: a, reason: collision with root package name */
    public fn.a f10990a;

    /* renamed from: b, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10991b;

    /* renamed from: c, reason: collision with root package name */
    public r0.b f10992c;

    /* renamed from: d, reason: collision with root package name */
    public r f10993d;

    /* renamed from: e, reason: collision with root package name */
    public e f10994e;

    /* renamed from: f, reason: collision with root package name */
    public i f10995f;

    /* renamed from: i, reason: collision with root package name */
    public k f10996i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final xq.a f10997p = new xq.a();

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final f.c<String[]> f10998q;

    /* compiled from: NewOnboardingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            NewOnboardingActivity.this.u().z();
            return Unit.f21786a;
        }
    }

    /* compiled from: NewOnboardingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            NewOnboardingActivity.this.u().z();
            return Unit.f21786a;
        }
    }

    /* compiled from: NewOnboardingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            NewOnboardingActivity.this.u().z();
            return Unit.f21786a;
        }
    }

    public NewOnboardingActivity() {
        a aVar = new a();
        b bVar = new b();
        c cVar = new c();
        Intrinsics.checkNotNullParameter(this, "<this>");
        f.c<String[]> registerForActivityResult = registerForActivityResult(new g.c(), new n(aVar, this, bVar, cVar));
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.f10998q = registerForActivityResult;
    }

    public static final void t(NewOnboardingActivity newOnboardingActivity) {
        List list;
        List list2;
        String str;
        i.a supportActionBar = newOnboardingActivity.getSupportActionBar();
        if (supportActionBar != null) {
            ol.a.Companion.getClass();
            list = ol.a.allNewOnboardings;
            if (list.size() == 1) {
                str = "";
            } else {
                i iVar = newOnboardingActivity.f10995f;
                if (iVar != null) {
                    int currentItem = iVar.E.getCurrentItem() + 1;
                    list2 = ol.a.allNewOnboardings;
                    str = currentItem + " / " + list2.size();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            supportActionBar.p(str);
        }
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10991b;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return false;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        i iVar = this.f10995f;
        if (iVar != null) {
            if (iVar.E.getCurrentItem() == 0) {
                super.onBackPressed();
                return;
            }
            u();
            i iVar2 = this.f10995f;
            if (iVar2 != null) {
                ViewPager2 viewPager = iVar2.E;
                Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
                Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                viewPager.c(viewPager.getCurrentItem() - 1, true);
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        l a10;
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_new_onboarding);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        this.f10995f = (i) c10;
        r0.b bVar = this.f10992c;
        if (bVar != null) {
            e eVar = (e) new r0(this, bVar).a(e.class);
            Intrinsics.checkNotNullParameter(eVar, "<set-?>");
            this.f10994e = eVar;
            i iVar = this.f10995f;
            if (iVar != null) {
                iVar.n0(u());
                r rVar = this.f10993d;
                if (rVar != null) {
                    cr.k a11 = rVar.a();
                    xq.a aVar = this.f10997p;
                    or.a.a(a11, aVar);
                    h0 r10 = u().f26647s.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    r rVar2 = this.f10993d;
                    if (rVar2 != null) {
                        a10 = p.a(r10, rVar2, s.f1595a);
                        w0 y10 = a10.y(getResources().getInteger(R.integer.click_duration), TimeUnit.MILLISECONDS);
                        zn.c cVar = new zn.c(this);
                        a.m mVar = ar.a.f6230e;
                        a.h hVar = ar.a.f6228c;
                        xq.b v4 = y10.v(cVar, mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                        or.a.a(v4, aVar);
                        xq.b v10 = u().f26648t.r(vq.b.a()).v(new zn.e(this), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                        or.a.a(v10, aVar);
                        h0 r11 = u().K.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                        Intrinsics.checkNotNullExpressionValue("NewOnboardingActivity", "getSimpleName(...)");
                        or.a.a(d.a(r11, "NewOnboardingActivity", new f(this)), aVar);
                        e u = u();
                        m l42 = u.f26644p.l4(getIntent().getBooleanExtra("is_skipped_onboarding", false));
                        ol.l lVar = new ol.l(u);
                        l42.getClass();
                        xq.b i10 = new ir.f(l42, lVar).i();
                        Intrinsics.checkNotNullExpressionValue(i10, "subscribe(...)");
                        or.a.a(i10, u.f29715i);
                        i iVar2 = this.f10995f;
                        if (iVar2 != null) {
                            setSupportActionBar(iVar2.C);
                            i iVar3 = this.f10995f;
                            if (iVar3 != null) {
                                iVar3.C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                                return;
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("doubleClickPreventer");
                    throw null;
                }
                Intrinsics.k("doubleClickPreventer");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return true;
    }

    @NotNull
    public final e u() {
        e eVar = this.f10994e;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
