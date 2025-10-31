package xo;

import a2.p;
import an.a0;
import an.i1;
import an.o1;
import an.r;
import an.s;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import hr.s0;
import hr.w0;
import ij.uo;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import ms.z;
import org.jetbrains.annotations.NotNull;
import rj.a;

/* compiled from: StoreDetailsFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c extends Fragment implements ie0, je0 {

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public static final a f36323p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f36324q0;
    public fn.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f36326h0;

    /* renamed from: i0, reason: collision with root package name */
    public a0 f36327i0;

    /* renamed from: j0, reason: collision with root package name */
    public i1 f36328j0;

    /* renamed from: k0, reason: collision with root package name */
    public r f36329k0;

    /* renamed from: l0, reason: collision with root package name */
    public nm.j f36330l0;

    /* renamed from: o0, reason: collision with root package name */
    public rk.d f36333o0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final xq.a f36325f0 = new xq.a();

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f36331m0 = androidx.activity.b.l("create(...)");

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final an.i f36332n0 = an.j.a(this);

    /* compiled from: StoreDetailsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: StoreDetailsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            c.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreDetailsFragment.kt */
    /* renamed from: xo.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0522c extends ms.j implements Function1<String, Unit> {
        public C0522c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String number = str;
            fn.a aVar = c.this.g0;
            if (aVar != null) {
                Intrinsics.c(number);
                Intrinsics.checkNotNullParameter(number, "number");
                vt.a.f33658a.f("openDialer: ".concat(number), new Object[0]);
                Intrinsics.checkNotNullParameter(number, "number");
                Uri parse = Uri.parse("tel:".concat(number));
                Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
                lj.i.j(aVar.f14016a, new Intent("android.intent.action.DIAL", parse));
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StoreDetailsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<String, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String address = str;
            fn.a aVar = c.this.g0;
            if (aVar != null) {
                Intrinsics.c(address);
                Intrinsics.checkNotNullParameter(address, "address");
                vt.a.f33658a.f("openMapAddress: ".concat(address), new Object[0]);
                Intrinsics.checkNotNullParameter(address, "address");
                Uri parse = Uri.parse("geo:0,0?q=" + Uri.encode(address));
                Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
                lj.i.j(aVar.f14016a, new Intent("android.intent.action.VIEW", parse));
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StoreDetailsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: StoreDetailsFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f36338a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f36338a = iArr;
            }
        }

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            h0 h0Var;
            a1 a1Var;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.f("error: " + it, new Object[0]);
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f36338a[aVar.ordinal()];
            }
            boolean z10 = true;
            c fragment = c.this;
            if (i10 == 1) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Bundle bundle = new Bundle();
                if (fragment == null || (h0Var = fragment.t()) == null) {
                    h0Var = null;
                }
                if (h0Var != null) {
                    if (fragment != null) {
                        a1Var = fragment.A();
                    } else {
                        a1Var = null;
                    }
                    if (a1Var != null) {
                        bundle.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                        nm.j jVar = fragment.f36330l0;
                        if (jVar != null) {
                            String message = jVar.f24527p.a();
                            if (message.length() != 0) {
                                z10 = false;
                            }
                            if (z10) {
                                message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            }
                            Intrinsics.checkNotNullParameter(message, "message");
                            bundle.putString("message_string", message);
                            bundle.putBoolean("should_dismiss_on_touched_outside", false);
                            h0Var.c0("positive_listener", a1Var, new a1.d(new xo.d(fragment), 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar2 = new e9.a();
                            aVar2.k0(bundle);
                            aVar2.z0(fragment.t(), "");
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            } else {
                a aVar3 = c.f36323p0;
                View view = fragment.s0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                nm.j jVar2 = fragment.f36330l0;
                if (jVar2 != null) {
                    i1 i1Var = fragment.f36328j0;
                    if (i1Var != null) {
                        lj.o.i(fragment, it, view, jVar2, i1Var, 0, false, 48);
                    } else {
                        Intrinsics.k("networkStateObserver");
                        throw null;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(c.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentStoreDetailsBinding;");
        z.f23717a.getClass();
        f36324q0 = new ts.h[]{lVar};
        f36323p0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f36326h0;
        if (bVar != null) {
            this.f36330l0 = (nm.j) new r0(this, bVar).a(nm.j.class);
            r0.b bVar2 = this.f36326h0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f36333o0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = uo.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        uo uoVar = (uo) h1.v.Y(inflater, R.layout.fragment_store_details, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(uoVar, "inflate(...)");
        this.f36332n0.b(this, f36324q0[0], uoVar);
        uo s02 = s0();
        nm.j jVar = this.f36330l0;
        if (jVar != null) {
            s02.o0(jVar);
            uo s03 = s0();
            a0 a0Var = this.f36327i0;
            if (a0Var != null) {
                boolean O0 = a0Var.O0();
                a0 a0Var2 = this.f36327i0;
                if (a0Var2 != null) {
                    h hVar = new h(O0, a0Var2.u0());
                    RecyclerView recyclerView = s0().D;
                    Intrinsics.checkNotNullExpressionValue(recyclerView, "contentList");
                    nm.j viewModel = this.f36330l0;
                    if (viewModel != null) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        hVar.f36343c = new gp.e<>();
                        hVar.f36344d = viewModel;
                        recyclerView.getContext();
                        recyclerView.setLayoutManager(new LinearLayoutManager(1));
                        gp.e<gp.h> eVar = hVar.f36343c;
                        if (eVar != null) {
                            recyclerView.setAdapter(eVar);
                            s03.n0(hVar);
                            lj.o.f(this).setSupportActionBar(s0().G);
                            s0().G.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                            View view = s0().f15082e;
                            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                            return view;
                        }
                        Intrinsics.k("adapter");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("featureFlagsConfiguration");
                throw null;
            }
            Intrinsics.k("featureFlagsConfiguration");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f36325f0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        rk.d dVar = this.f36333o0;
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
        rk.d dVar = this.f36333o0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        String g1ImsStoreId6;
        Intrinsics.checkNotNullParameter(view, "view");
        r rVar = this.f36329k0;
        if (rVar != null) {
            cr.k a12 = rVar.a();
            xq.a aVar = this.f36325f0;
            or.a.a(a12, aVar);
            w0 y10 = this.f36331m0.r(vq.b.a()).y(400L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
            or.a.a(or.c.h(y10, null, null, new b(), 3), aVar);
            nm.j jVar = this.f36330l0;
            if (jVar != null) {
                r rVar2 = this.f36329k0;
                if (rVar2 != null) {
                    a10 = an.p.a(jVar.f24532v, rVar2, s.f1595a);
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    or.a.a(or.c.h(k0.b(a10, x10), null, null, new C0522c(), 3), aVar);
                    nm.j jVar2 = this.f36330l0;
                    if (jVar2 != null) {
                        r rVar3 = this.f36329k0;
                        if (rVar3 != null) {
                            a11 = an.p.a(jVar2.f24533w, rVar3, s.f1595a);
                            Resources x11 = x();
                            Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                            or.a.a(or.c.h(k0.b(a11, x11), null, null, new d(), 3), aVar);
                            nm.j jVar3 = this.f36330l0;
                            if (jVar3 != null) {
                                or.a.a(or.c.h(a0.a.h(jVar3.s(), "observeOn(...)"), null, null, new e(), 3), aVar);
                                nm.j jVar4 = this.f36330l0;
                                if (jVar4 != null) {
                                    Bundle bundle2 = this.f3302i;
                                    if (bundle2 != null) {
                                        g1ImsStoreId6 = bundle2.getString("storeId");
                                    } else {
                                        g1ImsStoreId6 = null;
                                    }
                                    if (g1ImsStoreId6 != null) {
                                        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
                                        nm.b bVar = jVar4.f24527p;
                                        bVar.z5(g1ImsStoreId6);
                                        s0 x12 = bVar.x4().x(jVar4.f24529r);
                                        wq.o oVar = jVar4.f24528q;
                                        hr.h0 r10 = x12.r(oVar);
                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                        cr.k h = or.c.h(r10, null, null, new nm.g(jVar4), 3);
                                        xq.a aVar2 = jVar4.f29715i;
                                        or.a.a(h, aVar2);
                                        a.b bVar2 = jVar4.f29714f;
                                        bVar2.h(new nm.f(bVar2, jVar4));
                                        hr.s sVar = new hr.s(jVar4.s().r(oVar), new nm.h(jVar4));
                                        Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
                                        or.a.a(or.c.h(sVar, null, null, new nm.i(jVar4), 3), aVar2);
                                        bVar.J3(false);
                                        return;
                                    }
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("doubleClickPreventer");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("doubleClickPreventer");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("doubleClickPreventer");
        throw null;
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
    @NotNull
    public final String n() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("storeId");
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final uo s0() {
        return (uo) this.f36332n0.a(this, f36324q0[0]);
    }
}
