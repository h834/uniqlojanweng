package bp;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import fo.g2;
import hr.h0;
import ij.kp;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vm.u;
import vm.v;
import xl.c1;
import xl.d1;
import xl.e1;

/* compiled from: StylingListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class m extends wn.a {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f6924v0 = 0;

    /* renamed from: t0, reason: collision with root package name */
    public kp f6926t0;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final yr.d f6925s0 = yr.e.a(new e());

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final xq.a f6927u0 = new xq.a();

    /* compiled from: StylingListFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6928a;

        static {
            int[] iArr = new int[e1.values().length];
            try {
                iArr[e1.BOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e1.HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6928a = iArr;
        }
    }

    /* compiled from: StylingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<d1, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<c1> f6929a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(PagingAdapter<? super c1> pagingAdapter) {
            super(1);
            this.f6929a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d1 d1Var) {
            this.f6929a.S(d1Var.f35852c, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: StylingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<d9.c, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            int i10 = m.f6924v0;
            m mVar = m.this;
            v C0 = mVar.C0();
            String productId = mVar.A0();
            String z02 = mVar.z0();
            C0.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            C0.f33561p.v5(productId, z02, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: StylingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<c1, Unit> {

        /* compiled from: StylingListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f6932a;

            static {
                int[] iArr = new int[e1.values().length];
                try {
                    iArr[e1.BOOK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[e1.HINT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f6932a = iArr;
            }
        }

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(c1 c1Var) {
            g2 g2Var;
            wi.a aVar;
            c1 c1Var2 = c1Var;
            m mVar = m.this;
            fn.a w02 = mVar.w0();
            String b9 = c1Var2.b();
            e1 B0 = mVar.B0();
            Fragment fragment = mVar.D;
            String str = null;
            if (fragment instanceof g2) {
                g2Var = (g2) fragment;
            } else {
                g2Var = null;
            }
            if (g2Var != null) {
                aVar = g2Var.f14081f0;
            } else {
                aVar = null;
            }
            w02.P(b9, B0, aVar);
            String substring = mVar.A0().substring(1, 7);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            int i10 = a.f6932a[mVar.B0().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    hj.a s02 = mVar.s0();
                    String b10 = c1Var2.b();
                    Bundle bundle = mVar.f3302i;
                    if (bundle != null) {
                        str = bundle.getString("l2Id");
                    }
                    hj.a.b(s02, "Styling", "Click_Styling", "StyleHint", 0L, str, null, null, null, null, null, null, b10, null, null, 122808);
                    hj.j.t(mVar.u0(), "stylehint", "click_styling", c1Var2.b(), null, null, substring, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                }
            } else {
                hj.a s03 = mVar.s0();
                String b11 = c1Var2.b();
                Bundle bundle2 = mVar.f3302i;
                if (bundle2 != null) {
                    str = bundle2.getString("l2Id");
                }
                hj.a.b(s03, "Styling", "Click_Styling", "StylingBook", 0L, str, null, null, null, null, null, b11, null, null, null, 126904);
                hj.j.t(mVar.u0(), "styling", "click_styling", c1Var2.b(), null, null, substring, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StylingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<v> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final v invoke() {
            m mVar = m.this;
            return (v) new r0(mVar, mVar.x0()).a(v.class);
        }
    }

    public final String A0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("productId");
        } else {
            str = null;
        }
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(str, "requireNotNull(...)");
            return str;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @NotNull
    public final e1 B0() {
        Serializable serializable;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            serializable = bundle.getSerializable("stylingType");
        } else {
            serializable = null;
        }
        if (serializable != null) {
            return (e1) serializable;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final v C0() {
        return (v) this.f6925s0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String y10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = kp.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        kp kpVar = (kp) h1.v.Y(inflater, R.layout.fragment_styling_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(kpVar, "inflate(...)");
        this.f6926t0 = kpVar;
        if (kpVar != null) {
            kpVar.n0(C0());
            kp kpVar2 = this.f6926t0;
            if (kpVar2 != null) {
                int i11 = a.f6928a[B0().ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        y10 = y(R.string.text_stylehint_posted_outfit);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    y10 = y(R.string.text_official_outfit);
                }
                kpVar2.F.setText(y10);
                i.c f10 = lj.o.f(this);
                kp kpVar3 = this.f6926t0;
                if (kpVar3 != null) {
                    f10.setSupportActionBar(kpVar3.E);
                    kp kpVar4 = this.f6926t0;
                    if (kpVar4 != null) {
                        kpVar4.E.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                        Fragment fragment = this.D;
                        if (fragment != null && (fragment instanceof g2)) {
                            kp kpVar5 = this.f6926t0;
                            if (kpVar5 != null) {
                                kpVar5.E.setNavigationOnClickListener(new s9.b(this, 9));
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        v C0 = C0();
                        Resources x10 = x();
                        Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                        PagingAdapter pagingAdapter = new PagingAdapter(new n(C0, x10), true, 10);
                        d1 F = C0().f33563r.F();
                        if (F != null) {
                            pagingAdapter.S(F.f35852c, true);
                        }
                        kp kpVar6 = this.f6926t0;
                        if (kpVar6 != null) {
                            RecyclerView list = kpVar6.D;
                            Intrinsics.checkNotNullExpressionValue(list, "list");
                            pagingAdapter.P(list);
                            kp kpVar7 = this.f6926t0;
                            if (kpVar7 != null) {
                                DisplayMetrics displayMetrics = x().getDisplayMetrics();
                                Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
                                kpVar7.D.h(new bp.a((int) lj.k.a(1, displayMetrics)));
                                v C02 = C0();
                                String productId = A0();
                                e1 type = B0();
                                C02.getClass();
                                Intrinsics.checkNotNullParameter(productId, "productId");
                                Intrinsics.checkNotNullParameter(type, "type");
                                or.a.a(or.c.h(C02.f33561p.N0(type, productId), null, null, new u(C02), 3), C02.f29715i);
                                h0 r10 = C0().f33563r.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                cr.k h = or.c.h(r10, null, null, new b(pagingAdapter), 3);
                                xq.a aVar = this.f6927u0;
                                or.a.a(h, aVar);
                                h0 r11 = pagingAdapter.f8179m.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                or.a.a(or.c.h(r11, null, null, new c(), 3), aVar);
                                or.a.a(or.c.h(a0.f.e(C0().f33564s, "observeOn(...)"), null, null, new d(), 3), aVar);
                                kp kpVar8 = this.f6926t0;
                                if (kpVar8 != null) {
                                    return kpVar8.f15082e;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        super.O();
        this.f6927u0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        v C0 = C0();
        String productId = A0();
        String z02 = z0();
        C0.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        C0.f33561p.v5(productId, z02, false);
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "";
    }

    public final String z0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("l1Id");
        } else {
            str = null;
        }
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(str, "requireNotNull(...)");
            return str;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // wn.a
    public final void y0() {
    }
}
