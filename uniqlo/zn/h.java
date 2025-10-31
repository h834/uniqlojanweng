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
import ij.wm;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingFashionTasteFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class h extends Fragment implements ie0 {

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public static final a f39136k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f39137l0;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public static final String f39138m0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f39139f0;

    /* renamed from: h0, reason: collision with root package name */
    public ol.e f39140h0;

    @NotNull
    public final xq.a g0 = new xq.a();

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f39141i0 = new gp.e<>();

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final an.i f39142j0 = an.j.a(this);

    /* compiled from: NewOnboardingFashionTasteFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: NewOnboardingFashionTasteFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = h.f39136k0;
            h hVar = h.this;
            RecyclerView recyclerView = hVar.s0().C;
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            gp.e<gp.h> eVar = hVar.f39141i0;
            recyclerView.setAdapter(eVar);
            ol.e eVar2 = hVar.f39140h0;
            if (eVar2 != null) {
                List<? extends Pair<String, ? extends List<pl.b>>> list = eVar2.J;
                ArrayList arrayList = new ArrayList(zr.q.i(list));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    ol.e eVar3 = hVar.f39140h0;
                    if (eVar3 != null) {
                        arrayList.add(new zn.a(pair, eVar3));
                    } else {
                        Intrinsics.k("newOnboardingViewModel");
                        throw null;
                    }
                }
                eVar.F();
                eVar.E(arrayList);
                return;
            }
            Intrinsics.k("newOnboardingViewModel");
            throw null;
        }
    }

    /* compiled from: NewOnboardingFashionTasteFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            h.this.f39141i0.p();
        }
    }

    static {
        ms.l lVar = new ms.l(h.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentNewOnboardingFashionTasteBinding;");
        z.f23717a.getClass();
        f39137l0 = new ts.h[]{lVar};
        f39136k0 = new a();
        f39138m0 = "onboarding";
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f39139f0;
        if (bVar != null) {
            v f02 = f0();
            this.f39140h0 = (ol.e) a2.p.e(f02, "requireActivity(...)", f02, bVar, ol.e.class);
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
        int i10 = wm.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        wm wmVar = (wm) h1.v.Y(inflater, R.layout.fragment_new_onboarding_fashion_taste, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(wmVar, "inflate(...)");
        this.f39142j0.b(this, f39137l0[0], wmVar);
        wm s02 = s0();
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable(f39138m0);
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.onboarding.NewOnboarding");
        s02.n0((ol.a) serializable);
        wm s03 = s0();
        ol.e eVar = this.f39140h0;
        if (eVar != null) {
            s03.o0(eVar);
            ol.e eVar2 = this.f39140h0;
            if (eVar2 != null) {
                eVar2.y();
                ol.e eVar3 = this.f39140h0;
                if (eVar3 != null) {
                    h0 r10 = eVar3.f26653z.r(vq.b.a());
                    b bVar = new b();
                    a.m mVar = ar.a.f6230e;
                    a.h hVar = ar.a.f6228c;
                    xq.b v4 = r10.v(bVar, mVar, hVar);
                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                    xq.a aVar = this.g0;
                    or.a.a(v4, aVar);
                    ol.e eVar4 = this.f39140h0;
                    if (eVar4 != null) {
                        xq.b v10 = eVar4.f26652y.r(vq.b.a()).v(new c(), mVar, hVar);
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
        this.g0.d();
        this.M = true;
    }

    public final wm s0() {
        return (wm) this.f39142j0.a(this, f39137l0[0]);
    }
}
