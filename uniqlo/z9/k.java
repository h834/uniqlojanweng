package z9;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.facebook.stetho.server.http.HttpStatus;
import com.github.chrisbanes.photoview.PhotoView;
import fo.z1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoViewAttacher.java */
/* loaded from: classes.dex */
public final class k implements View.OnTouchListener, View.OnLayoutChangeListener {
    public f A;
    public final a F;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f38194p;

    /* renamed from: q, reason: collision with root package name */
    public final GestureDetector f38195q;

    /* renamed from: r, reason: collision with root package name */
    public final z9.b f38196r;

    /* renamed from: x, reason: collision with root package name */
    public View.OnClickListener f38201x;

    /* renamed from: y, reason: collision with root package name */
    public View.OnLongClickListener f38202y;

    /* renamed from: z, reason: collision with root package name */
    public g f38203z;

    /* renamed from: a, reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f38187a = new AccelerateDecelerateInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public int f38188b = HttpStatus.HTTP_OK;

    /* renamed from: c, reason: collision with root package name */
    public float f38189c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f38190d = 1.75f;

    /* renamed from: e, reason: collision with root package name */
    public float f38191e = 3.0f;

    /* renamed from: f, reason: collision with root package name */
    public boolean f38192f = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f38193i = false;

    /* renamed from: s, reason: collision with root package name */
    public final Matrix f38197s = new Matrix();

    /* renamed from: t, reason: collision with root package name */
    public final Matrix f38198t = new Matrix();
    public final Matrix u = new Matrix();

    /* renamed from: v, reason: collision with root package name */
    public final RectF f38199v = new RectF();

