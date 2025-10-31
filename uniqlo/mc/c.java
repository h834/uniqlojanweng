package mc;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.google.android.material.carousel.CarouselLayoutManager;

/* compiled from: CarouselLayoutManager.java */
/* loaded from: classes2.dex */
public final class c extends r {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f23169q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
        this.f23169q = carouselLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    public final PointF a(int i10) {
        return this.f23169q.b(i10);
    }

    @Override // androidx.recyclerview.widget.r
    public final int f(View view, int i10) {
        CarouselLayoutManager carouselLayoutManager = this.f23169q;
        if (carouselLayoutManager.C != null && carouselLayoutManager.c1()) {
            int O = RecyclerView.n.O(view);
            return (int) (carouselLayoutManager.f9124x - carouselLayoutManager.Z0(O, carouselLayoutManager.X0(O)));
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.r
    public final int g(View view, int i10) {
        CarouselLayoutManager carouselLayoutManager = this.f23169q;
        if (carouselLayoutManager.C != null && !carouselLayoutManager.c1()) {
            int O = RecyclerView.n.O(view);
            return (int) (carouselLayoutManager.f9124x - carouselLayoutManager.Z0(O, carouselLayoutManager.X0(O)));
        }
        return 0;
    }
}
