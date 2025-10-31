package hn;

import a2.p;
import ag.x;
import an.i1;
import an.q1;
import an.r;
import an.s;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import hr.w0;
import ij.cl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.f0;
import lj.o;
import ms.z;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: AccountSettingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public class e extends Fragment implements ie0, je0 {

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public static final a f16047o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f16048p0;

    /* renamed from: f0, reason: collision with root package name */
    public i1 f16049f0;
    public r g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f16050h0;

    /* renamed from: i0, reason: collision with root package name */
    public fn.a f16051i0;

    /* renamed from: j0, reason: collision with root package name */
    public hj.j f16052j0;

    /* renamed from: k0, reason: collision with root package name */
    public sj.f f16053k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final an.i f16054l0 = an.j.a(this);

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f16055m0 = new xq.a();

    /* renamed from: n0, reason: collision with root package name */
    public rk.d f16056n0;

    /* compiled from: AccountSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: AccountSettingFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16057a;

        static {
            int[] iArr = new int[sj.a.values().length];
            try {
                iArr[sj.a.EDIT_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sj.a.EDIT_EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sj.a.EDIT_PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sj.a.ORDER_SETTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sj.a.CREDIT_CARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[sj.a.GIFT_CARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[sj.a.ADDRESS_BOOK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[sj.a.CONFIRM_MYSIZE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[sj.a.SUBMITTED_REVIEW.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[sj.a.LOGOUT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[sj.a.WITHDRAW.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f16057a = iArr;
        }
    }

    /* compiled from: AccountSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<androidx.lifecycle.r, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(androidx.lifecycle.r rVar) {
            androidx.lifecycle.r it = rVar;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            String y10 = eVar.y(R.string.text_login_complete);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            e.s0(eVar, y10);
            return Unit.f21786a;
        }
    }

    /* compiled from: AccountSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<androidx.lifecycle.r, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(androidx.lifecycle.r rVar) {
            androidx.lifecycle.r it = rVar;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            String y10 = eVar.y(R.string.text_logout_complete);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            e.s0(eVar, y10);
            return Unit.f21786a;
        }
    }

    /* compiled from: AccountSettingFragment.kt */
    /* renamed from: hn.e$e, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0216e extends ms.j implements Function1<androidx.lifecycle.r, Unit> {
        public C0216e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(androidx.lifecycle.r rVar) {
            androidx.lifecycle.r it = rVar;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            String y10 = eVar.y(R.string.text_new_account_registration_complete);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            e.s0(eVar, y10);
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(e.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentAccountSettingBinding;");
        z.f23717a.getClass();
        f16048p0 = new ts.h[]{lVar};
        f16047o0 = new a();
    }

    public static final void s0(e eVar, String str) {
        Snackbar i10 = Snackbar.i(eVar.i0(), str, -1);
        q1.a(i10, 0);
        i10.l();
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        if (i11 == -1) {
            switch (i10) {
                case 11:
                    t tVar = this.W;
                    Intrinsics.checkNotNullExpressionValue(tVar, "<get-lifecycle>(...)");
                    f0.a(tVar, new c());
                    return;
                case 12:
                    t tVar2 = this.W;
                    Intrinsics.checkNotNullExpressionValue(tVar2, "<get-lifecycle>(...)");
                    f0.a(tVar2, new d());
                    return;
                case 13:
                    t tVar3 = this.W;
                    Intrinsics.checkNotNullExpressionValue(tVar3, "<get-lifecycle>(...)");
                    f0.a(tVar3, new C0216e());
                    return;
                default:
                    return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f16050h0;
        if (bVar != null) {
            v f02 = f0();
            this.f16056n0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar, rk.d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        boolean z10;
        boolean z11;
        gp.i cVar;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r rVar = this.g0;
        if (rVar != null) {
            cr.k a13 = rVar.a();
            xq.a aVar = this.f16055m0;
            or.a.a(a13, aVar);
            r0.b bVar = this.f16050h0;
            if (bVar != null) {
                sj.f fVar = (sj.f) new r0(this, bVar).a(sj.f.class);
                Intrinsics.checkNotNullParameter(fVar, "<set-?>");
                this.f16053k0 = fVar;
                sj.f v02 = v0();
                r rVar2 = this.g0;
                if (rVar2 != null) {
                    a10 = an.p.a(v02.f30855x, rVar2, s.f1595a);
                    or.a.a(or.c.h(x.e(a10, "observeOn(...)"), null, null, new g(this), 3), aVar);
                    sj.f v03 = v0();
                    r rVar3 = this.g0;
                    if (rVar3 != null) {
                        a11 = an.p.a(v03.f30856y, rVar3, s.f1595a);
                        or.a.a(or.c.h(x.e(a11, "observeOn(...)"), null, null, new h(this), 3), aVar);
                        h0 r10 = v0().f30857z.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        or.a.a(or.c.h(r10, null, null, new i(this), 3), aVar);
                        sj.f v04 = v0();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        or.a.a(or.c.h(a0.a.g(v04.B.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)"), null, null, new j(this), 3), aVar);
                        w0 y10 = v0().s().r(vq.b.a()).y(400L, timeUnit);
                        Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
                        or.a.a(or.c.h(y10, k.f16066a, null, new l(this), 2), aVar);
                        sj.f v05 = v0();
                        r rVar4 = this.g0;
                        if (rVar4 != null) {
                            a12 = an.p.a(v05.D, rVar4, s.f1595a);
                            or.a.a(or.c.h(x.e(a12, "observeOn(...)"), null, null, new m(this), 3), aVar);
                            sj.f v06 = v0();
                            Bundle bundle2 = this.f3302i;
                            if (bundle2 != null) {
                                z10 = bundle2.getBoolean("showLogout", false);
                            } else {
                                z10 = false;
                            }
                            Bundle bundle3 = this.f3302i;
                            if (bundle3 != null) {
                                z11 = bundle3.getBoolean("showLogin", false);
                            } else {
                                z11 = false;
                            }
                            sj.f.y(v06, z10, z11, 4);
                            int i10 = cl.F;
                            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                            cl clVar = (cl) h1.v.Y(inflater, R.layout.fragment_account_setting, viewGroup, false, null);
                            Intrinsics.checkNotNullExpressionValue(clVar, "inflate(...)");
                            Intrinsics.checkNotNullParameter(clVar, "<set-?>");
                            this.f16054l0.b(this, f16048p0[0], clVar);
                            t0().n0(v0());
                            o.f(this).setSupportActionBar(t0().D);
                            t0().D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                            gp.e eVar = new gp.e();
                            RecyclerView recyclerView = t0().C.C;
                            Intrinsics.checkNotNullExpressionValue(recyclerView, "accountMenu");
                            sj.f viewModel = v0();
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            Resources resources = recyclerView.getResources();
                            recyclerView.setAdapter(eVar);
                            recyclerView.getContext();
                            GridLayoutManager gridLayoutManager = new GridLayoutManager(resources.getInteger(R.integer.account_menu_list_column_num));
                            recyclerView.setLayoutManager(gridLayoutManager);
                            gridLayoutManager.S = eVar.f14959i;
                            gp.l lVar = new gp.l();
                            lVar.C(new hn.b(true));
                            gp.l lVar2 = new gp.l();
                            lVar2.C(new hn.b(false));
                            eVar.E(zr.p.e(lVar, lVar2));
                            sj.b bVar2 = viewModel.E;
                            List<sj.a> list = bVar2.f30843a;
                            ArrayList arrayList = new ArrayList(q.i(list));
                            for (sj.a aVar2 : list) {
                                if (aVar2 == sj.a.EDIT_EMAIL) {
                                    cVar = new hn.d(viewModel, aVar2);
                                } else {
                                    cVar = new hn.c(viewModel, aVar2);
                                }
                                arrayList.add(cVar);
                            }
                            lVar.D(arrayList, true);
                            List<sj.a> list2 = bVar2.f30844b;
                            ArrayList arrayList2 = new ArrayList(q.i(list2));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new hn.c(viewModel, (sj.a) it.next()));
                            }
                            lVar2.D(arrayList2, true);
                            return t0().f15082e;
                        }
                        Intrinsics.k("doubleClickPreventer");
                        throw null;
                    }
                    Intrinsics.k("doubleClickPreventer");
                    throw null;
                }
                Intrinsics.k("doubleClickPreventer");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("doubleClickPreventer");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f16055m0.d();
        getViewModelStore().a();
        this.M = true;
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

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        rk.d dVar = this.f16056n0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        rk.d dVar = this.f16056n0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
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

    @NotNull
    public final cl t0() {
        return (cl) this.f16054l0.a(this, f16048p0[0]);
    }

    @NotNull
    public final fn.a u0() {
        fn.a aVar = this.f16051i0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    @NotNull
    public final sj.f v0() {
        sj.f fVar = this.f16053k0;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
