package xn;

import a2.p;
import an.a0;
import an.a1;
import an.i;
import an.j;
import an.m;
import an.n;
import an.r;
import an.s;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import hr.f0;
import ij.om;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: MessageHistoryFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends Fragment implements ie0, je0 {

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public static final a f36257q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f36258r0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f36259f0;
    public hj.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f36260h0;

    /* renamed from: i0, reason: collision with root package name */
    public k7.b f36261i0;

    /* renamed from: j0, reason: collision with root package name */
    public r f36262j0;

    /* renamed from: k0, reason: collision with root package name */
    public a0 f36263k0;

    /* renamed from: l0, reason: collision with root package name */
    public kl.f f36264l0;

    /* renamed from: m0, reason: collision with root package name */
    public kl.g f36265m0;

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final i f36266n0 = j.a(this);

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final xq.a f36267o0 = new xq.a();

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final yr.d f36268p0 = yr.e.a(new C0520b());

    /* compiled from: MessageHistoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: MessageHistoryFragment.kt */
    /* renamed from: xn.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0520b extends ms.j implements Function0<Integer> {
        public C0520b() {
            super(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
        
            if (r1.containsKey("delivery_segment") == true) goto L8;
         */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Integer invoke() {
            boolean z10;
            Bundle bundle;
            b bVar = b.this;
            Bundle bundle2 = bVar.f3302i;
            if (bundle2 != null) {
                z10 = true;
            }
            z10 = false;
            if (z10 && (bundle = bVar.f3302i) != null) {
                return Integer.valueOf(bundle.getInt("delivery_segment"));
            }
            return null;
        }
    }

    /* compiled from: MessageHistoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<List<? extends ll.d>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<ll.d> f36271b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(PagingAdapter<? super ll.d> pagingAdapter) {
            super(1);
            this.f36271b = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends ll.d> list) {
            boolean z10;
            b bVar;
            List<? extends ll.d> it = list;
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList item = new ArrayList();
            Iterator<T> it2 = it.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                boolean z11 = true;
                z10 = false;
                bVar = b.this;
                if (!hasNext) {
                    break;
                }
                Object next = it2.next();
                int i10 = ((ll.d) next).f22575k;
                a aVar = b.f36257q0;
                Integer num = (Integer) bVar.f36268p0.getValue();
                if (num == null || i10 != num.intValue()) {
                    z11 = false;
                }
                if (z11) {
                    item.add(next);
                }
            }
            kl.f fVar = bVar.f36264l0;
            if (fVar != null) {
                fVar.f21444t.s(!item.isEmpty());
                Integer num2 = (Integer) bVar.f36268p0.getValue();
                if (num2 == null || num2.intValue() != 2) {
                    kl.g gVar = bVar.f36265m0;
                    if (gVar != null) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (!item.isEmpty()) {
                            Iterator it3 = item.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                if (((ll.d) it3.next()).f22577m) {
                                    z10 = true;
                                    break;
                                }
                            }
                        }
                        gVar.f21450v.c(Boolean.valueOf(z10));
                    } else {
                        Intrinsics.k("parentViewModel");
                        throw null;
                    }
                }
                PagingAdapter<ll.d> pagingAdapter = this.f36271b;
                pagingAdapter.S(item, true);
                pagingAdapter.p();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: MessageHistoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<ll.d> f36272a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(PagingAdapter<? super ll.d> pagingAdapter) {
            super(1);
            this.f36272a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f36272a.N(hVar2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: MessageHistoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<ll.d, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(ll.d dVar) {
            String l10;
            String str;
            ll.d dVar2 = dVar;
            String str2 = dVar2.f22570e;
            if (str2 != null) {
                b bVar = b.this;
                hj.a aVar = bVar.g0;
                if (aVar != null) {
                    String str3 = dVar2.f22566a;
                    Long l11 = dVar2.f22573i;
                    if (l11 == null) {
                        l10 = "";
                    } else {
                        l10 = l11.toString();
                    }
                    hj.a.b(aVar, "MessageBox", "Click", null, 0L, null, str3, null, null, null, null, null, null, l10, null, 98172);
                    Uri parse = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                    if (n.c(parse, a1.PRODUCT_MULTI_BY)) {
                        str = bVar.g0().getString(R.string.text_multi_buy_meta_title, "");
                    } else {
                        str = dVar2.f22567b;
                    }
                    String str4 = str;
                    fn.a aVar2 = bVar.f36259f0;
                    if (aVar2 != null) {
                        v f02 = bVar.f0();
                        Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                        a0 a0Var = bVar.f36263k0;
                        if (a0Var != null) {
                            k7.b bVar2 = bVar.f36261i0;
                            if (bVar2 != null) {
                                m mVar = new m(new sn.n(aVar2, f02, a0Var, bVar2, str4));
                                Uri parse2 = Uri.parse(str2);
                                Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
                                mVar.a(parse2);
                            } else {
                                Intrinsics.k("endpoint");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("featureFlagsConfiguration");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(b.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentMessageHistoryBinding;");
        z.f23717a.getClass();
        f36258r0 = new ts.h[]{lVar};
        f36257q0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f36260h0;
        if (bVar != null) {
            this.f36264l0 = (kl.f) new r0(this, bVar).b(kl.f.class, String.valueOf((Integer) this.f36268p0.getValue()));
            r0.b bVar2 = this.f36260h0;
            if (bVar2 != null) {
                Fragment h02 = h0();
                this.f36265m0 = (kl.g) p.d(h02, "requireParentFragment(...)", h02, bVar2, kl.g.class);
                r0.b bVar3 = this.f36260h0;
                if (bVar3 != null) {
                    v f02 = f0();
                    kl.f fVar = this.f36264l0;
                    if (fVar != null) {
                        k h = or.c.h(p.h(fVar.f21440p.j4(), "observeOn(...)"), null, null, new kl.d(fVar), 3);
                        xq.a aVar = fVar.f29715i;
                        or.a.a(h, aVar);
                        or.a.a(or.c.h(a0.a.h(fVar.s(), "observeOn(...)"), null, null, new kl.e(fVar), 3), aVar);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = om.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        om omVar = (om) h1.v.Y(from, R.layout.fragment_message_history, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(omVar, "inflate(...)");
        this.f36266n0.b(this, f36258r0[0], omVar);
        om s02 = s0();
        kl.f fVar = this.f36264l0;
        if (fVar != null) {
            s02.n0(fVar);
            r rVar = this.f36262j0;
            if (rVar != null) {
                k a11 = rVar.a();
                xq.a aVar = this.f36267o0;
                or.a.a(a11, aVar);
                kl.f fVar2 = this.f36264l0;
                if (fVar2 != null) {
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    v.a aVar2 = w7.v.Companion;
                    kl.f fVar3 = this.f36264l0;
                    if (fVar3 != null) {
                        String e10 = fVar3.f21440p.e();
                        aVar2.getClass();
                        PagingAdapter pagingAdapter = new PagingAdapter(new xn.e(fVar2, x10, v.a.a(e10)), false, 20);
                        RecyclerView messageHistoryList = s0().C;
                        Intrinsics.checkNotNullExpressionValue(messageHistoryList, "messageHistoryList");
                        pagingAdapter.P(messageHistoryList);
                        om s03 = s0();
                        RecyclerView messageHistoryList2 = s0().C;
                        Intrinsics.checkNotNullExpressionValue(messageHistoryList2, "messageHistoryList");
                        s03.C.h(new ep.a(messageHistoryList2));
                        kl.g gVar = this.f36265m0;
                        if (gVar != null) {
                            f0 G1 = gVar.f21445p.G1();
                            yq.j jVar = kl.k.f21457a;
                            G1.getClass();
                            hr.l lVar = new hr.l(new f0(G1, jVar), new kl.l(gVar), ar.a.f6229d, ar.a.f6228c);
                            Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
                            or.a.a(or.c.h(lVar, null, null, new c(pagingAdapter), 3), aVar);
                            kl.f fVar4 = this.f36264l0;
                            if (fVar4 != null) {
                                or.a.a(or.c.h(fVar4.f21442r, null, null, new d(pagingAdapter), 3), aVar);
                                kl.f fVar5 = this.f36264l0;
                                if (fVar5 != null) {
                                    r rVar2 = this.f36262j0;
                                    if (rVar2 != null) {
                                        a10 = an.p.a(fVar5.f21443s, rVar2, s.f1595a);
                                        or.a.a(or.c.h(a10, null, null, new e(), 3), aVar);
                                        return s0().f15082e;
                                    }
                                    Intrinsics.k("doubleClickPreventer");
                                    throw null;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("parentViewModel");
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
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f36267o0.d();
        this.M = true;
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

    public final om s0() {
        return (om) this.f36266n0.a(this, f36258r0[0]);
    }
}
