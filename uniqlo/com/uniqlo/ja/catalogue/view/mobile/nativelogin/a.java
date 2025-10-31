package com.uniqlo.ja.catalogue.view.mobile.nativelogin;

import an.i;
import an.j;
import android.content.Context;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import h1.k;
import h1.n;
import h1.v;
import hr.h0;
import ij.im;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: NativeLoginFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public static final C0142a f10976k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f10977l0;
    public fn.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f10979h0;

    /* renamed from: i0, reason: collision with root package name */
    public ml.d f10980i0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final xq.a f10978f0 = new xq.a();

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final i f10981j0 = j.a(this);

    /* compiled from: NativeLoginFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.nativelogin.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0142a {
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f10982a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f10983b;

        public b(n nVar, a aVar) {
            this.f10982a = nVar;
            this.f10983b = aVar;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof n) {
                boolean b9 = lj.g.b((n) sender);
                a aVar = this.f10983b;
                if (b9) {
                    C0142a c0142a = a.f10976k0;
                    im s02 = aVar.s0();
                    s02.G.setTransformationMethod(new PasswordTransformationMethod());
                } else {
                    C0142a c0142a2 = a.f10976k0;
                    aVar.s0().G.setTransformationMethod(null);
                }
                im s03 = aVar.s0();
                s03.G.setSelection(aVar.s0().G.getText().length());
                return;
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f10982a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: NativeLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            nl.a it = (nl.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            a.this.f0().finish();
        }
    }

    /* compiled from: NativeLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            fn.a aVar = a.this.g0;
            if (aVar != null) {
                aVar.F(null, null);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
    }

    /* compiled from: NativeLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            fn.a aVar = a.this.g0;
            if (aVar != null) {
                fn.a.S(aVar, aVar.f14020e.p(), aVar.f14016a.getString(R.string.text_reset_pw), null, null, null, 124);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
    }

    /* compiled from: NativeLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            new yn.a().z0(a.this.t(), "");
        }
    }

    /* compiled from: NativeLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            ml.d dVar = a.this.f10980i0;
            if (dVar != null) {
                dVar.f23316v.s(true);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentLoginBinding;");
        z.f23717a.getClass();
        f10977l0 = new h[]{lVar};
        f10976k0 = new C0142a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f10979h0;
        if (bVar != null) {
            this.f10980i0 = (ml.d) new r0(this, bVar).a(ml.d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void L(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        inflater.inflate(R.menu.login, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = im.O;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        im imVar = (im) v.Y(inflater, R.layout.fragment_login, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(imVar, "inflate(...)");
        this.f10981j0.b(this, f10977l0[0], imVar);
        im s02 = s0();
        ml.d dVar = this.f10980i0;
        if (dVar != null) {
            s02.n0(dVar);
            o.f(this).setSupportActionBar(s0().M);
            s0().M.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
            return s0().f15082e;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f10978f0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.caution_button) {
            new yn.b().z0(t(), "");
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ml.d dVar = this.f10980i0;
        if (dVar != null) {
            dVar.A();
            ml.d dVar2 = this.f10980i0;
            if (dVar2 != null) {
                n nVar = dVar2.u;
                nVar.h(new b(nVar, this));
                ml.d dVar3 = this.f10980i0;
                if (dVar3 != null) {
                    h0 r10 = dVar3.f23311p.K3().r(vq.b.a());
                    c cVar = new c();
                    a.m mVar = ar.a.f6230e;
                    a.h hVar = ar.a.f6228c;
                    xq.b v4 = r10.v(cVar, mVar, hVar);
                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                    xq.a aVar = this.f10978f0;
                    or.a.a(v4, aVar);
                    ml.d dVar4 = this.f10980i0;
                    if (dVar4 != null) {
                        xq.b v10 = dVar4.f23319y.r(vq.b.a()).v(new d(), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                        or.a.a(v10, aVar);
                        ml.d dVar5 = this.f10980i0;
                        if (dVar5 != null) {
                            xq.b v11 = dVar5.f23320z.r(vq.b.a()).v(new e(), mVar, hVar);
                            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                            or.a.a(v11, aVar);
                            ml.d dVar6 = this.f10980i0;
                            if (dVar6 != null) {
                                xq.b v12 = dVar6.A.r(vq.b.a()).v(new f(), mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                or.a.a(v12, aVar);
                                ml.d dVar7 = this.f10980i0;
                                if (dVar7 != null) {
                                    xq.b v13 = dVar7.s().r(vq.b.a()).v(new g(), mVar, hVar);
                                    Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                                    or.a.a(v13, aVar);
                                    return;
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
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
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

    public final im s0() {
        return (im) this.f10981j0.a(this, f10977l0[0]);
    }
}
