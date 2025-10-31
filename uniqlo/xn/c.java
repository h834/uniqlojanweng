package xn;

import a2.p;
import ag.x;
import an.a0;
import an.i1;
import an.r;
import an.s;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.viewpager.widget.ViewPager;
import ar.a;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import gk.n;
import gk.o;
import hr.f0;
import hr.k;
import hr.s0;
import ij.qm;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k7.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import sk.k2;
import sk.m;
import sk.p1;
import sk.v1;
import sk.w;

/* compiled from: MessageListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c extends wn.a {
    public static final /* synthetic */ ts.h<Object>[] B0;

    /* renamed from: s0, reason: collision with root package name */
    public k7.b f36274s0;

    /* renamed from: t0, reason: collision with root package name */
    public i1 f36275t0;

    /* renamed from: u0, reason: collision with root package name */
    public r f36276u0;

    /* renamed from: v0, reason: collision with root package name */
    public a0 f36277v0;

    /* renamed from: w0, reason: collision with root package name */
    public kl.g f36278w0;

    /* renamed from: x0, reason: collision with root package name */
    public rk.j f36279x0;

    /* renamed from: y0, reason: collision with root package name */
    public ql.i f36280y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final an.i f36281z0 = an.j.a(this);

    @NotNull
    public final xq.a A0 = new xq.a();

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10 = ep.g.f13350v0;
            ep.f action = ep.f.NONE;
            Intrinsics.checkNotNullParameter(action, "action");
            ep.g gVar = new ep.g();
            Bundle bundle = new Bundle();
            bundle.putSerializable("action_key", action);
            gVar.k0(bundle);
            h0 w10 = c.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            l9.e.a(gVar, w10, "tag_general_error");
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Integer, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<xn.f> f36284b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends xn.f> list) {
            super(1);
            this.f36284b = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            ts.h<Object>[] hVarArr = c.B0;
            c cVar = c.this;
            c.A0(cVar, this.f36284b.get(cVar.B0().H.getCurrentItem()), num);
            return Unit.f21786a;
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* renamed from: xn.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0521c extends ms.j implements Function1<Integer, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<xn.f> f36286b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0521c(List<? extends xn.f> list) {
            super(1);
            this.f36286b = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            ts.h<Object>[] hVarArr = c.B0;
            c cVar = c.this;
            c.z0(cVar, this.f36286b.get(cVar.B0().H.getCurrentItem()), num);
            return Unit.f21786a;
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ViewPager.l {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<xn.f> f36288b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends xn.f> list) {
            this.f36288b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(int i10) {
            c cVar = c.this;
            ql.i iVar = cVar.f36280y0;
            if (iVar != null) {
                Integer F = iVar.B.F();
                List<xn.f> list = this.f36288b;
                c.A0(cVar, list.get(i10), F);
                ql.i iVar2 = cVar.f36280y0;
                if (iVar2 != null) {
                    c.z0(cVar, list.get(i10), iVar2.C.F());
                    if (list.get(i10) != xn.f.OrderStatus) {
                        ql.i iVar3 = cVar.f36280y0;
                        if (iVar3 != null) {
                            iVar3.B.c(-1);
                            ql.i iVar4 = cVar.f36280y0;
                            if (iVar4 != null) {
                                iVar4.C.c(-1);
                                return;
                            } else {
                                Intrinsics.k("orderStatusViewModel");
                                throw null;
                            }
                        }
                        Intrinsics.k("orderStatusViewModel");
                        throw null;
                    }
                    return;
                }
                Intrinsics.k("orderStatusViewModel");
                throw null;
            }
            Intrinsics.k("orderStatusViewModel");
            throw null;
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<List<? extends ll.a>, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends ll.a> list) {
            List<? extends ll.a> it = list;
            Intrinsics.checkNotNullParameter(it, "it");
            ts.h<Object>[] hVarArr = c.B0;
            c cVar = c.this;
            qm B0 = cVar.B0();
            rk.j jVar = cVar.f36279x0;
            if (jVar != null) {
                B0.D.setAdapter(new xn.a(jVar, it));
                if (it.size() > 1) {
                    qm B02 = cVar.B0();
                    B02.E.setViewPager(cVar.B0().D);
                }
                return Unit.f21786a;
            }
            Intrinsics.k("destViewModel");
            throw null;
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {

        /* compiled from: MessageListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f36291a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.OFFLINE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f36291a = iArr;
            }
        }

        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            h0 h0Var;
            a1 a1Var;
            n it = (n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f36291a[aVar.ordinal()];
            }
            Object obj2 = null;
            boolean z10 = true;
            c fragment = c.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (fragment.w().z("tag_general_error") == null) {
                        int i11 = ep.g.f13350v0;
                        ep.f action = ep.f.BACK;
                        Intrinsics.checkNotNullParameter(action, "action");
                        ep.g gVar = new ep.g();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("action_key", action);
                        gVar.k0(bundle);
                        h0 w10 = fragment.w();
                        Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
                        l9.e.a(gVar, w10, "tag_general_error");
                        return;
                    }
                    return;
                }
                ts.h<Object>[] hVarArr = c.B0;
                View view = fragment.B0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                kl.g gVar2 = fragment.f36278w0;
                if (gVar2 != null) {
                    i1 i1Var = fragment.f36275t0;
                    if (i1Var != null) {
                        lj.o.i(fragment, it, view, gVar2, i1Var, 0, false, 48);
                        return;
                    } else {
                        Intrinsics.k("networkStateObserver");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Bundle bundle2 = new Bundle();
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
                    bundle2.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                    kl.g gVar3 = fragment.f36278w0;
                    if (gVar3 != null) {
                        String message = gVar3.f21445p.a();
                        if (message.length() != 0) {
                            z10 = false;
                        }
                        if (z10) {
                            message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        Intrinsics.checkNotNullParameter(message, "message");
                        bundle2.putString("message_string", message);
                        h0Var.c0("positive_listener", a1Var, new a1.d(obj2, 7));
                        bundle2.putInt("positive_label", R.string.text_ok);
                        e9.a aVar2 = new e9.a();
                        aVar2.k0(bundle2);
                        aVar2.z0(fragment.t(), "");
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                throw new IllegalStateException("Required value was null.");
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Object obj2;
            Context applicationContext;
            v s10 = c.this.s();
            NotificationManager notificationManager = null;
            if (s10 != null && (applicationContext = s10.getApplicationContext()) != null) {
                obj2 = applicationContext.getSystemService("notification");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof NotificationManager) {
                notificationManager = (NotificationManager) obj2;
            }
            if (notificationManager != null) {
                notificationManager.cancelAll();
            }
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<m, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(m mVar) {
            String str;
            m destination = mVar;
            Intrinsics.checkNotNullParameter(destination, "destination");
            ts.h<Object>[] hVarArr = c.B0;
            c cVar = c.this;
            hj.a s02 = cVar.s0();
            StringBuilder m4 = p.m(destination.f31004a, "_");
            m4.append(destination.f31005b);
            hj.a.b(s02, "CMS", "Click", m4.toString(), 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            String str2 = null;
            if (destination instanceof sk.d) {
                fn.a w02 = cVar.w0();
                v f02 = cVar.f0();
                Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                a0 a0Var = cVar.f36277v0;
                if (a0Var != null) {
                    k7.b bVar = cVar.f36274s0;
                    if (bVar != null) {
                        sk.d dVar = (sk.d) destination;
                        an.m mVar2 = new an.m(new sn.n(w02, f02, a0Var, bVar, dVar.f30893d));
                        Uri parse = Uri.parse(dVar.f30894e);
                        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                        mVar2.a(parse);
                    } else {
                        Intrinsics.k("endpoint");
                        throw null;
                    }
                } else {
                    Intrinsics.k("featureFlagsConfiguration");
                    throw null;
                }
            } else if (destination instanceof k2) {
                k2 k2Var = (k2) destination;
                fn.a.S(cVar.w0(), k2Var.f31003e, k2Var.f31002d, null, null, null, 124);
            } else if (destination instanceof v1) {
                fn.a w03 = cVar.w0();
                v1 v1Var = (v1) destination;
                String str3 = v1Var.f31112s;
                if (str3 == null) {
                    str3 = "";
                }
                fn.a.w(w03, str3, null, v1Var.f31113t, 10);
            } else if (destination instanceof p1) {
                fn.a w04 = cVar.w0();
                p1 p1Var = (p1) destination;
                String str4 = p1Var.f31042d;
                String str5 = p1Var.f31045i;
                if (str5 == null) {
                    k7.b bVar2 = cVar.f36274s0;
                    if (bVar2 != null) {
                        if (bVar2.f20612c == b.f.V2) {
                            str2 = "00";
                        }
                        str = str2;
                    } else {
                        Intrinsics.k("endpoint");
                        throw null;
                    }
                } else {
                    str = str5;
                }
                fn.a.z(w04, str4, null, null, null, null, null, null, str, null, null, false, null, 16126);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i<T> implements yq.e {
        public i() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            ts.h<Object>[] hVarArr = c.B0;
            c cVar = c.this;
            TabLayout.g g4 = cVar.B0().F.g(1);
            Intrinsics.c(bool);
            gc.a aVar = null;
            if (bool.booleanValue()) {
                if (g4 != null) {
                    aVar = g4.f9527i.getOrCreateBadge();
                }
                if (aVar != null) {
                    int color = cVar.g0().getColor(R.color.promotional);
                    Integer valueOf = Integer.valueOf(color);
                    gc.b bVar = aVar.f14709e;
                    bVar.f14717a.f14728b = valueOf;
                    bVar.f14718b.f14728b = Integer.valueOf(color);
                    aVar.h();
                    return;
                }
                return;
            }
            if (g4 != null) {
                TabLayout.i iVar = g4.f9527i;
                if (iVar.f9536d != null) {
                    iVar.b();
                }
                iVar.f9537e = null;
            }
        }
    }

    /* compiled from: MessageListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j<T> implements yq.e {
        public j() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            ts.h<Object>[] hVarArr = c.B0;
            c cVar = c.this;
            TabLayout.g g4 = cVar.B0().F.g(2);
            Intrinsics.c(bool);
            gc.a aVar = null;
            if (bool.booleanValue()) {
                if (g4 != null) {
                    aVar = g4.f9527i.getOrCreateBadge();
                }
                if (aVar != null) {
                    int color = cVar.g0().getColor(R.color.promotional);
                    Integer valueOf = Integer.valueOf(color);
                    gc.b bVar = aVar.f14709e;
                    bVar.f14717a.f14728b = valueOf;
                    bVar.f14718b.f14728b = Integer.valueOf(color);
                    aVar.h();
                    return;
                }
                return;
            }
            if (g4 != null) {
                TabLayout.i iVar = g4.f9527i;
                if (iVar.f9536d != null) {
                    iVar.b();
                }
                iVar.f9537e = null;
            }
        }
    }

    static {
        l lVar = new l(c.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentMessageListBinding;");
        z.f23717a.getClass();
        B0 = new ts.h[]{lVar};
    }

    public static final void A0(c cVar, xn.f fVar, Integer num) {
        int i10;
        cVar.getClass();
        if (fVar == xn.f.OrderStatus) {
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = -1;
            }
            if (i10 >= 0) {
                hj.j.t(cVar.u0(), "message_box", "display_button", "return_order_button", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            }
        }
    }

    public static final void z0(c cVar, xn.f fVar, Integer num) {
        int i10;
        cVar.getClass();
        if (fVar == xn.f.OrderStatus) {
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = -1;
            }
            if (i10 >= 0) {
                hj.j.t(cVar.u0(), "message_box", "display_button", "open_membership_button", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            }
        }
    }

    public final qm B0() {
        return (qm) this.f36281z0.a(this, B0[0]);
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        this.f36278w0 = (kl.g) new r0(this, x0()).a(kl.g.class);
        r0.b x02 = x0();
        v f02 = f0();
        this.f36279x0 = (rk.j) p.e(f02, "requireActivity(...)", f02, x02, rk.j.class);
        r0.b x03 = x0();
        v f03 = f0();
        this.f36280y0 = (ql.i) new r0(this, x0()).a(ql.i.class);
        kl.g gVar = this.f36278w0;
        if (gVar != null) {
            or.a.a(or.c.h(a0.a.h(gVar.f21446q.S0(), "observeOn(...)"), null, null, new kl.m(gVar), 3), gVar.f29715i);
            ql.i iVar = this.f36280y0;
            if (iVar != null) {
                ql.b bVar = iVar.f28543p;
                hr.a0 A4 = bVar.A4();
                wq.o oVar = iVar.f28546s;
                hr.h0 r10 = A4.r(oVar);
                wq.o oVar2 = iVar.f28545r;
                s0 x10 = r10.x(oVar2);
                ql.e eVar = new ql.e(iVar);
                a.m mVar = ar.a.f6230e;
                a.h hVar = ar.a.f6228c;
                xq.b v4 = x10.v(eVar, mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                xq.a aVar = iVar.f29715i;
                or.a.a(v4, aVar);
                hr.h0 r11 = bVar.X().x(oVar2).r(oVar);
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new ql.f(iVar), 3), aVar);
                hr.h0 r12 = bVar.r0().x(oVar2).r(oVar);
                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                or.a.a(or.c.h(r12, null, null, new ql.g(iVar), 3), aVar);
                xq.b v10 = bVar.O0().r(oVar).x(oVar2).v(new ql.h(iVar), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                or.a.a(v10, aVar);
                return;
            }
            Intrinsics.k("orderStatusViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        List e10;
        hr.l a10;
        hr.l a11;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = qm.K;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        qm qmVar = (qm) h1.v.Y(from, R.layout.fragment_message_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(qmVar, "inflate(...)");
        this.f36281z0.b(this, B0[0], qmVar);
        qm B02 = B0();
        kl.g gVar = this.f36278w0;
        if (gVar != null) {
            B02.o0(gVar);
            qm B03 = B0();
            a0 a0Var = this.f36277v0;
            if (a0Var != null) {
                an.l x10 = a0Var.x();
                an.l lVar = an.l.V2;
                if (x10 == lVar) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                B03.n0(Boolean.valueOf(z10));
                a0 a0Var2 = this.f36277v0;
                if (a0Var2 != null) {
                    if (a0Var2.x() == lVar) {
                        e10 = zr.p.e(xn.f.ForYou, xn.f.WhatsNew, xn.f.OrderStatus);
                    } else {
                        e10 = zr.p.e(xn.f.ForYou, xn.f.WhatsNew);
                    }
                    h0 t7 = t();
                    Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                    Context g0 = g0();
                    Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                    B0().H.setAdapter(new xn.d(t7, g0, e10));
                    B0().F.setupWithViewPager(B0().H);
                    ql.i iVar = this.f36280y0;
                    if (iVar != null) {
                        k j10 = iVar.B.j();
                        Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
                        cr.k h10 = or.c.h(j10, null, null, new b(e10), 3);
                        xq.a aVar = this.A0;
                        or.a.a(h10, aVar);
                        ql.i iVar2 = this.f36280y0;
                        if (iVar2 != null) {
                            k j11 = iVar2.C.j();
                            Intrinsics.checkNotNullExpressionValue(j11, "distinctUntilChanged(...)");
                            or.a.a(or.c.h(j11, null, null, new C0521c(e10), 3), aVar);
                            B0().H.b(new d(e10));
                            r rVar = this.f36276u0;
                            if (rVar != null) {
                                or.a.a(rVar.a(), aVar);
                                long integer = x().getInteger(R.integer.delay_ripple);
                                xn.g.D0.getClass();
                                Intrinsics.checkNotNullParameter("message_box", "eventCategory");
                                xn.g gVar2 = new xn.g();
                                gVar2.C0 = "message_box";
                                h0 t10 = t();
                                Intrinsics.checkNotNullExpressionValue(t10, "getChildFragmentManager(...)");
                                l9.e.a(gVar2, t10, "NotificationDialogFragment");
                                kl.g gVar3 = this.f36278w0;
                                if (gVar3 != null) {
                                    wq.j<w> B1 = gVar3.f21445p.B1();
                                    kl.h hVar = new kl.h(gVar3);
                                    B1.getClass();
                                    f0 f0Var = new f0(B1, hVar);
                                    kl.i iVar3 = new kl.i(gVar3);
                                    a.i iVar4 = ar.a.f6229d;
                                    a.h hVar2 = ar.a.f6228c;
                                    hr.l lVar2 = new hr.l(f0Var, iVar3, iVar4, hVar2);
                                    Intrinsics.checkNotNullExpressionValue(lVar2, "doOnNext(...)");
                                    or.a.a(or.c.h(x.e(lVar2, "observeOn(...)"), null, null, new e(), 3), aVar);
                                    kl.g gVar4 = this.f36278w0;
                                    if (gVar4 != null) {
                                        f0 s10 = gVar4.s();
                                        f fVar = new f();
                                        a.m mVar = ar.a.f6230e;
                                        xq.b v4 = s10.v(fVar, mVar, hVar2);
                                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                        or.a.a(v4, aVar);
                                        kl.g gVar5 = this.f36278w0;
                                        if (gVar5 != null) {
                                            xq.b v10 = gVar5.u.r(vq.b.a()).v(new g(), mVar, hVar2);
                                            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                            or.a.a(v10, aVar);
                                            rk.j jVar = this.f36279x0;
                                            if (jVar != null) {
                                                tr.b<m> bVar = jVar.f29775e;
                                                hr.a0 b9 = androidx.activity.b.b(bVar, bVar, "hide(...)");
                                                r rVar2 = this.f36276u0;
                                                if (rVar2 != null) {
                                                    a10 = an.p.a(b9, rVar2, s.f1595a);
                                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                    or.a.a(or.c.h(a0.a.g(a10.y(400L, timeUnit).i(integer, timeUnit), "observeOn(...)"), null, null, new h(), 3), aVar);
                                                    kl.g gVar6 = this.f36278w0;
                                                    if (gVar6 != null) {
                                                        xq.b v11 = gVar6.f21450v.r(vq.b.a()).v(new i(), mVar, hVar2);
                                                        Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                                        or.a.a(v11, aVar);
                                                        ql.i iVar5 = this.f36280y0;
                                                        if (iVar5 != null) {
                                                            xq.b v12 = iVar5.D.r(vq.b.a()).v(new j(), mVar, hVar2);
                                                            Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                                            or.a.a(v12, aVar);
                                                            ql.i iVar6 = this.f36280y0;
                                                            if (iVar6 != null) {
                                                                r rVar3 = this.f36276u0;
                                                                if (rVar3 != null) {
                                                                    a11 = an.p.a(iVar6.E, rVar3, s.f1595a);
                                                                    xq.b v13 = a11.r(vq.b.a()).v(new a(), mVar, hVar2);
                                                                    Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                                                                    or.a.a(v13, aVar);
                                                                    kl.g gVar7 = this.f36278w0;
                                                                    if (gVar7 != null) {
                                                                        kl.j jVar2 = new kl.j(gVar7);
                                                                        kl.a aVar2 = gVar7.f21445p;
                                                                        aVar2.y1(jVar2);
                                                                        aVar2.T();
                                                                        aVar2.N3();
                                                                        View view = B0().f15082e;
                                                                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                                                        return view;
                                                                    }
                                                                    Intrinsics.k("viewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("doubleClickPreventer");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("orderStatusViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("orderStatusViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("doubleClickPreventer");
                                                throw null;
                                            }
                                            Intrinsics.k("destViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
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
                        Intrinsics.k("orderStatusViewModel");
                        throw null;
                    }
                    Intrinsics.k("orderStatusViewModel");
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

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.A0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != 16908332) {
            if (itemId != R.id.wishlist) {
                return false;
            }
            fn.a w02 = w0();
            on.a aVar = new on.a();
            wi.a a10 = w02.a();
            if (a10 != null) {
                a10.n(aVar, a10.f34271d);
            }
        } else {
            f0().onBackPressed();
        }
        return true;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        ql.i iVar = this.f36280y0;
        if (iVar != null) {
            iVar.B.c(-1);
            ql.i iVar2 = this.f36280y0;
            if (iVar2 != null) {
                iVar2.C.c(-1);
                return;
            } else {
                Intrinsics.k("orderStatusViewModel");
                throw null;
            }
        }
        Intrinsics.k("orderStatusViewModel");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        kl.g gVar = this.f36278w0;
        if (gVar != null) {
            gVar.f21445p.T();
            ql.i iVar = this.f36280y0;
            if (iVar != null) {
                iVar.f28543p.p4();
                return;
            } else {
                Intrinsics.k("orderStatusViewModel");
                throw null;
            }
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        lj.o.f(this).setSupportActionBar(B0().G);
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "Message";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "message", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }
}
