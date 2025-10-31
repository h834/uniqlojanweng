package mc;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* compiled from: CarouselOrientationHelper.java */
/* loaded from: classes2.dex */
public final class e extends f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f23171b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(CarouselLayoutManager carouselLayoutManager) {
        super(0);
        this.f23171b = carouselLayoutManager;
    }

    @Override // mc.f
    public final void a(RectF rectF, RectF rectF2, RectF rectF3) {
        float f10 = rectF2.left;
        float f11 = rectF3.left;
        if (f10 < f11 && rectF2.right > f11) {
            float f12 = f11 - f10;
            rectF.left += f12;
            rectF2.left += f12;
        }
        float f13 = rectF2.right;
        float f14 = rectF3.right;
        if (f13 > f14 && rectF2.left < f14) {
            float f15 = f13 - f14;
            rectF.right = Math.max(rectF.right - f15, rectF.left);
            rectF2.right = Math.max(rectF2.right - f15, rectF2.left);
        }
    }

    @Override // mc.f
    public final float b(RecyclerView.o oVar) {
        return ((ViewGroup.MarginLayoutParams) oVar).rightMargin + ((ViewGroup.MarginLayoutParams) oVar).leftMargin;
    }

    @Override // mc.f
    public final RectF c(float f10, float f11, float f12, float f13) {
        return new RectF(f13, 0.0f, f11 - f13, f10);
    }

    @Override // mc.f
    public final int d() {
        CarouselLayoutManager carouselLayoutManager = this.f23171b;
        return carouselLayoutManager.f5575w - carouselLayoutManager.getPaddingBottom();
    }

    @Override // mc.f
    public final int e() {
        CarouselLayoutManager carouselLayoutManager = this.f23171b;
        if (carouselLayoutManager.d1()) {
            return 0;
        }
        return carouselLayoutManager.f5574v;
    }

    @Override // mc.f
    public final int f() {
        return 0;
    }

    @Override // mc.f
    public final int g() {
        return this.f23171b.f5574v;
    }

    @Override // mc.f
    public final int h() {
        CarouselLayoutManager carouselLayoutManager = this.f23171b;
        if (carouselLayoutManager.d1()) {
            return carouselLayoutManager.f5574v;
        }
        return 0;
    }

    @Override // mc.f
    public final int i() {
        return this.f23171b.getPaddingTop();
    }

    @Override // mc.f
    public final void j(View view, int i10, int i11) {
        int i12 = i();
        int d5 = d();
        this.f23171b.getClass();
        RecyclerView.n.W(view, i10, i12, i11, d5);
    }

    @Override // mc.f
    public final void k(RectF rectF, RectF rectF2, RectF rectF3) {
        if (rectF2.right <= rectF3.left) {
            float floor = ((float) Math.floor(rectF.right)) - 1.0f;
            rectF.right = floor;
            rectF.left = Math.min(rectF.left, floor);
        }
        if (rectF2.left >= rectF3.right) {
            float ceil = ((float) Math.ceil(rectF.left)) + 1.0f;
            rectF.left = ceil;
            rectF.right = Math.max(ceil, rectF.right);
        }
    }

    @Override // mc.f
    public final void l(float f10, float f11, Rect rect, View view) {
        view.offsetLeftAndRight((int) (f11 - (rect.left + f10)));
    }
}
