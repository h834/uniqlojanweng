package no;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LineUpIndicatorAdapter.kt */
/* loaded from: classes2.dex */
public final class c extends RecyclerView.f<a> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<d> f24598d;

    /* renamed from: e, reason: collision with root package name */
    public final int f24599e;

    /* compiled from: LineUpIndicatorAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a extends RecyclerView.d0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    public c(int i10, @NotNull ArrayList indicatorStatusList) {
        Intrinsics.checkNotNullParameter(indicatorStatusList, "indicatorStatusList");
        this.f24598d = indicatorStatusList;
        this.f24599e = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f24598d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int o(int i10) {
        List<d> list = this.f24598d;
        if (list.size() == 7 && ((i10 == 0 || i10 == 6) && this.f24599e > 7)) {
            return R.layout.default_small_dot_layout;
        }
        if (list.get(i10).f24600a) {
            return R.layout.selected_dot_layout;
        }
        return R.layout.default_dot_layout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(a aVar, int i10) {
        Animation loadAnimation;
        a holder = aVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<d> list = this.f24598d;
        if (list.size() == 7 && this.f24599e > 7) {
            boolean z10 = list.get(i10).f24601b;
            View view = holder.f5531a;
            if (z10) {
                loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.indicator_slide_in_right);
            } else {
                loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.indicator_slide_in_left);
            }
            if (loadAnimation != null) {
                view.startAnimation(loadAnimation);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.d0 u(RecyclerView parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(i10, (ViewGroup) parent, false);
        Intrinsics.d(inflate, "null cannot be cast to non-null type android.view.View");
        return new a(inflate);
    }
}
