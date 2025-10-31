package zn;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.um;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingCategoryFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends Fragment implements ie0 {

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public static final a f39128k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f39129l0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f39130f0;

    /* renamed from: h0, reason: collision with root package name */
    public ol.e f39131h0;

    @NotNull
    public final an.i g0 = an.j.a(this);

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final xq.a f39132i0 = new xq.a();

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f39133j0 = new gp.e<>();

    /* compiled from: NewOnboardingCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: NewOnboardingCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = g.f39128k0;
            g gVar = g.this;
            RecyclerView recyclerView = gVar.s0().C;
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView.getContext());
            flexboxLayoutManager.f1(0);
            recyclerView.setLayoutManager(flexboxLayoutManager);
            gp.e<gp.h> eVar = gVar.f39133j0;
            recyclerView.setAdapter(eVar);
            ol.e eVar2 = gVar.f39131h0;
            if (eVar2 != null) {
                List<pl.a> list = eVar2.E;
                if (list != null) {
                    List<pl.a> list2 = list;
                    ArrayList arrayList = new ArrayList(zr.q.i(list2));
                    for (pl.a aVar2 : list2) {
                        ol.e eVar3 = gVar.f39131h0;
                        if (eVar3 != null) {
                            arrayList.add(new s(eVar3, aVar2));
                        } else {
                            Intrinsics.k("newOnboardingViewModel");
                            throw null;
                        }
                    }
                    eVar.F();
                    eVar.E(arrayList);
                    return;
                }
                Intrinsics.k("categoryList");
                throw null;
            }
            Intrinsics.k("newOnboardingViewModel");
            throw null;
        }
    }

    /* compiled from: NewOnboardingCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Integer num = (Integer) obj;
            gp.e<gp.h> eVar = g.this.f39133j0;
            Intrinsics.c(num);
            eVar.q(num.intValue());
        }
    }

    static {
        ms.l lVar = new ms.l(g.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentNewOnboardingCategoryBinding;");
        z.f23717a.getClass();
        f39129l0 = new ts.h[]{lVar};
        f39128k0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f39130f0;
        if (bVar != null) {
            v f02 = f0();
            this.f39131h0 = (ol.e) a2.p.e(f02, "requireActivity(...)", f02, bVar, ol.e.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = um.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        um umVar = (um) h1.v.Y(inflater, R.layout.fragment_new_onboarding_category, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(umVar, "inflate(...)");
        this.g0.b(this, f39129l0[0], umVar);
        um s02 = s0();
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("onboarding");
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.onboarding.NewOnboarding");
        s02.n0((ol.a) serializable);
        um s03 = s0();
        ol.e eVar = this.f39131h0;
        if (eVar != null) {
            s03.o0(eVar);
            ol.e eVar2 = this.f39131h0;
            if (eVar2 != null) {
                eVar2.x();
                ol.e eVar3 = this.f39131h0;
                if (eVar3 != null) {
                    h0 r10 = eVar3.u.r(vq.b.a());
                    b bVar = new b();
                    a.m mVar = ar.a.f6230e;
                    a.h hVar = ar.a.f6228c;
                    xq.b v4 = r10.v(bVar, mVar, hVar);
                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                    xq.a aVar = this.f39132i0;
                    or.a.a(v4, aVar);
                    ol.e eVar4 = this.f39131h0;
                    if (eVar4 != null) {
                        xq.b v10 = eVar4.f26649v.r(vq.b.a()).v(new c(), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                        or.a.a(v10, aVar);
                        View view = s0().f15082e;
                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                        return view;
                    }
                    Intrinsics.k("newOnboardingViewModel");
                    throw null;
                }
                Intrinsics.k("newOnboardingViewModel");
                throw null;
            }
            Intrinsics.k("newOnboardingViewModel");
            throw null;
        }
        Intrinsics.k("newOnboardingViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f39132i0.d();
        this.M = true;
    }

    public final um s0() {
        return (um) this.g0.a(this, f39129l0[0]);
    }
}
