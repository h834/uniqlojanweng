package ho;

import a2.p;
import an.i;
import an.o1;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.sg.catalogue.R;
import fo.x2;
import h1.k;
import h1.n;
import hj.j;
import ij.zi;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import pm.l0;
import wl.i1;
import wl.k;

/* compiled from: CartAddedBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c extends com.google.android.material.bottomsheet.c implements ie0 {

    @NotNull
    public static final a F0;
    public static final /* synthetic */ ts.h<Object>[] G0;
    public k A0;
    public i1 B0;
    public l0 C0;
    public sm.d D0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f16085v0;

    /* renamed from: w0, reason: collision with root package name */
    public r f16086w0;

    /* renamed from: x0, reason: collision with root package name */
    public fn.a f16087x0;

    /* renamed from: y0, reason: collision with root package name */
    public j f16088y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final i f16089z0 = an.j.a(this);

    @NotNull
    public final xq.a E0 = new xq.a();

    /* compiled from: CartAddedBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f16090a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f16091b;

        public b(n nVar, c cVar) {
            this.f16090a = nVar;
            this.f16091b = cVar;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof n) {
                n nVar = (n) sender;
                wl.k kVar = this.f16091b.A0;
                if (kVar != null) {
                    kVar.f34724t.s(nVar.f15069b);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f16090a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: BindingExt.kt */
    /* renamed from: ho.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0219c extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f16092a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f16093b;

        public C0219c(n nVar, c cVar) {
            this.f16092a = nVar;
            this.f16093b = cVar;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof n) {
                n nVar = (n) sender;
                wl.k kVar = this.f16093b.A0;
                if (kVar != null) {
                    kVar.f34724t.s(nVar.f15069b);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f16092a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class d extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f16094a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f16095b;

        public d(n nVar, c cVar) {
            this.f16094a = nVar;
            this.f16095b = cVar;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof n) {
                n nVar = (n) sender;
                wl.k kVar = this.f16095b.A0;
                if (kVar != null) {
                    kVar.f34723s.s(nVar.f15069b);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f16094a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class e extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f16096a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f16097b;

        public e(n nVar, c cVar) {
            this.f16096a = nVar;
            this.f16097b = cVar;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof n) {
                n nVar = (n) sender;
                wl.k kVar = this.f16097b.A0;
                if (kVar != null) {
                    kVar.f34723s.s(nVar.f15069b);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f16096a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: CartAddedBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            h0 i10;
            fn.a aVar = c.this.f16087x0;
            if (aVar != null) {
                wi.a a10 = aVar.a();
                if (a10 != null && (i10 = a10.i()) != null) {
                    x2.B0.getClass();
                    l9.e.a(new x2(), i10, "");
                }
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: CartAddedBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<o1, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            c.this.s0();
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(c.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogCartAddedBottomSheetBinding;");
        z.f23717a.getClass();
        G0 = new ts.h[]{lVar};
        F0 = new a();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16085v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.A0 = (wl.k) p.d(h02, "requireParentFragment(...)", h02, bVar, wl.k.class);
            r0.b bVar2 = this.f16085v0;
            if (bVar2 != null) {
                v f02 = f0();
                this.B0 = (i1) p.e(f02, "requireActivity(...)", f02, bVar2, i1.class);
                r0.b bVar3 = this.f16085v0;
                if (bVar3 != null) {
                    v f03 = f0();
                    this.C0 = (l0) p.e(f03, "requireActivity(...)", f03, bVar3, l0.class);
                    r0.b bVar4 = this.f16085v0;
                    if (bVar4 != null) {
                        v f04 = f0();
                        this.D0 = (sm.d) p.e(f04, "requireActivity(...)", f04, bVar4, sm.d.class);
                        return;
                    } else {
                        Intrinsics.k("viewModelFactory");
                        throw null;
                    }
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

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.E0.d();
        super.O();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        super.X();
        j jVar = this.f16088y0;
        if (jVar != null) {
            j.t(jVar, "store_inventory", "display_update_quantity", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
        } else {
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a0  */
    @Override // i.o, androidx.fragment.app.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(@NotNull Dialog dialog, int i10) {
        String limitedPurchaseDescription;
        String storeName;
        String productColor;
        String productSize;
        String pldName;
        i iVar;
        boolean z10;
        String str;
        i1 i1Var;
        hr.l a10;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = zi.W;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        zi ziVar = (zi) h1.v.Y(from, R.layout.dialog_cart_added_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(ziVar, "inflate(...)");
        ts.h<?>[] hVarArr = G0;
        ts.h<?> hVar = hVarArr[0];
        i iVar2 = this.f16089z0;
        iVar2.b(this, hVar, ziVar);
        zi ziVar2 = (zi) iVar2.a(this, hVarArr[0]);
        wl.k kVar = this.A0;
        if (kVar != null) {
            ziVar2.o0(kVar);
            zi ziVar3 = (zi) iVar2.a(this, hVarArr[0]);
            i1 i1Var2 = this.B0;
            if (i1Var2 != null) {
                ziVar3.n0(i1Var2);
                wl.k kVar2 = this.A0;
                if (kVar2 != null) {
                    Bundle bundle = this.f3302i;
                    if (bundle == null || (limitedPurchaseDescription = bundle.getString("limitPurchaseDescription")) == null) {
                        limitedPurchaseDescription = "";
                    }
                    Bundle bundle2 = this.f3302i;
                    if (bundle2 == null || (storeName = bundle2.getString("storeName")) == null) {
                        storeName = "";
                    }
                    Bundle bundle3 = this.f3302i;
                    if (bundle3 == null || (productColor = bundle3.getString("productColor")) == null) {
                        productColor = "";
                    }
                    Bundle bundle4 = this.f3302i;
                    if (bundle4 == null || (productSize = bundle4.getString("productSize")) == null) {
                        productSize = "";
                    }
                    Bundle bundle5 = this.f3302i;
                    if (bundle5 == null || (pldName = bundle5.getString("pldName")) == null) {
                        pldName = "";
                    }
                    Bundle bundle6 = this.f3302i;
                    if (bundle6 != null) {
                        iVar = iVar2;
                        z10 = bundle6.getBoolean("pldHidden");
                    } else {
                        iVar = iVar2;
                        z10 = false;
                    }
                    Intrinsics.checkNotNullParameter(limitedPurchaseDescription, "limitedPurchaseDescription");
                    Intrinsics.checkNotNullParameter(storeName, "storeName");
                    Intrinsics.checkNotNullParameter(productColor, "productColor");
                    Intrinsics.checkNotNullParameter(productSize, "productSize");
                    Intrinsics.checkNotNullParameter(pldName, "pldName");
                    kVar2.f34722r.s(limitedPurchaseDescription);
                    kVar2.f34717e.s(storeName);
                    kVar2.f34718f.s(productColor);
                    kVar2.f34719i.s(productSize);
                    kVar2.f34720p.s(pldName);
                    kVar2.f34721q.s(Boolean.valueOf(z10));
                    i1 i1Var3 = this.B0;
                    if (i1Var3 != null) {
                        i1Var3.f34553g3.s(1);
                        i1 i1Var4 = this.B0;
                        if (i1Var4 != null) {
                            i1Var4.N2.s(false);
                            l0 l0Var = this.C0;
                            if (l0Var != null) {
                                l0Var.B0.s(false);
                                r rVar = this.f16086w0;
                                if (rVar != null) {
                                    cr.k a11 = rVar.a();
                                    xq.a aVar = this.E0;
                                    or.a.a(a11, aVar);
                                    long integer = x().getInteger(R.integer.delay_ripple);
                                    i1 i1Var5 = this.B0;
                                    if (i1Var5 != null) {
                                        if (i1Var5.f34571k2.size() > 0) {
                                            i1 i1Var6 = this.B0;
                                            if (i1Var6 != null) {
                                                if (((xl.l0) i1Var6.f34571k2.get(0)).a()) {
                                                    i1 i1Var7 = this.B0;
                                                    if (i1Var7 != null) {
                                                        str = ((xl.l0) i1Var7.f34571k2.get(0)).f35966a;
                                                    } else {
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                } else {
                                                    i1 i1Var8 = this.B0;
                                                    if (i1Var8 != null) {
                                                        if (i1Var8.f34571k2.size() > 1) {
                                                            i1 i1Var9 = this.B0;
                                                            if (i1Var9 != null) {
                                                                str = ((xl.l0) i1Var9.f34571k2.get(1)).f35966a;
                                                            } else {
                                                                Intrinsics.k("productViewModel");
                                                                throw null;
                                                            }
                                                        }
                                                    } else {
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                }
                                                if (!(f0() instanceof StoreActivity)) {
                                                    wl.k kVar3 = this.A0;
                                                    if (kVar3 != null) {
                                                        sm.d dVar = this.D0;
                                                        if (dVar != null) {
                                                            kVar3.f34716d.s(dVar.u.f15070b);
                                                        } else {
                                                            Intrinsics.k("storeListProductViewModel");
                                                            throw null;
                                                        }
                                                    } else {
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                } else {
                                                    wl.k kVar4 = this.A0;
                                                    if (kVar4 != null) {
                                                        kVar4.f34716d.s(str);
                                                    } else {
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                }
                                                i1Var = this.B0;
                                                if (i1Var == null) {
                                                    n nVar = i1Var.N2;
                                                    nVar.h(new b(nVar, this));
                                                    l0 l0Var2 = this.C0;
                                                    if (l0Var2 != null) {
                                                        n nVar2 = l0Var2.B0;
                                                        nVar2.h(new C0219c(nVar2, this));
                                                        i1 i1Var10 = this.B0;
                                                        if (i1Var10 != null) {
                                                            n nVar3 = i1Var10.E2;
                                                            nVar3.h(new d(nVar3, this));
                                                            l0 l0Var3 = this.C0;
                                                            if (l0Var3 != null) {
                                                                n nVar4 = l0Var3.A0;
                                                                nVar4.h(new e(nVar4, this));
                                                                wl.k kVar5 = this.A0;
                                                                if (kVar5 != null) {
                                                                    r rVar2 = this.f16086w0;
                                                                    if (rVar2 != null) {
                                                                        a10 = an.p.a(kVar5.f34725v, rVar2, s.f1595a);
                                                                        or.a.a(or.c.h(a0.a.g(a10.i(integer, TimeUnit.MILLISECONDS), "observeOn(...)"), null, null, new f(), 3), aVar);
                                                                        wl.k kVar6 = this.A0;
                                                                        if (kVar6 != null) {
                                                                            hr.h0 r10 = kVar6.u.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                            or.a.a(or.c.h(r10, null, null, new g(), 3), aVar);
                                                                            dialog.setContentView(((zi) iVar.a(this, hVarArr[0])).f15082e);
                                                                            return;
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
                                                            Intrinsics.k("storeListViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("storeListViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("productViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("productViewModel");
                                            throw null;
                                        }
                                        str = "";
                                        if (!(f0() instanceof StoreActivity)) {
                                        }
                                        i1Var = this.B0;
                                        if (i1Var == null) {
                                        }
                                    } else {
                                        Intrinsics.k("productViewModel");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("doubleClickPreventer");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("productViewModel");
                throw null;
            }
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }
}
