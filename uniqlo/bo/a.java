package bo;

import a2.p;
import an.i;
import an.o1;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.c1;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.n;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.facebook.stetho.websocket.CloseCodes;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.g;
import hj.j;
import ij.in;
import ij.oq;
import java.io.Serializable;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: PermissionFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends n implements ie0 {

    @NotNull
    public static final C0077a L0;
    public static final /* synthetic */ h<Object>[] M0;
    public sl.d A0;
    public sl.a C0;
    public String D0;
    public boolean E0;
    public boolean G0;
    public boolean H0;
    public b I0;
    public jl.h J0;

    /* renamed from: v0, reason: collision with root package name */
    public fn.a f6859v0;

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f6860w0;

    /* renamed from: x0, reason: collision with root package name */
    public r f6861x0;

    /* renamed from: y0, reason: collision with root package name */
    public j f6862y0;

    /* renamed from: z0, reason: collision with root package name */
    public rk.d f6863z0;

    @NotNull
    public final i B0 = an.j.a(this);

    @NotNull
    public final xq.a F0 = new xq.a();

    @NotNull
    public final i K0 = an.j.a(this);

    /* compiled from: PermissionFragment.kt */
    /* renamed from: bo.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0077a {
        @NotNull
        public static a a(@NotNull sl.a type, @NotNull String displayType, boolean z10) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(displayType, "displayType");
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("permission_type", type);
            bundle.putString("display_type", displayType);
            bundle.putBoolean("has_back_button", z10);
            aVar.k0(bundle);
            return aVar;
        }
    }

    /* compiled from: PermissionFragment.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void b();

        void onDismiss();
    }

    /* compiled from: PermissionFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6864a;

        static {
            int[] iArr = new int[sl.a.values().length];
            try {
                iArr[sl.a.CAMERA_BARCODE_READER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f6864a = iArr;
        }
    }

    /* compiled from: PermissionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            fn.a aVar = a.this.f6859v0;
            if (aVar != null) {
                fn.a.R(aVar);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: PermissionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            boolean z10;
            a aVar = a.this;
            sl.a aVar2 = aVar.C0;
            if (aVar2 != null) {
                List<String> permission = aVar2.getPermission();
                if (permission != null && !permission.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    aVar.H0 = true;
                    aVar.u0(false, false);
                } else {
                    sl.a aVar3 = aVar.C0;
                    if (aVar3 != null) {
                        aVar.e0(CloseCodes.NORMAL_CLOSURE, (String[]) aVar3.getPermission().toArray(new String[0]));
                    } else {
                        Intrinsics.k("type");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("type");
            throw null;
        }
    }

    /* compiled from: PermissionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            aVar.H0 = false;
            if (aVar.C0()) {
                aVar.u0(false, false);
            }
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentPermissionBinding;");
        z.f23717a.getClass();
        M0 = new h[]{lVar, new l(a.class, "cartBadgeBinding", "getCartBadgeBinding()Lcom/uniqlo/ja/catalogue/databinding/LayoutCartWithBadgeBinding;")};
        L0 = new C0077a();
    }

    public final void A0() {
        if ((s() instanceof HomeActivity) || (s() instanceof StoreActivity) || (s() instanceof DeepLinkActivity)) {
            sl.a aVar = this.C0;
            if (aVar != null) {
                if (aVar == sl.a.CAMERA_BARCODE_READER) {
                    if (o.c(this)) {
                        wi.a b9 = o.b(this);
                        if (b9 != null) {
                            b9.f34280n.d(b9.f34271d);
                        }
                        fn.a aVar2 = this.f6859v0;
                        if (aVar2 != null) {
                            aVar2.G();
                            return;
                        } else {
                            Intrinsics.k("navigator");
                            throw null;
                        }
                    }
                    return;
                }
            } else {
                Intrinsics.k("type");
                throw null;
            }
        }
        u0(false, false);
    }

    public final in B0() {
        return (in) this.B0.a(this, M0[0]);
    }

    public final boolean C0() {
        String str = this.D0;
        if (str != null) {
            return Intrinsics.a(str, "display_type_dialog");
        }
        Intrinsics.k("displayType");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f6860w0;
        if (bVar != null) {
            this.A0 = (sl.d) new r0(this, bVar).a(sl.d.class);
            r0.b bVar2 = this.f6860w0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f6863z0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
                r0.b bVar3 = this.f6860w0;
                if (bVar3 != null) {
                    this.J0 = (jl.h) new r0(this, bVar3).a(jl.h.class);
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

    @Override // androidx.fragment.app.Fragment
    public final void L(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        int i10;
        View actionView;
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        sl.a aVar = this.C0;
        if (aVar != null) {
            if (c.f6864a[aVar.ordinal()] == 1) {
                i10 = R.menu.camera_permission;
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                inflater.inflate(i10, menu);
                MenuItem findItem = menu.findItem(R.id.menu_cart);
                if (findItem != null && (actionView = findItem.getActionView()) != null) {
                    c1.a(actionView, y(R.string.text_cart));
                    actionView.setOnClickListener(new f4.e(this, 8));
                    int i11 = oq.G;
                    DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
                    oq oqVar = (oq) h1.v.s(R.layout.layout_cart_with_badge, actionView, null);
                    Intrinsics.checkNotNullExpressionValue(oqVar, "bind(...)");
                    h<?>[] hVarArr = M0;
                    h<?> hVar = hVarArr[1];
                    i iVar = this.K0;
                    iVar.b(this, hVar, oqVar);
                    oq oqVar2 = (oq) iVar.a(this, hVarArr[1]);
                    jl.h hVar2 = this.J0;
                    if (hVar2 != null) {
                        oqVar2.o0(hVar2);
                        jl.h hVar3 = this.J0;
                        if (hVar3 != null) {
                            hVar3.t();
                            return;
                        } else {
                            Intrinsics.k("cartBadgeViewModel");
                            throw null;
                        }
                    }
                    Intrinsics.k("cartBadgeViewModel");
                    throw null;
                }
                return;
            }
            return;
        }
        Intrinsics.k("type");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        Serializable serializable2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = in.K;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        boolean z10 = false;
        in inVar = (in) h1.v.Y(inflater, R.layout.fragment_permission, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(inVar, "inflate(...)");
        this.B0.b(this, M0[0], inVar);
        in B0 = B0();
        sl.d dVar = this.A0;
        if (dVar != null) {
            B0.q0(dVar);
            in B02 = B0();
            rk.d dVar2 = this.f6863z0;
            if (dVar2 != null) {
                B02.n0(dVar2);
                Bundle bundle2 = this.f3302i;
                if (bundle2 != null) {
                    serializable = bundle2.getSerializable("permission_type");
                } else {
                    serializable = null;
                }
                Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.permission.PermissionType");
                this.C0 = (sl.a) serializable;
                Bundle bundle3 = this.f3302i;
                if (bundle3 != null) {
                    serializable2 = bundle3.getSerializable("display_type");
                } else {
                    serializable2 = null;
                }
                Intrinsics.d(serializable2, "null cannot be cast to non-null type kotlin.String");
                this.D0 = (String) serializable2;
                Bundle bundle4 = this.f3302i;
                if (bundle4 != null) {
                    bool = Boolean.valueOf(bundle4.getBoolean("has_back_button", false));
                } else {
                    bool = null;
                }
                if (bool != null) {
                    this.E0 = bool.booleanValue();
                    sl.a aVar = this.C0;
                    if (aVar != null) {
                        if (aVar == sl.a.CAMERA_BARCODE_READER) {
                            j jVar = this.f6862y0;
                            if (jVar != null) {
                                j.j(jVar, "/app/productscan/camera_usage", a.class.getName(), null, null, null, null, "product_scan", null, 188);
                            } else {
                                Intrinsics.k("firebaseAnalyticsManager");
                                throw null;
                            }
                        }
                        in B03 = B0();
                        sl.a aVar2 = this.C0;
                        if (aVar2 != null) {
                            B03.p0(aVar2);
                            boolean C0 = C0();
                            B0().o0(Boolean.valueOf(C0));
                            if (!C0) {
                                o.f(this).setSupportActionBar(B0().C);
                                if (this.E0) {
                                    B0().C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                                }
                            }
                            sl.a aVar3 = this.C0;
                            if (aVar3 != null) {
                                String[] strArr = (String[]) aVar3.getPermission().toArray(new String[0]);
                                int length = strArr.length;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= length) {
                                        break;
                                    }
                                    if (p0(strArr[i11])) {
                                        z10 = true;
                                        break;
                                    }
                                    i11++;
                                }
                                this.G0 = !z10;
                                View view = B0().f15082e;
                                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                return view;
                            }
                            Intrinsics.k("type");
                            throw null;
                        }
                        Intrinsics.k("type");
                        throw null;
                    }
                    Intrinsics.k("type");
                    throw null;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        jl.h hVar = this.J0;
        if (hVar != null) {
            hVar.f20418i.d();
            this.F0.d();
            super.O();
            return;
        }
        Intrinsics.k("cartBadgeViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (!z10 && !C0()) {
            o.f(this).setSupportActionBar(B0().C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        if (!C0()) {
            rk.d dVar = this.f6863z0;
            if (dVar != null) {
                dVar.t(-1);
            } else {
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void U(int i10, @NotNull String[] permissions, @NotNull int[] grantResults) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (grantResults.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (permissions.length == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((!z11) && grantResults[0] != 0) {
                int length = permissions.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (p0(permissions[i11])) {
                            z12 = true;
                            break;
                        }
                        i11++;
                    } else {
                        z12 = false;
                        break;
                    }
                }
                if (z12) {
                    this.G0 = false;
                    A0();
                    return;
                }
                if (this.G0) {
                    sl.a aVar = this.C0;
                    Object obj = null;
                    if (aVar != null) {
                        if (aVar == sl.a.CAMERA_BARCODE_READER) {
                            Intrinsics.checkNotNullParameter(this, "fragment");
                            Bundle bundle = new Bundle();
                            h0 t7 = t();
                            if (t7 == null) {
                                t7 = null;
                            }
                            if (t7 != null) {
                                a1 A = A();
                                bundle.putInt("title", R.string.text_camera);
                                bundle.putInt("message", R.string.text_prohibited_camera_access);
                                t7.c0("positive_listener", A, new a1.d(new d(), 7));
                                bundle.putInt("positive_label", android.R.string.ok);
                                t7.c0("negative_listener", A, new a1.g(obj, 5));
                                bundle.putInt("negative_label", android.R.string.cancel);
                                e9.a aVar2 = new e9.a();
                                aVar2.k0(bundle);
                                aVar2.z0(t(), "");
                            } else {
                                throw new IllegalStateException("Required value was null.");
                            }
                        } else {
                            fn.a aVar3 = this.f6859v0;
                            if (aVar3 != null) {
                                fn.a.R(aVar3);
                            } else {
                                Intrinsics.k("navigator");
                                throw null;
                            }
                        }
                        if (C0()) {
                            u0(false, false);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("type");
                    throw null;
                }
                if (C0()) {
                    u0(false, false);
                    return;
                } else {
                    this.G0 = true;
                    return;
                }
            }
        }
        A0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        jl.h hVar = this.J0;
        if (hVar != null) {
            hVar.s(false);
            if (o.c(this)) {
                sl.a aVar = this.C0;
                if (aVar != null) {
                    if (aVar == sl.a.CAMERA_BARCODE_READER) {
                        A0();
                    }
                } else {
                    Intrinsics.k("type");
                    throw null;
                }
            }
            if (!C0()) {
                rk.d dVar = this.f6863z0;
                if (dVar != null) {
                    dVar.t(1);
                    return;
                } else {
                    Intrinsics.k("bottomNavigationViewModel");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("cartBadgeViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        Dialog dialog = this.f3505q0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        r rVar = this.f6861x0;
        if (rVar != null) {
            k a12 = rVar.a();
            xq.a aVar = this.F0;
            or.a.a(a12, aVar);
            sl.d dVar = this.A0;
            if (dVar != null) {
                hr.h0 r10 = dVar.f31153r.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                r rVar2 = this.f6861x0;
                if (rVar2 != null) {
                    a10 = an.p.a(r10, rVar2, s.f1595a);
                    or.a.a(or.c.h(a10, null, null, new e(), 3), aVar);
                    sl.d dVar2 = this.A0;
                    if (dVar2 != null) {
                        hr.h0 r11 = dVar2.f31152q.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                        r rVar3 = this.f6861x0;
                        if (rVar3 != null) {
                            a11 = an.p.a(r11, rVar3, s.f1595a);
                            or.a.a(or.c.h(a11, null, null, new f(), 3), aVar);
                            return;
                        } else {
                            Intrinsics.k("doubleClickPreventer");
                            throw null;
                        }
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

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.H0) {
            b bVar = this.I0;
            if (bVar != null) {
                bVar.a();
            }
        } else {
            b bVar2 = this.I0;
            if (bVar2 != null) {
                bVar2.b();
            }
        }
        b bVar3 = this.I0;
        if (bVar3 != null) {
            bVar3.onDismiss();
        }
    }
}
