package cp;

import an.i1;
import an.o1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.ip;
import java.io.Serializable;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintSingleFilterFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class o extends Fragment implements ie0 {

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ int f11221l0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f11222f0;
    public i1 g0;

    /* renamed from: h0, reason: collision with root package name */
    public vm.f f11223h0;

    /* renamed from: i0, reason: collision with root package name */
    public wl.i1 f11224i0;

    /* renamed from: j0, reason: collision with root package name */
    public ip f11225j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f11226k0 = new xq.a();

    /* compiled from: StyleHintSingleFilterFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11227a;

        static {
            int[] iArr = new int[wm.f.values().length];
            try {
                iArr[wm.f.GENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wm.f.HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wm.f.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wm.f.SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11227a = iArr;
        }
    }

    /* compiled from: StyleHintSingleFilterFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            o.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintSingleFilterFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<gk.n, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            o oVar = o.this;
            ip ipVar = oVar.f11225j0;
            if (ipVar != null) {
                View view = ipVar.f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                vm.f fVar = oVar.f11223h0;
                if (fVar != null) {
                    i1 i1Var = oVar.g0;
                    if (i1Var != null) {
                        lj.o.i(oVar, it, view, fVar, i1Var, 0, false, 48);
                        return Unit.f21786a;
                    }
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
                Intrinsics.k("filterViewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f11222f0;
        if (bVar != null) {
            v f02 = f0();
            this.f11223h0 = (vm.f) a2.p.e(f02, "requireActivity(...)", f02, bVar, vm.f.class);
            r0.b bVar2 = this.f11222f0;
            if (bVar2 != null) {
                v f03 = f0();
                wl.i1 i1Var = (wl.i1) a2.p.e(f03, "requireActivity(...)", f03, bVar2, wl.i1.class);
                this.f11224i0 = i1Var;
                vm.f fVar = this.f11223h0;
                if (fVar != null) {
                    if (i1Var != null) {
                        fVar.A(i1Var.f34528b1);
                        vm.f fVar2 = this.f11223h0;
                        if (fVar2 != null) {
                            wl.i1 i1Var2 = this.f11224i0;
                            if (i1Var2 != null) {
                                fVar2.z(i1Var2.f34533c1);
                                return;
                            } else {
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                        }
                        Intrinsics.k("filterViewModel");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("filterViewModel");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        vm.f fVar = this.f11223h0;
        if (fVar != null) {
            Bundle bundle2 = this.f3302i;
            if (bundle2 != null) {
                str = bundle2.getString("product_id");
            } else {
                str = null;
            }
            if (str != null) {
                Bundle bundle3 = this.f3302i;
                if (bundle3 != null) {
                    str2 = bundle3.getString("request_from");
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    fVar.y(str, str2);
                    LayoutInflater from = LayoutInflater.from(u());
                    int i10 = ip.L;
                    DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                    ip ipVar = (ip) h1.v.Y(from, R.layout.fragment_style_hint_single_filter, viewGroup, false, null);
                    Intrinsics.checkNotNullExpressionValue(ipVar, "inflate(...)");
                    this.f11225j0 = ipVar;
                    if (ipVar != null) {
                        vm.f fVar2 = this.f11223h0;
                        if (fVar2 != null) {
                            ipVar.o0(fVar2);
                            ip ipVar2 = this.f11225j0;
                            if (ipVar2 != null) {
                                ipVar2.n0(s0());
                                gp.e eVar = new gp.e();
                                int i11 = a.f11227a[s0().ordinal()];
                                if (i11 != 1) {
                                    if (i11 != 2) {
                                        if (i11 != 3) {
                                            if (i11 == 4) {
                                                vm.f fVar3 = this.f11223h0;
                                                if (fVar3 != null) {
                                                    eVar.D(new e(fVar3));
                                                } else {
                                                    Intrinsics.k("filterViewModel");
                                                    throw null;
                                                }
                                            }
                                        } else {
                                            vm.f fVar4 = this.f11223h0;
                                            if (fVar4 != null) {
                                                eVar.D(new h(fVar4));
                                            } else {
                                                Intrinsics.k("filterViewModel");
                                                throw null;
                                            }
                                        }
                                    } else {
                                        vm.f fVar5 = this.f11223h0;
                                        if (fVar5 != null) {
                                            eVar.D(new n(fVar5));
                                        } else {
                                            Intrinsics.k("filterViewModel");
                                            throw null;
                                        }
                                    }
                                } else {
                                    vm.f fVar6 = this.f11223h0;
                                    if (fVar6 != null) {
                                        eVar.D(new k(fVar6));
                                    } else {
                                        Intrinsics.k("filterViewModel");
                                        throw null;
                                    }
                                }
                                ip ipVar3 = this.f11225j0;
                                if (ipVar3 != null) {
                                    ipVar3.H.setAdapter(eVar);
                                    vm.f fVar7 = this.f11223h0;
                                    if (fVar7 != null) {
                                        h0 r10 = fVar7.f33518y.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                        cr.k h = or.c.h(r10, null, null, new b(), 3);
                                        xq.a aVar = this.f11226k0;
                                        or.a.a(h, aVar);
                                        vm.f fVar8 = this.f11223h0;
                                        if (fVar8 != null) {
                                            or.a.a(or.c.h(a0.a.h(fVar8.s(), "observeOn(...)"), null, null, new c(), 3), aVar);
                                            ip ipVar4 = this.f11225j0;
                                            if (ipVar4 != null) {
                                                View view = ipVar4.f15082e;
                                                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                                return view;
                                            }
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                        Intrinsics.k("filterViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("filterViewModel");
                                    throw null;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("filterViewModel");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("filterViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.M = true;
        this.f11226k0.d();
    }

    public final wm.f s0() {
        Serializable serializable;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            serializable = bundle.getSerializable("filter_type");
        } else {
            serializable = null;
        }
        if (serializable != null) {
            return (wm.f) serializable;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
