package xn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.wv;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rk.j;

/* compiled from: MessageBannerPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class a extends c5.a {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final j f36255c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<ll.a> f36256d;

    public a(@NotNull j viewModel, @NotNull List<ll.a> bannerData) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bannerData, "bannerData");
        this.f36255c = viewModel;
        this.f36256d = bannerData;
    }

    @Override // c5.a
    public final void a(@NotNull ViewGroup container, int i10, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView(((wv) object).f15082e);
    }

    @Override // c5.a
    public final int c() {
        return this.f36256d.size();
    }

    @Override // c5.a
    public final int d(@NotNull Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // c5.a
    @NotNull
    public final Object f(@NotNull ViewGroup container, int i10) {
        Intrinsics.checkNotNullParameter(container, "container");
        LayoutInflater from = LayoutInflater.from(container.getContext());
        int i11 = wv.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        wv wvVar = (wv) v.Y(from, R.layout.view_message_banner, container, true, null);
        Intrinsics.checkNotNullExpressionValue(wvVar, "inflate(...)");
        wvVar.p0(this.f36255c);
        List<ll.a> list = this.f36256d;
        wvVar.o0(list.get(i10).f22561a);
        wvVar.n0(list.get(i10).f22562b);
        return wvVar;
    }

    @Override // c5.a
    public final boolean g(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.a(view, ((wv) object).f15082e);
    }
}
