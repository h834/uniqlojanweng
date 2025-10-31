package y4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: GhostViewPort.java */
/* loaded from: classes.dex */
public final class r extends ViewGroup implements o {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f36618i = 0;

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f36619a;

    /* renamed from: b, reason: collision with root package name */
    public View f36620b;

    /* renamed from: c, reason: collision with root package name */
    public final View f36621c;

    /* renamed from: d, reason: collision with root package name */
    public int f36622d;

    /* renamed from: e, reason: collision with root package name */
    public Matrix f36623e;

    /* renamed from: f, reason: collision with root package name */
    public final a f36624f;

    /* compiled from: GhostViewPort.java */
    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view;
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            r rVar = r.this;
            e0.d.k(rVar);
            ViewGroup viewGroup = rVar.f36619a;
            if (viewGroup != null && (view = rVar.f36620b) != null) {
                viewGroup.endViewTransition(view);
                e0.d.k(rVar.f36619a);
                rVar.f36619a = null;
                rVar.f36620b = null;
                return true;
            }
            return true;
        }
    }

    public r(View view) {
        super(view.getContext());
        this.f36624f = new a();
        this.f36621c = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    public static void b(View view, ViewGroup viewGroup) {
        f0.a(viewGroup, viewGroup.getLeft(), viewGroup.getTop(), view.getWidth() + viewGroup.getLeft(), view.getHeight() + viewGroup.getTop());
    }

    @Override // y4.o
    public final void a(ViewGroup viewGroup, View view) {
        this.f36619a = viewGroup;
        this.f36620b = view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f36621c;
        view.setTag(R.id.ghost_view, this);
        view.getViewTreeObserver().addOnPreDrawListener(this.f36624f);
        f0.c(view, 4);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f36621c;
        view.getViewTreeObserver().removeOnPreDrawListener(this.f36624f);
        f0.c(view, 0);
        view.setTag(R.id.ghost_view, null);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b.a(canvas, true);
        canvas.setMatrix(this.f36623e);
        View view = this.f36621c;
        f0.c(view, 0);
        view.invalidate();
        f0.c(view, 4);
        drawChild(canvas, view, getDrawingTime());
        b.a(canvas, false);
    }

    @Override // android.view.View, y4.o
    public final void setVisibility(int i10) {
        int i11;
        super.setVisibility(i10);
        View view = this.f36621c;
        if (((r) view.getTag(R.id.ghost_view)) == this) {
            if (i10 == 0) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            f0.c(view, i11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
