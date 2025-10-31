package yn;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import ar.a;
import com.google.android.material.bottomsheet.c;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import hr.h0;
import ij.vk;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ml.d;
import org.jetbrains.annotations.NotNull;
import yq.e;

/* compiled from: LegalBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends c implements ie0 {

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final xq.a f37613v0 = new xq.a();

    /* renamed from: w0, reason: collision with root package name */
    public fn.a f37614w0;

    /* renamed from: x0, reason: collision with root package name */
    public r0.b f37615x0;

    /* renamed from: y0, reason: collision with root package name */
    public d f37616y0;

    /* renamed from: z0, reason: collision with root package name */
    public vk f37617z0;

    /* compiled from: LegalBottomSheetDialog.kt */
    /* renamed from: yn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0537a<T> implements e {
        public C0537a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = a.this;
            fn.a aVar2 = aVar.f37614w0;
            if (aVar2 != null) {
                aVar2.y();
                aVar.s0();
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
    }

    /* compiled from: LegalBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = a.this;
            fn.a aVar2 = aVar.f37614w0;
            if (aVar2 != null) {
                fn.a.S(aVar2, aVar2.f14020e.t(), aVar2.f14016a.getString(R.string.text_termsof_conditions), null, null, null, 124);
                aVar.s0();
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f37615x0;
        if (bVar != null) {
            this.f37616y0 = (d) new r0(this, bVar).a(d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f37613v0.d();
        this.M = true;
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(g0());
        int i11 = vk.G;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        vk vkVar = (vk) v.Y(from, R.layout.dialog_termsofuse_privacypolicy, null, false, null);
        Intrinsics.checkNotNullExpressionValue(vkVar, "inflate(...)");
        this.f37617z0 = vkVar;
        if (vkVar != null) {
            d dVar = this.f37616y0;
            if (dVar != null) {
                vkVar.n0(dVar);
                d dVar2 = this.f37616y0;
                if (dVar2 != null) {
                    dVar2.A();
                    d dVar3 = this.f37616y0;
                    if (dVar3 != null) {
                        h0 r10 = dVar3.C.r(vq.b.a());
                        C0537a c0537a = new C0537a();
                        a.m mVar = ar.a.f6230e;
                        a.h hVar = ar.a.f6228c;
                        xq.b v4 = r10.v(c0537a, mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                        xq.a aVar = this.f37613v0;
                        or.a.a(v4, aVar);
                        d dVar4 = this.f37616y0;
                        if (dVar4 != null) {
                            xq.b v10 = dVar4.B.r(vq.b.a()).v(new b(), mVar, hVar);
                            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                            or.a.a(v10, aVar);
                            vk vkVar2 = this.f37617z0;
                            if (vkVar2 != null) {
                                dialog.setContentView(vkVar2.f15082e);
                                return;
                            } else {
                                Intrinsics.k("binding");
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
        Intrinsics.k("binding");
        throw null;
    }
}
