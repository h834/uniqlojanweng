package jd;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ed.g;

/* compiled from: CutoutDrawable.java */
/* loaded from: classes2.dex */
public class f extends ed.g {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public a G;

    /* compiled from: CutoutDrawable.java */
    /* loaded from: classes2.dex */
    public static class b extends f {
        public b(@NonNull a aVar) {
            super(aVar);
        }

        @Override // ed.g
        public final void g(@NonNull Canvas canvas) {
            if (this.G.f17919v.isEmpty()) {
                super.g(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.G.f17919v);
            super.g(canvas);
            canvas.restore();
        }
    }

    public f(a aVar) {
        super(aVar);
        this.G = aVar;
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        this.G = new a(this.G);
        return this;
    }

    public final void o(float f10, float f11, float f12, float f13) {
        RectF rectF = this.G.f17919v;
        if (f10 != rectF.left || f11 != rectF.top || f12 != rectF.right || f13 != rectF.bottom) {
            rectF.set(f10, f11, f12, f13);
            invalidateSelf();
        }
    }

    /* compiled from: CutoutDrawable.java */
    /* loaded from: classes2.dex */
    public static final class a extends g.b {

        /* renamed from: v, reason: collision with root package name */
        @NonNull
        public final RectF f17919v;

        public a(ed.k kVar, RectF rectF) {
            super(kVar);
            this.f17919v = rectF;
        }

        @Override // ed.g.b, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            b bVar = new b(this);
            bVar.invalidateSelf();
            return bVar;
        }

        public a(a aVar) {
            super(aVar);
            this.f17919v = aVar.f17919v;
        }
    }
}
