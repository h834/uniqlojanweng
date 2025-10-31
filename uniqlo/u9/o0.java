package u9;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import i9.i1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankSelectionFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class o0 extends g9.a implements j9.c, j9.d {
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f32428h0;

    /* renamed from: i0, reason: collision with root package name */
    public x0 f32429i0;

    /* renamed from: j0, reason: collision with root package name */
    public i1 f32430j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final q0 f32431k0 = new q0();

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f32432l0 = new xq.a();

    /* compiled from: BankSelectionFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<List<? extends n9.d>, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends n9.d> list) {
            boolean z10;
            boolean z11;
            List<? extends n9.d> list2 = list;
            o0 o0Var = o0.this;
            q0 q0Var = o0Var.f32431k0;
            Intrinsics.c(list2);
            x0 viewModel = o0Var.f32429i0;
            if (viewModel != null) {
                q0Var.getClass();
                Intrinsics.checkNotNullParameter(list2, "list");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                vt.a.f33658a.a("banks : " + list2 + ' ', new Object[0]);
                boolean isEmpty = list2.isEmpty();
                ArrayList arrayList = q0Var.f32441c;
                if (isEmpty) {
                    arrayList.clear();
                    arrayList.add(new l0());
                    arrayList.add(new n0());
                    gp.l lVar = q0Var.f32440b;
                    if (lVar != null) {
                        lVar.D(arrayList, true);
                    } else {
                        Intrinsics.k("bankListSection");
                        throw null;
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : list2) {
                        if (((Boolean) ((n9.d) obj).f24313f.getValue()).booleanValue()) {
                            arrayList2.add(obj);
                        } else {
                            arrayList3.add(obj);
                        }
                    }
                    List G = zr.z.G(new p0(), arrayList2);
                    ArrayList arrayList4 = new ArrayList(zr.q.i(G));
                    int i10 = 0;
                    for (Object obj2 : G) {
                        int i11 = i10 + 1;
                        if (i10 >= 0) {
                            n9.d dVar = (n9.d) obj2;
                            if (arrayList3.size() <= 0 && i10 == zr.p.d(arrayList2)) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            arrayList4.add(new k0(dVar, viewModel, z11));
                            i10 = i11;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(zr.q.i(arrayList3));
                    Iterator it = arrayList3.iterator();
                    int i12 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i13 = i12 + 1;
                        if (i12 >= 0) {
                            n9.d dVar2 = (n9.d) next;
                            if (i12 != zr.p.d(arrayList3)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            arrayList5.add(new k0(dVar2, viewModel, z10));
                            i12 = i13;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    }
                    arrayList.clear();
                    arrayList.addAll(arrayList4);
                    if (arrayList4.size() > 0 && arrayList5.size() > 0) {
                        arrayList.add(new m0());
                    }
                    arrayList.addAll(arrayList5);
                    arrayList.add(new n0());
                    gp.l lVar2 = q0Var.f32440b;
                    if (lVar2 != null) {
                        lVar2.D(arrayList, true);
                    } else {
                        Intrinsics.k("bankListSection");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: BankSelectionFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<y9.g, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            androidx.fragment.app.v f02 = o0.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            l9.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: BankSelectionFragment.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<n9.d, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n9.d dVar) {
            o9.s sVar;
            n9.d bank = dVar;
            o0 o0Var = o0.this;
            g9.h hVar = o0Var.g0;
            if (hVar != null) {
                hVar.c("UqpayAddBank2");
                Intrinsics.c(bank);
                v0.h f02 = o0Var.f0();
                if (f02 instanceof o9.s) {
                    sVar = (o9.s) f02;
                } else {
                    sVar = null;
                }
                if (sVar != null) {
                    int j10 = sVar.j();
                    androidx.fragment.app.h0 supportFragmentManager = o0Var.f0().getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                    Intrinsics.checkNotNullParameter(bank, "bank");
                    u9.b bVar = new u9.b();
                    Bundle bundle = new Bundle(3);
                    bundle.putString("bankCode", bank.f24309b);
                    bundle.putString("bankName", bank.f24310c);
                    bundle.putString("termsUrl", bank.f24312e);
                    bVar.k0(bundle);
                    aVar.e(j10, bVar, null);
                    aVar.c(null);
                    aVar.g();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    /* compiled from: BankSelectionFragment.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function1<y9.b, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.b bVar) {
            y9.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            o0 o0Var = o0.this;
            i1 i1Var = o0Var.f32430j0;
            if (i1Var != null) {
                y9.c.d(o0Var, it, i1Var.f15082e);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f32428h0;
        if (bVar != null) {
            x0 x0Var = (x0) new androidx.lifecycle.r0(this, bVar).a(x0.class);
            this.f32429i0 = x0Var;
            if (x0Var != null) {
                tr.b<k9.g> bVar2 = x0Var.f32457p.f15706q;
                xq.b v4 = new hr.f0(androidx.activity.b.b(bVar2, bVar2, "hide(...)"), new w0(x0Var)).v(ar.a.f6229d, ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, x0Var.f14664d);
                h1.o<String> oVar = x0Var.f32458q;
                oVar.h(new v0(oVar, x0Var));
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = i1.I;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        i1 i1Var = (i1) h1.v.Y(inflater, R.layout.lib_payment_fragment_bank_selection, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(i1Var, "inflate(...)");
        x0 x0Var = this.f32429i0;
        if (x0Var != null) {
            i1Var.n0(x0Var);
            this.f32430j0 = i1Var;
            i.c cVar = (i.c) f0();
            i1 i1Var2 = this.f32430j0;
            if (i1Var2 != null) {
                cVar.setSupportActionBar(i1Var2.G);
                i.a supportActionBar = cVar.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.m(true);
                }
                i1 i1Var3 = this.f32430j0;
                if (i1Var3 != null) {
                    return i1Var3.f15082e;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f32432l0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            s10.setResult(0);
        }
        androidx.fragment.app.v s11 = s();
        if (s11 != null) {
            s11.finish();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        i1 i1Var = this.f32430j0;
        if (i1Var != null) {
            RecyclerView recyclerView = i1Var.D;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "bankList");
            q0 q0Var = this.f32431k0;
            q0Var.getClass();
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            gp.e<gp.h> eVar = new gp.e<>();
            q0Var.f32439a = eVar;
            recyclerView.setAdapter(eVar);
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            gp.l lVar = new gp.l();
            q0Var.f32440b = lVar;
            if (!lVar.f14975f) {
                lVar.f14975f = true;
                lVar.x();
            }
            gp.e<gp.h> eVar2 = q0Var.f32439a;
            if (eVar2 != null) {
                eVar2.F();
                gp.e<gp.h> eVar3 = q0Var.f32439a;
                if (eVar3 != null) {
                    gp.l lVar2 = q0Var.f32440b;
                    if (lVar2 != null) {
                        eVar3.E(zr.o.b(lVar2));
                        x0 x0Var = this.f32429i0;
                        if (x0Var != null) {
                            hr.h0 r10 = x0Var.f32461t.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            cr.k h = or.c.h(r10, null, null, new a(), 3);
                            xq.a aVar = this.f32432l0;
                            or.a.a(h, aVar);
                            x0 x0Var2 = this.f32429i0;
                            if (x0Var2 != null) {
                                hr.h0 r11 = x0Var2.u.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                or.a.a(or.c.h(r11, null, null, new b(), 3), aVar);
                                x0 x0Var3 = this.f32429i0;
                                if (x0Var3 != null) {
                                    Resources x10 = x();
                                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                                    or.a.a(or.c.h(l9.a.b(x0Var3.f32462v, x10), null, null, new c(), 3), aVar);
                                    x0 x0Var4 = this.f32429i0;
                                    if (x0Var4 != null) {
                                        or.a.a(or.c.h(x0Var4.v(), null, null, new d(), 3), aVar);
                                        x0 x0Var5 = this.f32429i0;
                                        if (x0Var5 != null) {
                                            x0Var5.y();
                                            return;
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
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
                    Intrinsics.k("bankListSection");
                    throw null;
                }
                Intrinsics.k("adapter");
                throw null;
            }
            Intrinsics.k("adapter");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // j9.d
    public final boolean b() {
        return true;
    }
}
