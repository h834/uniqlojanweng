package com.journeyapps.barcodescanner;

import a7.g;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.journeyapps.barcodescanner.a;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import sh.m;
import ui.r;

/* loaded from: classes2.dex */
public class ViewfinderView extends View {

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f10514t = {0, 64, 128, 192, 255, 192, 128, 64};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f10515a;

    /* renamed from: b, reason: collision with root package name */
    public int f10516b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10517c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10518d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10519e;

    /* renamed from: f, reason: collision with root package name */
    public int f10520f;

    /* renamed from: i, reason: collision with root package name */
    public List<m> f10521i;

    /* renamed from: p, reason: collision with root package name */
    public List<m> f10522p;

    /* renamed from: q, reason: collision with root package name */
    public com.journeyapps.barcodescanner.a f10523q;

    /* renamed from: r, reason: collision with root package name */
    public Rect f10524r;

    /* renamed from: s, reason: collision with root package name */
    public r f10525s;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10515a = new Paint(1);
        Resources resources = getResources();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.I);
        this.f10516b = obtainStyledAttributes.getColor(4, resources.getColor(R.color.zxing_viewfinder_mask));
        obtainStyledAttributes.getColor(1, resources.getColor(R.color.zxing_result_view));
        this.f10517c = obtainStyledAttributes.getColor(2, resources.getColor(R.color.zxing_viewfinder_laser));
        this.f10518d = obtainStyledAttributes.getColor(0, resources.getColor(R.color.zxing_possible_result_points));
        this.f10519e = obtainStyledAttributes.getBoolean(3, true);
        obtainStyledAttributes.recycle();
        this.f10520f = 0;
        this.f10521i = new ArrayList(20);
        this.f10522p = new ArrayList(20);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        r rVar;
        com.journeyapps.barcodescanner.a aVar = this.f10523q;
        if (aVar != null) {
            Rect framingRect = aVar.getFramingRect();
            r previewSize = this.f10523q.getPreviewSize();
            if (framingRect != null && previewSize != null) {
                this.f10524r = framingRect;
                this.f10525s = previewSize;
            }
        }
        Rect rect = this.f10524r;
        if (rect != null && (rVar = this.f10525s) != null) {
            int width = getWidth();
            int height = getHeight();
            Paint paint = this.f10515a;
            paint.setColor(this.f10516b);
            float f10 = width;
            canvas.drawRect(0.0f, 0.0f, f10, rect.top, paint);
            canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, paint);
            canvas.drawRect(rect.right + 1, rect.top, f10, rect.bottom + 1, paint);
            canvas.drawRect(0.0f, rect.bottom + 1, f10, height, paint);
            if (this.f10519e) {
                paint.setColor(this.f10517c);
                paint.setAlpha(f10514t[this.f10520f]);
                this.f10520f = (this.f10520f + 1) % 8;
                int height2 = (rect.height() / 2) + rect.top;
                canvas.drawRect(rect.left + 2, height2 - 1, rect.right - 1, height2 + 2, paint);
            }
            float width2 = getWidth() / rVar.f32632a;
            float height3 = getHeight() / rVar.f32633b;
            boolean isEmpty = this.f10522p.isEmpty();
            int i10 = this.f10518d;
            if (!isEmpty) {
                paint.setAlpha(80);
                paint.setColor(i10);
                for (m mVar : this.f10522p) {
                    canvas.drawCircle((int) (mVar.f30824a * width2), (int) (mVar.f30825b * height3), 3.0f, paint);
                }
                this.f10522p.clear();
            }
            if (!this.f10521i.isEmpty()) {
                paint.setAlpha(160);
                paint.setColor(i10);
                for (m mVar2 : this.f10521i) {
                    canvas.drawCircle((int) (mVar2.f30824a * width2), (int) (mVar2.f30825b * height3), 6.0f, paint);
                }
                List<m> list = this.f10521i;
                List<m> list2 = this.f10522p;
                this.f10521i = list2;
                this.f10522p = list;
                list2.clear();
            }
            postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
        }
    }

    public void setCameraPreview(com.journeyapps.barcodescanner.a aVar) {
        this.f10523q = aVar;
        aVar.f10536r.add(new a());
    }

    public void setLaserVisibility(boolean z10) {
        this.f10519e = z10;
    }

    public void setMaskColor(int i10) {
        this.f10516b = i10;
    }

    /* loaded from: classes2.dex */
    public class a implements a.e {
        public a() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void a() {
            ViewfinderView viewfinderView = ViewfinderView.this;
            com.journeyapps.barcodescanner.a aVar = viewfinderView.f10523q;
            if (aVar != null) {
                Rect framingRect = aVar.getFramingRect();
                r previewSize = viewfinderView.f10523q.getPreviewSize();
                if (framingRect != null && previewSize != null) {
                    viewfinderView.f10524r = framingRect;
                    viewfinderView.f10525s = previewSize;
                }
            }
            viewfinderView.invalidate();
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void c() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void d() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void e() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void b(Exception exc) {
        }
    }
}
