package mo;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;
import com.uniqlo.sg.catalogue.R;
import ek.n0;
import ij.os;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: LinkERView.kt */
/* loaded from: classes2.dex */
public final class p extends ip.a<os> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final n0 f23420d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23421e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final m1 f23422f;

    public p(@NotNull n0 data, @NotNull OkHttpClient videoOkHttpClient, @NotNull zl.c viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f23420d = data;
        this.f23421e = videoOkHttpClient;
        this.f23422f = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.link_er_plp_view;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof p)) {
            if (Intrinsics.a(this.f23420d, ((p) other).f23420d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(os osVar, int i10) {
        os viewBinding = osVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f23420d);
        LinkERWidget linkErWidget = viewBinding.C;
        Intrinsics.checkNotNullExpressionValue(linkErWidget, "linkErWidget");
        n0 n0Var = this.f23420d;
        m1 m1Var = this.f23422f;
        OkHttpClient okHttpClient = this.f23421e;
        int i11 = LinkERWidget.f11161z;
        linkErWidget.i(n0Var, m1Var, okHttpClient, false, false);
    }

    @Override // ip.a
    public final os x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = os.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        os osVar = (os) h1.v.s(R.layout.link_er_plp_view, view, null);
        Intrinsics.checkNotNullExpressionValue(osVar, "bind(...)");
        return osVar;
    }
}
