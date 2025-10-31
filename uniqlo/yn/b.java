package yn;

import a2.p;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.n;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import ij.rj;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ml.d;
import org.jetbrains.annotations.NotNull;
import yq.e;

/* compiled from: LoginCautionDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends n implements ie0 {

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final xq.a f37620v0 = new xq.a();

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f37621w0;

    /* renamed from: x0, reason: collision with root package name */
    public d f37622x0;

    /* renamed from: y0, reason: collision with root package name */
    public rj f37623y0;

    /* compiled from: LoginCautionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            b.this.u0(false, false);
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f37621w0;
        if (bVar != null) {
            v f02 = f0();
            d dVar = (d) p.e(f02, "requireActivity(...)", f02, bVar, d.class);
            Intrinsics.checkNotNullParameter(dVar, "<set-?>");
            this.f37622x0 = dVar;
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f37620v0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = rj.F;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        rj rjVar = (rj) h1.v.Y(from, R.layout.dialog_login_caution, null, false, null);
        Intrinsics.checkNotNullExpressionValue(rjVar, "inflate(...)");
        Intrinsics.checkNotNullParameter(rjVar, "<set-?>");
        this.f37623y0 = rjVar;
        if (rjVar != null) {
            d dVar = this.f37622x0;
            if (dVar != null) {
                rjVar.n0(dVar);
                d dVar2 = this.f37622x0;
                if (dVar2 != null) {
                    dVar2.A();
                    long integer = x().getInteger(R.integer.delay_ripple);
                    d dVar3 = this.f37622x0;
                    if (dVar3 != null) {
                        xq.b v4 = dVar3.D.i(integer, TimeUnit.MILLISECONDS).r(vq.b.a()).v(new a(), ar.a.f6230e, ar.a.f6228c);
                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                        or.a.a(v4, this.f37620v0);
                        b.a aVar = new b.a(g0());
                        rj rjVar2 = this.f37623y0;
                        if (rjVar2 != null) {
                            androidx.appcompat.app.b create = aVar.setView(rjVar2.f15082e).create();
                            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                            return create;
                        }
                        Intrinsics.k("binding");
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