    /* renamed from: w, reason: collision with root package name */
    public final float[] f38200w = new float[9];
    public int B = 2;
    public int C = 2;
    public boolean D = true;
    public ImageView.ScaleType E = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class a implements z9.c {
        public a() {
        }

        public final void a(float f10, float f11, float f12) {
            k kVar = k.this;
            if (kVar.f() < kVar.f38191e || f10 < 1.0f) {
                g gVar = kVar.f38203z;
                if (gVar != null) {
                    i2.c cVar = (i2.c) gVar;
                    PhotoView this_apply = (PhotoView) cVar.f16776b;
                    z1 this$0 = (z1) cVar.f16777c;
                    Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (this_apply.getScale() > 1.05f) {
                        this_apply.setBackground(j0.a.getDrawable(this_apply.getContext(), R.color.black));
                        this$0.f14409d.s(false);
                        yl.a aVar = this$0.f14409d;
                        aVar.f37607i.s(false);
                        aVar.f37609q.c(Boolean.FALSE);
                    } else {
                        this_apply.setBackground(null);
                        this$0.f14409d.s(true);
                        yl.a aVar2 = this$0.f14409d;
                        aVar2.f37607i.s(true);
                        aVar2.f37609q.c(Boolean.TRUE);
                    }
                }
                kVar.u.postScale(f10, f10, f11, f12);
                kVar.a();
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            k.this.getClass();
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            k kVar = k.this;
            View.OnLongClickListener onLongClickListener = kVar.f38202y;
            if (onLongClickListener != null) {
                onLongClickListener.onLongClick(kVar.f38194p);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            k kVar = k.this;
            try {
                float f10 = kVar.f();
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                float f11 = kVar.f38190d;
                if (f10 < f11) {
                    kVar.g(f11, x10, y10, true);
                } else {
                    if (f10 >= f11) {
                        float f12 = kVar.f38191e;
                        if (f10 < f12) {
                            kVar.g(f12, x10, y10, true);
                        }
                    }
                    kVar.g(kVar.f38189c, x10, y10, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            k kVar = k.this;
            View.OnClickListener onClickListener = kVar.f38201x;
            if (onClickListener != null) {
                onClickListener.onClick(kVar.f38194p);
            }
            RectF c10 = kVar.c();
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            kVar.getClass();
            if (c10 != null) {
                if (c10.contains(x10, y10)) {
                    c10.width();
                    c10.height();
                    kVar.getClass();
                    return true;
                }
                kVar.getClass();
                return false;
            }
            return false;
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38207a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f38207a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38207a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38207a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38207a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final float f38208a;

        /* renamed from: b, reason: collision with root package name */
        public final float f38209b;

        /* renamed from: c, reason: collision with root package name */
        public final long f38210c = System.currentTimeMillis();

        /* renamed from: d, reason: collision with root package name */
        public final float f38211d;

        /* renamed from: e, reason: collision with root package name */
        public final float f38212e;

        public e(float f10, float f11, float f12, float f13) {
            this.f38208a = f12;
            this.f38209b = f13;
            this.f38211d = f10;
            this.f38212e = f11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float currentTimeMillis = ((float) (System.currentTimeMillis() - this.f38210c)) * 1.0f;
            k kVar = k.this;
            float interpolation = kVar.f38187a.getInterpolation(Math.min(1.0f, currentTimeMillis / kVar.f38188b));
            float f10 = this.f38212e;
            float f11 = this.f38211d;
            kVar.F.a(androidx.activity.b.a(f10, f11, interpolation, f11) / kVar.f(), this.f38208a, this.f38209b);
            if (interpolation < 1.0f) {
                kVar.f38194p.postOnAnimation(this);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final OverScroller f38214a;

        /* renamed from: b, reason: collision with root package name */
        public int f38215b;

        /* renamed from: c, reason: collision with root package name */
        public int f38216c;

        public f(Context context) {
            this.f38214a = new OverScroller(context);
        }

        @Override // java.lang.Runnable
        public final void run() {
            OverScroller overScroller = this.f38214a;
            if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                k kVar = k.this;
                kVar.u.postTranslate(this.f38215b - currX, this.f38216c - currY);
                kVar.a();
                this.f38215b = currX;
                this.f38216c = currY;
                kVar.f38194p.postOnAnimation(this);
            }
        }
    }

    public k(ImageView imageView) {
        a aVar = new a();
        this.F = aVar;
        this.f38194p = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f38196r = new z9.b(imageView.getContext(), aVar);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.f38195q = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    public final void a() {
        if (b()) {
            this.f38194p.setImageMatrix(e());
        }
    }

    public final boolean b() {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        RectF d5 = d(e());
        if (d5 == null) {
            return false;
        }
        float height = d5.height();
        float width = d5.width();
        ImageView imageView = this.f38194p;
        float height2 = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
        float f15 = 0.0f;
        if (height <= height2) {
            int i10 = d.f38207a[this.E.ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    f13 = (height2 - height) / 2.0f;
                    f14 = d5.top;
                } else {
                    f13 = height2 - height;
                    f14 = d5.top;
                }
                f10 = f13 - f14;
            } else {
                f10 = -d5.top;
            }
            this.C = 2;
        } else {
            float f16 = d5.top;
            if (f16 > 0.0f) {
                this.C = 0;
                f10 = -f16;
            } else {
                float f17 = d5.bottom;
                if (f17 < height2) {
                    this.C = 1;
                    f10 = height2 - f17;
                } else {
                    this.C = -1;
                    f10 = 0.0f;
                }
            }
        }
        float width2 = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
        if (width <= width2) {
            int i11 = d.f38207a[this.E.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    f11 = (width2 - width) / 2.0f;
                    f12 = d5.left;
                } else {
                    f11 = width2 - width;
                    f12 = d5.left;
                }
                f15 = f11 - f12;
            } else {
                f15 = -d5.left;
            }
            this.B = 2;
        } else {
            float f18 = d5.left;
            if (f18 > 0.0f) {
                this.B = 0;
                f15 = -f18;
            } else {
                float f19 = d5.right;
                if (f19 < width2) {
                    f15 = width2 - f19;
                    this.B = 1;
                } else {
                    this.B = -1;
                }
            }
        }
        this.u.postTranslate(f15, f10);
        return true;
    }

    public final RectF c() {
        b();
        return d(e());
    }

    public final RectF d(Matrix matrix) {
        if (this.f38194p.getDrawable() != null) {
            RectF rectF = this.f38199v;
            rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
            matrix.mapRect(rectF);
            return rectF;
        }
        return null;
    }

    public final Matrix e() {
        Matrix matrix = this.f38198t;
        matrix.set(this.f38197s);
        matrix.postConcat(this.u);
        return matrix;
    }

    public final float f() {
        Matrix matrix = this.u;
        float[] fArr = this.f38200w;
        matrix.getValues(fArr);
        float pow = (float) Math.pow(fArr[0], 2.0d);
        matrix.getValues(fArr);
        return (float) Math.sqrt(pow + ((float) Math.pow(fArr[3], 2.0d)));
    }

    public final void g(float f10, float f11, float f12, boolean z10) {
        if (f10 >= this.f38189c && f10 <= this.f38191e) {
            if (z10) {
                this.f38194p.post(new e(f(), f10, f11, f12));
                return;
            } else {
                this.u.setScale(f10, f10, f11, f12);
                a();
                return;
            }
        }
        throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
    }

    public final void h() {
        boolean z10 = this.D;
        ImageView imageView = this.f38194p;
        if (z10) {
            i(imageView.getDrawable());
            return;
        }
        Matrix matrix = this.u;
        matrix.reset();
        matrix.postRotate(0.0f);
        a();
        imageView.setImageMatrix(e());
        b();
    }

    public final void i(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        ImageView imageView = this.f38194p;
        float width = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
        float height = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Matrix matrix = this.f38197s;
        matrix.reset();
        float f10 = intrinsicWidth;
        float f11 = width / f10;
        float f12 = intrinsicHeight;
        float f13 = height / f12;
        ImageView.ScaleType scaleType = this.E;
        if (scaleType == ImageView.ScaleType.CENTER) {
            matrix.postTranslate((width - f10) / 2.0f, (height - f12) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float max = Math.max(f11, f13);
            matrix.postScale(max, max);
            matrix.postTranslate((width - (f10 * max)) / 2.0f, (height - (f12 * max)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float min = Math.min(1.0f, Math.min(f11, f13));
            matrix.postScale(min, min);
            matrix.postTranslate((width - (f10 * min)) / 2.0f, (height - (f12 * min)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f10, f12);
            RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
            if (((int) 0.0f) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f12, f10);
            }
            int i10 = d.f38207a[this.E.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                        }
                    } else {
                        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            } else {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            }
        }
        Matrix matrix2 = this.u;
        matrix2.reset();
        matrix2.postRotate(0.0f);
        a();
        imageView.setImageMatrix(e());
        b();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 != i14 || i11 != i15 || i12 != i16 || i13 != i17) {
            i(this.f38194p.getDrawable());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        z9.b bVar;
        boolean z12;
        GestureDetector gestureDetector;
        boolean z13;
        boolean z14;
        RectF c10;
        boolean z15 = false;
        if (!this.D) {
            return false;
        }
        if (((ImageView) view).getDrawable() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (f() < this.f38189c) {
                    RectF c11 = c();
                    if (c11 != null) {
                        view.post(new e(f(), this.f38189c, c11.centerX(), c11.centerY()));
                        z11 = true;
                    }
                } else if (f() > this.f38191e && (c10 = c()) != null) {
                    view.post(new e(f(), this.f38191e, c10.centerX(), c10.centerY()));
                    z11 = true;
                }
                bVar = this.f38196r;
                if (bVar == null) {
                    ScaleGestureDetector scaleGestureDetector = bVar.f38180c;
                    boolean isInProgress = scaleGestureDetector.isInProgress();
                    boolean z16 = bVar.f38182e;
                    try {
                        scaleGestureDetector.onTouchEvent(motionEvent);
                        bVar.a(motionEvent);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (!isInProgress && !scaleGestureDetector.isInProgress()) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z16 && !bVar.f38182e) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z13 && z14) {
                        z15 = true;
                    }
                    this.f38193i = z15;
                    z12 = true;
                } else {
                    z12 = z11;
                }
                gestureDetector = this.f38195q;
                if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                    return true;
                }
            }
        } else {
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            f fVar = this.A;
            if (fVar != null) {
                fVar.f38214a.forceFinished(true);
                this.A = null;
            }
        }
        z11 = false;
        bVar = this.f38196r;
        if (bVar == null) {
        }
        gestureDetector = this.f38195q;
        return gestureDetector == null ? z12 : z12;
    }
}
