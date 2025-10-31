package com.skydoves.balloon.overlay;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import dj.b;
import dj.c;
import ej.d;
import ej.e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: BalloonAnchorOverlayView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BalloonAnchorOverlayView extends View {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f10602t;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f10603a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f10604b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f10605c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final b f10606d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final b f10607e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final b f10608f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final b f10609i;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f10610p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final Paint f10611q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final Paint f10612r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10613s;

    static {
        l lVar = new l(BalloonAnchorOverlayView.class, "anchorView", "getAnchorView()Landroid/view/View;");
        z.f23717a.getClass();
        f10602t = new h[]{lVar, new l(BalloonAnchorOverlayView.class, "anchorViewList", "getAnchorViewList()Ljava/util/List;"), new l(BalloonAnchorOverlayView.class, "overlayColor", "getOverlayColor()I"), new l(BalloonAnchorOverlayView.class, "overlayPaddingColor", "getOverlayPaddingColor()I"), new l(BalloonAnchorOverlayView.class, "overlayPadding", "getOverlayPadding()F"), new l(BalloonAnchorOverlayView.class, "overlayPosition", "getOverlayPosition()Landroid/graphics/Point;"), new l(BalloonAnchorOverlayView.class, "balloonOverlayShape", "getBalloonOverlayShape()Lcom/skydoves/balloon/overlay/BalloonOverlayShape;")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BalloonAnchorOverlayView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10603a = c.a(this, null);
        this.f10604b = c.a(this, null);
        this.f10605c = c.a(this, 0);
        this.f10606d = c.a(this, 0);
        this.f10607e = c.a(this, Float.valueOf(0.0f));
        this.f10608f = c.a(this, null);
        this.f10609i = c.a(this, ej.c.f12989a);
        Paint paint = new Paint(1);
        this.f10611q = paint;
        Paint paint2 = new Paint(1);
        this.f10612r = paint2;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
        paint2.setDither(true);
    }

    private final int getStatusBarHeight() {
        Rect rect = new Rect();
        Context context = getContext();
        if (context instanceof Activity) {
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            return rect.top;
        }
        return 0;
    }

    public final void a(View view, Canvas canvas) {
        RectF rectF;
        if (view != null) {
            view.getGlobalVisibleRect(new Rect());
            if (getOverlayPosition() != null) {
                rectF = new RectF(r1.x - getOverlayPadding(), (r1.y - getOverlayPadding()) + getStatusBarHeight(), getOverlayPadding() + view.getWidth() + r1.x, getOverlayPadding() + view.getHeight() + r1.y + getStatusBarHeight());
            } else {
                rectF = new RectF(r0.left - getOverlayPadding(), r0.top - getOverlayPadding(), getOverlayPadding() + r0.right, getOverlayPadding() + r0.bottom);
            }
            float overlayPadding = getOverlayPadding() / 2;
            RectF rectF2 = new RectF(rectF);
            rectF2.inset(overlayPadding, overlayPadding);
            e balloonOverlayShape = getBalloonOverlayShape();
            if (balloonOverlayShape instanceof ej.c) {
                canvas.drawOval(rectF, this.f10611q);
                canvas.drawOval(rectF2, this.f10612r);
            } else if (balloonOverlayShape instanceof ej.b) {
                ((ej.b) balloonOverlayShape).getClass();
            } else {
                if (balloonOverlayShape instanceof d) {
                    ((d) balloonOverlayShape).getClass();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r0 != false) goto L12;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z10;
        boolean z11;
        Bitmap bitmap;
        boolean z12;
        boolean z13 = true;
        if (!this.f10613s && (bitmap = this.f10610p) != null) {
            if (bitmap != null && bitmap.isRecycled()) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        if (getWidth() != 0 && getHeight() != 0) {
            View anchorView = getAnchorView();
            if (anchorView != null && anchorView.getWidth() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                View anchorView2 = getAnchorView();
                if (anchorView2 != null && anchorView2.getHeight() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    Bitmap bitmap2 = this.f10610p;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                    this.f10610p = createBitmap;
                    Canvas canvas2 = new Canvas(createBitmap);
                    Paint paint = this.f10611q;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                    paint.setColor(getOverlayColor());
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    paint.setColor(0);
                    Paint paint2 = this.f10612r;
                    paint2.setColor(getOverlayPaddingColor());
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(getOverlayPadding());
                    List<View> anchorViewList = getAnchorViewList();
                    if (anchorViewList != null && !anchorViewList.isEmpty()) {
                        z13 = false;
                    }
                    if (z13) {
                        a(getAnchorView(), canvas2);
                    } else {
                        List<View> anchorViewList2 = getAnchorViewList();
                        if (anchorViewList2 != null) {
                            Iterator<T> it = anchorViewList2.iterator();
                            while (it.hasNext()) {
                                a((View) it.next(), canvas2);
                            }
                        }
                    }
                    this.f10613s = false;
                }
            }
        }
        Bitmap bitmap3 = this.f10610p;
        if (bitmap3 != null && !bitmap3.isRecycled() && canvas != null) {
            canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
        }
    }

    public final View getAnchorView() {
        return (View) this.f10603a.a(this, f10602t[0]);
    }

    public final List<View> getAnchorViewList() {
        return (List) this.f10604b.a(this, f10602t[1]);
    }

    @NotNull
    public final e getBalloonOverlayShape() {
        return (e) this.f10609i.a(this, f10602t[6]);
    }

    public final int getOverlayColor() {
        return ((Number) this.f10605c.a(this, f10602t[2])).intValue();
    }

    public final float getOverlayPadding() {
        return ((Number) this.f10607e.a(this, f10602t[4])).floatValue();
    }

    public final int getOverlayPaddingColor() {
        return ((Number) this.f10606d.a(this, f10602t[3])).intValue();
    }

    public final Point getOverlayPosition() {
        return (Point) this.f10608f.a(this, f10602t[5]);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f10613s = true;
    }

    public final void setAnchorView(View view) {
        this.f10603a.b(view, f10602t[0]);
    }

    public final void setAnchorViewList(List<? extends View> list) {
        this.f10604b.b(list, f10602t[1]);
    }

    public final void setBalloonOverlayShape(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.f10609i.b(eVar, f10602t[6]);
    }

    public final void setOverlayColor(int i10) {
        h<Object> hVar = f10602t[2];
        this.f10605c.b(Integer.valueOf(i10), hVar);
    }

    public final void setOverlayPadding(float f10) {
        h<Object> hVar = f10602t[4];
        this.f10607e.b(Float.valueOf(f10), hVar);
    }

    public final void setOverlayPaddingColor(int i10) {
        h<Object> hVar = f10602t[3];
        this.f10606d.b(Integer.valueOf(i10), hVar);
    }

    public final void setOverlayPosition(Point point) {
        this.f10608f.b(point, f10602t[5]);
    }
}
