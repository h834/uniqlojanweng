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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.ym;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingGenderFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class i extends Fragment implements ie0 {

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public static final a f39145k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f39146l0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final an.i f39147f0 = an.j.a(this);

    @NotNull
    public final xq.a g0 = new xq.a();

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f39148h0 = new gp.e<>();

    /* renamed from: i0, reason: collision with root package name */
    public ol.e f39149i0;

    /* renamed from: j0, reason: collision with root package name */
    public r0.b f39150j0;

    /* compiled from: NewOnboardingGenderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: NewOnboardingGenderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = i.f39145k0;
            i iVar = i.this;
            RecyclerView recyclerView = iVar.s0().E;
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            gp.e<gp.h> eVar = iVar.f39148h0;
            recyclerView.setAdapter(eVar);
            ol.e eVar2 = iVar.f39149i0;
            if (eVar2 != null) {
                List<pl.c> list = eVar2.H;
                ArrayList arrayList = new ArrayList(zr.q.i(list));
                for (pl.c cVar : list) {
                    ol.e eVar3 = iVar.f39149i0;
                    if (eVar3 != null) {
                        arrayList.add(new j(cVar, eVar3));
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                eVar.E(arrayList);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: NewOnboardingGenderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Integer num = (Integer) obj;
            gp.e<gp.h> eVar = i.this.f39148h0;
            Intrinsics.c(num);
            eVar.q(num.intValue());
        }
    }

    static {
        ms.l lVar = new ms.l(i.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentNewOnboardingGenderBinding;");
        z.f23717a.getClass();
        f39146l0 = new ts.h[]{lVar};
        f39145k0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f39150j0;
        if (bVar != null) {
            v f02 = f0();
            this.f39149i0 = (ol.e) a2.p.e(f02, "requireActivity(...)", f02, bVar, ol.e.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ym.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ym ymVar = (ym) h1.v.Y(inflater, R.layout.fragment_new_onboarding_gender, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(ymVar, "inflate(...)");
        this.f39147f0.b(this, f39146l0[0], ymVar);
        ym s02 = s0();
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("onboarding");
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.onboarding.NewOnboarding");
        s02.n0((ol.a) serializable);
        ym s03 = s0();
        ol.e eVar = this.f39149i0;
        if (eVar != null) {
            s03.o0(eVar);
            ol.e eVar2 = this.f39149i0;
            if (eVar2 != null) {
                h0 r10 = eVar2.f26644p.j5().r(vq.b.a());
                ol.f fVar = new ol.f(eVar2);
                a.m mVar = ar.a.f6230e;
                a.h hVar = ar.a.f6228c;
                xq.b v4 = r10.v(fVar, mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, eVar2.f29715i);
                ol.e eVar3 = this.f39149i0;
                if (eVar3 != null) {
                    xq.b v10 = eVar3.f26651x.r(vq.b.a()).v(new b(), mVar, hVar);
                    Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                    xq.a aVar = this.g0;
                    or.a.a(v10, aVar);
                    ol.e eVar4 = this.f39149i0;
                    if (eVar4 != null) {
                        xq.b v11 = eVar4.f26650w.r(vq.b.a()).v(new c(), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                        or.a.a(v11, aVar);
                        return s0().f15082e;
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
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.g0.d();
        this.M = true;
    }

    public final ym s0() {
        return (ym) this.f39147f0.a(this, f39146l0[0]);
    }
}
